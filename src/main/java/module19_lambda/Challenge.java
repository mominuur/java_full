package module19_lambda;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Module 19 - Lambda Expressions Challenge.
 *
 * <p>This challenge covers five core lambda and functional-interface patterns in Java:
 * (1) Predicate - testing a condition on a value,
 * (2) Function - transforming an input into an output,
 * (3) Comparator - sorting a collection with a custom ordering rule,
 * (4) Consumer - consuming a value with a side-effect (indexed printing),
 * (5) Function.andThen - composing two functions into a pipeline.
 *
 * <p><b>Instructions:</b> Replace every {@code null} assignment with the correct lambda
 * expression. Run {@code main} to verify your solutions against the expected output.
 * A fully worked solution is provided in the commented block at the bottom of this file.
 *
 * @author  Learning App
 * @version 1.0
 * @since   2026-04-10
 */
public class Challenge {

    // -------------------------------------------------------------------------
    // Task 1 - Predicate<Integer>
    // -------------------------------------------------------------------------

    /**
     * A {@link Predicate} that returns {@code true} when the given integer is even.
     *
     * <p><b>Hint:</b> Use the modulo operator ({@code %}) to check divisibility by 2.
     *
     * <p>Expected behaviour:
     * <pre>
     *   isEven.test(4)  // true
     *   isEven.test(7)  // false
     * </pre>
     */
    static Predicate<Integer> isEven = null; // TODO: replace null with your lambda

    // -------------------------------------------------------------------------
    // Task 2 - Function<String, String>
    // -------------------------------------------------------------------------

    /**
     * A {@link Function} that capitalizes the first letter of a non-empty string
     * and converts the remainder to lower-case.
     *
     * <p><b>Hint:</b> {@link String#substring(int, int)} and {@link String#toUpperCase()}.
     *
     * <p>Expected behaviour:
     * <pre>
     *   capitalize.apply("hELLO")  // "Hello"
     *   capitalize.apply("java")   // "Java"
     * </pre>
     */
    static Function<String, String> capitalize = null; // TODO: replace null with your lambda

    // -------------------------------------------------------------------------
    // Task 3 - Comparator lambda for sorting by length
    // -------------------------------------------------------------------------

    /**
     * Sort {@code words} in ascending order of string length using a
     * {@link Comparator} lambda passed directly to {@link List#sort(Comparator)}.
     *
     * <p><b>Hint:</b> {@link String#length()} and {@link Integer#compare(int, int)}.
     *
     * <p>Expected output (one possible order for equal-length words):
     * <pre>
     *   [hi, cat, java, lambda, streams]
     * </pre>
     *
     * @param words the mutable list to sort in-place
     */
    static void sortByLength(List<String> words) {
        // TODO: call words.sort(...) with a Comparator lambda
    }

    // -------------------------------------------------------------------------
    // Task 4 - Consumer<String> with AtomicInteger index
    // -------------------------------------------------------------------------

    /**
     * A {@link Consumer} that prints each string with a 1-based index prefix.
     *
     * <p>Use an {@link AtomicInteger} declared outside the lambda to track the index
     * (lambdas may only capture effectively-final variables, but {@code AtomicInteger}
     * is itself effectively final while its internal value changes).
     *
     * <p>Expected output when applied to "apple", "banana", "cherry":
     * <pre>
     *   1: apple
     *   2: banana
     *   3: cherry
     * </pre>
     */
    static final AtomicInteger index = new AtomicInteger(1);
    static Consumer<String> printWithIndex = null; // TODO: replace null with your lambda

    // -------------------------------------------------------------------------
    // Task 5 - Composed Function pipeline
    // -------------------------------------------------------------------------

    /**
     * Build a composed {@link Function} that first trims whitespace from a string
     * and then converts the result to upper-case.
     *
     * <p><b>Hint:</b> Define {@code trim} and {@code toUpper} as separate
     * {@code Function<String,String>} lambdas, then combine them with
     * {@link Function#andThen(Function)}.
     *
     * <p>Expected behaviour:
     * <pre>
     *   trimThenUpper.apply("  hello  ")  // "HELLO"
     *   trimThenUpper.apply("  world  ")  // "WORLD"
     * </pre>
     */
    static Function<String, String> trimThenUpper = null; // TODO: replace null with your lambda

    // =========================================================================
    // Main - verification harness
    // =========================================================================

    /**
     * Runs all five tasks and prints the results to standard output.
     * Complete each task above, then run this method to check your work.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // --- Task 1 ---
        System.out.println("=== Task 1: isEven ===");
        System.out.println("isEven(4) -> " + isEven.test(4));   // true
        System.out.println("isEven(7) -> " + isEven.test(7));   // false

        // --- Task 2 ---
        System.out.println("\n=== Task 2: capitalize ===");
        System.out.println(capitalize.apply("hELLO"));           // Hello
        System.out.println(capitalize.apply("java"));            // Java

        // --- Task 3 ---
        System.out.println("\n=== Task 3: sortByLength ===");
        List<String> words = Arrays.asList("lambda", "hi", "streams", "java", "cat");
        sortByLength(words);
        System.out.println(words);                               // [hi, cat, java, lambda, streams]

        // --- Task 4 ---
        System.out.println("\n=== Task 4: printWithIndex ===");
        List.of("apple", "banana", "cherry").forEach(printWithIndex);

        // --- Task 5 ---
        System.out.println("\n=== Task 5: trimThenUpper ===");
        System.out.println(trimThenUpper.apply("  hello  "));   // HELLO
        System.out.println(trimThenUpper.apply("  world  "));   // WORLD
    }

    // =========================================================================
    // SOLUTION (commented out - attempt the tasks above before reading)
    // =========================================================================

    /*

    // Task 1
    static Predicate<Integer> isEven = n -> n % 2 == 0;

    // Task 2
    static Function<String, String> capitalize =
            s -> s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();

    // Task 3
    static void sortByLength(List<String> words) {
        words.sort((a, b) -> Integer.compare(a.length(), b.length()));
    }

    // Task 4
    static final AtomicInteger index = new AtomicInteger(1);
    static Consumer<String> printWithIndex =
            s -> System.out.println(index.getAndIncrement() + ": " + s);

    // Task 5
    static Function<String, String> trimThenUpper = ((Function<String, String>) String::trim)
            .andThen(String::toUpperCase);

    */
}
