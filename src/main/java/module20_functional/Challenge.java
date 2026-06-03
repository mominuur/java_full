package module20_functional;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

/**
 * Module 20 — Functional Programming: Challenge
 *
 * <p>Five method stubs to implement using functional-programming techniques.
 * Work through each TODO, then scroll to {@link FunctionalChallengeSolution}
 * at the bottom to compare your approach with the reference implementation.
 *
 * <ol>
 *   <li>{@link #applyN}      — apply a function n times</li>
 *   <li>{@link #parseDouble} — compose a String-to-String pipeline via int</li>
 *   <li>{@link #safeDivide}  — safe division returning {@code Optional<Double>}</li>
 *   <li>{@link #memoize}     — cache results of a function using a HashMap</li>
 *   <li>{@link #curriedAdd}  — curried addition as a nested lambda</li>
 * </ol>
 *
 * @since Java 21
 */
public class Challenge {

    // =========================================================================
    // TASK 1 — applyN: apply a function n times
    // =========================================================================

    /**
     * Applies {@code f} to {@code value} exactly {@code n} times and returns
     * the final result. When {@code n} is 0, returns {@code value} unchanged.
     *
     * <p>Example: {@code applyN(x -> x * 2, 3, 3)} -> {@code 3*2*2*2 = 24}
     *
     * <p>Hint: use a loop or recursion; accumulate the result by calling
     * {@code f.apply(result)} on each iteration.
     *
     * @param <T>   the type of the value
     * @param f     the function to apply repeatedly
     * @param value the starting value
     * @param n     the number of times to apply {@code f} (>= 0)
     * @return the result after applying {@code f} {@code n} times
     */
    public static <T> T applyN(Function<T, T> f, T value, int n) {
        // TODO: replace with your implementation
        return value;
    }

    // =========================================================================
    // TASK 2 — parseDouble: compose a pipeline String -> int -> doubled -> String
    // =========================================================================

    /**
     * Composes a pipeline that parses a numeric string to an {@code int},
     * doubles it, and converts the result back to a {@code String}.
     *
     * <p>Example: {@code parseDouble("7")} -> {@code "14"}
     *
     * <p>Hint: define three {@code Function} steps and chain them with
     * {@code andThen}. The final composed function maps {@code String -> String}.
     *
     * @param input a string representing a valid integer (e.g. {@code "7"})
     * @return the doubled value as a string
     */
    public static String parseDouble(String input) {
        // TODO: replace with a composed Function pipeline
        return "";
    }

    // =========================================================================
    // TASK 3 — safeDivide: Optional-based safe division
    // =========================================================================

    /**
     * Divides {@code dividend} by {@code divisor} and returns the result
     * wrapped in an {@link Optional}. Returns {@link Optional#empty()} when
     * {@code divisor} is zero to avoid {@link ArithmeticException}.
     *
     * <p>Example: {@code safeDivide(10, 2)} -> {@code Optional[5.0]}
     * <br>         {@code safeDivide(10, 0)} -> {@code Optional.empty}
     *
     * <p>Hint: use {@code Optional.of(divisor)}, then {@code filter} out zero,
     * then {@code map} to perform the division.
     *
     * @param dividend the numerator
     * @param divisor  the denominator
     * @return an Optional containing the result, or empty if divisor is zero
     */
    public static Optional<Double> safeDivide(double dividend, double divisor) {
        // TODO: replace with an Optional pipeline
        return Optional.empty();
    }

    // =========================================================================
    // TASK 4 — memoize: cache function results in a HashMap
    // =========================================================================

    /**
     * Returns a new {@link Function} that wraps {@code f} with a memoization
     * cache. The first call for a given input computes and stores the result;
     * subsequent calls with the same input return the cached value without
     * re-invoking {@code f}.
     *
     * <p>Example: wrapping a slow Fibonacci function so each value is computed
     * only once.
     *
     * <p>Hint: create a {@code HashMap<Integer, Integer>} inside this method,
     * then return a lambda that calls {@code cache.computeIfAbsent(key, f)}.
     *
     * @param f the function to memoize
     * @return a memoized version of {@code f}
     */
    public static Function<Integer, Integer> memoize(Function<Integer, Integer> f) {
        // TODO: replace with a memoizing wrapper
        return f;
    }

    // =========================================================================
    // TASK 5 — curriedAdd: curried addition
    // =========================================================================

