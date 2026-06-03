package module21_threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/**
 * Module 21 - Threads: Practical Examples
 *
 * <p>Each section is self-contained and prints labeled output so you can
 * correlate the source code with what you see on the console.</p>
 *
 * <p>Topics demonstrated:
 * <ul>
 *   <li>Creating a thread via Runnable lambda</li>
 *   <li>Thread.sleep and join()</li>
 *   <li>Synchronized counter (race condition fixed)</li>
 *   <li>Volatile flag as a stop signal</li>
 *   <li>Virtual thread with Thread.ofVirtual().start()</li>
 *   <li>ExecutorService with submit and shutdown</li>
 * </ul>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   Java 21
 */
public class Examples {

    // -------------------------------------------------------------------------
    // Shared state used across examples
    // -------------------------------------------------------------------------

    /** Synchronized counter — access always guarded by 'this' lock. */
    private int syncCounter = 0;

    /** Volatile flag — written by one thread, read by another. */
    private volatile boolean running = true;

    // -------------------------------------------------------------------------
    // Entry point
    // -------------------------------------------------------------------------

    /**
     * Runs every demonstration in order.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) throws InterruptedException {
        Examples ex = new Examples();
        ex.showRunnableLambdaThread();
        ex.showSleepAndJoin();
        ex.showSynchronizedCounter();
        ex.showVolatileStopFlag();
        ex.showVirtualThread();
        ex.showExecutorService();
    }

    // =========================================================================
    // Example 1 — Runnable lambda thread
    // =========================================================================

    /**
     * Creates and starts a thread using a Runnable expressed as a lambda.
     * Runnable is a @FunctionalInterface with a single abstract method run(),
     * so any lambda that takes no arguments and returns void satisfies it.
     */
    private void showRunnableLambdaThread() throws InterruptedException {
        printHeader("1. RUNNABLE LAMBDA THREAD");

        // The lambda () -> { ... } implements Runnable.run()
        Thread thread = new Thread(() -> {
            System.out.println("  [" + Thread.currentThread().getName() + "] Hello from a lambda thread!");
            System.out.println("  [" + Thread.currentThread().getName() + "] isVirtual = "
                    + Thread.currentThread().isVirtual());
        });

        thread.setName("lambda-thread");
        System.out.println("  State before start(): " + thread.getState());
        thread.start();
        thread.join();   // wait for the thread to finish before continuing
        System.out.println("  State after  join() : " + thread.getState());
    }

    // =========================================================================
    // Example 2 — Thread.sleep and join()
    // =========================================================================

    /**
     * Demonstrates Thread.sleep (pause execution) and join() (wait for another
     * thread to finish). Both methods throw InterruptedException, which must
     * always be handled — either caught or declared in the method signature.
     */
    private void showSleepAndJoin() throws InterruptedException {
        printHeader("2. Thread.sleep AND join()");

        Thread worker = new Thread(() -> {
            System.out.println("  [worker] Starting a 300 ms task...");
            try {
                Thread.sleep(300);   // pause this thread for 300 milliseconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();   // restore interrupted status
                System.out.println("  [worker] Interrupted!");
                return;
            }
            System.out.println("  [worker] Task complete.");
        });

        long start = System.currentTimeMillis();
        worker.start();
        System.out.println("  [main] Worker started. Calling join() to wait...");
        worker.join();   // main thread blocks here until worker finishes
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("  [main] Worker finished. Elapsed: " + elapsed + " ms");
    }

    // =========================================================================
    // Example 3 — Synchronized counter (race condition fixed)
    // =========================================================================

    /**
     * Shows how the synchronized keyword prevents a race condition on a shared
     * counter. Without synchronization, 5 threads each doing 1000 increments
     * would produce a result less than 5000 due to lost updates.
     */
    private void showSynchronizedCounter() throws InterruptedException {
        printHeader("3. SYNCHRONIZED COUNTER (RACE CONDITION FIXED)");

        syncCounter = 0;
        Thread[] threads = new Thread[5];

        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    increment();   // synchronized method — only one thread at a time
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) t.join();

