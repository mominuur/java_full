package module25_advanced_jvm;

import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

/**
 * Module 25 - Advanced JVM Challenge
 *
 * <p>This challenge explores JVM internals through five practical tasks:
 * <ol>
 *   <li>Inspect and print all JVM system properties in sorted order.</li>
 *   <li>Measure garbage collection counts before and after a large allocation.</li>
 *   <li>Create memory pressure with a large array and observe JVM behaviour.</li>
 *   <li>Use {@link ThreadMXBean} to report live and peak thread counts.</li>
 *   <li>Benchmark {@link Arrays#sort} against a naive bubble sort on 1 000 elements.</li>
 * </ol>
 *
 * <p>Complete each {@code // TODO} block. A fully worked solution is provided in the
 * commented-out section at the bottom of this file.
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Challenge {

    // -------------------------------------------------------------------------
    // Task 1 - JVM System Properties
    // -------------------------------------------------------------------------

    /**
     * Retrieves all JVM system properties and prints each {@code key=value} pair
     * to standard output in ascending alphabetical order of the key.
     *
     * <p>Hint: {@link System#getProperties()} returns a {@link Properties} object
     * whose key set can be streamed and sorted.
     */
    public static void printSortedSystemProperties() {
        // TODO: get system properties, sort by key, print each key=value pair
    }

    // -------------------------------------------------------------------------
    // Task 2 - GC Collection Count
    // -------------------------------------------------------------------------

    /**
     * Measures the total garbage-collection count reported by all
     * {@link GarbageCollectorMXBean} instances before and after allocating
     * a large number of short-lived objects, then prints the delta.
     *
     * <p>Hint: {@link ManagementFactory#getGarbageCollectorMXBeans()} returns
     * the list of GC beans; sum {@link GarbageCollectorMXBean#getCollectionCount()}
     * across all of them.
     */
    public static void measureGcCount() {
        // TODO: record total GC count before allocation
        // TODO: allocate many short-lived objects (e.g. loop creating byte[])
        // TODO: record total GC count after allocation
        // TODO: print before, after, and delta
    }

    // -------------------------------------------------------------------------
    // Task 3 - Memory Pressure
    // -------------------------------------------------------------------------

    /**
     * Allocates a large {@code byte[]} array to create heap pressure, prints the
     * array length, then nulls the reference and suggests a GC cycle.
     *
     * <p>Observe how {@link Runtime#totalMemory()} and {@link Runtime#freeMemory()}
     * change before and after the allocation.
     *
     * <p>Hint: {@code Runtime.getRuntime()} gives access to heap metrics.
     */
    public static void observeMemoryPressure() {
        // TODO: print free/total memory before allocation
        // TODO: allocate a large byte array (e.g. 64 MB)
        // TODO: print free/total memory after allocation
        // TODO: null the array reference and call System.gc()
        // TODO: print free/total memory after gc hint
    }

    // -------------------------------------------------------------------------
    // Task 4 - Thread Counts via ThreadMXBean
    // -------------------------------------------------------------------------

    /**
     * Uses {@link ThreadMXBean} to report the current live thread count and the
     * peak thread count since the JVM started (or since the peak was last reset).
     *
     * <p>Hint: obtain the bean via {@link ManagementFactory#getThreadMXBean()}.
     */
    public static void reportThreadCounts() {
        // TODO: obtain ThreadMXBean
        // TODO: print live thread count
        // TODO: print peak thread count
        // TODO: print daemon thread count
    }

    // -------------------------------------------------------------------------
    // Task 5 - Arrays.sort vs Bubble Sort Benchmark
    // -------------------------------------------------------------------------

    /**
     * Benchmarks {@link Arrays#sort} against a hand-written bubble sort on an
     * array of 1 000 random integers, printing elapsed nanoseconds for each.
     *
     * <p>Both sorts must operate on identically populated arrays so the
     * comparison is fair.
     *
     * <p>Hint: use {@link System#nanoTime()} to bracket each sort call.
     */
    public static void benchmarkSorting() {
        // TODO: create two identical int[1000] arrays filled with random values
        // TODO: time Arrays.sort on the first array
        // TODO: time bubble sort on the second array
        // TODO: print both durations and indicate which was faster
    }

    // -------------------------------------------------------------------------
    // Entry point
    // -------------------------------------------------------------------------

    /**
     * Runs all five challenge tasks in sequence.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("=== Task 1: Sorted JVM System Properties ===");
        printSortedSystemProperties();

        System.out.println("\n=== Task 2: GC Collection Count ===");
        measureGcCount();

        System.out.println("\n=== Task 3: Memory Pressure ===");
        observeMemoryPressure();

        System.out.println("\n=== Task 4: Thread Counts ===");
        reportThreadCounts();

        System.out.println("\n=== Task 5: Sort Benchmark ===");
        benchmarkSorting();
    }
}

/*
 * ============================================================
 * FULL SOLUTION (commented out)
 * ============================================================
 *
 * public static void printSortedSystemProperties() {
 *     Properties props = System.getProperties();
 *     props.stringPropertyNames()
 *          .stream()
 *          .sorted()
 *          .forEach(key -> System.out.println(key + "=" + props.getProperty(key)));
 * }
 *
 * public static void measureGcCount() {
 *     List<GarbageCollectorMXBean> gcBeans = ManagementFactory.getGarbageCollectorMXBeans();
 *     long before = gcBeans.stream().mapToLong(GarbageCollectorMXBean::getCollectionCount).sum();
 *
 *     // Allocate many short-lived objects to trigger GC
 *     for (int i = 0; i < 10_000; i++) {
 *         byte[] tmp = new byte[100_000]; // ~100 KB each, immediately eligible for GC
 *     }
 *
 *     long after = gcBeans.stream().mapToLong(GarbageCollectorMXBean::getCollectionCount).sum();
 *     System.out.println("GC count before : " + before);
 *     System.out.println("GC count after  : " + after);
 *     System.out.println("GC delta        : " + (after - before));
 * }
 *
 * public static void observeMemoryPressure() {
 *     Runtime rt = Runtime.getRuntime();
 *     long mb = 1024L * 1024L;
 *     System.out.printf("Before - free: %d MB, total: %d MB%n",
 *             rt.freeMemory() / mb, rt.totalMemory() / mb);
 *
 *     byte[] pressure = new byte[64 * 1024 * 1024]; // 64 MB
 *     System.out.println("Allocated array of length: " + pressure.length);
 *     System.out.printf("After alloc - free: %d MB, total: %d MB%n",
 *             rt.freeMemory() / mb, rt.totalMemory() / mb);
 *
 *     pressure = null;
 *     System.gc();
 *     System.out.printf("After GC hint - free: %d MB, total: %d MB%n",
 *             rt.freeMemory() / mb, rt.totalMemory() / mb);
 * }
 *
 * public static void reportThreadCounts() {
 *     ThreadMXBean tmx = ManagementFactory.getThreadMXBean();
 *     System.out.println("Live threads  : " + tmx.getThreadCount());
 *     System.out.println("Peak threads  : " + tmx.getPeakThreadCount());
 *     System.out.println("Daemon threads: " + tmx.getDaemonThreadCount());
 * }
 *
 * public static void benchmarkSorting() {
 *     int size = 1_000;
 *     int[] a = new int[size];
 *     int[] b = new int[size];
 *     java.util.Random rng = new java.util.Random(42);
 *     for (int i = 0; i < size; i++) { a[i] = b[i] = rng.nextInt(); }
 *
 *     // Arrays.sort
 *     long t0 = System.nanoTime();
 *     Arrays.sort(a);
 *     long arraysSortNs = System.nanoTime() - t0;
 *
 *     // Bubble sort
 *     t0 = System.nanoTime();
 *     for (int i = 0; i < size - 1; i++) {
 *         for (int j = 0; j < size - 1 - i; j++) {
 *             if (b[j] > b[j + 1]) { int tmp = b[j]; b[j] = b[j + 1]; b[j + 1] = tmp; }
 *         }
 *     }
 *     long bubbleSortNs = System.nanoTime() - t0;
 *
 *     System.out.println("Arrays.sort  : " + arraysSortNs + " ns");
 *     System.out.println("Bubble sort  : " + bubbleSortNs + " ns");
 *     System.out.println("Faster       : " + (arraysSortNs < bubbleSortNs ? "Arrays.sort" : "Bubble sort"));
 * }
 */
