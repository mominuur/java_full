package module14_generics;

import java.util.ArrayList;
import java.util.List;

/**
 * Module 14 — Generics: Practical Examples.
 * (1) generic {@code Box<T>} class; (2) generic {@code Pair<A,B>} record;
 * (3) {@code <T extends Comparable<T>> max(T,T)}; (4) wildcard {@code printList(List<?>)};
 * (5) generic {@code Stack<T>} with push/pop.
 *
 * @author LearningApp @version 1.0 @since Java 21
 */
public class Examples {

    public static void main(String[] args) {
        showGenericBox(); showGenericPair(); showBoundedMax(); showWildcardPrintList(); showGenericStack();
    }

    // =========================================================================
    // EXAMPLE 1 — Generic Box<T>
    // =========================================================================

    /** Mutable generic wrapper — same {@code Box} class works for any type; no cast needed. */
    private static void showGenericBox() {
        printHeader("1. GENERIC BOX<T> CLASS");
        Box<String> nameBox = new Box<>("Java Generics");
        Box<Integer> ageBox = new Box<>(21);
        Box<Double>  piBox  = new Box<>(3.14159);
        System.out.println("  Box<String>  -> " + nameBox);
        System.out.println("  Box<Integer> -> " + ageBox);
        System.out.println("  Box<Double>  -> " + piBox);
        nameBox.setValue("Updated");
        System.out.println("  After setValue: " + nameBox);
        Box<String> empty = new Box<>(null);
        System.out.println("  empty.isEmpty()   -> " + empty.isEmpty());
        System.out.println("  nameBox.isEmpty() -> " + nameBox.isEmpty() + "\n");
    }

    // =========================================================================
    // EXAMPLE 2 — Generic Pair<A,B> record
    // =========================================================================

    /**
     * Generic record with two independent type parameters.
     * {@code record} provides {@code equals}, {@code hashCode}, and {@code toString} automatically.
     */
    private static void showGenericPair() {
        printHeader("2. GENERIC PAIR<A,B> RECORD");
        Pair<String, Integer> nameAge     = new Pair<>("Alice", 30);
        Pair<String, String>  cityCountry = new Pair<>("Tokyo", "Japan");
        Pair<Double, Double>  coords      = new Pair<>(35.6762, 139.6503);
        System.out.println("  Name / Age        -> " + nameAge);
        System.out.println("  City / Country    -> " + cityCountry);
        System.out.println("  Lat / Lon (Tokyo) -> " + coords);
        System.out.println("  nameAge.first()   -> " + nameAge.first());
        System.out.println("  nameAge.second()  -> " + nameAge.second() + "\n");
    }

    // =========================================================================
    // EXAMPLE 3 — Bounded max Method
    // =========================================================================

    /**
     * {@code <T extends Comparable<T>>} restricts T so {@code a.compareTo(b)} is safe to call.
     * Works for any {@link Comparable} type: integers, strings, characters, doubles.
     */
    private static void showBoundedMax() {
        printHeader("3. GENERIC MAX METHOD  <T extends Comparable<T>>");
        System.out.println("  max(3, 7)             -> " + max(3, 7));
        System.out.println("  max(\"apple\",\"mango\")  -> " + max("apple", "mango"));
        System.out.println("  max(3.14, 2.71)       -> " + max(3.14, 2.71));
        System.out.println("  max('z', 'a')         -> " + max('z', 'a'));
        List<Integer> nums = List.of(5, 1, 9, 3, 7, 2);
        int listMax = nums.stream().reduce(nums.get(0), (a, b) -> max(a, b));
        System.out.println("  max of " + nums + " -> " + listMax + "\n");
    }

    // =========================================================================
    // EXAMPLE 4 — Wildcard printList Method
    // =========================================================================

