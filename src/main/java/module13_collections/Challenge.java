package module13_collections;

import java.util.*;
import java.util.stream.*;

/**
 * Module 13 – Collections Challenge
 *
 * <p>Five exercises that cover the most common real-world patterns for working
 * with the Java Collections Framework and the Stream API introduced in Java 8+.
 *
 * <h2>Exercises</h2>
 * <ol>
 *   <li>{@link #wordFrequency(String)}   – count how often each word appears in a body of text</li>
 *   <li>{@link #removeDuplicates(List)}  – eliminate duplicate integers while preserving order</li>
 *   <li>{@link #groupByLength(List)}     – bucket strings by their character length</li>
 *   <li>{@link #topN(List, int)}         – return the N largest integers in descending order</li>
 *   <li>{@link #invertMap(Map)}          – swap keys and values of a {@code Map<String,Integer>}</li>
 * </ol>
 *
 * <p>Each method contains a {@code TODO} comment where you should write your
 * implementation.  A fully commented reference solution is provided at the
 * bottom of this file – try to solve each exercise before peeking!
 *
 * @author  Learning App
 * @version 1.0
 * @since   2026-04-10
 */
public class Challenge {

    // -------------------------------------------------------------------------
    // Exercise 1
    // -------------------------------------------------------------------------

    /**
     * Counts the frequency of every word in the supplied text.
     *
     * <p>Words are separated by one or more whitespace characters.  The
     * comparison is <em>case-insensitive</em>, so {@code "Java"} and
     * {@code "java"} are treated as the same word.  Punctuation attached to a
     * word (e.g. trailing commas or periods) should be stripped before
     * counting.
     *
     * <p><b>Example</b>
     * <pre>{@code
     * wordFrequency("to be or not to be")
     * // => {to=2, be=2, or=1, not=1}
     * }</pre>
     *
     * @param text the input text; may be {@code null} or blank
     * @return a {@link Map} whose keys are lower-cased words and whose values
     *         are the number of times each word appears; never {@code null}
     */
    public Map<String, Integer> wordFrequency(String text) {
        // TODO: implement this method
        return new HashMap<>();
    }

    // -------------------------------------------------------------------------
    // Exercise 2
    // -------------------------------------------------------------------------

    /**
     * Returns a new list containing the elements of {@code list} with all
     * duplicates removed, preserving the original insertion order.
     *
     * <p><b>Example</b>
     * <pre>{@code
     * removeDuplicates(List.of(3, 1, 4, 1, 5, 9, 2, 6, 5, 3))
     * // => [3, 1, 4, 5, 9, 2, 6]
     * }</pre>
     *
     * @param list the source list; may be {@code null} or empty
     * @return a new {@link List} with duplicates removed in encounter order;
     *         never {@code null}
     */
    public List<Integer> removeDuplicates(List<Integer> list) {
        // TODO: implement this method
        return new ArrayList<>();
    }

    // -------------------------------------------------------------------------
    // Exercise 3
    // -------------------------------------------------------------------------

    /**
     * Groups the supplied words by their character length.
     *
     * <p>Each key in the returned map is a word length; the corresponding
     * value is a {@link List} of all words (in encounter order) whose length
     * equals that key.
     *
     * <p><b>Example</b>
     * <pre>{@code
     * groupByLength(List.of("hi", "hey", "hello", "bye", "ok"))
     * // => {2=[hi, ok], 3=[hey, bye], 5=[hello]}
     * }</pre>
     *
     * @param words the source list of words; may be {@code null} or empty
     * @return a {@link Map} from word-length to list of words; never {@code null}
     */
    public Map<Integer, List<String>> groupByLength(List<String> words) {
        // TODO: implement this method
        return new HashMap<>();
    }

    // -------------------------------------------------------------------------
    // Exercise 4
    // -------------------------------------------------------------------------

    /**
     * Returns the top {@code n} integers from {@code nums} in
     * <em>descending</em> order.
     *
     * <p>If {@code n} is greater than the size of the list, all elements are
     * returned (still sorted descending).  Duplicate values count as separate
     * entries.
     *
     * <p><b>Example</b>
     * <pre>{@code
     * topN(List.of(5, 3, 8, 1, 9, 2, 7), 3)
     * // => [9, 8, 7]
     * }</pre>
     *
     * @param nums the source list of integers; may be {@code null} or empty
     * @param n    the maximum number of elements to return; must be &ge; 0
     * @return a new {@link List} of at most {@code n} integers sorted
     *         descending; never {@code null}
     */
    public List<Integer> topN(List<Integer> nums, int n) {
        // TODO: implement this method
        return new ArrayList<>();
    }

