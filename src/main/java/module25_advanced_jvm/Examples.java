package module25_advanced_jvm;

import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.lang.management.ThreadMXBean;
import java.util.List;

/**
 * Module 25 - Advanced JVM Internals
 *
 * <p>Demonstrates key JVM monitoring and profiling APIs available in Java 21:
 * <ul>
 *   <li>{@link Runtime} - heap memory statistics (total, free, max)</li>
 *   <li>{@link MemoryMXBean} - precise heap and non-heap usage via MXBean</li>
 *   <li>{@link ThreadMXBean} - live and peak thread counts</li>
 *   <li>{@link GarbageCollectorMXBean} - active GC collector names and collection counts</li>
 *   <li>Method-call overhead measurement using {@link System#nanoTime()}</li>
 * </ul>
 *
 * <p>Run with any JVM flags (e.g. {@code -Xmx256m}) to observe how the values change.
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Examples {

    // -----------------------------------------------------------------------
    // Entry point
    // -----------------------------------------------------------------------

    /**
     * Application entry point.  Executes all five demonstration sections in order.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        printHeader("1. Runtime Memory Stats");
        showRuntimeMemory();

        printHeader("2. MemoryMXBean - Heap Usage");
        showHeapUsage();

        printHeader("3. ThreadMXBean - Thread Counts");
        showThreadInfo();

        printHeader("4. GarbageCollectorMXBean - GC Names");
        showGarbageCollectors();

        printHeader("5. Method-Call Overhead (nanoTime)");
        measureMethodOverhead();
    }

    // -----------------------------------------------------------------------
    // Utility
    // -----------------------------------------------------------------------

    /**
     * Prints a formatted section header to standard output.
     *
     * @param title the section title to display; must not be {@code null}
     */
    public static void printHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(60));
        System.out.println("  " + title);
        System.out.println("=".repeat(60));
    }

    // -----------------------------------------------------------------------
    // Section 1 - Runtime memory
    // -----------------------------------------------------------------------

    /**
     * Displays raw JVM memory figures obtained from {@link Runtime#getRuntime()}.
     *
     * <p>Values are reported in mebibytes (MiB) for readability.
     * Note that {@code freeMemory()} reflects free space <em>within</em> the
     * currently committed heap, not the total available to the process.
     */
    private static void showRuntimeMemory() {
        Runtime rt = Runtime.getRuntime();
        long toMiB = 1024 * 1024;

        System.out.printf("  Available processors : %d%n",       rt.availableProcessors());
        System.out.printf("  Total heap (committed): %6d MiB%n", rt.totalMemory() / toMiB);
        System.out.printf("  Free  heap (unused)   : %6d MiB%n", rt.freeMemory()  / toMiB);
        System.out.printf("  Max   heap (Xmx)      : %6d MiB%n", rt.maxMemory()   / toMiB);
        System.out.printf("  Used  heap (approx)   : %6d MiB%n",
                (rt.totalMemory() - rt.freeMemory()) / toMiB);
    }

    // -----------------------------------------------------------------------
    // Section 2 - MemoryMXBean
    // -----------------------------------------------------------------------

    /**
     * Queries the {@link MemoryMXBean} for precise heap and non-heap memory usage.
     *
     * <p>Each {@link MemoryUsage} snapshot contains four values:
     * <ol>
     *   <li><b>init</b>   - memory initially requested from the OS</li>
     *   <li><b>used</b>   - memory currently in use by the JVM</li>
     *   <li><b>committed</b> - memory guaranteed to be available</li>
     *   <li><b>max</b>    - maximum memory that can be used (-1 if undefined)</li>
     * </ol>
     */
    private static void showHeapUsage() {
        MemoryMXBean memBean = ManagementFactory.getMemoryMXBean();
        printMemoryUsage("Heap    ", memBean.getHeapMemoryUsage());
        printMemoryUsage("Non-Heap", memBean.getNonHeapMemoryUsage());
    }

    /**
     * Formats and prints a single {@link MemoryUsage} snapshot.
     *
     * @param label label identifying the memory region (e.g. "Heap")
     * @param usage the {@link MemoryUsage} snapshot to display
     */
    private static void printMemoryUsage(String label, MemoryUsage usage) {
        long mb = 1024 * 1024;
        System.out.printf("  [%s] init=%d MiB  used=%d MiB  committed=%d MiB  max=%d MiB%n",
                label,
                usage.getInit()      / mb,
                usage.getUsed()      / mb,
                usage.getCommitted() / mb,
                usage.getMax()       / mb);
    }

    // -----------------------------------------------------------------------
    // Section 3 - ThreadMXBean
    // -----------------------------------------------------------------------

    /**
     * Retrieves live and peak thread counts from the {@link ThreadMXBean}.
     *
     * <p>The <em>peak</em> count records the highest number of threads alive
     * simultaneously since the JVM started (or since the last reset).
     */
    private static void showThreadInfo() {
        ThreadMXBean threadBean = ManagementFactory.getThreadMXBean();
        System.out.printf("  Live thread count     : %d%n", threadBean.getThreadCount());
        System.out.printf("  Peak thread count     : %d%n", threadBean.getPeakThreadCount());
        System.out.printf("  Daemon thread count   : %d%n", threadBean.getDaemonThreadCount());
        System.out.printf("  Total started threads : %d%n", threadBean.getTotalStartedThreadCount());
    }

    // -----------------------------------------------------------------------
    // Section 4 - GarbageCollectorMXBean
    // -----------------------------------------------------------------------

    /**
     * Lists all active garbage collectors reported by the JVM along with their
     * cumulative collection counts and elapsed collection time.
     *
     * <p>The exact collectors present depend on the GC algorithm selected at
     * startup (e.g. G1GC, ZGC, Shenandoah, SerialGC).
     */
    private static void showGarbageCollectors() {
        List<GarbageCollectorMXBean> gcBeans = ManagementFactory.getGarbageCollectorMXBeans();
        if (gcBeans.isEmpty()) {
            System.out.println("  No GarbageCollectorMXBeans found.");
            return;
        }
        for (GarbageCollectorMXBean gc : gcBeans) {
            System.out.printf("  GC: %-30s  collections=%d  time=%d ms%n",
                    gc.getName(), gc.getCollectionCount(), gc.getCollectionTime());
        }
    }

    // -----------------------------------------------------------------------
    // Section 5 - Method-call overhead
    // -----------------------------------------------------------------------

    /**
     * Measures the per-call overhead of a trivial no-op method using
     * {@link System#nanoTime()}.
     *
     * <p>A warm-up phase runs first so that JIT compilation does not skew the
     * timed results.  The benchmark then records the wall-clock time for
     * {@value #BENCHMARK_ITERATIONS} iterations and reports the average
     * nanoseconds per call.
     */
    private static void measureMethodOverhead() {
        final int WARMUP      = 100_000;
        final int ITERATIONS  = 1_000_000;

        // Warm-up: allow JIT to compile the target method
        for (int i = 0; i < WARMUP; i++) noOp();

        long start = System.nanoTime();
        for (int i = 0; i < ITERATIONS; i++) noOp();
        long elapsed = System.nanoTime() - start;

        System.out.printf("  Iterations            : %,d%n",       ITERATIONS);
        System.out.printf("  Total elapsed         : %,d ns%n",    elapsed);
        System.out.printf("  Average per call      : %.3f ns%n",   (double) elapsed / ITERATIONS);
    }

    /**
     * A trivial no-op method used as the benchmark target.
     *
     * <p>Declared with a minimal side-effect (returning a constant) to reduce
     * the likelihood of the JIT eliminating the call entirely via dead-code
     * elimination.
     *
     * @return always {@code 42}
     */
    private static int noOp() {
        return 42;
    }
}