    /**
     * Three wildcard forms: {@code List<?>} unbounded; {@code List<? extends Number>} upper bounded
     * (read-only); {@code List<? super Integer>} lower bounded (write-only).
     */
    private static void showWildcardPrintList() {
        printHeader("4. WILDCARD PRINTLIST(List<?>)");
        List<Integer> ints    = List.of(1, 2, 3);
        List<Double>  doubles = List.of(1.1, 2.2, 3.3);
        List<String>  strings = List.of("x", "y", "z");
        System.out.println("  printList(List<?>) — unbounded:");
        System.out.print("    ints    -> "); printList(ints);
        System.out.print("    doubles -> "); printList(doubles);
        System.out.print("    strings -> "); printList(strings);
        System.out.println("  sumList(List<? extends Number>) — upper bounded:");
        System.out.println("    sum(ints)    -> " + sumList(ints));
        System.out.println("    sum(doubles) -> " + sumList(doubles));
        System.out.println("  addIntegers(List<? super Integer>) — lower bounded:");
        List<Number> numbers = new ArrayList<>();
        addIntegers(numbers, 10, 20, 30);
        System.out.println("    after addIntegers(10,20,30) -> " + numbers + "\n");
    }

    // =========================================================================
    // EXAMPLE 5 — Generic Stack<T>
    // =========================================================================

    /** Generic LIFO stack — {@code Stack<String>} only holds strings; {@code pop()} returns {@code String}, no cast. */
    private static void showGenericStack() {
        printHeader("5. GENERIC STACK<T> WITH PUSH / POP");
        Stack<String> words = new Stack<>();
        words.push("first"); words.push("second"); words.push("third");
        System.out.println("  Stack after 3 pushes: " + words);
        System.out.println("  peek() -> " + words.peek());
        System.out.println("  pop()  -> " + words.pop() + "  |  pop() -> " + words.pop());
        System.out.println("  Stack after 2 pops: " + words + "  size=" + words.size() + "\n");
        Stack<Integer> nums = new Stack<>();
        for (int n : new int[]{100, 200, 300, 400}) nums.push(n);
        System.out.println("  Integer stack: " + nums);
        System.out.print("  Draining: ");
        while (!nums.isEmpty()) System.out.print(nums.pop() + " ");
        System.out.println("\n  isEmpty after drain -> " + nums.isEmpty() + "\n");
    }

    // --- helpers ---
    private static <T extends Comparable<T>> T max(T a, T b) { return a.compareTo(b) >= 0 ? a : b; }
    private static void printList(List<?> list) { System.out.println(list); }
    private static double sumList(List<? extends Number> list) {
        double t = 0; for (Number n : list) t += n.doubleValue(); return t;
    }
    private static void addIntegers(List<? super Integer> list, int... values) {
        for (int v : values) list.add(v);
    }
    private static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(60) + "\n  " + title + "\n" + "=".repeat(60));
    }

    // =========================================================================
    // INNER TYPES  (defined at bottom of file)
    // =========================================================================

    /** Mutable generic container. @param <T> the type of the contained value */
    static class Box<T> {
        private T value;
        Box(T value)           { this.value = value; }
        T getValue()           { return value; }
        void setValue(T value) { this.value = value; }
        boolean isEmpty()      { return value == null; }
        @Override public String toString() { return "Box[" + value + "]"; }
    }

    /**
     * Immutable generic pair as a {@code record}.
     * @param <A> first type  @param <B> second type
     * @param first first element  @param second second element
     */
    record Pair<A, B>(A first, B second) {
        @Override public String toString() { return "(" + first + ", " + second + ")"; }
    }

    /** Generic LIFO stack backed by {@link ArrayList}. @param <T> element type */
    static class Stack<T> {
        private final ArrayList<T> elements = new ArrayList<>();
        void push(T item) { elements.add(item); }
        T pop()  { if (isEmpty()) throw new java.util.EmptyStackException();
                   return elements.remove(elements.size() - 1); }
        T peek() { if (isEmpty()) throw new java.util.EmptyStackException();
                   return elements.get(elements.size() - 1); }
        int     size()    { return elements.size(); }
        boolean isEmpty() { return elements.isEmpty(); }
        @Override public String toString() {
            List<T> rev = new ArrayList<>(elements);
            java.util.Collections.reverse(rev); return rev.toString();
        }
    }
}