    /**
     * Returns a curried addition function: calling the outer function with
     * {@code a} returns an inner function that adds {@code a} to its argument.
     *
     * <p>Example: {@code curriedAdd().apply(3).apply(4)} -> {@code 7}
     *
     * <p>Hint: return a lambda {@code a -> b -> a + b}.
     *
     * @return a {@code Function<Integer, Function<Integer, Integer>>} representing
     *         curried addition
     */
    public static Function<Integer, Function<Integer, Integer>> curriedAdd() {
        // TODO: return the curried lambda
        return a -> b -> 0;
    }

    // =========================================================================
    // MAIN — run to verify your implementations
    // =========================================================================

    /**
     * Runs all five tasks and prints PASS / FAIL for each.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        String bar = "=".repeat(60);
        System.out.println(bar);
        System.out.println("  MODULE 20 — FUNCTIONAL PROGRAMMING CHALLENGE");
        System.out.println(bar);

        // Task 1 — applyN
        Function<Integer, Integer> times2 = n -> n * 2;
        int t1a = applyN(times2, 3, 3);   // 3*2*2*2 = 24
        int t1b = applyN(times2, 5, 0);   // no application -> 5
        System.out.println("\n  TASK 1 — applyN");
        System.out.println("  applyN(x*2, 3, 3) expected=24   yours=" + t1a
                + "  " + (t1a == 24 ? "PASS" : "FAIL"));
        System.out.println("  applyN(x*2, 5, 0) expected=5    yours=" + t1b
                + "  " + (t1b == 5  ? "PASS" : "FAIL"));

        // Task 2 — parseDouble
        String t2a = parseDouble("7");    // "14"
        String t2b = parseDouble("50");   // "100"
        System.out.println("\n  TASK 2 — parseDouble (pipeline)");
        System.out.println("  parseDouble(\"7\")  expected=\"14\"  yours=\"" + t2a
                + "\"  " + ("14".equals(t2a) ? "PASS" : "FAIL"));
        System.out.println("  parseDouble(\"50\") expected=\"100\" yours=\"" + t2b
                + "\"  " + ("100".equals(t2b) ? "PASS" : "FAIL"));

        // Task 3 — safeDivide
        Optional<Double> t3a = safeDivide(10, 2);
        Optional<Double> t3b = safeDivide(10, 0);
        System.out.println("\n  TASK 3 — safeDivide");
        System.out.println("  safeDivide(10,2) expected=Optional[5.0]   yours=" + t3a
                + "  " + (t3a.isPresent() && t3a.get() == 5.0 ? "PASS" : "FAIL"));
        System.out.println("  safeDivide(10,0) expected=Optional.empty  yours=" + t3b
                + "  " + (t3b.isEmpty() ? "PASS" : "FAIL"));

        // Task 4 — memoize
        int[] callCount = {0};
        Function<Integer, Integer> expensive = n -> { callCount[0]++; return n * n; };
        Function<Integer, Integer> memo = memoize(expensive);
        memo.apply(6); memo.apply(6); memo.apply(6);  // should compute only once
        int calls = callCount[0];
        System.out.println("\n  TASK 4 — memoize");
        System.out.println("  memo.apply(6) x3: underlying fn called " + calls
                + " time(s)  " + (calls == 1 ? "PASS" : "FAIL — should be called once"));
        System.out.println("  memo.apply(6) result = " + memo.apply(6)
                + "  " + (memo.apply(6) == 36 ? "PASS" : "FAIL"));

        // Task 5 — curriedAdd
        Function<Integer, Function<Integer, Integer>> add = curriedAdd();
        int t5a = add.apply(3).apply(4);   // 7
        int t5b = add.apply(10).apply(90); // 100
        System.out.println("\n  TASK 5 — curriedAdd");
        System.out.println("  curriedAdd().apply(3).apply(4)    expected=7    yours=" + t5a
                + "  " + (t5a == 7   ? "PASS" : "FAIL"));
        System.out.println("  curriedAdd().apply(10).apply(90)  expected=100  yours=" + t5b
                + "  " + (t5b == 100 ? "PASS" : "FAIL"));

        System.out.println("\n" + bar);
        System.out.println("  Scroll down to FunctionalChallengeSolution for the full solution.");
        System.out.println(bar);
    }
}

// =============================================================================
// SOLUTION — attempt the challenge before reading this section
// =============================================================================

/**
 * Reference solutions for the Module 20 Functional Programming challenge.
 *
 * <p>Each method includes a step-by-step explanation of the approach.
 * To run the solutions directly, execute {@link FunctionalChallengeSolution#main}.
 */
class FunctionalChallengeSolution {

