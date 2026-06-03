package module13_collections;

import java.util.*;

/**
 * Module 13 – Java Collections Framework: Theory Reference
 *
 * <p>Covers the full Collections hierarchy, concrete implementations,
 * algorithmic trade-offs, and a practical decision guide.
 *
 * <p>Run {@code main} to print a structured, self-contained reference
 * to standard output.
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Theory {

    /** Visual separator printed between sections. */
    private static final String SEPARATOR = "=".repeat(55);

    // ------------------------------------------------------------------ //
    //  Entry point                                                         //
    // ------------------------------------------------------------------ //

    /**
     * Runs all theory sections in logical order.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        explainOverview();
        explainList();
        explainSet();
        explainMap();
        explainQueue();
        explainCollectionsUtility();
        explainChoosingCollection();
    }

    // ------------------------------------------------------------------ //
    //  Helper                                                              //
    // ------------------------------------------------------------------ //

    /**
     * Prints a titled section header surrounded by {@link #SEPARATOR} lines.
     *
     * @param title human-readable section name
     */
    private static void printSection(String title) {
        System.out.println("\n" + SEPARATOR);
        System.out.println("  " + title);
        System.out.println(SEPARATOR);
    }

    // ------------------------------------------------------------------ //
    //  1. Overview                                                         //
    // ------------------------------------------------------------------ //

    /**
     * Prints the Collections Framework hierarchy table.
     *
     * <p>The hierarchy is:
     * <pre>
     *   Iterable
     *     Collection
     *       List      – ordered, index-based, duplicates allowed
     *       Set       – no duplicates
     *       Queue     – FIFO / priority ordering
     *   Map           – key-value pairs (not a Collection subtype)
     * </pre>
     */
    private static void explainOverview() {
        printSection("1. Collections Framework – Hierarchy");
        System.out.println("Interface hierarchy (simplified):\n");
        System.out.printf("  %-18s %-20s %s%n", "Interface", "Key Contract", "Common Implementations");
        System.out.println("  " + "-".repeat(65));
        System.out.printf("  %-18s %-20s %s%n", "Iterable",  "for-each support",    "—");
        System.out.printf("  %-18s %-20s %s%n", "Collection","add/remove/size",      "—");
        System.out.printf("  %-18s %-20s %s%n", "List",      "ordered + index",      "ArrayList, LinkedList");
        System.out.printf("  %-18s %-20s %s%n", "Set",       "no duplicates",        "HashSet, LinkedHashSet, TreeSet");
        System.out.printf("  %-18s %-20s %s%n", "Queue",     "FIFO / priority",      "ArrayDeque, PriorityQueue");
        System.out.printf("  %-18s %-20s %s%n", "Deque",     "double-ended queue",   "ArrayDeque, LinkedList");
        System.out.printf("  %-18s %-20s %s%n", "Map",       "key -> value",         "HashMap, LinkedHashMap, TreeMap");
        System.out.println("\nNote: Map does NOT extend Collection.");
    }

    // ------------------------------------------------------------------ //
    //  2. List                                                             //
    // ------------------------------------------------------------------ //

    /**
     * Explains {@link ArrayList} vs {@link LinkedList} trade-offs with a
     * complexity table and a live demonstration of both types.
     */
    private static void explainList() {
        printSection("2. List – ArrayList vs LinkedList");
        System.out.printf("  %-22s %-18s %s%n", "Operation", "ArrayList", "LinkedList");
        System.out.println("  " + "-".repeat(55));
        System.out.printf("  %-22s %-18s %s%n", "get(index)",        "O(1)",  "O(n)");
        System.out.printf("  %-22s %-18s %s%n", "add(end)",          "O(1)*", "O(1)");
        System.out.printf("  %-22s %-18s %s%n", "add(middle)",       "O(n)",  "O(n)");
        System.out.printf("  %-22s %-18s %s%n", "remove(middle)",    "O(n)",  "O(n)");
        System.out.printf("  %-22s %-18s %s%n", "Memory overhead",   "Low",   "High (node pointers)");
        System.out.println("  * amortised – occasional resize is O(n)");

        List<String> arrayList = new ArrayList<>(List.of("Alpha", "Beta", "Gamma"));
        arrayList.add("Delta");
        System.out.println("\nArrayList demo : " + arrayList);

        List<String> linkedList = new LinkedList<>(List.of("Alpha", "Beta", "Gamma"));
        linkedList.addFirst("Zeta");
        System.out.println("LinkedList demo: " + linkedList);
        System.out.println("Prefer ArrayList for most use-cases; LinkedList for frequent head insertions.");
    }

    // ------------------------------------------------------------------ //
    //  3. Set                                                              //
    // ------------------------------------------------------------------ //

    /**
     * Demonstrates {@link HashSet}, {@link LinkedHashSet}, and {@link TreeSet},
     * highlighting ordering guarantees and performance characteristics.
     */
    private static void explainSet() {
        printSection("3. Set – HashSet / LinkedHashSet / TreeSet");
        List<String> input = List.of("Banana", "Apple", "Cherry", "Apple", "Date");

        Set<String> hashSet       = new HashSet<>(input);
        Set<String> linkedHashSet = new LinkedHashSet<>(input);
        Set<String> treeSet       = new TreeSet<>(input);

        System.out.println("Input (with duplicate): " + input);
        System.out.println("HashSet       (no order guarantee) : " + hashSet);
        System.out.println("LinkedHashSet (insertion order)    : " + linkedHashSet);
        System.out.println("TreeSet       (natural/sorted order): " + treeSet);
        System.out.println("\nAll three reject duplicates. TreeSet requires Comparable or Comparator.");
        System.out.println("HashSet O(1) add/contains | TreeSet O(log n) | LinkedHashSet O(1) + order.");
    }

    // ------------------------------------------------------------------ //
    //  4. Map                                                              //
    // ------------------------------------------------------------------ //

    /**
     * Demonstrates {@link HashMap}, {@link LinkedHashMap}, and {@link TreeMap},
     * covering ordering, null-key support, and complexity.
     */
    private static void explainMap() {
        printSection("4. Map – HashMap / LinkedHashMap / TreeMap");
        Map<String, Integer> scores = Map.of("Alice", 90, "Bob", 75, "Carol", 85);

        Map<String, Integer> hashMap       = new HashMap<>(scores);
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>(scores);
        Map<String, Integer> treeMap       = new TreeMap<>(scores);

        System.out.println("HashMap       (no order)        : " + hashMap);
        System.out.println("LinkedHashMap (insertion order) : " + linkedHashMap);
        System.out.println("TreeMap       (key-sorted order): " + treeMap);
        System.out.println("\ngetOrDefault / putIfAbsent / computeIfAbsent are key Map helpers.");
        System.out.println("HashMap allows one null key; TreeMap does NOT allow null keys.");
    }

    // ------------------------------------------------------------------ //
    //  5. Queue / Deque                                                    //
    // ------------------------------------------------------------------ //

    /**
     * Shows {@link ArrayDeque} used as both a FIFO queue and a LIFO stack,
     * demonstrating the relevant API methods for each mode.
     */
    private static void explainQueue() {
        printSection("5. Queue & Deque – ArrayDeque as FIFO and LIFO");

        // FIFO – Queue mode
        Deque<String> fifo = new ArrayDeque<>();
        fifo.offer("First");
        fifo.offer("Second");
        fifo.offer("Third");
        System.out.println("FIFO (Queue) – offer to tail, poll from head:");
        System.out.println("  Before poll: " + fifo);
        System.out.println("  poll()     : " + fifo.poll() + "  -> remaining: " + fifo);

        // LIFO – Stack mode
        Deque<String> lifo = new ArrayDeque<>();
        lifo.push("Bottom");
        lifo.push("Middle");
        lifo.push("Top");
        System.out.println("\nLIFO (Stack) – push to head, pop from head:");
        System.out.println("  Before pop : " + lifo);
        System.out.println("  pop()      : " + lifo.pop() + "  -> remaining: " + lifo);
        System.out.println("\nPrefer ArrayDeque over Stack class (legacy) and LinkedList for queue use.");
    }

    // ------------------------------------------------------------------ //
    //  6. Collections Utility Class                                        //
    // ------------------------------------------------------------------ //

    /**
     * Demonstrates key static methods of {@link Collections}:
     * sort, shuffle, min, max, and frequency.
     */
    private static void explainCollectionsUtility() {
        printSection("6. Collections Utility Class");
        List<Integer> numbers = new ArrayList<>(List.of(4, 1, 7, 2, 9, 2, 5, 2));
        System.out.println("Original  : " + numbers);

        Collections.sort(numbers);
        System.out.println("sort()    : " + numbers);

        Collections.shuffle(numbers, new Random(42));
        System.out.println("shuffle() : " + numbers);

        System.out.println("min()     : " + Collections.min(numbers));
        System.out.println("max()     : " + Collections.max(numbers));
        System.out.println("frequency(2): " + Collections.frequency(numbers, 2));
        System.out.println("\nOther helpers: reverse(), fill(), copy(), unmodifiableList(), singletonList().");
    }

    // ------------------------------------------------------------------ //
    //  7. Choosing the Right Collection                                    //
    // ------------------------------------------------------------------ //

    /**
     * Prints a decision table to guide collection selection based on
     * common requirements such as ordering, uniqueness, and key-value access.
     */
    private static void explainChoosingCollection() {
        printSection("7. Choosing the Right Collection – Decision Table");
        System.out.printf("  %-28s %s%n", "Requirement", "Recommended Type");
        System.out.println("  " + "-".repeat(55));
        System.out.printf("  %-28s %s%n", "Ordered + index access",      "ArrayList");
        System.out.printf("  %-28s %s%n", "Frequent head insert/remove", "ArrayDeque / LinkedList");
        System.out.printf("  %-28s %s%n", "Unique elements, fast lookup","HashSet");
        System.out.printf("  %-28s %s%n", "Unique + insertion order",    "LinkedHashSet");
        System.out.printf("  %-28s %s%n", "Unique + sorted order",       "TreeSet");
        System.out.printf("  %-28s %s%n", "Key-value, fast lookup",      "HashMap");
        System.out.printf("  %-28s %s%n", "Key-value + insertion order", "LinkedHashMap");
        System.out.printf("  %-28s %s%n", "Key-value + sorted keys",     "TreeMap");
        System.out.printf("  %-28s %s%n", "Priority-based processing",   "PriorityQueue");
        System.out.printf("  %-28s %s%n", "LIFO stack",                  "ArrayDeque (push/pop)");
        System.out.println("\nDefault choices: ArrayList, HashMap, HashSet cover ~80% of use-cases.");
    }
}
