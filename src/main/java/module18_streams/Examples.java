package module18_streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Module 18 — Streams: Examples
 *
 * <p>Eight concrete, runnable examples that show the Streams API in realistic
 * scenarios. Each example is self-contained and prints its own output.
 *
 * <ol>
 *   <li>filter + map + collect on a {@code List<String>}</li>
 *   <li>groupingBy word length</li>
 *   <li>Collectors.joining to build a formatted string</li>
 *   <li>reduce to compute a running sum</li>
 *   <li>flatMap to merge nested lists</li>
 *   <li>Optional.ofNullable chained pipeline</li>
 *   <li>Arrays.stream on a primitive array</li>
 *   <li>Parallel vs sequential timing comparison</li>
 * </ol>
 *
 * @since Java 21
 */
public class Examples {

    private static final String SEP = "-".repeat(55);

    /** Entry point — runs all eight examples in sequence. */
    public static void main(String[] args) {
        printHeader("MODULE 18 — STREAMS: EXAMPLES");
        filterMapCollect();
        groupByWordLength();
        collectorsJoining();
        reduceToSum();
        flatMapNestedLists();
        optionalChain();
        arraysStream();
        parallelVsSequential();
        printHeader("END OF MODULE 18 — EXAMPLES  |  Next: Challenge");
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 1 — filter + map + collect
    // Real-world scenario: extract and normalise a subset of strings from a list.
    // filter keeps only names longer than 3 characters.
    // map converts each surviving name to upper-case.
    // collect(toList()) materialises the result into a new List.
    // -------------------------------------------------------------------------

    /**
     * Demonstrates a classic filter → map → collect pipeline on a
     * {@code List<String>}. Only names with more than 3 characters are kept,
     * then each is converted to upper-case.
     */
    private static void filterMapCollect() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 1 — filter + map + collect");
        System.out.println(SEP);
        List<String> names = List.of("Ali", "Bob", "Clara", "Dan", "Eleanor", "Fu");
        System.out.println("  Input  : " + names);
        List<String> result = names.stream()
                .filter(name -> name.length() > 3)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("  Output : " + result);
        System.out.println("  Rule   : keep names longer than 3 chars, then upper-case.");
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 2 — groupingBy word length
    // groupingBy(classifier) partitions the stream into a Map<K, List<V>>.
    // Here the classifier is String::length, so each key is a word length and
    // the value is the list of words with that length.
    // -------------------------------------------------------------------------

    /**
     * Groups a list of words by their character length using
     * {@link Collectors#groupingBy}. The result is a {@code Map<Integer, List<String>>}
     * where each key is a word length.
     */
    private static void groupByWordLength() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 2 — groupingBy word length");
        System.out.println(SEP);
        List<String> words = List.of("cat", "dog", "bear", "wolf", "eagle", "ant", "lion");
        System.out.println("  Input  : " + words);
        Map<Integer, List<String>> byLength = words.stream()
                .collect(Collectors.groupingBy(String::length));
        byLength.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.printf("  len %-2d : %s%n", e.getKey(), e.getValue()));
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 3 — Collectors.joining
    // joining(delimiter, prefix, suffix) concatenates all string elements.
    // Useful for building CSV lines, SQL IN-clauses, display labels, etc.
    // -------------------------------------------------------------------------

    /**
     * Uses {@link Collectors#joining} to build a formatted, comma-separated
     * string from a list of city names, wrapped in square brackets.
     */
    private static void collectorsJoining() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 3 — Collectors.joining");
        System.out.println(SEP);
        List<String> cities = List.of("London", "Paris", "Tokyo", "Sydney", "Cairo");
        System.out.println("  Input  : " + cities);
        String csv   = cities.stream().collect(Collectors.joining(", "));
        String boxed = cities.stream().collect(Collectors.joining(" | ", "[ ", " ]"));
        System.out.println("  CSV    : " + csv);
        System.out.println("  Boxed  : " + boxed);
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 4 — reduce to sum
    // reduce(identity, accumulator) folds all elements into a single value.
    // identity is the starting value (0 for sum, 1 for product).
    // The accumulator BinaryOperator combines the running result with each element.
    // -------------------------------------------------------------------------

    /**
     * Uses {@link java.util.stream.Stream#reduce} to compute the sum and product
     * of a list of integers, demonstrating both an identity-based and an
     * identity-free (returning {@link Optional}) overload.
     */
    private static void reduceToSum() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 4 — reduce to sum / product");
        System.out.println(SEP);
        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("  Input   : " + nums);
        int sum     = nums.stream().reduce(0, Integer::sum);
        int product = nums.stream().reduce(1, (a, b) -> a * b);
        Optional<Integer> max = nums.stream().reduce(Integer::max);   // no identity -> Optional
        System.out.println("  sum     : " + sum);
        System.out.println("  product : " + product);
        System.out.println("  max     : " + max);
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 5 — flatMap nested lists
    // flatMap(Function<T, Stream<R>>) maps each element to a stream and then
    // merges (flattens) all those streams into one continuous stream.
    // Essential when working with List<List<T>>, Optional<Stream<T>>, etc.
    // -------------------------------------------------------------------------

