package module14_generics;

import java.util.ArrayList;
import java.util.List;

/**
 * Module 14 — Generics: Theory. Seven concept methods covering every pillar of Java generics.
 * Concepts: (1) why generics — type safety, no casting; (2) generic classes — {@code class Box<T>};
 * (3) generic methods — {@code <T> T identity(T)}; (4) bounded types — {@code <T extends Comparable<T>}};
 * (5) wildcards — {@code ?}, {@code ? extends}, {@code ? super};
 * (6) type erasure — compile-time only, erased at runtime; (7) generic interfaces — {@code interface Pair<A,B>}.
 *
 * @author LearningApp @version 1.0 @since Java 21
 */
public class Theory {

    private static final String SEPARATOR = "=".repeat(60);

    public static void main(String[] args) {
        printSection("MODULE 14 — GENERICS: THEORY");
        explainWhyGenerics(); explainGenericClasses(); explainGenericMethods();
        explainBoundedTypes(); explainWildcards(); explainTypeErasure(); explainGenericInterfaces();
        printSection("END — next: Examples.java");
    }

    /**
     * Explains the core motivation: compile-time type safety and no manual casts.
     * Before Java 5, raw collections stored {@code Object}; a wrong cast caused a
     * {@link ClassCastException} at runtime. Generics move that error to compile time.
     */
    static void explainWhyGenerics() {
        printSection("CONCEPT 1 — WHY GENERICS");
        System.out.println("  PROBLEM (raw types): String s = (String) raw.get(1); // ClassCastException!");
        System.out.println("  SOLUTION: List<String> list — compiler rejects wrong types at compile time.");
        List<String> names = new ArrayList<>();
        names.add("Alice"); names.add("Bob");
        String first = names.get(0);
        System.out.println("  Live: names.get(0) = " + first + "  [" + first.getClass().getSimpleName() + "]");
        System.out.println("  Benefits: type safety | no casting | reusability | readability\n");
    }

    /**
     * Demonstrates how to declare and instantiate a generic class.
     * The type parameter {@code T} is a placeholder resolved at the call site.
     * Naming conventions: T=Type, E=Element, K=Key, V=Value, N=Number, R=Return.
     */
    static void explainGenericClasses() {
        printSection("CONCEPT 2 — GENERIC CLASSES");
        System.out.println("  class Box<T> { private T value; T getValue() { return value; } }");
        Box<String> s = new Box<>("Hello"); Box<Integer> i = new Box<>(2024); Box<Double> d = new Box<>(3.14);
        System.out.println("  Box<String>  -> " + s.getValue());
        System.out.println("  Box<Integer> -> " + i.getValue());
        System.out.println("  Box<Double>  -> " + d.getValue());
        System.out.println("  Naming: T=Type  E=Element  K=Key  V=Value  N=Number  R=Return\n");
    }

    /**
     * Shows how to declare a generic method independent of the enclosing class.
     * The type parameter is declared before the return type; the compiler infers it
     * from the argument — explicit type witnesses are rarely needed.
     */
    static void explainGenericMethods() {
        printSection("CONCEPT 3 — GENERIC METHODS");
        System.out.println("  public static <T> T identity(T t) { return t; }");
        System.out.println("  identity(\"text\") -> " + identity("text"));
        System.out.println("  identity(99)     -> " + identity(99));
        System.out.println("  identity(2.718)  -> " + identity(2.718));
        System.out.println("  Type is inferred from the argument — no explicit witness needed.\n");
    }

    /**
     * Explains upper bounds using {@code extends}.
     * {@code <T extends Comparable<T>>} restricts T so that {@code a.compareTo(b)}
     * is safe to call. Multiple bounds are combined with {@code &}; at most one may be a class.
     */
    static void explainBoundedTypes() {
        printSection("CONCEPT 4 — BOUNDED TYPE PARAMETERS");
        System.out.println("  <T extends Comparable<T>> T max(T a, T b)");
        System.out.println("  Multiple bounds: <T extends Comparable<T> & Cloneable>");
        System.out.println("  max(3, 7)            -> " + max(3, 7));
        System.out.println("  max(\"apple\",\"mango\") -> " + max("apple", "mango"));
        System.out.println("  max(1.5, 0.9)        -> " + max(1.5, 0.9) + "\n");
    }

