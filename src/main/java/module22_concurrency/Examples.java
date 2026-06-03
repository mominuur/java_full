package module22_concurrency;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Module 22 – Concurrency Examples.
 *
 * <p>Demonstrates six core Java concurrency utilities in a single, self-contained
 * runnable class:
 * <ol>
 *   <li>{@link AtomicInteger} – lock-free, thread-safe counter incremented by 5 threads.</li>
 *   <li>{@link ReentrantLock} – explicit mutual exclusion with guaranteed {@code finally} unlock.</li>
 *   <li>{@link ConcurrentHashMap} – concurrent key/value puts from multiple threads.</li>
 *   <li>{@link CompletableFuture} – async pipeline: {@code supplyAsync → thenApply → join}.</li>
 *   <li>{@link CountDownLatch} – barrier that lets a coordinator wait for N workers to finish.</li>
 *   <li>{@link Semaphore} – throttle that allows at most 2 threads to proceed simultaneously.</li>
 * </ol>
 *
 * <p>All examples use a shared {@link ExecutorService} (fixed thread pool of 5) and print
 * clearly labelled output so each concept is easy to follow.
 *
 * @author  Learning App
 * @version 1.0
 * @since   2026-04-10
 */
public class Examples {

    /** Shared pool reused across all examples to avoid spawning excessive OS threads. */
    private static final ExecutorService POOL = Executors.newFixedThreadPool(5);

    // -------------------------------------------------------------------------
    // Entry point
    // -------------------------------------------------------------------------

    /**
     * Runs every concurrency example in sequence, then shuts the shared pool down.
     *
     * @param args command-line arguments (unused)
     * @throws InterruptedException if the main thread is interrupted while waiting
     */
    public static void main(String[] args) throws InterruptedException {
        atomicIntegerDemo();
        reentrantLockDemo();
        concurrentHashMapDemo();
        completableFutureDemo();
        countDownLatchDemo();
        semaphoreDemo();

        POOL.shutdown();
        boolean finished = POOL.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("\nPool shut down cleanly: " + finished);
    }

    // -------------------------------------------------------------------------
    // 1. AtomicInteger
    // -------------------------------------------------------------------------

    /**
     * Increments a shared {@link AtomicInteger} from 5 concurrent threads.
     *
     * <p>{@code incrementAndGet()} is a single compare-and-swap CPU instruction,
     * so no explicit locking is needed and no increments are lost.
     *
     * @throws InterruptedException if interrupted while awaiting thread completion
     */
    private static void atomicIntegerDemo() throws InterruptedException {
        printHeader("1. AtomicInteger – 5 threads, each increments 4 times");
        AtomicInteger counter = new AtomicInteger(0);
        CountDownLatch done = new CountDownLatch(5);

        for (int t = 1; t <= 5; t++) {
            final int id = t;
            POOL.submit(() -> {
                for (int i = 0; i < 4; i++) {
                    int val = counter.incrementAndGet();
                    System.out.printf("  Thread-%d incremented → %d%n", id, val);
                }
                done.countDown();
            });
        }
        done.await();
        System.out.println("  Final counter value: " + counter.get()); // always 20
    }

    // -------------------------------------------------------------------------
    // 2. ReentrantLock
    // -------------------------------------------------------------------------

    /**
     * Protects a shared mutable integer with a {@link ReentrantLock}.
     *
     * <p>The {@code try-finally} pattern guarantees the lock is released even if
     * the protected block throws an exception, preventing deadlocks.
     *
     * @throws InterruptedException if interrupted while awaiting thread completion
     */
    private static void reentrantLockDemo() throws InterruptedException {
        printHeader("2. ReentrantLock – try-finally unlock guarantee");
        ReentrantLock lock = new ReentrantLock();
        int[] shared = {0};
        CountDownLatch done = new CountDownLatch(5);

        for (int t = 1; t <= 5; t++) {
            final int id = t;
            POOL.submit(() -> {
                lock.lock();
                try {
                    shared[0]++;
                    System.out.printf("  Thread-%d holds lock → shared=%d%n", id, shared[0]);
                } finally {
                    lock.unlock(); // always executes
                }
                done.countDown();
            });
        }
        done.await();
        System.out.println("  Final shared value: " + shared[0]); // always 5
    }

    // -------------------------------------------------------------------------
    // 3. ConcurrentHashMap
    // -------------------------------------------------------------------------

