package module23_memory_model;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * Module 23 - Java Memory Model: Theory and Concepts.
 *
 * <p>Covers the Java Memory Model (JMM), heap vs. stack allocation, garbage collection
 * strategies, common memory leak patterns, the String pool, and reference strength types.
 *
 * <p>Topics:
 * <ul>
 *   <li>Java Memory Model - happens-before ordering and visibility guarantees</li>
 *   <li>Heap vs. Stack - where objects and primitives live</li>
 *   <li>Garbage Collection - GC roots and generational collection</li>
 *   <li>Memory Leaks - static collections and unregistered listeners</li>
 *   <li>String Pool - interning and pooling behaviour</li>
 *   <li>Weak References - WeakReference, SoftReference, PhantomReference</li>
 * </ul>
 */
public class Theory {

    /** Visual separator used between printed sections. */
    private static final String SEPARATOR = "=".repeat(60);

    // -------------------------------------------------------------------------
    // Entry point
    // -------------------------------------------------------------------------

    /**
     * Runs all theory sections in sequence.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        explainJavaMemoryModel();
        explainHeapVsStack();
        explainGarbageCollection();
        explainMemoryLeaks();
        explainStringPool();
        explainWeakReferences();
    }

    // -------------------------------------------------------------------------
    // Helper
    // -------------------------------------------------------------------------

    /**
     * Prints a titled section header followed by the supplied body lines.
     *
     * @param title the section title
     * @param lines the content lines to print beneath the title
     */
    private static void printSection(String title, String... lines) {
        System.out.println(SEPARATOR);
        System.out.println("  " + title);
        System.out.println(SEPARATOR);
        for (String line : lines) {
            System.out.println(line);
        }
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // 1. Java Memory Model
    // -------------------------------------------------------------------------

    /**
     * Explains the Java Memory Model (JMM).
     *
     * <p><b>Happens-before</b>: A happens-before relationship guarantees that memory
     * writes by one thread are visible to reads by another. Key rules:
     * <ul>
     *   <li>An unlock on a monitor happens-before every subsequent lock on that monitor.</li>
     *   <li>A write to a {@code volatile} field happens-before every subsequent read of it.</li>
     *   <li>{@code Thread.start()} happens-before any action in the started thread.</li>
     * </ul>
     *
     * <p><b>Visibility</b>: Without synchronisation, a thread may read a stale cached
     * value from its local CPU cache. Declaring a field {@code volatile} forces reads
     * and writes to go directly to main memory, ensuring visibility across threads.
     */
    private static void explainJavaMemoryModel() {
        printSection("1. Java Memory Model (JMM)",
            "The JMM defines how threads interact through memory.",
            "",
            "  Happens-Before:",
            "    - Guarantees ordering: if A happens-before B, B sees A's writes.",
            "    - Established by: synchronized blocks, volatile, Thread.start/join,",
            "      Lock.unlock/lock, and final field writes in constructors.",
            "",
            "  Visibility Problem (without sync):",
            "    - Each CPU core has its own cache; threads may read stale values.",
            "    - 'volatile' flushes writes to main memory immediately.",
            "    - 'synchronized' both establishes happens-before AND mutual exclusion.",
            "",
            "  Example: volatile boolean running = true;",
            "    -> A write in thread-A is guaranteed visible to thread-B."
        );
    }

    // -------------------------------------------------------------------------
    // 2. Heap vs. Stack
    // -------------------------------------------------------------------------

    /**
     * Explains the difference between heap and stack memory.
     *
     * <p><b>Stack</b>: Each thread owns a private stack. Every method invocation pushes
     * a frame containing local primitive variables and object references. Frames are
     * popped automatically when the method returns - no GC involvement.
     *
     * <p><b>Heap</b>: All object instances ({@code new}) are allocated on the shared heap.
     * The heap is managed by the Garbage Collector and is accessible by all threads.
     * Large objects may be allocated directly in the Old Generation (TLAB overflow).
     */
    private static void explainHeapVsStack() {
        printSection("2. Heap vs. Stack",
            "  Stack (per-thread, LIFO):",
            "    - Stores: local primitives (int, long, double ...) and object references.",
            "    - Allocation/deallocation is O(1) - just move the stack pointer.",
            "    - Limited size; overflow -> StackOverflowError.",
            "",
            "  Heap (shared, GC-managed):",
            "    - Stores: all object instances created with 'new'.",
            "    - Divided into Young Generation (Eden + Survivors) and Old Generation.",
            "    - Exhaustion -> OutOfMemoryError: Java heap space.",
            "",
            "  Key insight: a reference variable lives on the stack,",
            "  but the object it points to lives on the heap."
        );
    }

    // -------------------------------------------------------------------------
    // 3. Garbage Collection
    // -------------------------------------------------------------------------

    /**
     * Explains Garbage Collection (GC) in the JVM.
     *
     * <p><b>GC Roots</b>: The GC starts tracing from a set of root references:
     * local variables on thread stacks, static fields, JNI references, and active
     * thread objects. Any object not reachable from a root is eligible for collection.
     *
     * <p><b>Generational GC</b>: Most objects die young (weak generational hypothesis).
     * The heap is split into Young and Old generations. Minor GC collects the Young
     * generation cheaply and frequently; Major/Full GC collects the Old generation
     * less frequently but at higher cost.
     */
    private static void explainGarbageCollection() {
        printSection("3. Garbage Collection",
            "  GC Roots (reachability anchors):",
            "    - Local variables on active thread stacks.",
            "    - Static fields of loaded classes.",
            "    - Active Java threads themselves.",
            "    - JNI global references.",
            "",
            "  Generational Collection:",
            "    Young Gen  -> Eden + Survivor S0/S1  (Minor GC, fast, frequent)",
            "    Old Gen    -> long-lived objects      (Major GC, slower)",
            "    Metaspace  -> class metadata          (not on heap)",
            "",
            "  Common collectors: G1 (default), ZGC (low-latency), Shenandoah.",
            "  Tune with: -Xms, -Xmx, -XX:+UseZGC, -XX:MaxGCPauseMillis"
        );
    }

    // -------------------------------------------------------------------------
    // 4. Memory Leaks
    // -------------------------------------------------------------------------

    /**
     * Demonstrates and explains common Java memory leak patterns.
     *
     * <p><b>Static collections</b>: A {@code static} field lives for the lifetime of
     * the class loader. Adding objects to a static collection without ever removing
     * them prevents GC from reclaiming those objects indefinitely.
     *
     * <p><b>Listeners / callbacks</b>: Registering an event listener that holds a
     * reference to a large object (e.g., an Activity or View) without deregistering
     * it keeps that object alive long after it is logically dead.
     */
    private static void explainMemoryLeaks() {
        // Demonstration: a static list that grows without bound (leak pattern)
        List<byte[]> leakyCache = new ArrayList<>();
        leakyCache.add(new byte[1024]); // would accumulate if never cleared

        printSection("4. Memory Leaks",
            "  Pattern 1 - Static Collections:",
            "    static List<Object> cache = new ArrayList<>();",
            "    -> Objects added but never removed stay alive forever.",
            "    Fix: use WeakReference values, bounded caches, or explicit eviction.",
            "",
            "  Pattern 2 - Unregistered Listeners:",
            "    eventBus.register(this);  // never calls unregister(this)",
            "    -> The bus holds a strong ref; the listener (and its fields) leak.",
            "    Fix: always unregister in a teardown/close/onDestroy method.",
            "",
            "  Pattern 3 - Inner Classes holding outer reference:",
            "    Non-static inner class implicitly holds 'OuterClass.this'.",
            "    Fix: make the inner class static and pass only what it needs.",
            "",
            "  Diagnosis tools: VisualVM, Eclipse MAT, -XX:+HeapDumpOnOutOfMemoryError"
        );
    }

    // -------------------------------------------------------------------------
    // 5. String Pool
    // -------------------------------------------------------------------------

    /**
     * Explains the String pool (String intern pool) in the JVM.
     *
     * <p>String literals are automatically interned: {@code "hello" == "hello"} is
     * {@code true} because both references point to the same pooled instance.
     * {@code new String("hello")} bypasses the pool and creates a new heap object.
     * Calling {@link String#intern()} on any String returns the canonical pooled instance,
     * allowing reference equality checks and reducing memory for repeated strings.
     *
     * <p>Since Java 7 the pool resides on the heap (not PermGen), so it is subject to GC.
     */
    private static void explainStringPool() {
        String literal1 = "java";
        String literal2 = "java";
        String heapStr  = new String("java");
        String interned = heapStr.intern();

        printSection("5. String Pool",
            "  String literals are automatically interned by the compiler.",
            "    literal1 == literal2  -> " + (literal1 == literal2)
                + "  (same pool reference)",
            "    literal1 == heapStr   -> " + (literal1 == heapStr)
                + "  (heapStr bypasses pool)",
            "    literal1 == interned  -> " + (literal1 == interned)
                + "  (intern() returns pool ref)",
            "",
            "  Pool location: Java 7+ -> heap (eligible for GC).",
            "  Use intern() to deduplicate high-cardinality repeated strings.",
            "  Avoid excessive interning of unique strings - pool is not free."
        );
    }

    // -------------------------------------------------------------------------
    // 6. Weak References
    // -------------------------------------------------------------------------

    /**
     * Explains the three non-strong reference types provided by {@code java.lang.ref}.
     *
     * <ul>
     *   <li><b>WeakReference</b>: Collected at the next GC cycle once no strong
     *       references remain. Useful for caches where entries should not prevent GC.</li>
     *   <li><b>SoftReference</b>: Collected only when the JVM is low on memory.
     *       Suitable for memory-sensitive caches (e.g., image caches).</li>
     *   <li><b>PhantomReference</b>: Enqueued after the object is finalized but before
     *       its memory is reclaimed. Used for pre-mortem cleanup without resurrection risk.</li>
     * </ul>
     *
     * <p>All three work with a {@link ReferenceQueue} to receive notifications when
     * the referent has been collected.
     */
    private static void explainWeakReferences() {
        // WeakReference example
        String strong = new String("weakTarget");
        WeakReference<String> weakRef = new WeakReference<>(strong);
        strong = null; // remove strong reference; eligible for next GC

        // SoftReference example
        SoftReference<byte[]> softRef = new SoftReference<>(new byte[4096]);

        // PhantomReference example
        ReferenceQueue<Object> queue = new ReferenceQueue<>();
        PhantomReference<Object> phantomRef =
                new PhantomReference<>(new Object(), queue);

        printSection("6. Weak / Soft / Phantom References",
            "  Strong Reference  : Object obj = new Object();",
            "    -> Never collected while the reference is reachable.",
            "",
            "  WeakReference     : new WeakReference<>(obj)",
            "    -> Collected at next GC once no strong refs remain.",
            "    -> weakRef.get() returns null after collection.",
            "    -> Use case: WeakHashMap, canonical maps, caches.",
            "",
            "  SoftReference     : new SoftReference<>(obj)",
            "    -> Collected only under memory pressure (before OOME).",
            "    -> Use case: memory-sensitive image / data caches.",
            "",
            "  PhantomReference  : new PhantomReference<>(obj, queue)",
            "    -> get() always returns null; used for cleanup notification.",
            "    -> Enqueued after finalization; safe alternative to finalize().",
            "    -> Use case: off-heap resource cleanup, direct buffer release.",
            "",
            "  phantomRef created: " + (phantomRef != null),
            "  softRef data size : " + (softRef.get() != null
                    ? softRef.get().length + " bytes" : "collected")
        );
    }
}
