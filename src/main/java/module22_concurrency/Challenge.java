package module22_concurrency;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Module 22 — Concurrency Utilities: Challenge
 *
 * <p>Five skeleton tasks to implement using {@code java.util.concurrent}:
 *
 * <ol>
 *   <li>{@link #threadSafeCounter}   — thread-safe counter using AtomicInteger</li>
 *   <li>{@link #parallelFetch}       — CompletableFuture parallel fetch and combine</li>
 *   <li>{@link #rateLimiter}         — rate limiter using Semaphore</li>
 *   <li>{@link #wordFrequency}       — ConcurrentHashMap word frequency from threads</li>
 *   <li>{@link #demonstrateDeadlock} — demonstrate and fix a deadlock</li>
 * </ol>
 *
 * <p>Scroll to {@link ConcurrencySolution} at the bottom for the full reference solution.
 *
 * @since Java 21
 */
public class Challenge {

    // =========================================================================
    // TASK 1 — Thread-safe counter using AtomicInteger
    // =========================================================================

    /**
     * Increments a shared counter from {@code threadCount} threads,
     * each calling increment {@code incrementsPerThread} times.
     *
     * <p>Return the final counter value after all threads finish.
     * Expected: {@code threadCount * incrementsPerThread}.
     *
     * <p>Hint: create an {@link AtomicInteger}, start threads that call
     * {@code incrementAndGet()}, join all threads, return {@code get()}.
     *
     * @param threadCount        number of concurrent threads
     * @param incrementsPerThread increments each thread performs
     * @return final counter value
     */
    public static int threadSafeCounter(int threadCount, int incrementsPerThread)
            throws InterruptedException {
        // TODO: implement using AtomicInteger
        return 0;
    }

    // =========================================================================
    // TASK 2 — Parallel fetch with CompletableFuture
    // =========================================================================

    /**
     * Simulates fetching two values in parallel using {@link CompletableFuture},
     * then combines them by addition.
     *
     * <p>Both suppliers should run concurrently (use {@code supplyAsync}).
     * Combine with {@code thenCombine}. Return the sum via {@code join()}.
     *
     * <p>Hint: {@code CompletableFuture.supplyAsync(supplier1).thenCombine(
     * CompletableFuture.supplyAsync(supplier2), Integer::sum).join()}.
     *
     * @param value1 first value to "fetch" (simulate with a supplier returning this)
     * @param value2 second value to "fetch"
     * @return sum of both fetched values
     */
    public static int parallelFetch(int value1, int value2) {
        // TODO: implement using CompletableFuture.supplyAsync + thenCombine
        return 0;
    }

    // =========================================================================
    // TASK 3 — Rate limiter using Semaphore
    // =========================================================================

    /**
     * Runs {@code taskCount} tasks but limits concurrency to {@code maxConcurrent}
     * using a {@link Semaphore}.
     *
     * <p>Each task acquires a permit, records its thread name in {@code results},
     * then releases the permit. Return the number of completed tasks.
     *
     * <p>Hint: create {@code Semaphore(maxConcurrent)}, start threads that call
     * {@code acquire()} before work and {@code release()} in finally.
     *
     * @param taskCount      total number of tasks to run
     * @param maxConcurrent  maximum tasks allowed to run simultaneously
     * @param results        list to record each task's thread name (use {@code add})
     * @return number of tasks that completed
     */
    public static int rateLimiter(int taskCount, int maxConcurrent, List<String> results)
            throws InterruptedException {
        // TODO: implement using Semaphore
        return 0;
    }

    // =========================================================================
    // TASK 4 — Word frequency using ConcurrentHashMap
    // =========================================================================

    /**
     * Counts word frequencies from a list of sentences using multiple threads.
     * Each sentence is processed by a separate thread.
     *
     * <p>Split each sentence on whitespace, then use {@code ConcurrentHashMap.merge}
     * to atomically increment each word's count.
     *
     * <p>Hint: {@code map.merge(word, 1, Integer::sum)} is atomic on ConcurrentHashMap.
     *
     * @param sentences list of sentences to process (one thread per sentence)
     * @return map of word to frequency count
     */
    public static Map<String, Integer> wordFrequency(List<String> sentences)
            throws InterruptedException {
        // TODO: implement using ConcurrentHashMap + threads
        return Map.of();
    }

    // =========================================================================
    // TASK 5 — Demonstrate and fix a deadlock
    // =========================================================================

    /**
     * Demonstrates a deadlock scenario and then shows the fixed version.
     *
     * <p>DEADLOCK: Thread A locks {@code lockA} then tries {@code lockB}.
     *             Thread B locks {@code lockB} then tries {@code lockA}.
     *             -> circular wait -> deadlock.
     *
     * <p>FIX: Always acquire locks in the same global order (lockA before lockB).
     *
     * <p>Hint: In the fixed version, both threads acquire lockA first, then lockB.
     * Use {@code tryLock(timeout)} as an alternative fix strategy.
     *
     * @return {@code true} if the fixed version completes without deadlock
     */
    public static boolean demonstrateDeadlock() throws InterruptedException {
        // TODO: implement deadlock scenario (comment it out) and fixed version
        return false;
    }

    // =========================================================================
    // MAIN — run to verify your implementations
    // =========================================================================

    /**
     * Runs all five tasks and prints PASS / FAIL for each.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) throws Exception {
        String bar = "=".repeat(60);
        System.out.println(bar);
        System.out.println("  MODULE 22 — CONCURRENCY CHALLENGE");
        System.out.println(bar);

        // Task 1
        System.out.println("\n  TASK 1 — threadSafeCounter");
        int t1 = threadSafeCounter(10, 1_000);
        System.out.println("  Expected : 10000");
        System.out.println("  Yours    : " + t1);
        System.out.println("  " + (t1 == 10_000 ? "PASS" : "FAIL — implement threadSafeCounter()"));

        // Task 2
        System.out.println("\n  TASK 2 — parallelFetch");
        int t2 = parallelFetch(300, 700);
        System.out.println("  Expected : 1000");
        System.out.println("  Yours    : " + t2);
        System.out.println("  " + (t2 == 1000 ? "PASS" : "FAIL — implement parallelFetch()"));

        // Task 3
        System.out.println("\n  TASK 3 — rateLimiter");
        List<String> t3results = new java.util.concurrent.CopyOnWriteArrayList<>();
        int t3 = rateLimiter(8, 2, t3results);
        System.out.println("  Expected : 8 tasks completed");
        System.out.println("  Yours    : " + t3 + " tasks, threads: " + t3results.size());
        System.out.println("  " + (t3 == 8 && t3results.size() == 8 ? "PASS" : "FAIL — implement rateLimiter()"));

        // Task 4
        System.out.println("\n  TASK 4 — wordFrequency");
        List<String> sentences = List.of("java is great", "java is fast", "concurrency is hard");
        Map<String, Integer> t4 = wordFrequency(sentences);
        System.out.println("  Input    : " + sentences);
        System.out.println("  Yours    : " + t4);
        boolean t4ok = Integer.valueOf(3).equals(t4.get("java"))
                && Integer.valueOf(3).equals(t4.get("is"))
                && Integer.valueOf(1).equals(t4.get("hard"));
        System.out.println("  " + (t4ok ? "PASS" : "FAIL — implement wordFrequency()"));

        // Task 5
        System.out.println("\n  TASK 5 — demonstrateDeadlock");
        boolean t5 = demonstrateDeadlock();
        System.out.println("  Expected : true (fixed version completes)");
        System.out.println("  Yours    : " + t5);
        System.out.println("  " + (t5 ? "PASS" : "FAIL — implement demonstrateDeadlock()"));

        System.out.println("\n" + bar);
        System.out.println("  Scroll down to ConcurrencySolution for the full solution.");
        System.out.println(bar);
    }
}

// =============================================================================
// SOLUTION — attempt the challenge before reading this section
// =============================================================================

/**
 * Reference solutions for the Module 22 Concurrency challenge.
 *
 * <p>Each method includes a step-by-step explanation.
 * To run the solutions directly, execute {@link ConcurrencySolution#main}.
 */
class ConcurrencySolution {

    // -------------------------------------------------------------------------
    // TASK 1 — threadSafeCounter
    // AtomicInteger.incrementAndGet() is a single atomic CAS operation —
    // no synchronized block needed. All threads share one AtomicInteger.
    // join() ensures main thread waits for every worker to finish.
    // -------------------------------------------------------------------------
    public static int threadSafeCounter(int threadCount, int incrementsPerThread)
            throws InterruptedException {
        AtomicInteger counter = new AtomicInteger(0);
        Thread[] threads = new Thread[threadCount];
        for (int i = 0; i < threadCount; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < incrementsPerThread; j++) counter.incrementAndGet();
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        return counter.get();
    }

    // -------------------------------------------------------------------------
    // TASK 2 — parallelFetch
    // supplyAsync() submits each supplier to the ForkJoinPool immediately —
    // both run in parallel. thenCombine() merges results when BOTH are done.
    // join() blocks the calling thread until the combined result is ready.
    // -------------------------------------------------------------------------
    public static int parallelFetch(int value1, int value2) {
        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(() -> {
            sleep(30); return value1;
        });
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(() -> {
            sleep(20); return value2;
        });
        return f1.thenCombine(f2, Integer::sum).join();
    }

    // -------------------------------------------------------------------------
    // TASK 3 — rateLimiter
    // Semaphore(maxConcurrent) allows at most maxConcurrent threads to hold
    // a permit simultaneously. acquire() blocks if all permits are taken.
    // release() in finally guarantees the permit is always returned.
    // CountDownLatch waits for all tasks to finish before returning.
    // -------------------------------------------------------------------------
    public static int rateLimiter(int taskCount, int maxConcurrent, List<String> results)
            throws InterruptedException {
        Semaphore semaphore = new Semaphore(maxConcurrent);
        CountDownLatch done = new CountDownLatch(taskCount);
        AtomicInteger completed = new AtomicInteger(0);

        for (int i = 0; i < taskCount; i++) {
            new Thread(() -> {
                try {
                    semaphore.acquire();
                    results.add(Thread.currentThread().getName());
                    sleep(20);
                    completed.incrementAndGet();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    semaphore.release();
                    done.countDown();
                }
            }).start();
        }
        done.await();
        return completed.get();
    }

    // -------------------------------------------------------------------------
    // TASK 4 — wordFrequency
    // ConcurrentHashMap.merge(key, 1, Integer::sum) is atomic — it reads the
    // current value, adds 1, and writes back in a single CAS operation.
    // No external lock is needed. One thread per sentence; join all threads.
    // -------------------------------------------------------------------------
    public static Map<String, Integer> wordFrequency(List<String> sentences)
            throws InterruptedException {
        ConcurrentHashMap<String, Integer> freq = new ConcurrentHashMap<>();
        Thread[] threads = new Thread[sentences.size()];
        for (int i = 0; i < sentences.size(); i++) {
            final String sentence = sentences.get(i);
            threads[i] = new Thread(() -> {
                for (String word : sentence.split("\\s+")) {
                    freq.merge(word, 1, Integer::sum);
                }
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
        return freq;
    }

    // -------------------------------------------------------------------------
    // TASK 5 — demonstrateDeadlock
    //
    // DEADLOCK (commented out — would hang the JVM):
    //   Thread A: lock(lockA) -> lock(lockB)
    //   Thread B: lock(lockB) -> lock(lockA)  <- circular wait
    //
    // FIX — Lock ordering: both threads always acquire lockA FIRST, then lockB.
    // This breaks the circular-wait condition (Coffman condition #4).
    // Alternative fix: use tryLock(timeout) and back off on failure.
    // -------------------------------------------------------------------------
    public static boolean demonstrateDeadlock() throws InterruptedException {
        ReentrantLock lockA = new ReentrantLock();
        ReentrantLock lockB = new ReentrantLock();

        /*
         * DEADLOCK SCENARIO (do NOT uncomment — will hang):
         *
         * Thread threadA = new Thread(() -> {
         *     lockA.lock();
         *     try { sleep(50); lockB.lock(); try { } finally { lockB.unlock(); } }
         *     finally { lockA.unlock(); }
         * });
         * Thread threadB = new Thread(() -> {
         *     lockB.lock();
         *     try { sleep(50); lockA.lock(); try { } finally { lockA.unlock(); } }
         *     finally { lockB.unlock(); }
         * });
         * threadA.start(); threadB.start();
         * threadA.join(); threadB.join(); // <- hangs forever
         */

        // FIXED VERSION — consistent lock ordering (lockA always before lockB)
        AtomicInteger workDone = new AtomicInteger(0);
        CountDownLatch latch = new CountDownLatch(2);

        Runnable fixedTask = () -> {
            lockA.lock(); // both threads acquire lockA first
            try {
                sleep(10);
                lockB.lock(); // then lockB — no circular wait possible
                try {
                    workDone.incrementAndGet();
                } finally {
                    lockB.unlock();
                }
            } finally {
                lockA.unlock();
                latch.countDown();
            }
        };

        new Thread(fixedTask).start();
        new Thread(fixedTask).start();
        boolean finished = latch.await(2, java.util.concurrent.TimeUnit.SECONDS);
        System.out.println("  Fixed version work done      : " + workDone.get() + " (no deadlock)");
        return finished && workDone.get() == 2;
    }

    /** Sleeps without checked exception boilerplate. */
    private static void sleep(long millis) {
        try { Thread.sleep(millis); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    /** Runs all five solution methods with the same test data as {@link Challenge#main}. */
    public static void main(String[] args) throws Exception {
        String bar = "=".repeat(60);
        System.out.println(bar);
        System.out.println("  MODULE 22 — CONCURRENCY CHALLENGE SOLUTION");
        System.out.println(bar);

        System.out.println("\n  Task 1 — threadSafeCounter(10, 1000)  : " + threadSafeCounter(10, 1_000));
        System.out.println("  Task 2 — parallelFetch(300, 700)       : " + parallelFetch(300, 700));

        List<String> t3r = new java.util.concurrent.CopyOnWriteArrayList<>();
        System.out.println("  Task 3 — rateLimiter(8, 2)             : " + rateLimiter(8, 2, t3r) + " tasks");

        Map<String, Integer> t4 = wordFrequency(List.of("java is great", "java is fast", "concurrency is hard"));
        System.out.println("  Task 4 — wordFrequency                 : " + t4);

        System.out.println("  Task 5 — demonstrateDeadlock           : " + demonstrateDeadlock());
        System.out.println("\n" + bar);
    }
}
