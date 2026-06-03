package module23_memory_model;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * Module 23 – Java Memory Model Challenge
 *
 * <p>Five hands-on tasks that explore how the JVM manages memory:
 * <ol>
 *   <li><b>String Pool / intern()</b> – understand reference equality vs value equality
 *       for interned strings.</li>
 *   <li><b>WeakReference</b> – allow the garbage collector to reclaim an object while
 *       still holding a soft handle to it.</li>
 *   <li><b>Memory-Leak Fix</b> – spot the classic static-collection leak and apply the
 *       correct fix.</li>
 *   <li><b>Object-Creation Cost</b> – measure allocation overhead with
 *       {@link System#nanoTime()}.</li>
 *   <li><b>Volatile Stop-Flag</b> – guarantee cross-thread visibility of a boolean flag
 *       without full synchronisation.</li>
 * </ol>
 *
 * <p>Each task contains a {@code // TODO} comment.  A fully worked solution is provided
 * in the commented-out block at the bottom of this file.
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Challenge {

    // -------------------------------------------------------------------------
    // Task 5 field – must be declared at class level so the worker thread sees it
    // -------------------------------------------------------------------------

    /**
     * Shared stop flag used in Task 5.
     * The {@code volatile} keyword ensures that writes by one thread are immediately
     * visible to all other threads without caching in CPU registers or local caches.
     */
    // TODO (Task 5): add the correct keyword in front of 'boolean' so the worker
    //               thread reliably observes the flag change made by main.
    static boolean stopFlag = false;   // <-- fix this declaration

    // -------------------------------------------------------------------------
    // Static list used in Task 3 – intentional memory-leak skeleton
    // -------------------------------------------------------------------------

    /**
     * Simulated session cache.
     * As written this is a memory leak: objects are added but never removed,
     * and the list itself lives for the lifetime of the class loader.
     */
    // TODO (Task 3): identify why this causes a memory leak and apply the fix
    //               inside task3_fixMemoryLeak().
    static final List<byte[]> sessionCache = new ArrayList<>();

    // =========================================================================
    // main
    // =========================================================================

    /**
     * Entry point – runs all five tasks in sequence.
     *
     * @param args command-line arguments (not used)
     * @throws InterruptedException if the volatile-flag thread is interrupted
     */
    public static void main(String[] args) throws InterruptedException {
        task1_stringPool();
        task2_weakReference();
        task3_fixMemoryLeak();
        task4_measureObjectCreation();
        task5_volatileStopFlag();
    }

    // =========================================================================
    // Task 1 – String Pool & intern()
    // =========================================================================

    /**
     * Demonstrates the JVM String pool.
     *
     * <p>String literals are automatically placed in the pool; strings built at
     * runtime (e.g. via {@code new String(...)}) are <em>not</em> unless
     * {@link String#intern()} is called explicitly.
     *
     * <p><b>Expected observations</b>
     * <ul>
     *   <li>{@code a == b} → {@code true}  (both are literals, same pool entry)</li>
     *   <li>{@code a == c} → {@code false} (heap object, different reference)</li>
     *   <li>{@code a == c.intern()} → {@code true} (intern() returns the pool entry)</li>
     * </ul>
     */
    static void task1_stringPool() {
        System.out.println("=== Task 1: String Pool ===");

        String a = "hello";
        String b = "hello";                // same literal → same pool reference
        String c = new String("hello");    // forced heap allocation

        // TODO: print whether (a == b), (a == c), and (a == c.intern()) are true/false
        //       and explain each result with a short comment.
        System.out.println("a == b        : " + /* your code */ false);
        System.out.println("a == c        : " + /* your code */ false);
        System.out.println("a == c.intern(): " + /* your code */ false);
        System.out.println();
    }

    // =========================================================================
    // Task 2 – WeakReference
    // =========================================================================

    /**
     * Shows how a {@link WeakReference} lets the GC reclaim an object.
     *
     * <p>A strong reference keeps an object alive indefinitely.  A
     * {@code WeakReference} does not prevent collection; after the strong
     * reference is set to {@code null} and GC runs, {@link WeakReference#get()}
     * returns {@code null}.
     */
    static void task2_weakReference() {
        System.out.println("=== Task 2: WeakReference ===");

        String strong = new String("I am weakly held");
        WeakReference<String> weak = new WeakReference<>(strong);

        System.out.println("Before GC – weak.get(): " + weak.get());

        // TODO: nullify the strong reference, request GC, then print weak.get()
        //       and observe that it may return null.
        // strong = ???
        // System.gc();
        System.out.println("After  GC – weak.get(): " + weak.get());
        System.out.println();
    }

    // =========================================================================
    // Task 3 – Memory-Leak Fix
    // =========================================================================

    /**
     * Identifies and fixes the static-collection memory leak.
     *
     * <p>The leak: {@code sessionCache} is {@code static}, so it lives as long as
     * the class is loaded.  Every call adds data but nothing ever removes it,
     * causing unbounded heap growth.
     *
     * <p><b>Fix</b>: clear the cache (or remove individual entries) once the data
     * is no longer needed.
     */
    static void task3_fixMemoryLeak() {
        System.out.println("=== Task 3: Memory Leak Fix ===");

        // Simulate adding session data (1 KB each)
        for (int i = 0; i < 5; i++) {
            sessionCache.add(new byte[1024]);
        }
        System.out.println("Cache size before fix: " + sessionCache.size());

        // TODO: apply the fix so the cache does not grow without bound.
        // sessionCache.???
        System.out.println("Cache size after  fix: " + sessionCache.size());
        System.out.println();
    }

    // =========================================================================
    // Task 4 – Object-Creation Cost
    // =========================================================================

    /**
     * Measures the cost of allocating many small objects.
     *
     * <p>Uses {@link System#nanoTime()} for high-resolution timing.  The result
     * varies by JVM warm-up state; run several times to see JIT effects.
     */
    static void task4_measureObjectCreation() {
        System.out.println("=== Task 4: Object Creation Cost ===");

        int count = 100_000;

        // TODO: record start time, allocate 'count' String objects in a loop,
        //       record end time, and print elapsed nanoseconds and milliseconds.
        // long start = System.nanoTime();
        // ... allocation loop ...
        // long elapsed = System.nanoTime() - start;
        System.out.println("Allocated " + count + " objects in: ??? ns (??? ms)");
        System.out.println();
    }

    // =========================================================================
    // Task 5 – Volatile Stop Flag
    // =========================================================================

    /**
     * Demonstrates {@code volatile} for cross-thread visibility.
     *
     * <p>Without {@code volatile}, the JIT compiler may cache {@code stopFlag} in
     * a register and the worker thread never sees the update made by main – causing
     * an infinite loop.  Adding {@code volatile} forces every read to go to main
     * memory.
     *
     * @throws InterruptedException if the worker thread is interrupted
     */
    static void task5_volatileStopFlag() throws InterruptedException {
        System.out.println("=== Task 5: Volatile Stop Flag ===");

        // TODO: change the declaration of stopFlag (top of class) to volatile,
        //       then verify the worker thread exits promptly.
        Thread worker = new Thread(() -> {
            System.out.println("Worker started – waiting for stop signal...");
            while (!stopFlag) {
                // busy-wait (intentional for demonstration)
                Thread.onSpinWait();
            }
            System.out.println("Worker stopped cleanly.");
        });

        worker.start();
        Thread.sleep(200);   // give the worker time to start
        stopFlag = true;     // signal the worker to stop
        worker.join(2000);   // wait up to 2 s for the worker to finish

        System.out.println("Worker alive after join: " + worker.isAlive());
        System.out.println();
    }
}

/*
 * =============================================================================
 * FULL SOLUTION (uncomment to reveal)
 * =============================================================================
 *
 * // ---- Task 1 ----
 * static void task1_stringPool() {
 *     System.out.println("=== Task 1: String Pool ===");
 *     String a = "hello";
 *     String b = "hello";
 *     String c = new String("hello");
 *     System.out.println("a == b         : " + (a == b));          // true  – same pool entry
 *     System.out.println("a == c         : " + (a == c));          // false – heap object
 *     System.out.println("a == c.intern(): " + (a == c.intern())); // true  – intern() returns pool ref
 *     System.out.println();
 * }
 *
 * // ---- Task 2 ----
 * static void task2_weakReference() {
 *     System.out.println("=== Task 2: WeakReference ===");
 *     String strong = new String("I am weakly held");
 *     WeakReference<String> weak = new WeakReference<>(strong);
 *     System.out.println("Before GC – weak.get(): " + weak.get());
 *     strong = null;   // remove the only strong reference
 *     System.gc();     // request (not guarantee) a collection cycle
 *     System.out.println("After  GC – weak.get(): " + weak.get()); // likely null
 *     System.out.println();
 * }
 *
 * // ---- Task 3 ----
 * static void task3_fixMemoryLeak() {
 *     System.out.println("=== Task 3: Memory Leak Fix ===");
 *     for (int i = 0; i < 5; i++) sessionCache.add(new byte[1024]);
 *     System.out.println("Cache size before fix: " + sessionCache.size()); // 5
 *     sessionCache.clear();   // FIX: release all references so GC can reclaim
 *     System.out.println("Cache size after  fix: " + sessionCache.size()); // 0
 *     System.out.println();
 * }
 *
 * // ---- Task 4 ----
 * static void task4_measureObjectCreation() {
 *     System.out.println("=== Task 4: Object Creation Cost ===");
 *     int count = 100_000;
 *     long start = System.nanoTime();
 *     for (int i = 0; i < count; i++) {
 *         new String("object-" + i);   // allocate and immediately discard
 *     }
 *     long elapsed = System.nanoTime() - start;
 *     System.out.printf("Allocated %,d objects in: %,d ns (%.2f ms)%n",
 *                        count, elapsed, elapsed / 1_000_000.0);
 *     System.out.println();
 * }
 *
 * // ---- Task 5 ----
 * // Change the field declaration at the top of the class to:
 * //   static volatile boolean stopFlag = false;
 * //
 * // The rest of task5_volatileStopFlag() stays exactly the same.
 * // With volatile, the JIT cannot cache stopFlag in a register, so the
 * // worker thread always reads the latest value written by main.
 *
 * =============================================================================
 */
