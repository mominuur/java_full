package module20_functional;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/**
 * Module 20 — Functional Programming: Theory
 *
 * <p>Seven core functional-programming concepts demonstrated live.
 * Read the source alongside the console output — every concept is
 * shown with a runnable example.
 *
 * <ol>
 *   <li>What is Functional Programming — pure functions, immutability, no side effects</li>
 *   <li>Higher-Order Functions — functions as arguments and return values</li>
 *   <li>Pure vs Impure Functions — same input always yields same output</li>
 *   <li>Immutability — why it matters in FP</li>
 *   <li>Function Composition — {@code f.andThen(g)}</li>
 *   <li>Currying — partial application in Java</li>
 *   <li>Optional as a Functor — map / flatMap / filter on Optional</li>
 * </ol>
 *
 * @since Java 21
 */
public class Theory {

    private static final String SEPARATOR = "=".repeat(60);

    /** Entry point — runs all seven concept demonstrations in order. */
    public static void main(String[] args) {
        printSection("MODULE 20 — FUNCTIONAL PROGRAMMING: THEORY");
        explainFunctionalProgramming();
        explainHigherOrderFunctions();
        explainPureVsImpure();
        explainImmutability();
        explainFunctionComposition();
        explainCurrying();
        explainOptionalAsFunctor();
        printSection("END OF MODULE 20 — THEORY  |  Next: Examples");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 1 — WHAT IS FUNCTIONAL PROGRAMMING
    // FP treats computation as the evaluation of mathematical functions.
    // Three pillars:
    //   PURE FUNCTIONS   — output depends only on input; no hidden state.
    //   IMMUTABILITY     — data is never mutated; new values are created instead.
    //   NO SIDE EFFECTS  — a function does not modify anything outside its scope.
    // Benefits: easier to test, reason about, parallelise, and compose.
    // -------------------------------------------------------------------------
    private static void explainFunctionalProgramming() {
        printSection("CONCEPT 1 — WHAT IS FUNCTIONAL PROGRAMMING");
        System.out.println("  FP treats computation as evaluation of mathematical functions.");
        System.out.println("  Three pillars:");
        System.out.println("    PURE FUNCTIONS  : output depends only on input; no hidden state.");
        System.out.println("    IMMUTABILITY    : data is never mutated; new values are created.");
        System.out.println("    NO SIDE EFFECTS : a function does not modify anything outside itself.");
        System.out.println("  Benefits: easier to test, reason about, parallelise, and compose.");
        // Pure function demo inline
        Function<Integer, Integer> doubleIt = x -> x * 2;
        System.out.println("  Pure fn doubleIt(7) = " + doubleIt.apply(7)
                + "  (always the same for the same input)");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 2 — HIGHER-ORDER FUNCTIONS
    // A higher-order function either:
    //   a) accepts one or more functions as arguments, OR
    //   b) returns a function as its result.
    // Java models functions with functional interfaces: Function<T,R>,
    // Predicate<T>, Consumer<T>, Supplier<T>, UnaryOperator<T>, etc.
    // -------------------------------------------------------------------------
    private static void explainHigherOrderFunctions() {
        printSection("CONCEPT 2 — HIGHER-ORDER FUNCTIONS");
        System.out.println("  A higher-order function takes a function as an argument");
        System.out.println("  OR returns a function as its result.");
        // a) function as argument
        Function<String, String> shout = s -> s.toUpperCase() + "!";
        System.out.println("  applyTwice(shout, \"hello\") = " + applyTwice(shout, "hello"));
        // b) function as return value
        Function<Integer, Function<Integer, Integer>> multiplier = factor -> (x -> x * factor);
        Function<Integer, Integer> triple = multiplier.apply(3);
        System.out.println("  multiplier(3) returned a fn; triple.apply(9) = " + triple.apply(9));
    }

    // -------------------------------------------------------------------------
    // CONCEPT 3 — PURE VS IMPURE FUNCTIONS
    // PURE   : given the same input, always returns the same output.
    //          Has no observable side effects (no I/O, no mutation).
    // IMPURE : result may vary (reads mutable state, clock, random, I/O)
    //          or it modifies state outside its own scope.
    // FP prefers pure functions because they are predictable and testable.
    // -------------------------------------------------------------------------
    private static void explainPureVsImpure() {
        printSection("CONCEPT 3 — PURE VS IMPURE FUNCTIONS");
        System.out.println("  PURE   : same input -> same output, no side effects.");
        System.out.println("  IMPURE : result may vary or it mutates external state.");
        // Pure
        Function<Integer, Integer> square = n -> n * n;
        System.out.println("  Pure   square(5) = " + square.apply(5) + "  (always 25)");
        // Impure — depends on external mutable state
        int[] counter = {0};
        Function<Integer, Integer> impure = n -> n + (++counter[0]);
        System.out.println("  Impure impure(5) call 1 = " + impure.apply(5)
                + ", call 2 = " + impure.apply(5) + "  (different each time)");
        System.out.println("  Prefer pure functions: they are predictable and easy to test.");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 4 — IMMUTABILITY
    // Immutable objects cannot be changed after creation.
    // In FP, instead of mutating data, you produce a new value.
    // Java examples of immutable types: String, Integer, record types, List.of().
    // Benefits:
    //   - Thread-safe by default (no synchronisation needed)
    //   - Easier to reason about (no hidden state changes)
    //   - Safe to share across functions without defensive copies
    // -------------------------------------------------------------------------
    private static void explainImmutability() {
        printSection("CONCEPT 4 — IMMUTABILITY");
        System.out.println("  Immutable objects cannot change after creation.");
        System.out.println("  FP produces NEW values instead of mutating existing ones.");
        String original = "hello";
        String transformed = original.toUpperCase();   // original is unchanged
        System.out.println("  String original   : \"" + original + "\"  (unchanged)");
        System.out.println("  toUpperCase result: \"" + transformed + "\"  (new object)");
        System.out.println("  Same reference?   : " + (original == transformed));
        System.out.println("  Benefits: thread-safe, predictable, safe to share freely.");
        System.out.println("  Java immutable types: String, Integer, record, List.of(), ...");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 5 — FUNCTION COMPOSITION
    // compose(f, g) builds a new function h such that h(x) = g(f(x)).
    // Java provides two methods on Function<T,R>:
    //   andThen(after) : applies THIS first, then AFTER.  h = f.andThen(g)
    //   compose(before): applies BEFORE first, then THIS. h = f.compose(g)
    // Composition lets you build complex pipelines from small, reusable pieces.
    // -------------------------------------------------------------------------
    private static void explainFunctionComposition() {
        printSection("CONCEPT 5 — FUNCTION COMPOSITION");
        System.out.println("  f.andThen(g)  : applies f first, then g.  h(x) = g(f(x))");
        System.out.println("  f.compose(g)  : applies g first, then f.  h(x) = f(g(x))");
        Function<String, String> trim      = String::trim;
        Function<String, String> toLower   = String::toLowerCase;
        Function<String, String> normalize = trim.andThen(toLower);
        System.out.println("  trim.andThen(toLower).apply(\"  JAVA  \") = \""
                + normalize.apply("  JAVA  ") + "\"");
        // Three-step pipeline
        Function<Integer, Integer> addOne  = n -> n + 1;
        Function<Integer, Integer> times10 = n -> n * 10;
        Function<Integer, Integer> negate  = n -> -n;
        Function<Integer, Integer> pipeline = addOne.andThen(times10).andThen(negate);
        System.out.println("  addOne.andThen(times10).andThen(negate).apply(4) = "
                + pipeline.apply(4) + "  (expected -50)");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 6 — CURRYING
    // Currying transforms a function of N arguments into a chain of N
    // single-argument functions: f(a, b) becomes f(a)(b).
    // Java does not have built-in currying syntax, but it is easy to simulate
    // with nested lambdas: Function<A, Function<B, R>>.
    // Partial application: supply some arguments now, the rest later.
    // -------------------------------------------------------------------------
    private static void explainCurrying() {
        printSection("CONCEPT 6 — CURRYING");
        System.out.println("  Currying: f(a, b) becomes f(a)(b) — a chain of single-arg fns.");
        System.out.println("  Partial application: fix some args now, supply the rest later.");
        // Curried add
        Function<Integer, Function<Integer, Integer>> curriedAdd = a -> b -> a + b;
        Function<Integer, Integer> add10 = curriedAdd.apply(10);  // partial application
        System.out.println("  curriedAdd.apply(10).apply(5)  = " + add10.apply(5));
        System.out.println("  curriedAdd.apply(10).apply(99) = " + add10.apply(99));
        // Curried multiply
        Function<Integer, Function<Integer, Integer>> curriedMul = a -> b -> a * b;
        Function<Integer, Integer> double_ = curriedMul.apply(2);
        System.out.println("  double_.apply(7)               = " + double_.apply(7));
        System.out.println("  Partial application reuses logic without repeating arguments.");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 7 — Optional AS A FUNCTOR
    // A Functor is a container that supports a structure-preserving map operation.
    // Optional<T> is Java's built-in functor for nullable values.
    //   map(fn)       — transforms the value if present; returns Optional<R>
    //   flatMap(fn)   — like map but fn itself returns Optional (avoids nesting)
    //   filter(pred)  — keeps the value only if the predicate holds
    //   orElse(def)   — unwraps the value or returns a default
    // -------------------------------------------------------------------------
    private static void explainOptionalAsFunctor() {
        printSection("CONCEPT 7 — Optional AS A FUNCTOR");
        System.out.println("  A Functor is a container with a structure-preserving map.");
        System.out.println("  Optional<T> is Java's functor for nullable values.");
        Optional<String> present = Optional.of("  Java 21  ");
        Optional<String> empty   = Optional.empty();
        System.out.println("  present.map(trim)              : "
                + present.map(String::trim));
        System.out.println("  empty.map(trim)                : "
                + empty.map(String::trim));
        System.out.println("  present.map(trim).map(length)  : "
                + present.map(String::trim).map(String::length));
        System.out.println("  filter(contains '21')          : "
                + present.map(String::trim).filter(s -> s.contains("21")));
        System.out.println("  empty.orElse(\"default\")      : "
                + empty.orElse("default"));
        // flatMap avoids Optional<Optional<T>>
        Function<String, Optional<Integer>> parseAge = s -> {
            try { return Optional.of(Integer.parseInt(s)); }
            catch (NumberFormatException e) { return Optional.empty(); }
        };
        System.out.println("  flatMap parseAge(\"25\")         : "
                + Optional.of("25").flatMap(parseAge));
        System.out.println("  flatMap parseAge(\"abc\")        : "
                + Optional.of("abc").flatMap(parseAge));
    }

    // -------------------------------------------------------------------------
    // UTILITY — shared higher-order helper used in concept 2
    // -------------------------------------------------------------------------

    /** Applies {@code f} to {@code value} twice: {@code f(f(value))}. */
    private static <T> T applyTwice(Function<T, T> f, T value) {
        return f.andThen(f).apply(value);
    }

    /** Prints a centred section header surrounded by separator lines. */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int pad = Math.max(0, (SEPARATOR.length() - title.length()) / 2);
        System.out.println(" ".repeat(pad) + title);
        System.out.println(SEPARATOR);
    }
}