        System.out.println("  5 threads x 1000 increments each");
        System.out.println("  Expected : 5000");
        System.out.println("  Actual   : " + syncCounter
                + (syncCounter == 5000 ? "  [CORRECT - no race condition]" : "  [BUG]"));
    }

    /** Synchronized instance method — uses 'this' as the monitor lock. */
    private synchronized void increment() {
        syncCounter++;
    }

    // =========================================================================
    // Example 4 — Volatile flag as a stop signal
    // =========================================================================

    /**
     * Uses a volatile boolean to signal a worker thread to stop.
     * Without volatile, the JVM may cache the flag value in a CPU register
     * and the worker thread would never see the update from the main thread.
     */
    private void showVolatileStopFlag() throws InterruptedException {
        printHeader("4. VOLATILE FLAG AS STOP SIGNAL");

        running = true;
        int[] iterations = {0};

        Thread worker = new Thread(() -> {
            System.out.println("  [worker] Running. Waiting for stop signal...");
            while (running) {          // reads fresh value from main memory every iteration
                iterations[0]++;
                Thread.onSpinWait();   // hint to the CPU that this is a spin-wait loop
            }
            System.out.println("  [worker] Stop signal received. Iterations: " + iterations[0]);
        });

        worker.start();
        Thread.sleep(50);          // let the worker spin for 50 ms
        running = false;           // volatile write — immediately visible to the worker thread
        System.out.println("  [main] Set running = false");
        worker.join();
        System.out.println("  [main] Worker stopped cleanly.");
    }

    // =========================================================================
    // Example 5 — Virtual thread (Java 21)
    // =========================================================================

    /**
     * Creates a virtual thread using Thread.ofVirtual().start().
     * Virtual threads are managed by the JVM, not the OS, and are extremely
     * cheap — you can create millions of them without exhausting system resources.
     */
    private void showVirtualThread() throws InterruptedException {
        printHeader("5. VIRTUAL THREAD (Java 21 - Thread.ofVirtual())");

        Thread vt = Thread.ofVirtual()
                .name("my-virtual-thread")
                .start(() -> {
                    System.out.println("  [" + Thread.currentThread().getName() + "]"
                            + " isVirtual = " + Thread.currentThread().isVirtual());
                    try {
                        Thread.sleep(100);   // virtual thread unmounts from carrier during sleep
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    System.out.println("  [" + Thread.currentThread().getName() + "] Woke up after sleep.");
                });

        System.out.println("  Virtual thread state after start(): " + vt.getState());
        vt.join();
        System.out.println("  Virtual thread state after join() : " + vt.getState());
    }

    // =========================================================================
    // Example 6 — ExecutorService with submit and shutdown
    // =========================================================================

    /**
     * Demonstrates submitting tasks to a fixed thread pool and shutting it down
     * gracefully. submit() returns a Future that can be used to retrieve results
     * or check for exceptions after the task completes.
     */
    private void showExecutorService() throws InterruptedException {
        printHeader("6. ExecutorService WITH submit() AND shutdown()");

        ExecutorService pool = Executors.newFixedThreadPool(3);
        System.out.println("  Pool created with 3 threads. Submitting 4 tasks...");

        Future<?>[] futures = new Future[4];
        for (int i = 1; i <= 4; i++) {
            final int taskId = i;
            futures[i - 1] = pool.submit(() -> {
                System.out.printf("  [%s] Executing task %d%n",
                        Thread.currentThread().getName(), taskId);
                try { Thread.sleep(80); } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.printf("  [%s] Task %d done%n",
                        Thread.currentThread().getName(), taskId);
            });
        }

        // shutdown() stops accepting new tasks but lets submitted tasks finish
        pool.shutdown();
        System.out.println("  shutdown() called — no new tasks accepted.");

        // awaitTermination blocks until all tasks finish or timeout expires
        boolean finished = pool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("  All tasks finished: " + finished);
    }

    // =========================================================================
    // Utility
    // =========================================================================

    /**
     * Prints a formatted section header to visually separate console output.
     *
     * @param title the section title to display
     */
    private static void printHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(65));
        System.out.println("  " + title);
        System.out.println("=".repeat(65));
    }
}
