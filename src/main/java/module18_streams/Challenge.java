package module18_streams;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Module 18 — Streams: Challenge
 *
 * <p>Five method stubs to implement using the Java Streams API.
 * Work through each TODO, then scroll to {@link ChallengeSolution} at the
 * bottom to compare your approach with the reference implementation.
 *
 * <ol>
 *   <li>{@link #sumEvenSquares}         — sum of squares of even numbers</li>
 *   <li>{@link #groupByFirstLetter}     — group strings by first character</li>
 *   <li>{@link #flattenAndSort}         — flatten nested lists and sort</li>
 *   <li>{@link #mostFrequent}           — most frequently occurring string</li>
 *   <li>{@link #partitionByPredicate}   — split list into two groups</li>
 * </ol>
 *
 * @since Java 21
 */
public class Challenge {

    // =========================================================================
    // TASK 1 — Sum of squares of even numbers
    // =========================================================================

    /**
     * Returns the sum of the squares of all even numbers in the list.
     *
     * <p>Example: {@code [1, 2, 3, 4, 5, 6]} -> {@code 2²+4²+6² = 4+16+36 = 56}
     *
     * <p>Hint: {@code filter} even numbers, {@code mapToLong} each to {@code n*n},
     * then call {@code sum()}.
     *
     * @param numbers list of integers (may contain negatives)
     * @return sum of squares of all even elements
     */
    public static long sumEvenSquares(List<Integer> numbers) {
        // TODO: replace with a stream pipeline
        return 0L;
    }

    // =========================================================================
    // TASK 2 — Group strings by first letter
    // =========================================================================

    /**
     * Groups the strings in the list by their first character.
     *
     * <p>Example: {@code ["apple","avocado","banana"]}
     * -> {@code {'a':["apple","avocado"], 'b':["banana"]}}
     *
     * <p>Hint: {@code Collectors.groupingBy(w -> w.charAt(0))}.
     *
     * @param words list of non-empty strings
     * @return map from first character to list of strings starting with that character
     */
    public static Map<Character, List<String>> groupByFirstLetter(List<String> words) {
        // TODO: replace with a stream pipeline
        return Map.of();
    }

    // =========================================================================
    // TASK 3 — Flatten and sort
    // =========================================================================

    /**
     * Flattens a list of integer lists into a single sorted list (duplicates kept).
     *
     * <p>Example: {@code [[3,1],[4,1,5],[9,2]]} -> {@code [1,1,2,3,4,5,9]}
     *
     * <p>Hint: {@code flatMap(List::stream)}, then {@code sorted()}, then {@code collect}.
     *
     * @param nested list of integer lists (may contain duplicates)
     * @return single sorted list containing all elements from all inner lists
     */
    public static List<Integer> flattenAndSort(List<List<Integer>> nested) {
        // TODO: replace with a stream pipeline
        return List.of();
    }

    // =========================================================================
    // TASK 4 — Most frequent string
    // =========================================================================

    /**
     * Returns the most frequently occurring string wrapped in an {@link Optional}.
     * Returns {@link Optional#empty()} when the list is empty.
     * If multiple strings share the highest frequency, any one is acceptable.
     *
     * <p>Example: {@code ["a","b","a","c","b","a"]} -> {@code Optional["a"]}
     *
     * <p>Hint: {@code groupingBy(w->w, counting())} builds a frequency map;
     * then find the entry with the maximum value and extract its key.
     *
     * @param words list of strings (may be empty)
     * @return Optional containing the most frequent string, or empty if list is empty
     */
    public static Optional<String> mostFrequent(List<String> words) {
        // TODO: replace with a stream pipeline
        return Optional.empty();
    }

    // =========================================================================
    // TASK 5 — Partition by predicate
    // =========================================================================

    /**
     * Partitions the list into two groups based on the given predicate.
     * The returned map always has exactly two keys: {@code true} and {@code false}.
     *
     * <p>Example: {@code [1,2,3,4,5], n->n%2==0}
     * -> {@code {true:[2,4], false:[1,3,5]}}
     *
     * <p>Hint: {@code Collectors.partitioningBy(predicate)}.
     *
     * @param numbers   list of integers
     * @param predicate the partitioning condition
     * @return map with {@code true} -> matching elements, {@code false} -> non-matching
     */
    public static Map<Boolean, List<Integer>> partitionByPredicate(
            List<Integer> numbers, Predicate<Integer> predicate) {
        // TODO: replace with a stream pipeline
        return Map.of();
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
        String bar = "=".repeat(58);
        System.out.println(bar);
        System.out.println("  MODULE 18 — STREAMS CHALLENGE");
        System.out.println(bar);

        // Task 1
        List<Integer> t1in = List.of(1, 2, 3, 4, 5, 6);
        long t1 = sumEvenSquares(t1in);
        System.out.println("\n  TASK 1 — sumEvenSquares");
        System.out.println("  Input   : " + t1in);
        System.out.println("  Expected: 56   (4 + 16 + 36)");
        System.out.println("  Yours   : " + t1);
        System.out.println("  " + (t1 == 56L ? "PASS" : "FAIL — implement sumEvenSquares()"));

        // Task 2
        List<String> t2in = List.of("apple","avocado","banana","blueberry","cherry");
        Map<Character, List<String>> t2 = groupByFirstLetter(t2in);
        System.out.println("\n  TASK 2 — groupByFirstLetter");
        System.out.println("  Input   : " + t2in);
        System.out.println("  Yours   : " + t2);
        boolean t2ok = t2.size() == 3
                && t2.getOrDefault('a', List.of()).size() == 2
                && t2.getOrDefault('b', List.of()).size() == 2
                && t2.getOrDefault('c', List.of()).size() == 1;
        System.out.println("  " + (t2ok ? "PASS" : "FAIL — implement groupByFirstLetter()"));

        // Task 3
        List<List<Integer>> t3in = List.of(List.of(3,1), List.of(4,1,5), List.of(9,2,6));
        List<Integer> t3 = flattenAndSort(t3in);
        List<Integer> t3exp = List.of(1,1,2,3,4,5,6,9);
        System.out.println("\n  TASK 3 — flattenAndSort");
        System.out.println("  Input   : " + t3in);
        System.out.println("  Expected: " + t3exp);
        System.out.println("  Yours   : " + t3);
        System.out.println("  " + (t3exp.equals(t3) ? "PASS" : "FAIL — implement flattenAndSort()"));

        // Task 4
        List<String> t4in = List.of("java","python","java","go","python","java");
        Optional<String> t4 = mostFrequent(t4in);
        System.out.println("\n  TASK 4 — mostFrequent");
        System.out.println("  Input   : " + t4in);
        System.out.println("  Expected: Optional[java]");
        System.out.println("  Yours   : " + t4);
        System.out.println("  " + (t4.isPresent() && "java".equals(t4.get()) ? "PASS" : "FAIL — implement mostFrequent()"));

        // Task 5
        List<Integer> t5in = List.of(1,2,3,4,5,6,7,8);
        Map<Boolean, List<Integer>> t5 = partitionByPredicate(t5in, n -> n % 2 == 0);
        System.out.println("\n  TASK 5 — partitionByPredicate");
        System.out.println("  Input   : " + t5in + "  predicate: n%2==0");
        System.out.println("  Yours   : " + t5);
        boolean t5ok = List.of(2,4,6,8).equals(t5.getOrDefault(true,  List.of()))
                    && List.of(1,3,5,7).equals(t5.getOrDefault(false, List.of()));
        System.out.println("  " + (t5ok ? "PASS" : "FAIL — implement partitionByPredicate()"));

        System.out.println("\n" + bar);
        System.out.println("  Scroll down to ChallengeSolution for the full solution.");
        System.out.println(bar);
    }
}

// =============================================================================
// SOLUTION — attempt the challenge before reading this section
// =============================================================================

/**
 * Reference solutions for the Module 18 Streams challenge.
 *
 * <p>Each method is annotated with a step-by-step explanation of the pipeline.
 * To run the solutions directly, execute {@link ChallengeSolution#main}.
 */
class ChallengeSolution {

    // -------------------------------------------------------------------------
    // TASK 1 — sumEvenSquares
    // filter(n%2==0)  : keep only even numbers
    // mapToLong(n*n)  : square each; use long to avoid int overflow
    // sum()           : terminal op — adds all values
    // -------------------------------------------------------------------------
    public static long sumEvenSquares(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 == 0)
                .mapToLong(n -> (long) n * n)
                .sum();
    }

    // -------------------------------------------------------------------------
    // TASK 2 — groupByFirstLetter
    // groupingBy(w->w.charAt(0)) : classifier extracts the first char as key;
    //                              values are automatically collected into List<String>
    // -------------------------------------------------------------------------
    public static Map<Character, List<String>> groupByFirstLetter(List<String> words) {
        return words.stream()
                .collect(Collectors.groupingBy(w -> w.charAt(0)));
    }

    // -------------------------------------------------------------------------
    // TASK 3 — flattenAndSort
    // flatMap(List::stream) : merges each inner list into one continuous stream
    // sorted()              : natural ascending order for Integer
    // collect(toList())     : materialise into a new List
    // -------------------------------------------------------------------------
    public static List<Integer> flattenAndSort(List<List<Integer>> nested) {
        return nested.stream()
                .flatMap(List::stream)
                .sorted()
                .collect(Collectors.toList());
    }

    // -------------------------------------------------------------------------
    // TASK 4 — mostFrequent
    // groupingBy(w->w, counting()) : builds Map<String,Long> of frequencies
    // entrySet().stream().max(...)  : finds the entry with the highest count
    // map(Map.Entry::getKey)        : unwraps the key from Optional<Entry>
    // -------------------------------------------------------------------------
    public static Optional<String> mostFrequent(List<String> words) {
        return words.stream()
                .collect(Collectors.groupingBy(w -> w, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    // -------------------------------------------------------------------------
    // TASK 5 — partitionByPredicate
    // partitioningBy is a specialised groupingBy that always produces exactly
    // two keys (true / false). More efficient than groupingBy for boolean splits.
    // -------------------------------------------------------------------------
    public static Map<Boolean, List<Integer>> partitionByPredicate(
            List<Integer> numbers, Predicate<Integer> predicate) {
        return numbers.stream()
                .collect(Collectors.partitioningBy(predicate));
    }

    /** Runs all five solution methods with the same test data as {@link Challenge#main}. */
    public static void main(String[] args) {
        String bar = "=".repeat(58);
        System.out.println(bar);
        System.out.println("  MODULE 18 — STREAMS CHALLENGE SOLUTION");
        System.out.println(bar);
        System.out.println("\n  Task 1 — sumEvenSquares([1..6])     : " + sumEvenSquares(List.of(1,2,3,4,5,6)));
        System.out.println("  Task 2 — groupByFirstLetter          : " + groupByFirstLetter(List.of("apple","avocado","banana","blueberry","cherry")));
        System.out.println("  Task 3 — flattenAndSort              : " + flattenAndSort(List.of(List.of(3,1),List.of(4,1,5),List.of(9,2,6))));
        System.out.println("  Task 4 — mostFrequent                : " + mostFrequent(List.of("java","python","java","go","python","java")));
        System.out.println("  Task 5 — partitionByPredicate(even)  : " + partitionByPredicate(List.of(1,2,3,4,5,6,7,8), n -> n % 2 == 0));
        System.out.println("\n" + bar);
    }
}
