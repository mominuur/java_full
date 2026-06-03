package module21_threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Module 21 - Threads: Theory
 *
 * <p>Run this class to walk through 7 core threading concepts with explanations
 * and live demonstrations printed to the console.</p>
 *
 * <p>Topics covered:
 * <ul>
 *   <li>What is a thread (process vs thread, JVM threads)</li>
 *   <li>Creating threads (extend Thread, implement Runnable, lambda)</li>
 *   <li>Thread lifecycle (NEW, RUNNABLE, BLOCKED, WAITING, TERMINATED)</li>
 *   <li>Synchronization (race condition, synchronized keyword)</li>
 *   <li>Volatile (visibility guarantee, not atomicity)</li>
 *   <li>Virtual threads (Java 21 Project Loom)</li>
 *   <li>Thread pools (ExecutorService, Executors.newFixedThreadPool)</li>
 * </ul>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   Java 21
 */
public class Theory {

    private static final String SEPARATOR = "=".repeat(65);

    public static void main(String[] args) throws InterruptedException {
        printSection("MODULE 21 - THREADS: THEORY");
        System.out.println("  Read the source alongside the console output.");
        System.out.println("  Source: src/main/java/module21_threads/Theory.java");

        explainWhatIsThread();
        explainCreatingThreads();
        explainThreadLifecycle();
        explainSynchronization();
        explainVolatile();
        explainVirtualThreads();
        explainThreadPools();

        printSection("END OF MODULE 21 - THEORY");
        System.out.println("  Next: module21_threads.Examples -> live demonstrations");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 1 - WHAT IS A THREAD?
    // =========================================================================

    /**
     * Explains the difference between a process and a thread, and describes
     * the threads the JVM creates automatically on startup.
     */
    private static void explainWhatIsThread() {
        printSection("CONCEPT 1 - WHAT IS A THREAD?");

        System.out.println("  PROCESS");
        System.out.println("    An independent program in execution with its own:");
        System.out.println("      - Memory space (heap, stack, code segment)");
        System.out.println("      - File handles and OS resources");
        System.out.println("      - At least one thread (the main thread)");
        System.out.println("    Processes are isolated — one crash does not kill another.");
        System.out.println();

        System.out.println("  THREAD");
        System.out.println("    A lightweight unit of execution WITHIN a process.");
        System.out.println("    Threads inside the same process SHARE:");
        System.out.println("      - Heap memory (objects, static fields)");
        System.out.println("      - Open file handles and network connections");
        System.out.println("    Each thread has its OWN:");
        System.out.println("      - Stack (local variables, method call frames)");
        System.out.println("      - Program counter (which instruction to execute next)");
        System.out.println();

        System.out.println("  WHY THREADS?");
        System.out.println("    - Parallelism: use multiple CPU cores simultaneously");
        System.out.println("    - Responsiveness: keep UI alive while doing background work");
        System.out.println("    - Throughput: handle many requests concurrently (web servers)");
        System.out.println();

        System.out.println("  JVM BUILT-IN THREADS (running right now):");
        ThreadGroup root = Thread.currentThread().getThreadGroup();
        while (root.getParent() != null) root = root.getParent();
        Thread[] threads = new Thread[root.activeCount() + 8];
        int count = root.enumerate(threads, true);
        for (int i = 0; i < count; i++) {
            if (threads[i] != null) {
                System.out.printf("    %-30s daemon=%-5b priority=%d%n",
                        threads[i].getName(), threads[i].isDaemon(), threads[i].getPriority());
            }
        }
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 2 - CREATING THREADS
    // =========================================================================

    /**
     * Demonstrates three ways to create a thread: extending Thread,
     * implementing Runnable, and using a lambda expression.
     */
    private static void explainCreatingThreads() throws InterruptedException {
        printSection("CONCEPT 2 - CREATING THREADS");

        System.out.println("  WAY 1: Extend Thread");
        System.out.println("    class MyThread extends Thread {");
        System.out.println("        public void run() { /* work here */ }");
        System.out.println("    }");
        System.out.println("    new MyThread().start();");
        System.out.println("    DOWNSIDE: Java has single inheritance — extending Thread");
        System.out.println("    prevents extending any other class.");
        System.out.println();

        System.out.println("  WAY 2: Implement Runnable");
        System.out.println("    class MyTask implements Runnable {");
        System.out.println("        public void run() { /* work here */ }");
        System.out.println("    }");
        System.out.println("    new Thread(new MyTask()).start();");
        System.out.println("    BENEFIT: Separates the task from the thread mechanism.");
        System.out.println("    Your class can still extend another class.");
        System.out.println();

        System.out.println("  WAY 3: Lambda (preferred for short tasks, Java 8+)");
        System.out.println("    new Thread(() -> System.out.println(\"running\")).start();");
        System.out.println("    Runnable is a @FunctionalInterface, so lambdas work directly.");
        System.out.println();

        System.out.println("  LIVE DEMO - all three approaches:");
        Thread t1 = new Thread(() -> System.out.println("    [Lambda thread] Hello from lambda"));
        t1.start();
        t1.join();

        Runnable task = () -> System.out.println("    [Runnable thread] Hello from Runnable");
        Thread t2 = new Thread(task);
        t2.start();
        t2.join();
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 3 - THREAD LIFECYCLE
    // =========================================================================

    /** Explains the five states a Java thread passes through during its life. */
    private static void explainThreadLifecycle() throws InterruptedException {
        printSection("CONCEPT 3 - THREAD LIFECYCLE");

        System.out.println("  NEW");
        System.out.println("    Thread object created with 'new Thread(...)' but start() not called.");
        System.out.println("    No OS thread exists yet.");
        System.out.println();
        System.out.println("  RUNNABLE");
        System.out.println("    After start() is called. The thread is eligible to run.");
        System.out.println("    May be actively executing or waiting for a CPU time slice.");
        System.out.println();
        System.out.println("  BLOCKED");
        System.out.println("    Waiting to acquire a monitor lock (synchronized block/method).");
        System.out.println("    Another thread currently holds the lock.");
        System.out.println();
        System.out.println("  WAITING / TIMED_WAITING");
        System.out.println("    WAITING:       indefinite wait via wait(), join(), park()");
        System.out.println("    TIMED_WAITING: bounded wait via sleep(ms), wait(ms), join(ms)");
        System.out.println();
        System.out.println("  TERMINATED");
        System.out.println("    run() has returned (normally or via exception).");
        System.out.println("    The thread cannot be restarted.");
        System.out.println();

        Thread demo = new Thread(() -> {
            try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        System.out.println("  LIVE STATE TRANSITIONS:");
        System.out.println("    After new Thread(...)  : " + demo.getState());
        demo.start();
        System.out.println("    After start()          : " + demo.getState());
        demo.join();
        System.out.println("    After join()           : " + demo.getState());
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 4 - SYNCHRONIZATION
    // =========================================================================

    /** Explains race conditions and how the synchronized keyword prevents them. */
    private static void explainSynchronization() throws InterruptedException {
        printSection("CONCEPT 4 - SYNCHRONIZATION");

        System.out.println("  RACE CONDITION");
        System.out.println("    Occurs when two or more threads access shared mutable data");
        System.out.println("    concurrently and at least one thread writes to it.");
        System.out.println("    The outcome depends on the unpredictable scheduling order.");
        System.out.println();
        System.out.println("    Example: counter++ is NOT atomic. It compiles to three steps:");
        System.out.println("      1. READ  current value from memory");
        System.out.println("      2. ADD   1 to the value");
        System.out.println("      3. WRITE result back to memory");
        System.out.println("    Two threads can interleave these steps and lose increments.");
        System.out.println();

        System.out.println("  SYNCHRONIZED KEYWORD");
        System.out.println("    Acquires the intrinsic monitor lock of an object before");
        System.out.println("    entering the block. Only one thread can hold the lock at a time.");
        System.out.println("    Other threads BLOCK until the lock is released.");
        System.out.println();
        System.out.println("    synchronized (lockObject) {");
        System.out.println("        // critical section — only one thread at a time");
        System.out.println("    }");
        System.out.println();
        System.out.println("    On a method: synchronized void increment() { counter++; }");
        System.out.println("    Uses 'this' as the lock object.");
        System.out.println();

        System.out.println("  LIVE DEMO - synchronized counter (10 threads, 1000 increments each):");
        int[] counter = {0};
        Object lock = new Object();
        Thread[] threads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    synchronized (lock) { counter[0]++; }
                }
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        System.out.println("    Expected: 10000  |  Actual: " + counter[0]
                + (counter[0] == 10000 ? "  [CORRECT]" : "  [RACE CONDITION]"));
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 5 - VOLATILE
    // =========================================================================

    /** Explains the volatile keyword: visibility guarantee but not atomicity. */
    private static void explainVolatile() {
        printSection("CONCEPT 5 - VOLATILE");

        System.out.println("  THE VISIBILITY PROBLEM");
        System.out.println("    Each CPU core has its own cache. A thread may read a stale");
        System.out.println("    cached value instead of the latest value written by another thread.");
        System.out.println("    Without visibility guarantees, a flag set by one thread may");
        System.out.println("    never be seen by another thread — causing infinite loops.");
        System.out.println();

        System.out.println("  volatile KEYWORD");
        System.out.println("    Marking a field 'volatile' guarantees:");
        System.out.println("      - VISIBILITY: every write is immediately flushed to main memory.");
        System.out.println("        Every read fetches the latest value from main memory.");
        System.out.println("      - ORDERING: writes/reads are not reordered across the volatile access.");
        System.out.println();

        System.out.println("  WHAT volatile DOES NOT DO");
        System.out.println("    volatile does NOT make compound operations atomic.");
        System.out.println("    'volatile int counter; counter++;' is still a race condition");
        System.out.println("    because ++ is three steps (read-add-write).");
        System.out.println("    Use AtomicInteger or synchronized for atomic compound ops.");
        System.out.println();

        System.out.println("  BEST USE CASE: a simple boolean stop-signal flag");
        System.out.println("    private volatile boolean running = true;");
        System.out.println("    // Thread A writes: running = false;");
        System.out.println("    // Thread B reads:  while (running) { ... }");
        System.out.println("    Thread B is guaranteed to see Thread A's write.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 6 - VIRTUAL THREADS (Java 21 Project Loom)
    // =========================================================================

    /** Explains Java 21 virtual threads and how they differ from platform threads. */
    private static void explainVirtualThreads() throws InterruptedException {
        printSection("CONCEPT 6 - VIRTUAL THREADS (Java 21 - Project Loom)");

        System.out.println("  PLATFORM THREADS (traditional)");
        System.out.println("    Each Java thread maps 1:1 to an OS thread.");
        System.out.println("    OS threads are expensive: ~1 MB stack, slow context switch.");
        System.out.println("    Practical limit: a few thousand threads per JVM.");
        System.out.println();

        System.out.println("  VIRTUAL THREADS");
        System.out.println("    Lightweight threads managed by the JVM, not the OS.");
        System.out.println("    Mounted on a small pool of carrier (OS) threads.");
        System.out.println("    When a virtual thread blocks (I/O, sleep), it is UNMOUNTED");
        System.out.println("    from its carrier — the carrier is free to run other virtual threads.");
        System.out.println("    You can create MILLIONS of virtual threads cheaply.");
        System.out.println();

        System.out.println("  CREATION (Java 21)");
        System.out.println("    Thread.ofVirtual().start(() -> { /* task */ });");
        System.out.println("    Thread.ofVirtual().name(\"my-vt\").start(runnable);");
        System.out.println("    Executors.newVirtualThreadPerTaskExecutor();");
        System.out.println();

        System.out.println("  LIVE DEMO - 5 virtual threads:");
        Thread[] vts = new Thread[5];
        for (int i = 0; i < 5; i++) {
            final int id = i;
            vts[i] = Thread.ofVirtual().name("vt-" + id).start(() ->
                    System.out.println("    [" + Thread.currentThread().getName()
                            + "] virtual=" + Thread.currentThread().isVirtual()));
        }
        for (Thread vt : vts) vt.join();
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 7 - THREAD POOLS
    // =========================================================================

    /** Explains ExecutorService and the thread pool patterns from java.util.concurrent. */
    private static void explainThreadPools() throws InterruptedException {
        printSection("CONCEPT 7 - THREAD POOLS (ExecutorService)");

        System.out.println("  WHY THREAD POOLS?");
        System.out.println("    Creating a new Thread for every task is expensive.");
        System.out.println("    A thread pool reuses a fixed set of threads across many tasks,");
        System.out.println("    reducing creation/destruction overhead.");
        System.out.println();

        System.out.println("  ExecutorService (java.util.concurrent)");
        System.out.println("    The standard abstraction for managing a pool of threads.");
        System.out.println("    Key methods:");
        System.out.println("      submit(Runnable)  -> submits a task, returns Future<?>.");
        System.out.println("      submit(Callable)  -> submits a task that returns a value.");
        System.out.println("      shutdown()        -> stops accepting new tasks; waits for running ones.");
        System.out.println("      shutdownNow()     -> attempts to cancel running tasks immediately.");
        System.out.println();

        System.out.println("  COMMON FACTORY METHODS (Executors class)");
        System.out.println("    Executors.newFixedThreadPool(n)    -> n threads, unbounded queue");
        System.out.println("    Executors.newCachedThreadPool()    -> grows/shrinks dynamically");
        System.out.println("    Executors.newSingleThreadExecutor()-> 1 thread, tasks run in order");
        System.out.println("    Executors.newVirtualThreadPerTaskExecutor() -> Java 21, one VT per task");
        System.out.println();

        System.out.println("  LIVE DEMO - fixed thread pool with 3 threads, 6 tasks:");
        ExecutorService pool = Executors.newFixedThreadPool(3);
        for (int i = 1; i <= 6; i++) {
            final int taskId = i;
            pool.submit(() -> System.out.printf("    Task %d executed by %s%n",
                    taskId, Thread.currentThread().getName()));
        }
        pool.shutdown();
        // brief pause so demo output appears before the section footer
        Thread.sleep(200);
        System.out.println();
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
     *
     * @param title the section title to display
     */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int padding = Math.max(0, (SEPARATOR.length() - title.length() - 2) / 2);
        System.out.println(" ".repeat(padding) + " " + title);
        System.out.println(SEPARATOR);
    }
}
