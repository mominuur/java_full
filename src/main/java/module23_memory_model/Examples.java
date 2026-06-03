/**
 * Module 23 – Java Memory Model
 *
 * <p>Demonstrates four core memory-management concepts:
 * <ol>
 *   <li>Runtime heap statistics (max / total / free memory)</li>
 *   <li>{@link java.lang.ref.WeakReference} lifecycle – object creation, nullification,
 *       GC hint, and reference validity check</li>
 *   <li>{@link String#intern()} pool – identity comparison ({@code ==}) vs equality
 *       ({@code equals}) for interned strings</li>
 *   <li>Static-collection memory-leak pattern and two canonical fixes:
 *       explicit {@code clear()} and {@link java.lang.ref.WeakReference}-backed storage</li>
 * </ol>
 *
 * <p>All output is written to {@code System.out} so the examples can be run
 * directly from the command line or any IDE.
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
package module23_memory_model;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * Entry point for Module 23 memory-model examples.
 *
 * <p>Run via {@code main()} – no arguments required.
 */
public class Examples {

    // -----------------------------------------------------------------------
    // Memory-leak demo: a static list that grows without bound (bad pattern).
    // -----------------------------------------------------------------------

    /**
     * Simulates a memory-leak anti-pattern: a static {@link ArrayList} that
     * accumulates entries across the lifetime of the JVM process.
     * Because the list is {@code static}, it is rooted in the class loader
     * and the GC can never collect its elements.
     */
    private static final List<String> LEAKY_CACHE = new ArrayList<>();

    // -----------------------------------------------------------------------
    // Main
    // -----------------------------------------------------------------------

    /**
     * Runs all four memory-model demonstrations in sequence.
     *
     * @param args command-line arguments (ignored)
     */
    public static void main(String[] args) {
        showHeapStats();
        showWeakReferenceDemo();
        showStringInternDemo();
        showMemoryLeakAndFix();
    }

    // -----------------------------------------------------------------------
    // 1. Heap statistics
    // -----------------------------------------------------------------------

    /**
     * Prints current JVM heap statistics obtained from {@link Runtime}.
     *
     * <ul>
     *   <li><b>Max heap</b>  – upper bound the JVM will ever allocate
     *       ({@code -Xmx})</li>
     *   <li><b>Total heap</b> – memory currently committed from the OS</li>
     *   <li><b>Free heap</b>  – committed memory not yet occupied by objects</li>
     *   <li><b>Used heap</b>  – {@code total - free}</li>
     * </ul>
     */
    private static void showHeapStats() {
        printHeader("1. Runtime Heap Statistics");

        Runtime rt = Runtime.getRuntime();
        long mb = 1024L * 1024L;

        long maxMB   = rt.maxMemory()   / mb;
        long totalMB = rt.totalMemory() / mb;
        long freeMB  = rt.freeMemory()  / mb;
        long usedMB  = totalMB - freeMB;

        System.out.printf("  Max heap   : %4d MB%n", maxMB);
        System.out.printf("  Total heap : %4d MB%n", totalMB);
        System.out.printf("  Free heap  : %4d MB%n", freeMB);
        System.out.printf("  Used heap  : %4d MB%n", usedMB);
    }

    // -----------------------------------------------------------------------
    // 2. WeakReference demo
    // -----------------------------------------------------------------------