    /**
     * Flattens a {@code List<List<Integer>>} into a single sorted stream using
     * {@link java.util.stream.Stream#flatMap}, then collects distinct values.
     */
    private static void flatMapNestedLists() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 5 — flatMap nested lists");
        System.out.println(SEP);
        List<List<Integer>> matrix = List.of(
                List.of(3, 1, 4),
                List.of(1, 5, 9),
                List.of(2, 6, 5)
        );
        System.out.println("  Input    : " + matrix);
        List<Integer> flat    = matrix.stream().flatMap(List::stream).collect(Collectors.toList());
        List<Integer> sorted  = matrix.stream().flatMap(List::stream).sorted().collect(Collectors.toList());
        List<Integer> distinct = matrix.stream().flatMap(List::stream).distinct().sorted().collect(Collectors.toList());
        System.out.println("  flat     : " + flat);
        System.out.println("  sorted   : " + sorted);
        System.out.println("  distinct : " + distinct);
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 6 — Optional.ofNullable chained pipeline
    // ofNullable wraps a value that might be null without throwing NPE.
    // Chaining map/filter/orElse builds a safe transformation pipeline.
    // -------------------------------------------------------------------------

    /**
     * Shows how to build a null-safe transformation pipeline with
     * {@link Optional#ofNullable}, {@link Optional#map}, {@link Optional#filter},
     * and {@link Optional#orElse}.
     */
    private static void optionalChain() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 6 — Optional.ofNullable chain");
        System.out.println(SEP);
        String[] inputs = {"  hello world  ", null, "JAVA", ""};
        for (String raw : inputs) {
            String result = Optional.ofNullable(raw)
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(String::toLowerCase)
                    .orElse("(empty or null)");
            System.out.printf("  %-20s -> %s%n", "\"" + raw + "\"", result);
        }
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 7 — Arrays.stream on a primitive array
    // Arrays.stream(int[]) returns an IntStream with specialised numeric ops:
    // sum(), average(), min(), max(), summaryStatistics() — no boxing overhead.
    // -------------------------------------------------------------------------

    /**
     * Demonstrates {@link Arrays#stream(int[])} on a primitive {@code int[]}
     * array, using specialised {@link java.util.stream.IntStream} terminal
     * operations to avoid boxing overhead.
     */
    private static void arraysStream() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 7 — Arrays.stream (primitive int[])");
        System.out.println(SEP);
        int[] scores = {88, 72, 95, 61, 84, 77, 90, 55, 68, 93};
        System.out.println("  Scores  : " + Arrays.toString(scores));
        System.out.println("  sum     : " + Arrays.stream(scores).sum());
        System.out.printf("  average : %.2f%n", Arrays.stream(scores).average().orElse(0));
        System.out.println("  min     : " + Arrays.stream(scores).min().orElse(0));
        System.out.println("  max     : " + Arrays.stream(scores).max().orElse(0));
        System.out.println("  pass(>=70): " + Arrays.stream(scores).filter(s -> s >= 70).count());
        System.out.println("  stats   : " + Arrays.stream(scores).summaryStatistics());
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 8 — Parallel vs sequential timing
    // parallelStream() uses the common ForkJoinPool to split work across cores.
    // For large, CPU-bound, stateless pipelines it can significantly reduce time.
    // Both streams must produce the same result — correctness is not sacrificed.
    // -------------------------------------------------------------------------

    /**
     * Compares sequential and parallel stream performance on a large summation
     * task. Both approaches must produce identical results; only wall-clock time
     * differs. Results vary by machine and JVM warm-up state.
     */
    private static void parallelVsSequential() {
        System.out.println(SEP);
        System.out.println("  EXAMPLE 8 — parallel vs sequential timing");
        System.out.println(SEP);
        int size = 3_000_000;
        List<Long> big = Stream.iterate(1L, n -> n + 1).limit(size).collect(Collectors.toList());
        long t0 = System.currentTimeMillis();
        long seqSum = big.stream().mapToLong(Long::longValue).sum();
        long seqMs  = System.currentTimeMillis() - t0;
        long t1 = System.currentTimeMillis();
        long parSum = big.parallelStream().mapToLong(Long::longValue).sum();
        long parMs  = System.currentTimeMillis() - t1;
        System.out.printf("  Elements    : %,d%n", size);
        System.out.printf("  Sequential  : sum=%,d  time=%dms%n", seqSum, seqMs);
        System.out.printf("  Parallel    : sum=%,d  time=%dms%n", parSum, parMs);
        System.out.println("  Results match: " + (seqSum == parSum));
        System.out.println("  Note: parallel overhead can dominate for small lists.");
    }

    // -------------------------------------------------------------------------
    // UTILITY
    // -------------------------------------------------------------------------

    /** Prints a prominent header banner for the module. */
    private static void printHeader(String title) {
        String bar = "=".repeat(55);
        System.out.println();
        System.out.println(bar);
        int pad = Math.max(0, (bar.length() - title.length()) / 2);
        System.out.println(" ".repeat(pad) + title);
        System.out.println(bar);
    }
}
