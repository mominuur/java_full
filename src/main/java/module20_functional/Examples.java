package module20_functional;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/**
 * Module 20 — Functional Programming: Examples
 *
 * <p>Six concrete, runnable examples that show functional-programming
 * techniques in realistic Java scenarios. Each example is self-contained
 * and prints its own labelled output.
 *
 * <ol>
 *   <li>Higher-order function — {@code applyTwice(Function, T)}</li>
 *   <li>Pure vs impure function demo</li>
 *   <li>Function composition pipeline — trim -> toLowerCase -> replace</li>
 *   <li>Optional chain — ofNullable -> filter -> map -> orElse</li>
 *   <li>Currying simulation — {@code Function<Integer, Function<Integer, Integer>>}</li>
 *   <li>UnaryOperator composition</li>
 * </ol>
 *
 * @since Java 21
 */
public class Examples {

    private static final String SEP = "-".repeat(60);

    /** Entry point — runs all six examples in sequence. */
    public static void main(String[] args) {
        printHeader("MODULE 20 — FUNCTIONAL PROGRAMMING: EXAMPLES");
        higherOrderApplyTwice();
        pureVsImpureDemo();
        compositionPipeline();
        optionalChain();
        curryingSimulation();
        unaryOperatorComposition();
        printHeader("END OF MODULE 20 — EXAMPLES  |  Next: Challenge");
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 1 — Higher-order function: applyTwice
    // applyTwice accepts a Function<T,T> and a starting value.
    // It applies the function twice: result = f(f(value)).
    // This is a higher-order function because it takes a function as an argument.
    // -------------------------------------------------------------------------

    /**
     * Demonstrates {@code applyTwice} — a higher-order function that applies
     * a {@link Function} to a value twice, showing how functions can be passed
     * as first-class arguments in Java.
     */
    private static void higherOrderApplyTwice() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 1 — Higher-order function: applyTwice");
        System.out.println(SEP);
        Function<Integer, Integer> addThree = n -> n + 3;
        Function<String, String>   exclaim  = s -> s + "!";
        Function<Integer, Integer> square   = n -> n * n;

        System.out.println("  applyTwice(addThree, 10)  = " + applyTwice(addThree, 10)
                + "  (10+3=13, 13+3=16)");
        System.out.println("  applyTwice(exclaim, \"hi\") = " + applyTwice(exclaim, "hi")
                + "  (hi! -> hi!!)");
        System.out.println("  applyTwice(square, 2)     = " + applyTwice(square, 2)
                + "  (2^2=4, 4^2=16)");
        System.out.println("  The function itself is passed as a value — first-class citizen.");
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 2 — Pure vs impure function demo
    // A pure function's output depends solely on its inputs.
    // An impure function reads or writes external state, making it unpredictable.
    // -------------------------------------------------------------------------

    /**
     * Contrasts a pure function (always deterministic) with an impure function
     * (result changes across calls due to external mutable state).
     */
    private static void pureVsImpureDemo() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 2 — Pure vs impure function demo");
        System.out.println(SEP);
        // Pure: output depends only on input
        Function<Integer, Integer> pureMul = n -> n * 5;
        System.out.println("  PURE   pureMul(4) call 1 = " + pureMul.apply(4));
        System.out.println("  PURE   pureMul(4) call 2 = " + pureMul.apply(4)
                + "  (always identical)");

        // Impure: reads mutable external state
        int[] base = {100};
        Function<Integer, Integer> impureAdd = n -> n + base[0];
        System.out.println("  IMPURE impureAdd(4) call 1 = " + impureAdd.apply(4)
                + "  (base=" + base[0] + ")");
        base[0] = 200;
        System.out.println("  IMPURE impureAdd(4) call 2 = " + impureAdd.apply(4)
                + "  (base=" + base[0] + ", result changed!)");
        System.out.println("  Prefer pure functions: predictable, testable, parallelisable.");
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 3 — Function composition pipeline: trim -> toLowerCase -> replace
    // andThen chains functions left-to-right: f.andThen(g) = g(f(x)).
    // Each step is a small, reusable Function<String,String>.
    // The composed pipeline is itself a Function — it can be stored and reused.
    // -------------------------------------------------------------------------

    /**
     * Builds a three-step string normalisation pipeline using
     * {@link Function#andThen}: trim whitespace, convert to lower-case,
     * then replace spaces with hyphens.
     */
    private static void compositionPipeline() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 3 — Composition pipeline: trim -> toLowerCase -> replace");
        System.out.println(SEP);
        Function<String, String> trim    = String::trim;
        Function<String, String> toLower = String::toLowerCase;
        Function<String, String> hyphen  = s -> s.replace(' ', '-');

        Function<String, String> slugify = trim.andThen(toLower).andThen(hyphen);

        String[] inputs = {"  Hello World  ", "  JAVA Functional  ", "  FP is Great  "};
        for (String raw : inputs) {
            System.out.printf("  %-26s -> \"%s\"%n", "\"" + raw + "\"", slugify.apply(raw));
        }
        System.out.println("  Each step is a reusable fn; composition builds the pipeline.");
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 4 — Optional chain: ofNullable -> filter -> map -> orElse
    // Optional.ofNullable wraps a value that might be null.
    // Chaining filter/map/orElse builds a null-safe transformation pipeline
    // without a single explicit null check.
    // -------------------------------------------------------------------------

    /**
     * Demonstrates a null-safe transformation pipeline using
     * {@link Optional#ofNullable}, {@link Optional#filter},
     * {@link Optional#map}, and {@link Optional#orElse}.
     */
    private static void optionalChain() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 4 — Optional chain: ofNullable -> filter -> map -> orElse");
        System.out.println(SEP);
        String[] inputs = {"  alice@example.com  ", null, "  ", "BOB@EXAMPLE.COM"};
        for (String raw : inputs) {
            String result = Optional.ofNullable(raw)
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .filter(s -> s.contains("@"))
                    .map(String::toLowerCase)
                    .orElse("(invalid or missing email)");
            System.out.printf("  %-26s -> %s%n", "\"" + raw + "\"", result);
        }
        System.out.println("  No null checks needed — Optional handles absence functionally.");
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 5 — Currying simulation
    // Currying converts f(a, b) into f(a)(b) using nested lambdas.
    // Partial application: call the outer function with one argument to get
    // a specialised function that remembers that argument.
    // -------------------------------------------------------------------------

    /**
     * Simulates currying in Java using {@code Function<Integer, Function<Integer, Integer>>}.
     * Shows how partial application creates specialised, reusable functions.
     */
    private static void curryingSimulation() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 5 — Currying simulation");
        System.out.println(SEP);
        // Curried add: add(a)(b) = a + b
        Function<Integer, Function<Integer, Integer>> curriedAdd = a -> b -> a + b;
        Function<Integer, Integer> add5  = curriedAdd.apply(5);   // partial application
        Function<Integer, Integer> add20 = curriedAdd.apply(20);

        System.out.println("  curriedAdd.apply(5).apply(3)   = " + add5.apply(3));
        System.out.println("  curriedAdd.apply(5).apply(100) = " + add5.apply(100));
        System.out.println("  curriedAdd.apply(20).apply(7)  = " + add20.apply(7));

        // Curried power: pow(exp)(base) = base ^ exp
        Function<Integer, Function<Integer, Integer>> curriedPow =
                exp -> base -> (int) Math.pow(base, exp);
        Function<Integer, Integer> square = curriedPow.apply(2);
        Function<Integer, Integer> cube   = curriedPow.apply(3);
        System.out.println("  square.apply(6)                = " + square.apply(6));
        System.out.println("  cube.apply(4)                  = " + cube.apply(4));
        System.out.println("  Partial application reuses logic without repeating arguments.");
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 6 — UnaryOperator composition
    // UnaryOperator<T> extends Function<T,T> — input and output are the same type.
    // andThen and compose work identically to Function.
    // Composing UnaryOperators is idiomatic for building transformation chains
    // where the type does not change (e.g. String -> String, int -> int).
    // -------------------------------------------------------------------------

    /**
     * Composes multiple {@link UnaryOperator} instances into a single
     * transformation chain, demonstrating that {@code UnaryOperator<T>}
     * is a specialised {@code Function<T,T>} with identical composition support.
     */
    private static void unaryOperatorComposition() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 6 — UnaryOperator composition");
        System.out.println(SEP);
        UnaryOperator<Integer> addOne  = n -> n + 1;
        UnaryOperator<Integer> times3  = n -> n * 3;
        UnaryOperator<Integer> negate  = n -> -n;

        // andThen on UnaryOperator returns Function<T,T>, cast back if needed
        Function<Integer, Integer> pipeline = addOne.andThen(times3).andThen(negate);
        System.out.println("  addOne.andThen(times3).andThen(negate):");
        int[] testValues = {0, 1, 4, 9};
        for (int v : testValues) {
            System.out.printf("    apply(%2d) = %d%n", v, pipeline.apply(v));
        }
        // String UnaryOperator chain
        UnaryOperator<String> trim    = String::trim;
        UnaryOperator<String> upper   = String::toUpperCase;
        UnaryOperator<String> bracket = s -> "[" + s + "]";
        Function<String, String> format = trim.andThen(upper).andThen(bracket);
        System.out.println("  trim.andThen(upper).andThen(bracket):");
        System.out.println("    apply(\"  java  \") = " + format.apply("  java  "));
        System.out.println("    apply(\"  fp    \") = " + format.apply("  fp    "));
    }

    // -------------------------------------------------------------------------
    // UTILITY
    // -------------------------------------------------------------------------

    /**
     * Higher-order function: applies {@code f} to {@code value} twice.
     * Equivalent to {@code f.andThen(f).apply(value)}.
     *
     * @param <T>   the type of the value
     * @param f     the function to apply
     * @param value the starting value
     * @return {@code f(f(value))}
     */
    static <T> T applyTwice(Function<T, T> f, T value) {
        return f.andThen(f).apply(value);
    }

    /** Prints a prominent header banner for the module. */
    private static void printHeader(String title) {
        String bar = "=".repeat(60);
        System.out.println();
        System.out.println(bar);
        int pad = Math.max(0, (bar.length() - title.length()) / 2);
        System.out.println(" ".repeat(pad) + title);
        System.out.println(bar);
    }
}