    // -------------------------------------------------------------------------
    // Exercise 5
    // -------------------------------------------------------------------------

    /**
     * Inverts a {@code Map<String,Integer>} to produce a {@code Map<Integer,String>}.
     *
     * <p>Each value in the original map becomes a key in the result, and each
     * key in the original map becomes the corresponding value.  If the original
     * map contains duplicate values (which would become duplicate keys after
     * inversion), the last encountered mapping wins.
     *
     * <p><b>Example</b>
     * <pre>{@code
     * invertMap(Map.of("one", 1, "two", 2, "three", 3))
     * // => {1=one, 2=two, 3=three}
     * }</pre>
     *
     * @param map the source map; may be {@code null} or empty
     * @return a new {@link Map} with keys and values swapped; never {@code null}
     */
    public Map<Integer, String> invertMap(Map<String, Integer> map) {
        // TODO: implement this method
        return new HashMap<>();
    }

    // =========================================================================
    // Main – smoke-test each method
    // =========================================================================

    public static void main(String[] args) {
        Challenge c = new Challenge();

        System.out.println("=== wordFrequency ===");
        System.out.println(c.wordFrequency("to be or not to be"));

        System.out.println("\n=== removeDuplicates ===");
        System.out.println(c.removeDuplicates(new ArrayList<>(List.of(3, 1, 4, 1, 5, 9, 2, 6, 5, 3))));

        System.out.println("\n=== groupByLength ===");
        System.out.println(c.groupByLength(List.of("hi", "hey", "hello", "bye", "ok")));

        System.out.println("\n=== topN ===");
        System.out.println(c.topN(new ArrayList<>(List.of(5, 3, 8, 1, 9, 2, 7)), 3));

        System.out.println("\n=== invertMap ===");
        Map<String, Integer> src = new HashMap<>();
        src.put("one", 1); src.put("two", 2); src.put("three", 3);
        System.out.println(c.invertMap(src));
    }

    // =========================================================================
    // Reference Solutions (read only after attempting the exercises yourself!)
    // =========================================================================

//    public Map<String, Integer> wordFrequency(String text) {
//        if (text == null || text.isBlank()) return new HashMap<>();
//        Map<String, Integer> freq = new HashMap<>();
//        for (String raw : text.trim().split("\\s+")) {
//            String word = raw.toLowerCase().replaceAll("[^a-z0-9']", "");
//            if (!word.isEmpty()) freq.merge(word, 1, Integer::sum);
//        }
//        return freq;
//        // Stream alternative:
//        // return Arrays.stream(text.trim().split("\\s+"))
//        //         .map(w -> w.toLowerCase().replaceAll("[^a-z0-9']", ""))
//        //         .filter(w -> !w.isEmpty())
//        //         .collect(Collectors.toMap(w -> w, w -> 1, Integer::sum));
//    }

//    public List<Integer> removeDuplicates(List<Integer> list) {
//        if (list == null || list.isEmpty()) return new ArrayList<>();
//        return list.stream()
//                   .distinct()
//                   .collect(Collectors.toList());
//        // LinkedHashSet alternative (preserves order without streams):
//        // return new ArrayList<>(new LinkedHashSet<>(list));
//    }

//    public Map<Integer, List<String>> groupByLength(List<String> words) {
//        if (words == null || words.isEmpty()) return new HashMap<>();
//        return words.stream()
//                    .collect(Collectors.groupingBy(String::length));
//    }

//    public List<Integer> topN(List<Integer> nums, int n) {
//        if (nums == null || nums.isEmpty() || n <= 0) return new ArrayList<>();
//        return nums.stream()
//                   .sorted(Comparator.reverseOrder())
//                   .limit(n)
//                   .collect(Collectors.toList());
//    }

//    public Map<Integer, String> invertMap(Map<String, Integer> map) {
//        if (map == null || map.isEmpty()) return new HashMap<>();
//        Map<Integer, String> inverted = new HashMap<>();
//        map.forEach((k, v) -> inverted.put(v, k));
//        return inverted;
//        // Stream alternative:
//        // return map.entrySet().stream()
//        //           .collect(Collectors.toMap(Map.Entry::getValue,
//        //                                     Map.Entry::getKey,
//        //                                     (a, b) -> b));
//    }
}
