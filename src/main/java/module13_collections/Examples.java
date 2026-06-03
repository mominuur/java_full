package module13_collections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;

/**
 * Module 13 – Java Collections Framework.
 *
 * <p>Demonstrates the most commonly used collection types and the
 * {@link Collections} utility class through focused, self-contained examples.
 *
 * <p>Collections covered:
 * <ul>
 *   <li>{@link ArrayList}  – ordered, index-based, allows duplicates</li>
 *   <li>{@link HashSet}    – unordered, no duplicates, O(1) lookup</li>
 *   <li>{@link HashMap}    – key-value pairs, unordered, O(1) access</li>
 *   <li>{@link TreeMap}    – key-value pairs, keys sorted in natural order</li>
 *   <li>{@link ArrayDeque} – double-ended queue used as a FIFO queue</li>
 * </ul>
 */
public class Examples {

    // -----------------------------------------------------------------------
    // Entry point
    // -----------------------------------------------------------------------

    /**
     * Runs all collection demonstrations in sequence.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        showArrayList();
        showHashSet();
        showHashMap();
        showTreeMap();
        showQueue();
        showCollectionsUtility();
    }

    // -----------------------------------------------------------------------
    // Helper
    // -----------------------------------------------------------------------

    /**
     * Prints a formatted section header to standard output.
     *
     * @param title the section title to display
     */
    private static void printHeader(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    // -----------------------------------------------------------------------
    // Demonstrations
    // -----------------------------------------------------------------------

    /**
     * Demonstrates {@link ArrayList} operations.
     *
     * <p>Operations shown: {@code add}, {@code remove}, {@code contains},
     * {@code get}, and iteration with an enhanced for-loop.
     */
    private static void showArrayList() {
        printHeader("ArrayList");

        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Banana");          // duplicates are allowed

        System.out.println("List      : " + fruits);
        System.out.println("get(1)    : " + fruits.get(1));
        System.out.println("contains  : " + fruits.contains("Cherry"));

        fruits.remove("Banana");       // removes first occurrence
        System.out.println("After remove(\"Banana\"): " + fruits);

        System.out.print("Iterate   : ");
        for (String f : fruits) {
            System.out.print(f + " ");
        }
        System.out.println();
    }

    /**
     * Demonstrates {@link HashSet} operations.
     *
     * <p>Key characteristics shown: duplicate rejection and the absence of
     * guaranteed insertion order.
     */
    private static void showHashSet() {
        printHeader("HashSet");

        Set<String> colors = new HashSet<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Red");             // duplicate – silently ignored

        System.out.println("Set (no duplicates, no guaranteed order): " + colors);
        System.out.println("contains(\"Green\"): " + colors.contains("Green"));
        colors.remove("Green");
        System.out.println("After remove(\"Green\"): " + colors);
    }

    /**
     * Demonstrates {@link HashMap} operations.
     *
     * <p>Operations shown: {@code put}, {@code get}, {@code containsKey},
     * and iteration over {@code entrySet()}.
     */
    private static void showHashMap() {
        printHeader("HashMap");

        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 95);
        scores.put("Bob",   82);
        scores.put("Carol", 88);
        scores.put("Bob",   90);       // overwrites previous value for "Bob"

        System.out.println("get(\"Alice\")       : " + scores.get("Alice"));
        System.out.println("containsKey(\"Dave\"): " + scores.containsKey("Dave"));

        System.out.println("Entry set:");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    /**
     * Demonstrates {@link TreeMap} operations.
     *
     * <p>Unlike {@link HashMap}, a {@code TreeMap} keeps its keys sorted in
     * natural (ascending) order at all times.
     */
    private static void showTreeMap() {
        printHeader("TreeMap (sorted keys)");

        Map<String, Integer> population = new TreeMap<>();
        population.put("Tokyo",    13960000);
        population.put("New York",  8336000);
        population.put("London",    8982000);
        population.put("Sydney",    5312000);

        System.out.println("Keys are always in sorted order:");
        for (Map.Entry<String, Integer> entry : population.entrySet()) {
            System.out.printf("  %-10s : %,d%n", entry.getKey(), entry.getValue());
        }
    }

    /**
     * Demonstrates queue operations using {@link ArrayDeque}.
     *
     * <p>Operations shown:
     * <ul>
     *   <li>{@code offer} – enqueue an element (returns {@code false} on failure)</li>
     *   <li>{@code peek}  – inspect the head without removing it</li>
     *   <li>{@code poll}  – dequeue the head (returns {@code null} when empty)</li>
     * </ul>
     */
    private static void showQueue() {
        printHeader("Queue (ArrayDeque)");

        Queue<String> queue = new ArrayDeque<>();
        queue.offer("Task-1");
        queue.offer("Task-2");
        queue.offer("Task-3");

        System.out.println("Queue : " + queue);
        System.out.println("peek(): " + queue.peek());   // head, not removed

        System.out.println("Draining queue:");
        while (!queue.isEmpty()) {
            System.out.println("  poll() -> " + queue.poll());
        }
        System.out.println("After drain, poll() -> " + queue.poll()); // null
    }

    /**
     * Demonstrates the {@link Collections} utility class.
     *
     * <p>Operations shown:
     * <ul>
     *   <li>{@code sort}      – sorts a list in natural order</li>
     *   <li>{@code shuffle}   – randomises element order</li>
     *   <li>{@code frequency} – counts occurrences of an element</li>
     * </ul>
     */
    private static void showCollectionsUtility() {
        printHeader("Collections Utility");

        List<Integer> numbers = new ArrayList<>(List.of(5, 3, 8, 1, 3, 7, 3, 2));
        System.out.println("Original : " + numbers);

        Collections.sort(numbers);
        System.out.println("Sorted   : " + numbers);

        int freq = Collections.frequency(numbers, 3);
        System.out.println("frequency(3): " + freq);

        Collections.shuffle(numbers);
        System.out.println("Shuffled : " + numbers);
    }
}