    /**
     * Demonstrates the {@link WeakReference} lifecycle.
     *
     * <p>A {@code WeakReference} does <em>not</em> prevent the referent from
     * being garbage-collected. Once the only remaining reference to an object
     * is weak, the GC is free to reclaim it at the next collection cycle.
     *
     * <p><b>Steps shown:</b>
     * <ol>
     *   <li>Create a strong reference and wrap it in a {@code WeakReference}.</li>
     *   <li>Confirm the referent is reachable via {@link WeakReference#get()}.</li>
     *   <li>Nullify the strong reference so only the weak reference remains.</li>
     *   <li>Request a GC cycle with {@link System#gc()} (hint only – not guaranteed).</li>
     *   <li>Check whether the referent has been collected.</li>
     * </ol>
     */
    private static void showWeakReferenceDemo() {
        printHeader("2. WeakReference Demo");

        String strong = new String("I am weakly held");   // avoid interning
        WeakReference<String> weakRef = new WeakReference<>(strong);

        System.out.println("  Before nullify  – get(): " + weakRef.get());

        strong = null;          // remove the only strong reference
        System.gc();            // hint to the JVM (not a guarantee)

        // A brief pause gives the GC a chance to run in this demo context.
        try { Thread.sleep(100); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        String afterGc = weakRef.get();
        System.out.println("  After GC hint   – get(): " + (afterGc == null ? "null (collected)" : afterGc));
    }

    // -----------------------------------------------------------------------
    // 3. String.intern() pool demo
    // -----------------------------------------------------------------------

    /**
     * Illustrates the JVM string pool and the effect of {@link String#intern()}.
     *
     * <p>String literals are automatically interned; strings constructed with
     * {@code new String(...)} are <em>not</em> unless {@code intern()} is called
     * explicitly. Identity comparison ({@code ==}) reveals whether two references
     * point to the exact same pool entry.
     */
    private static void showStringInternDemo() {
        printHeader("3. String.intern() Pool Demo");

        String literal  = "hello";
        String newStr   = new String("hello");
        String interned = newStr.intern();

        System.out.println("  literal == newStr   (==) : " + (literal == newStr));
        System.out.println("  literal == interned (==) : " + (literal == interned));
        System.out.println("  literal.equals(newStr)   : " + literal.equals(newStr));
        System.out.println("  -> intern() returns the canonical pool instance.");
    }

    // -----------------------------------------------------------------------
    // 4. Memory-leak pattern and fix
    // -----------------------------------------------------------------------

    /**
     * Demonstrates a static-collection memory-leak and two canonical fixes.
     *
     * <p><b>Leak pattern:</b> {@link #LEAKY_CACHE} is populated but never cleared.
     * Because it is {@code static}, its elements are GC roots and will never be
     * reclaimed for the lifetime of the class loader.
     *
     * <p><b>Fix A – explicit clear:</b> call {@link List#clear()} when the cached
     * data is no longer needed, releasing all element references immediately.
     *
     * <p><b>Fix B – WeakReference storage:</b> store {@link WeakReference} wrappers
     * instead of strong references so the GC can reclaim elements under memory
     * pressure without requiring manual intervention.
     */
    private static void showMemoryLeakAndFix() {
        printHeader("4. Memory-Leak Pattern and Fix");

        // --- Leak pattern ---
        for (int i = 0; i < 5; i++) {
            LEAKY_CACHE.add("entry-" + i);
        }
        System.out.println("  [Leak]  LEAKY_CACHE size before clear : " + LEAKY_CACHE.size());

        // --- Fix A: explicit clear ---
        LEAKY_CACHE.clear();
        System.out.println("  [Fix A] LEAKY_CACHE size after clear  : " + LEAKY_CACHE.size());

        // --- Fix B: WeakReference-backed list ---
        List<WeakReference<String>> weakCache = new ArrayList<>();
        String tmp = new String("weak-entry");
        weakCache.add(new WeakReference<>(tmp));
        System.out.println("  [Fix B] weakCache entry before nullify: " + weakCache.get(0).get());

        tmp = null;
        System.gc();
        try { Thread.sleep(100); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        String val = weakCache.get(0).get();
        System.out.println("  [Fix B] weakCache entry after GC hint : " + (val == null ? "null (GC eligible)" : val));
        System.out.println("  -> WeakReference lets the GC reclaim entries under memory pressure.");
    }

    // -----------------------------------------------------------------------
    // Utility
    // -----------------------------------------------------------------------

    /**
     * Prints a formatted section header to {@code System.out}.
     *
     * @param title the section title to display
     */
    public static void printHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(55));
        System.out.println("  " + title);
        System.out.println("=".repeat(55));
    }
}