    // -------------------------------------------------------------------------
    // TASK 1 — applyN
    // Iterate n times, replacing result with f.apply(result) each iteration.
    // When n == 0 the loop body never executes, so value is returned unchanged.
    // -------------------------------------------------------------------------
    public static <T> T applyN(Function<T, T> f, T value, int n) {
        T result = value;
        for (int i = 0; i < n; i++) {
            result = f.apply(result);
        }
        return result;
    }

    // -------------------------------------------------------------------------
    // TASK 2 — parseDouble (pipeline)
    // Three Function steps chained with andThen:
    //   step1: String -> Integer  (Integer::parseInt)
    //   step2: Integer -> Integer (n -> n * 2)
    //   step3: Integer -> String  (Object::toString)
    // -------------------------------------------------------------------------
    public static String parseDouble(String input) {
        Function<String, Integer>  parse  = Integer::parseInt;
        Function<Integer, Integer> double_ = n -> n * 2;
        Function<Integer, String>  toStr  = Object::toString;
        return parse.andThen(double_).andThen(toStr).apply(input);
    }

    // -------------------------------------------------------------------------
    // TASK 3 — safeDivide
    // Optional.of(divisor)       — wrap the divisor
    // .filter(d -> d != 0)       — reject zero to prevent division by zero
    // .map(d -> dividend / d)    — perform the division only when safe
    // -------------------------------------------------------------------------
    public static Optional<Double> safeDivide(double dividend, double divisor) {
        return Optional.of(divisor)
                .filter(d -> d != 0)
                .map(d -> dividend / d);
    }

    // -------------------------------------------------------------------------
    // TASK 4 — memoize
    // computeIfAbsent(key, fn) checks the cache first; only calls fn on a miss.
    // The HashMap is captured in the closure of the returned lambda.
    // -------------------------------------------------------------------------
    public static Function<Integer, Integer> memoize(Function<Integer, Integer> f) {
        Map<Integer, Integer> cache = new HashMap<>();
        return key -> cache.computeIfAbsent(key, f::apply);
    }

    // -------------------------------------------------------------------------
    // TASK 5 — curriedAdd
    // a -> b -> a + b  is a lambda that returns a lambda.
    // Calling apply(a) fixes the first argument and returns a Function<Integer,Integer>.
    // Calling apply(b) on that inner function computes a + b.
    // -------------------------------------------------------------------------
    public static Function<Integer, Function<Integer, Integer>> curriedAdd() {
        return a -> b -> a + b;
    }

    /** Runs all five solution methods with the same test data as {@link Challenge#main}. */
    public static void main(String[] args) {
        String bar = "=".repeat(60);
        System.out.println(bar);
        System.out.println("  MODULE 20 — FUNCTIONAL PROGRAMMING CHALLENGE SOLUTION");
        System.out.println(bar);
        System.out.println("\n  Task 1 — applyN(x*2, 3, 3)          : " + applyN(n -> n * 2, 3, 3));
        System.out.println("  Task 1 — applyN(x*2, 5, 0)          : " + applyN(n -> n * 2, 5, 0));
        System.out.println("  Task 2 — parseDouble(\"7\")           : " + parseDouble("7"));
        System.out.println("  Task 2 — parseDouble(\"50\")          : " + parseDouble("50"));
        System.out.println("  Task 3 — safeDivide(10, 2)           : " + safeDivide(10, 2));
        System.out.println("  Task 3 — safeDivide(10, 0)           : " + safeDivide(10, 0));
        Function<Integer, Integer> memo = memoize(n -> n * n);
        System.out.println("  Task 4 — memoize(n*n).apply(9)       : " + memo.apply(9));
        System.out.println("  Task 4 — memoize(n*n).apply(9) again : " + memo.apply(9));
        Function<Integer, Function<Integer, Integer>> add = curriedAdd();
        System.out.println("  Task 5 — curriedAdd(3)(4)            : " + add.apply(3).apply(4));
        System.out.println("  Task 5 — curriedAdd(10)(90)          : " + add.apply(10).apply(90));
        System.out.println("\n" + bar);
    }
}
