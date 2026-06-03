package module19_lambda;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Demonstrates the core {@code java.util.function} functional interfaces introduced in Java 8
 * and refined through Java 21, along with method reference syntax.
 *
 * <p>Covered topics:
 * <ul>
 *   <li>{@link Predicate} – boolean-valued functions with {@code test}, {@code and}, {@code or}, {@code negate}</li>
 *   <li>{@link Function} – single-argument transformations with {@code apply} and {@code andThen}</li>
 *   <li>{@link Consumer} – side-effect operations with {@code accept} and {@code andThen}</li>
 *   <li>{@link Supplier} – deferred value production with {@code get}</li>
 *   <li>{@link BiFunction} – two-argument transformations</li>
 *   <li>Method references: instance ({@code String::toUpperCase}), static ({@code Integer::parseInt}),
 *       and object ({@code System.out::println})</li>
 * </ul>
 *
 * @author  Learning App
 * @version 1.0
 * @since   2026-04-10
 */
public class Examples {

    // -------------------------------------------------------------------------
    // Entry point
    // -------------------------------------------------------------------------

    /**
     * Runs all functional-interface demonstrations in sequence.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        demonstratePredicate();
        demonstrateFunction();
        demonstrateConsumer();
        demonstrateSupplier();
        demonstrateBiFunction();
        demonstrateMethodReferences();
    }

    // -------------------------------------------------------------------------
    // Predicate<String>
    // -------------------------------------------------------------------------

    /**
     * Demonstrates {@link Predicate}{@code <String>} using {@code test}, {@code and},
     * {@code or}, and {@code negate}.
     *
     * <p>A {@code Predicate} represents a boolean condition on a single argument.
     * Predicates can be composed with {@code and}/{@code or} (short-circuit) and
     * inverted with {@code negate}.
     */
    private static void demonstratePredicate() {
        printHeader("Predicate<String>");

        Predicate<String> isLong      = s -> s.length() > 5;
        Predicate<String> startsWithJ = s -> s.startsWith("J");

        String word = "Java";
        System.out.println("Word: \"" + word + "\"");
        System.out.println("  test  isLong          : " + isLong.test(word));
        System.out.println("  test  startsWithJ      : " + startsWithJ.test(word));
        System.out.println("  and   (long AND startJ): " + isLong.and(startsWithJ).test(word));
        System.out.println("  or    (long OR  startJ): " + isLong.or(startsWithJ).test(word));
        System.out.println("  negate(!isLong)        : " + isLong.negate().test(word));
    }

    // -------------------------------------------------------------------------
    // Function<String, Integer>
    // -------------------------------------------------------------------------

    /**
     * Demonstrates {@link Function}{@code <String, Integer>} using {@code apply} and
     * {@code andThen}.
     *
     * <p>{@code andThen} chains a second {@code Function} so that its input is the
     * output of the first, forming a pipeline.
     */
    private static void demonstrateFunction() {
        printHeader("Function<String, Integer>");

        Function<String, Integer> strLength  = String::length;
        Function<Integer, String> intToLabel = n -> "length=" + n;

        String sample = "Lambda";
        System.out.println("Input: \"" + sample + "\"");
        System.out.println("  apply  strLength          : " + strLength.apply(sample));
        System.out.println("  andThen strLength->label  : " + strLength.andThen(intToLabel).apply(sample));
    }

    // -------------------------------------------------------------------------
    // Consumer<String>
    // -------------------------------------------------------------------------

    /**
     * Demonstrates {@link Consumer}{@code <String>} using {@code accept} and {@code andThen}.
     *
     * <p>{@code andThen} chains two consumers so both are executed in order for the
     * same input value, enabling multiple side effects without intermediate variables.
     */
    private static void demonstrateConsumer() {
        printHeader("Consumer<String>");

        Consumer<String> printUpper = s -> System.out.println("  UPPER : " + s.toUpperCase());
        Consumer<String> printLower = s -> System.out.println("  lower : " + s.toLowerCase());
        Consumer<String> combined   = printUpper.andThen(printLower);

        System.out.println("accept (printUpper) on \"hello\":");
        printUpper.accept("hello");
        System.out.println("andThen (upper + lower) on \"World\":");
        combined.accept("World");
    }

    // -------------------------------------------------------------------------
    // Supplier<String>
    // -------------------------------------------------------------------------

    /**
     * Demonstrates {@link Supplier}{@code <String>} using {@code get}.
     *
     * <p>A {@code Supplier} takes no arguments and produces a value lazily – the
     * lambda body is not evaluated until {@code get()} is called.
     */
    private static void demonstrateSupplier() {
        printHeader("Supplier<String>");

        Supplier<String> greeting = () -> "Hello from Supplier! Time: " + System.currentTimeMillis();
        System.out.println("  get: " + greeting.get());
    }

    // -------------------------------------------------------------------------
    // BiFunction<Integer, Integer, Integer>
    // -------------------------------------------------------------------------

    /**
     * Demonstrates {@link BiFunction}{@code <Integer, Integer, Integer>} for two-argument
     * transformations, including composition with {@code andThen}.
     */
    private static void demonstrateBiFunction() {
        printHeader("BiFunction<Integer, Integer, Integer>");

        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        Function<Integer, String>             toHex    = n -> "0x" + Integer.toHexString(n);

        int a = 6, b = 7;
        System.out.println("  apply  " + a + " * " + b + "          : " + multiply.apply(a, b));
        System.out.println("  andThen multiply->hex : " + multiply.andThen(toHex).apply(a, b));
    }

    // -------------------------------------------------------------------------
    // Method References
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the three main method-reference forms:
     * <ul>
     *   <li><b>Instance method on type</b>: {@code String::toUpperCase} – equivalent to
     *       {@code s -> s.toUpperCase()}</li>
     *   <li><b>Instance method on object</b>: {@code System.out::println} – equivalent to
     *       {@code s -> System.out.println(s)}</li>
     *   <li><b>Static method</b>: {@code Integer::parseInt} – equivalent to
     *       {@code s -> Integer.parseInt(s)}</li>
     * </ul>
     */
    private static void demonstrateMethodReferences() {
        printHeader("Method References");

        List<String> words   = List.of("lambda", "stream", "functional");
        List<String> numbers = List.of("10", "20", "30");

        System.out.println("String::toUpperCase (instance on type):");
        words.stream().map(String::toUpperCase).forEach(System.out::println);

        System.out.println("System.out::println (instance on object):");
        words.forEach(System.out::println);

        System.out.println("Integer::parseInt (static method reference):");
        numbers.stream().map(Integer::parseInt).map(n -> n * 2).forEach(System.out::println);
    }

    // -------------------------------------------------------------------------
    // Utility
    // -------------------------------------------------------------------------

    /**
     * Prints a formatted section header to {@code System.out}.
     *
     * @param title the section title to display; must not be {@code null}
     */
    public static void printHeader(String title) {
        System.out.println("\n--- " + title + " ---");
    }
}
