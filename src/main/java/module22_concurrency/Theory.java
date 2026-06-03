package module22_concurrency;

import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Module 22 — Concurrency Utilities: Theory
 *
 * <p>Seven core concurrency concepts from {@code java.util.concurrent}:
 *
 * <ol>
 *   <li>Atomic classes — lock-free thread-safe primitives</li>
 *   <li>Locks — ReentrantLock vs synchronized, tryLock, fairness</li>
 *   <li>Concurrent collections — ConcurrentHashMap, CopyOnWriteArrayList, BlockingQueue</li>
 *   <li>CompletableFuture — async pipelines, thenApply, thenCompose, exceptionally</li>
 *   <li>CountDownLatch — one-shot barrier for thread coordination</li>
 *   <li>Semaphore — controlling concurrent access with permits</li>
 *   <li>Deadlock — what it is and how to avoid it</li>
 * </ol>
 *
 * @since Java 21
 */
public class Theory {

    private static final String SEPARATOR = "=".repeat(60);

    /** Entry point — runs all seven concept explanations in order. */
    public static void main(String[] args) throws Exception {
        printSection("MODULE 22 — CONCURRENCY UTILITIES: THEORY");
        explainAtomicClasses();
        explainLocks();
        explainConcurrentCollections();
        explainCompletableFuture();
        explainCountDownLatch();
        explainSemaphore();
        explainDeadlock();
        printSection("END OF MODULE 22 — THEORY  |  Next: Examples");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 1 — ATOMIC CLASSES
    // java.util.concurrent.atomic provides lock-free, thread-safe operations
    // on single variables using CPU-level Compare-And-Swap (CAS) instructions.
    //   AtomicInteger   — int with atomic get/set/incrementAndGet/compareAndSet
    //   AtomicLong      — same as AtomicInteger but for long values
    //   AtomicReference — wraps any object reference for atomic compare-and-swap
    // CAS loop: read current value, compute new value, swap only if current
    // hasn't changed — retries automatically if another thread raced ahead.
    // Faster than synchronized for simple counters; no blocking, no deadlock risk.
    // -------------------------------------------------------------------------
    private static void explainAtomicClasses() {
        printSection("CONCEPT 1 — ATOMIC CLASSES");
        AtomicInteger ai = new AtomicInteger(0);
        System.out.println("  AtomicInteger start          : " + ai.get());
        System.out.println("  incrementAndGet()            : " + ai.incrementAndGet());
        System.out.println("  addAndGet(9)                 : " + ai.addAndGet(9));
        System.out.println("  compareAndSet(10, 42)        : " + ai.compareAndSet(10, 42) + "  -> " + ai.get());
        System.out.println("  compareAndSet(99, 0) [fails] : " + ai.compareAndSet(99, 0)  + "  -> " + ai.get());

        AtomicLong al = new AtomicLong(1_000_000_000L);
        System.out.println("  AtomicLong getAndAdd(500)    : " + al.getAndAdd(500) + "  -> " + al.get());

        AtomicReference<String> ar = new AtomicReference<>("initial");
        ar.compareAndSet("initial", "updated");
        System.out.println("  AtomicReference after CAS    : " + ar.get());
        System.out.println("  Use case: lock-free counters, flags, lazy init without synchronized.");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 2 — LOCKS (ReentrantLock vs synchronized)
    // synchronized  : implicit, tied to object monitor, no timeout, not fair.
    // ReentrantLock : explicit lock/unlock, supports:
    //   tryLock()              — acquire only if immediately available (non-blocking)
    //   tryLock(time, unit)    — wait up to a timeout before giving up
    //   lockInterruptibly()    — can be interrupted while waiting
    //   new ReentrantLock(true)— fair mode: longest-waiting thread gets lock first
    // ALWAYS unlock in a finally block to prevent lock leaks on exceptions.
    // Reentrant: the same thread can acquire the lock multiple times (depth tracked).
    // -------------------------------------------------------------------------
    private static void explainLocks() {
        printSection("CONCEPT 2 — LOCKS");
        ReentrantLock lock = new ReentrantLock();
        System.out.println("  ReentrantLock created (fair=false by default)");
        lock.lock();
        try {
            System.out.println("  lock.lock() acquired — hold count: " + lock.getHoldCount());
            lock.lock(); // reentrant — same thread can re-acquire
            try {
                System.out.println("  re-acquired (reentrant) — hold count: " + lock.getHoldCount());
            } finally { lock.unlock(); }
        } finally { lock.unlock(); }
        System.out.println("  After unlock — hold count: " + lock.getHoldCount());

        boolean acquired = lock.tryLock();
        System.out.println("  tryLock() when free          : " + acquired);
        if (acquired) lock.unlock();

        ReentrantLock fairLock = new ReentrantLock(true);
        System.out.println("  Fair lock isFair()           : " + fairLock.isFair());
        System.out.println("  Rule: ALWAYS unlock() in a finally block.");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 3 — CONCURRENT COLLECTIONS
    // Standard collections (HashMap, ArrayList) are NOT thread-safe.
    // java.util.concurrent provides drop-in thread-safe alternatives:
    //   ConcurrentHashMap    — fine-grained segment locking; reads are lock-free.
    //                          putIfAbsent, compute, merge are atomic operations.
    //   CopyOnWriteArrayList — every write copies the entire array; reads are free.
    //                          Best for read-heavy, rarely-written lists (e.g. listeners).
    //   BlockingQueue        — producer/consumer handoff; put() blocks when full,
    //                          take() blocks when empty. Implementations:
    //                          ArrayBlockingQueue (bounded), LinkedBlockingQueue (unbounded).
    // -------------------------------------------------------------------------
    private static void explainConcurrentCollections() throws InterruptedException {
        printSection("CONCEPT 3 — CONCURRENT COLLECTIONS");
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        map.put("java", 1);
        map.putIfAbsent("java", 99);          // ignored — key already present
        map.merge("java", 1, Integer::sum);   // atomic increment
        System.out.println("  ConcurrentHashMap after merge: " + map);

        CopyOnWriteArrayList<String> cowList = new CopyOnWriteArrayList<>(List.of("a", "b"));
        cowList.add("c");
        System.out.println("  CopyOnWriteArrayList         : " + cowList);
        System.out.println("  Iterating while adding is safe (snapshot iterator).");

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(3);
        queue.put(1); queue.put(2); queue.put(3);
        System.out.println("  BlockingQueue (cap=3) full   : " + queue);
        System.out.println("  poll()                       : " + queue.poll());
        System.out.println("  offer(99) when not full      : " + queue.offer(99));
    }

    // -------------------------------------------------------------------------
    // CONCEPT 4 — CompletableFuture
    // Represents an async computation that may complete in the future.
    //   supplyAsync(Supplier)     — runs Supplier on ForkJoinPool, returns CF<T>
    //   thenApply(Function)       — transforms result when available (sync chain)
    //   thenCompose(Function)     — chains another CF (flatMap for futures)
    //   thenCombine(CF, BiFunc)   — combines two independent CFs when both done
    //   exceptionally(Function)   — handles exceptions, provides fallback value
    //   join() / get()            — blocks until result is available
    // All *Async variants (thenApplyAsync) run the callback on a thread pool.
    // -------------------------------------------------------------------------
    private static void explainCompletableFuture() {
        printSection("CONCEPT 4 — CompletableFuture");
        System.out.println("  supplyAsync  : runs on ForkJoinPool, returns CompletableFuture<T>");
        System.out.println("  thenApply    : transforms result (like Stream.map) — stays on same thread");
        System.out.println("  thenCompose  : chains another CF (flatMap) — avoids CF<CF<T>>");
        System.out.println("  thenCombine  : merges two independent CFs when both complete");
        System.out.println("  exceptionally: catches exceptions and returns a fallback value");

        String result = CompletableFuture
                .supplyAsync(() -> "Hello")
                .thenApply(s -> s + ", World")
                .thenApply(String::toUpperCase)
                .exceptionally(ex -> "ERROR: " + ex.getMessage())
                .join();
        System.out.println("  Pipeline result              : " + result);

        CompletableFuture<Integer> cf1 = CompletableFuture.supplyAsync(() -> 10);
        CompletableFuture<Integer> cf2 = CompletableFuture.supplyAsync(() -> 20);
        int combined = cf1.thenCombine(cf2, Integer::sum).join();
        System.out.println("  thenCombine(10, 20)          : " + combined);
    }

    // -------------------------------------------------------------------------
    // CONCEPT 5 — CountDownLatch
    // A one-shot synchronisation barrier initialised with a count N.
    //   countDown() — decrements the count by 1 (called by worker threads)
    //   await()     — blocks the calling thread until count reaches zero
    //   await(time, unit) — timed variant; returns false on timeout
    // Once count reaches zero it stays zero — the latch cannot be reset.
    // Use case: wait for N services to start, wait for N tasks to finish.
    // For a reusable barrier, use CyclicBarrier instead.
    // -------------------------------------------------------------------------
    private static void explainCountDownLatch() throws InterruptedException {
        printSection("CONCEPT 5 — CountDownLatch");
        System.out.println("  CountDownLatch(N): main thread awaits N worker countDowns.");
        System.out.println("  countDown() — called by each worker when its task is done.");
        System.out.println("  await()     — blocks until count == 0.");
        System.out.println("  One-shot: cannot be reset. Use CyclicBarrier for reuse.");

        CountDownLatch latch = new CountDownLatch(3);
        for (int i = 1; i <= 3; i++) {
            final int id = i;
            new Thread(() -> {
                System.out.println("    Worker-" + id + " done, counting down.");
                latch.countDown();
            }).start();
        }
        latch.await();
        System.out.println("  All workers finished — latch count: " + latch.getCount());
    }

    // -------------------------------------------------------------------------
    // CONCEPT 6 — Semaphore
    // Controls access to a shared resource by maintaining a set of permits.
    //   new Semaphore(N)     — N permits available (N threads may proceed)
    //   acquire()            — blocks until a permit is available, then takes one
    //   acquire(n)           — acquires n permits at once
    //   release()            — returns one permit (always in finally block)
    //   tryAcquire()         — non-blocking; returns false if no permit available
    //   tryAcquire(t, unit)  — timed variant
    // Use case: connection pools, rate limiting, bounded resource access.
    // A Semaphore(1) behaves like a mutex but is NOT reentrant.
    // -------------------------------------------------------------------------
    private static void explainSemaphore() throws InterruptedException {
        printSection("CONCEPT 6 — Semaphore");
        System.out.println("  Semaphore(N): at most N threads may hold a permit simultaneously.");
        System.out.println("  acquire() — blocks if no permits; release() — returns permit.");
        System.out.println("  tryAcquire() — non-blocking; returns false immediately if none free.");
        System.out.println("  Use case: DB connection pool, rate limiter, bounded resource.");

        Semaphore sem = new Semaphore(2);
        System.out.println("  Available permits            : " + sem.availablePermits());
        sem.acquire();
        System.out.println("  After acquire()              : " + sem.availablePermits());
        boolean got = sem.tryAcquire(100, TimeUnit.MILLISECONDS);
        System.out.println("  tryAcquire(100ms) success    : " + got + "  permits left: " + sem.availablePermits());
        sem.release(2);
        System.out.println("  After release(2)             : " + sem.availablePermits());
    }

    // -------------------------------------------------------------------------
    // CONCEPT 7 — DEADLOCK
    // Deadlock: two or more threads each hold a lock the other needs,
    // so all are blocked forever — no thread can make progress.
    //
    // Classic scenario:
    //   Thread A holds Lock-1, waits for Lock-2.
    //   Thread B holds Lock-2, waits for Lock-1.  -> circular wait -> deadlock.
    //
    // Four necessary conditions (Coffman): mutual exclusion, hold-and-wait,
    // no preemption, circular wait. Break ANY one to prevent deadlock.
    //
    // Prevention strategies:
    //   1. Lock ordering  — always acquire locks in the same global order.
    //   2. tryLock()      — use a timeout; back off and retry if lock unavailable.
    //   3. Single lock    — restructure so only one lock is needed.
    //   4. Higher-level   — use ConcurrentHashMap, atomic classes, or actors.
    // -------------------------------------------------------------------------
    private static void explainDeadlock() {
        printSection("CONCEPT 7 — DEADLOCK");
        System.out.println("  Deadlock: Thread A holds Lock-1, waits for Lock-2.");
        System.out.println("            Thread B holds Lock-2, waits for Lock-1.");
        System.out.println("            -> circular wait -> both blocked forever.");
        System.out.println();
        System.out.println("  Four necessary conditions (Coffman):");
        System.out.println("    1. Mutual exclusion  — resource held exclusively");
        System.out.println("    2. Hold-and-wait     — holding one lock while waiting for another");
        System.out.println("    3. No preemption     — locks cannot be forcibly taken");
        System.out.println("    4. Circular wait     — cycle in the wait-for graph");
        System.out.println();
        System.out.println("  Prevention strategies:");
        System.out.println("    - Lock ordering  : always acquire locks in the same global order.");
        System.out.println("    - tryLock()      : timeout + back-off avoids indefinite waiting.");
        System.out.println("    - Reduce scope   : restructure to need only one lock at a time.");
        System.out.println("    - Higher-level   : prefer ConcurrentHashMap, atomics, or actors.");
    }

    // -------------------------------------------------------------------------
    // UTILITY
    // -------------------------------------------------------------------------

    /** Prints a centred section header surrounded by separator lines. */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int pad = Math.max(0, (SEPARATOR.length() - title.length()) / 2);
        System.out.println(" ".repeat(pad) + title);
        System.out.println(SEPARATOR);
    }
}