    /**
     * Performs concurrent {@code put} operations on a {@link ConcurrentHashMap}.
     *
     * <p>Unlike a plain {@link java.util.HashMap}, {@code ConcurrentHashMap} uses
     * fine-grained bucket-level locking so multiple threads can write simultaneously
     * without corrupting the internal structure.
     *
     * @throws InterruptedException if interrupted while awaiting thread completion
     */
    private static void concurrentHashMapDemo() throws InterruptedException {
        printHeader("3. ConcurrentHashMap – concurrent puts from 5 threads");
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        CountDownLatch done = new CountDownLatch(5);

        for (int t = 1; t <= 5; t++) {
            final int id = t;
            POOL.submit(() -> {
                map.put("thread-" + id, id * 10);
                System.out.printf("  Thread-%d put → thread-%d=%d%n", id, id, id * 10);
                done.countDown();
            });
        }
        done.await();
        System.out.println("  Map contents: " + map);
    }

    // -------------------------------------------------------------------------
    // 4. CompletableFuture
    // -------------------------------------------------------------------------

    /**
     * Builds an async pipeline: {@code supplyAsync} fetches data, {@code thenApply}
     * transforms it, and {@code join} blocks until the result is ready.
     *
     * <p>No explicit thread management is required; the common fork-join pool handles
     * scheduling automatically.
     */
    private static void completableFutureDemo() {
        printHeader("4. CompletableFuture – supplyAsync → thenApply → join");
        String result = CompletableFuture
                .supplyAsync(() -> {
                    System.out.println("  [async]  Fetching raw data...");
                    return "raw-data";
                })
                .thenApply(data -> {
                    System.out.println("  [apply]  Transforming: " + data);
                    return data.toUpperCase() + "-PROCESSED";
                })
                .join(); // blocks main thread until pipeline completes
        System.out.println("  Pipeline result: " + result);
    }

    // -------------------------------------------------------------------------
    // 5. CountDownLatch
    // -------------------------------------------------------------------------

    /**
     * Uses a {@link CountDownLatch} so the main thread waits until all 5 worker
     * threads have completed their initialisation phase before proceeding.
     *
     * @throws InterruptedException if interrupted while awaiting the latch
     */
    private static void countDownLatchDemo() throws InterruptedException {
        printHeader("5. CountDownLatch – coordinator waits for 5 workers");
        CountDownLatch latch = new CountDownLatch(5);

        for (int t = 1; t <= 5; t++) {
            final int id = t;
            POOL.submit(() -> {
                System.out.printf("  Worker-%d initialised%n", id);
                latch.countDown(); // signal completion
            });
        }
        latch.await(); // blocks until count reaches zero
        System.out.println("  All workers ready – coordinator proceeds.");
    }

    // -------------------------------------------------------------------------
    // 6. Semaphore
    // -------------------------------------------------------------------------

    /**
     * Limits concurrent access to a critical section to at most 2 threads using a
     * {@link Semaphore} initialised with 2 permits.
     *
     * <p>Threads that cannot acquire a permit block in {@code acquire()} until a
     * running thread calls {@code release()}, naturally throttling throughput.
     *
     * @throws InterruptedException if interrupted while awaiting thread completion
     */
    private static void semaphoreDemo() throws InterruptedException {
        printHeader("6. Semaphore – max 2 concurrent threads");
        Semaphore semaphore = new Semaphore(2);
        CountDownLatch done = new CountDownLatch(5);

        for (int t = 1; t <= 5; t++) {
            final int id = t;
            POOL.submit(() -> {
                try {
                    semaphore.acquire();
                    System.out.printf("  Thread-%d acquired permit (active=%d)%n",
                            id, 2 - semaphore.availablePermits());
                    Thread.sleep(100); // simulate work
                    System.out.printf("  Thread-%d releasing permit%n", id);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    semaphore.release();
                    done.countDown();
                }
            });
        }
        done.await();
        System.out.println("  All threads finished. Available permits: " + semaphore.availablePermits());
    }

    // -------------------------------------------------------------------------
    // Utility
    // -------------------------------------------------------------------------

    /**
     * Prints a formatted section header to {@link System#out} to visually separate
     * each example in the console output.
     *
     * @param title the section title to display
     */
    public static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  " + title);
        System.out.println("=".repeat(60));
    }
}