    /**
     * Covers the three wildcard forms and the PECS mnemonic.
     * {@code ?} unbounded; {@code ? extends T} upper bounded, read-only (Producer Extends);
     * {@code ? super T} lower bounded, write-only (Consumer Super).
     */
    static void explainWildcards() {
        printSection("CONCEPT 5 — WILDCARDS");
        System.out.println("  ?            — unbounded:    void printList(List<?> list)");
        System.out.println("  ? extends T  — upper bound:  double sum(List<? extends Number>)");
        System.out.println("  ? super T    — lower bound:  void add(List<? super Integer>)");
        System.out.println("  PECS: Producer Extends, Consumer Super");
        List<Integer> ints = List.of(1, 2, 3); List<Double> doubles = List.of(1.1, 2.2, 3.3);
        System.out.print("  printList(ints)    -> "); printList(ints);
        System.out.print("  printList(doubles) -> "); printList(doubles);
        System.out.println("  sumList(ints)      -> " + sumList(ints));
        System.out.println("  sumList(doubles)   -> " + sumList(doubles) + "\n");
    }

    /**
     * Explains that generic type information exists only at compile time.
     * The compiler erases all type parameters, replacing them with their bounds (or {@code Object}).
     * This prevents runtime operations like {@code new T()}, {@code new T[]},
     * or {@code instanceof List<String>}.
     */
    static void explainTypeErasure() {
        printSection("CONCEPT 6 — TYPE ERASURE");
        System.out.println("  Generics are COMPILE-TIME only — erased before bytecode is generated.");
        System.out.println("  Box<String> box  =>  Box box  (compiler inserts the cast for you)");
        System.out.println("  Cannot: new T()  |  new T[]  |  obj instanceof List<String>");
        System.out.println("  Can do: obj instanceof List<?>   (unbounded wildcard OK)");
        List<String> sl = new ArrayList<>(); List<Integer> il = new ArrayList<>();
        System.out.println("  List<String>.class == List<Integer>.class -> " + (sl.getClass() == il.getClass()));
        System.out.println("  Both are java.util.ArrayList at runtime (type args erased).\n");
    }

    /**
     * Shows how to declare and implement a generic interface.
     * Implementing classes either fix the type arguments
     * ({@code class NameAge implements Pair<String,Integer>}) or propagate them
     * ({@code class OrderedPair<A,B> implements Pair<A,B>}).
     */
    static void explainGenericInterfaces() {
        printSection("CONCEPT 7 — GENERIC INTERFACES");
        System.out.println("  interface Pair<A, B> { A getFirst(); B getSecond(); }");
        System.out.println("  Fix args:   class NameAge implements Pair<String, Integer>");
        System.out.println("  Propagate:  class OrderedPair<A,B> implements Pair<A,B>");
        Pair<String, Integer> p1 = new OrderedPair<>("Alice", 30);
        Pair<Double, Boolean> p2 = new OrderedPair<>(98.6, true);
        System.out.println("  Pair<String,Integer> -> " + p1.format());
        System.out.println("  Pair<Double,Boolean> -> " + p2.format() + "\n");
    }

    // --- helpers ---
    private static <T> T identity(T t)                         { return t; }
    private static <T extends Comparable<T>> T max(T a, T b)  { return a.compareTo(b) >= 0 ? a : b; }
    private static void printList(List<?> list)                { System.out.println(list); }
    private static double sumList(List<? extends Number> list) {
        double t = 0; for (Number n : list) t += n.doubleValue(); return t;
    }
    private static void printSection(String title) {
        System.out.println("\n" + SEPARATOR);
        System.out.println(" ".repeat(Math.max(0, (SEPARATOR.length() - title.length()) / 2)) + title);
        System.out.println(SEPARATOR);
    }

    // --- inner types ---

    /** Simple generic container used in concept demos. */
    static class Box<T> {
        private final T value;
        Box(T value) { this.value = value; }
        T getValue() { return value; }
    }

    /** Generic interface with two type parameters. */
    interface Pair<A, B> {
        A getFirst(); B getSecond();
        default String format() { return "(" + getFirst() + ", " + getSecond() + ")"; }
    }

    /** Concrete implementation that propagates both type parameters. */
    static class OrderedPair<A, B> implements Pair<A, B> {
        private final A first; private final B second;
        OrderedPair(A first, B second) { this.first = first; this.second = second; }
        @Override public A getFirst()  { return first; }
        @Override public B getSecond() { return second; }
    }
}
