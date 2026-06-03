package module25_advanced_jvm;

/**
 * Module 25 - Advanced JVM Internals: Theory Reference
 *
 * <p>Covers six core areas of JVM tuning and optimisation:
 * <ol>
 *   <li>Garbage-Collector tuning (G1GC / ZGC flags)</li>
 *   <li>Common -XX JVM flags and their effects</li>
 *   <li>Profiling tools: JFR, jstack, jmap</li>
 *   <li>Escape Analysis and stack allocation</li>
 *   <li>JIT inlining of small methods</li>
 *   <li>Startup optimisation: AOT, CDS, GraalVM native-image</li>
 * </ol>
 *
 * <p>Run {@link #main(String[])} to print a formatted theory summary to stdout.
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Theory {

    /** Visual separator printed between sections. */
    private static final String SEPARATOR = "=".repeat(70);

    // -----------------------------------------------------------------------
    // Entry point
    // -----------------------------------------------------------------------

    /**
     * Prints all theory sections to standard output.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        printSection("1. GC Tuning - G1GC & ZGC Flags",       Theory::explainGCTuning);
        printSection("2. Common JVM -XX Flags",                Theory::explainJVMFlags);
        printSection("3. Profiling - JFR / jstack / jmap",     Theory::explainProfiling);
        printSection("4. Escape Analysis & Stack Allocation",   Theory::explainEscapeAnalysis);
        printSection("5. JIT Inlining of Small Methods",        Theory::explainInlining);
        printSection("6. Startup Optimisation - AOT/CDS/GraalVM", Theory::explainStartupOptimization);
    }

    // -----------------------------------------------------------------------
    // Infrastructure
    // -----------------------------------------------------------------------

    /**
     * Prints a titled section by invoking the supplied content printer.
     *
     * @param title   human-readable section heading
     * @param printer functional interface whose {@code run()} emits the body
     */
    private static void printSection(String title, Runnable printer) {
        System.out.println(SEPARATOR);
        System.out.println("  " + title);
        System.out.println(SEPARATOR);
        printer.run();
        System.out.println();
    }

    // -----------------------------------------------------------------------
    // 1. GC Tuning
    // -----------------------------------------------------------------------

    /**
     * Explains key flags for tuning G1GC and ZGC.
     *
     * <p><b>G1GC</b> divides the heap into equal-sized regions and targets a
     * configurable pause goal. <b>ZGC</b> (Java 15+ production) achieves
     * sub-millisecond pauses by performing most work concurrently.
     */
    private static void explainGCTuning() {
        System.out.println("G1GC (default since Java 9):");
        System.out.println("  -XX:+UseG1GC                  - enable G1 collector");
        System.out.println("  -XX:MaxGCPauseMillis=200       - soft pause-time target (ms)");
        System.out.println("  -XX:G1HeapRegionSize=16m       - region size (1-32 MB, power of 2)");
        System.out.println("  -XX:InitiatingHeapOccupancyPercent=45 - concurrent-cycle trigger");
        System.out.println("  -XX:G1NewSizePercent=5         - min young-gen size (% of heap)");
        System.out.println();
        System.out.println("ZGC (Java 21 - generational ZGC default):");
        System.out.println("  -XX:+UseZGC                   - enable ZGC");
        System.out.println("  -XX:+ZGenerational            - enable generational mode (Java 21)");
        System.out.println("  -XX:SoftMaxHeapSize=4g         - soft heap ceiling before GC pressure");
        System.out.println("  -XX:ZCollectionInterval=5      - force GC cycle every N seconds");
        System.out.println("  -Xms / -Xmx                   - always set equal to avoid resize pauses");
    }

    // -----------------------------------------------------------------------
    // 2. JVM Flags
    // -----------------------------------------------------------------------

    /**
     * Describes frequently used diagnostic and tuning {@code -XX} flags.
     *
     * <p>Flags are grouped into heap sizing, compilation, and diagnostics.
     * Use {@code java -XX:+PrintFlagsFinal -version} to inspect all defaults.
     */
    private static void explainJVMFlags() {
        System.out.println("Heap & Memory:");
        System.out.println("  -Xms / -Xmx                   - initial / maximum heap size");
        System.out.println("  -Xss512k                       - per-thread stack size");
        System.out.println("  -XX:MetaspaceSize=128m         - initial metaspace commit size");
        System.out.println();
        System.out.println("Compilation:");
        System.out.println("  -XX:+TieredCompilation         - C1 then C2 (default on)");
        System.out.println("  -XX:CompileThreshold=10000     - invocations before JIT compile");
        System.out.println("  -XX:+PrintCompilation          - log JIT compilation events");
        System.out.println();
        System.out.println("Diagnostics:");
        System.out.println("  -XX:+HeapDumpOnOutOfMemoryError - dump heap on OOME");
        System.out.println("  -XX:HeapDumpPath=/tmp/dump.hprof - dump file location");
        System.out.println("  -XX:+PrintGCDetails -Xlog:gc*  - verbose GC logging (Java 9+)");
    }

    // -----------------------------------------------------------------------
    // 3. Profiling
    // -----------------------------------------------------------------------

    /**
     * Summarises the three primary JVM profiling tools.
     *
     * <ul>
     *   <li><b>JFR</b> - low-overhead continuous profiler built into the JDK.</li>
     *   <li><b>jstack</b> - captures thread dumps for deadlock / contention analysis.</li>
     *   <li><b>jmap</b> - inspects heap contents and triggers heap dumps.</li>
     * </ul>
     */
    private static void explainProfiling() {
        System.out.println("JFR (Java Flight Recorder) - production-safe, ~1% overhead:");
        System.out.println("  jcmd <pid> JFR.start duration=60s filename=app.jfr");
        System.out.println("  Analyse with JDK Mission Control (jmc) or jfr print --events");
        System.out.println();
        System.out.println("jstack - thread dump:");
        System.out.println("  jstack <pid>                  - print all thread stacks");
        System.out.println("  Identify: BLOCKED threads, deadlocks, long waits");
        System.out.println();
        System.out.println("jmap - heap inspection:");
        System.out.println("  jmap -histo <pid>             - object histogram (live objects)");
        System.out.println("  jmap -dump:format=b,file=h.hprof <pid> - full heap dump");
        System.out.println("  Prefer: -XX:+HeapDumpOnOutOfMemoryError for production");
    }

    // -----------------------------------------------------------------------
    // 4. Escape Analysis
    // -----------------------------------------------------------------------

    /**
     * Explains escape analysis and its effect on object allocation.
     *
     * <p>If the JIT determines that an object does not <em>escape</em> the
     * creating method or thread, it may allocate it on the stack (scalar
     * replacement) instead of the heap, eliminating GC pressure entirely.
     */
    private static void explainEscapeAnalysis() {
        System.out.println("Escape Analysis (EA) - enabled by default since Java 6u23:");
        System.out.println("  -XX:+DoEscapeAnalysis         - enable (default on)");
        System.out.println("  -XX:+EliminateAllocations     - scalar replacement (default on)");
        System.out.println();
        System.out.println("How it works:");
        System.out.println("  1. JIT analyses whether an object reference leaves its scope.");
        System.out.println("  2. No-escape  -> fields promoted to CPU registers (scalar replace).");
        System.out.println("  3. Thread-local escape -> stack allocation, no GC involvement.");
        System.out.println("  4. Global escape -> normal heap allocation.");
        System.out.println();
        System.out.println("Tip: keep objects short-lived and method-local to maximise EA benefit.");
    }

    // -----------------------------------------------------------------------
    // 5. JIT Inlining
    // -----------------------------------------------------------------------

    /**
     * Describes how the JIT compiler inlines small methods to reduce call overhead.
     *
     * <p>Inlining is the single most impactful JIT optimisation: it eliminates
     * call overhead and enables further optimisations (constant folding, EA)
     * on the combined code body.
     */
    private static void explainInlining() {
        System.out.println("JIT Inlining - C2 compiler inlines hot, small methods:");
        System.out.println("  -XX:MaxInlineSize=35           - bytecode size limit for inlining");
        System.out.println("  -XX:FreqInlineSize=325         - limit for frequently called methods");
        System.out.println("  -XX:+PrintInlining             - log inlining decisions");
        System.out.println();
        System.out.println("Rules of thumb:");
        System.out.println("  - Getters/setters (<= 5 bytecodes) are almost always inlined.");
        System.out.println("  - Megamorphic call sites (3+ receiver types) block inlining.");
        System.out.println("  - Mark performance-critical methods final to aid devirtualisation.");
        System.out.println("  - Avoid excessive method chaining that inflates bytecode size.");
    }

    // -----------------------------------------------------------------------
    // 6. Startup Optimisation
    // -----------------------------------------------------------------------

    /**
     * Covers three complementary strategies for reducing JVM startup time.
     *
     * <ul>
     *   <li><b>AOT</b> - Ahead-of-Time compilation (JEP 295 / Project Leyden).</li>
     *   <li><b>CDS</b> - Class Data Sharing: pre-loads class metadata into a
     *       shared archive mapped read-only at startup.</li>
     *   <li><b>GraalVM native-image</b> - compiles the entire application to a
     *       standalone native binary with instant startup and low RSS.</li>
     * </ul>
     */
    private static void explainStartupOptimization() {
        System.out.println("CDS - Class Data Sharing (built-in, Java 12+ AppCDS):");
        System.out.println("  java -Xshare:dump                    - create default archive");
        System.out.println("  java -XX:SharedArchiveFile=app.jsa   - use custom archive");
        System.out.println("  Benefit: 20-40% faster startup, lower footprint in containers.");
        System.out.println();
        System.out.println("AOT (Project Leyden / JEP 483 - Java 24 preview):");
        System.out.println("  Caches JIT-compiled code across runs; no code-change required.");
        System.out.println("  -XX:+ReplayTraining / -XX:CacheDataStore=app.aot");
        System.out.println();
        System.out.println("GraalVM native-image:");
        System.out.println("  native-image -jar app.jar            - compile to native binary");
        System.out.println("  Startup: <50 ms vs. 500+ ms on JVM; trade-off: no JIT at runtime.");
        System.out.println("  Requires closed-world assumption: reflection needs config hints.");
    }
}
