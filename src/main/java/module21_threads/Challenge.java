package module21_threads;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Module 21 - Threads: Mini Challenge
 *
 * <p>Complete each TODO task below. When you are done, compare your solution
 * against the SOLUTION section commented out at the bottom of this file.</p>
 *
 * <p>Tasks:
 * <ol>
 *   <li>Create 3 threads each printing their name 3 times</li>
 *   <li>Fix a race condition in a shared counter using synchronized</li>
 *   <li>Use ExecutorService to run 5 tasks in parallel</li>
 *   <li>Implement producer-consumer with a shared BlockingQueue</li>
 *   <li>Create 1000 virtual threads each sleeping 10 ms</li>
 * </ol>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   Java 21
 */
public class Challenge {

    public static void main(String[] args) throws InterruptedException {

        // =====================================================================
        // CHALLENGE TASK 1 — Create 3 threads, each printing their name 3 times
        // =====================================================================
        /*
         * Create 3 Thread objects. Give each a unique name (e.g. "Thread-A").
         * Each thread should print its own name 3 times using
         * Thread.currentThread().getName().
         * Start all 3 threads and call join() on each so main waits for them.
         *
         * Expected output (order may vary):
         *   Thread-A: iteration 1
         *   Thread-B: iteration 1
         *   Thread-A: iteration 2
         *   ...
         */

        System.out.println("=== TASK 1: Three named threads ===");

        // TODO 1a: Create Thread-A that prints its name 3 times
        // TODO 1b: Create Thread-B that prints its name 3 times
        // TODO 1c: Create Thread-C that prints its name 3 times
        // TODO 1d: Start all three threads
        // TODO 1e: join() all three threads so main waits for them


        // =====================================================================
        // CHALLENGE TASK 2 — Fix a race condition using synchronized
        // =====================================================================
        /*
         * The counter below is incremented by 4 threads, 500 times each.
         * Without synchronization the result will be less than 2000.
         *
         * Fix the race condition so the final counter value is always 2000.
         * Hint: use a synchronized block with a shared lock object, or make
         * the increment method synchronized.
         */

        System.out.println("\n=== TASK 2: Fix race condition ===");

        int[] counter = {0};
        Object lock = new Object();   // use this as your monitor lock
        Thread[] racers = new Thread[4];

        for (int i = 0; i < 4; i++) {
            racers[i] = new Thread(() -> {
                for (int j = 0; j < 500; j++) {
                    // TODO 2: wrap counter[0]++ in a synchronized block using 'lock'
                    counter[0]++;   // <-- this is the race condition — fix it
                }
            });
            racers[i].start();
        }
        for (Thread t : racers) t.join();
        System.out.println("Counter (expected 2000): " + counter[0]);


        // =====================================================================
        // CHALLENGE TASK 3 — Use ExecutorService to run 5 tasks in parallel
        // =====================================================================
        /*
         * Create a fixed thread pool with 3 threads.
         * Submit 5 tasks to it. Each task should print:
         *   "Task <id> running on <thread-name>"
         * After submitting all tasks, call shutdown() and awaitTermination().
         */

        System.out.println("\n=== TASK 3: ExecutorService with 5 tasks ===");

        // TODO 3a: Create a fixed thread pool with 3 threads
        // TODO 3b: Submit 5 tasks (use a loop), each printing its id and thread name
        // TODO 3c: Call shutdown() then awaitTermination(5, TimeUnit.SECONDS)


        // =====================================================================
        // CHALLENGE TASK 4 — Producer-Consumer with a shared BlockingQueue
        // =====================================================================
        /*
         * Use an ArrayBlockingQueue<Integer> with capacity 5.
         *
         * Producer thread: puts the numbers 1-10 into the queue, then puts -1
         *   as a sentinel value to signal "no more items".
         *
         * Consumer thread: polls from the queue in a loop. When it receives -1,
         *   it stops.
         *
         * Use BlockingQueue.put() and BlockingQueue.take() — they block
         * automatically when the queue is full/empty, so no manual
         * synchronization is needed.
         */

        System.out.println("\n=== TASK 4: Producer-Consumer ===");

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);

        // TODO 4a: Create a producer thread that puts 1-10 then -1 into the queue
        // TODO 4b: Create a consumer thread that takes from the queue until it sees -1
        // TODO 4c: Start both threads and join() them


        // =====================================================================
        // CHALLENGE TASK 5 — Create 1000 virtual threads each sleeping 10 ms
        // =====================================================================
        /*
         * Virtual threads (Java 21) are extremely lightweight.
         * Create 1000 virtual threads using Thread.ofVirtual().start().
         * Each thread should sleep for 10 ms then print a short message.
         * Measure and print the total elapsed time.
         *
         * With platform threads this would require significant OS resources.
         * With virtual threads it completes in roughly 10-20 ms total because
         * they all sleep concurrently on a small pool of carrier threads.
         */

        System.out.println("\n=== TASK 5: 1000 virtual threads ===");

        // TODO 5a: Record start time with System.currentTimeMillis()
        // TODO 5b: Create and start 1000 virtual threads (store them in an array)
        // TODO 5c: join() all 1000 threads
        // TODO 5d: Print elapsed time

    } // end main

} // end Challenge


// =============================================================================
// SOLUTION — Read only after attempting the challenge yourself!
// =============================================================================
//
// package module21_threads;
//
// import java.util.concurrent.ArrayBlockingQueue;
// import java.util.concurrent.BlockingQueue;
// import java.util.concurrent.ExecutorService;
// import java.util.concurrent.Executors;
// import java.util.concurrent.TimeUnit;
//
// public class ChallengeSolution {
//
//     public static void main(String[] args) throws InterruptedException {
//
//         // -----------------------------------------------------------------
//         // TASK 1 — Three named threads, each printing their name 3 times
//         // -----------------------------------------------------------------
//         System.out.println("=== TASK 1: Three named threads ===");
//
//         Thread threadA = new Thread(() -> {
//             for (int i = 1; i <= 3; i++) {
//                 System.out.println(Thread.currentThread().getName() + ": iteration " + i);
//             }
//         }, "Thread-A");
//
//         Thread threadB = new Thread(() -> {
//             for (int i = 1; i <= 3; i++) {
//                 System.out.println(Thread.currentThread().getName() + ": iteration " + i);
//             }
//         }, "Thread-B");
//
//         Thread threadC = new Thread(() -> {
//             for (int i = 1; i <= 3; i++) {
//                 System.out.println(Thread.currentThread().getName() + ": iteration " + i);
//             }
//         }, "Thread-C");
//
//         threadA.start();
//         threadB.start();
//         threadC.start();
//
//         threadA.join();
//         threadB.join();
//         threadC.join();
//
//         // -----------------------------------------------------------------
//         // TASK 2 — Fix race condition with synchronized
//         // -----------------------------------------------------------------
//         System.out.println("\n=== TASK 2: Fix race condition ===");
//
//         int[] counter = {0};
//         Object lock = new Object();
//         Thread[] racers = new Thread[4];
//
//         for (int i = 0; i < 4; i++) {
//             racers[i] = new Thread(() -> {
//                 for (int j = 0; j < 500; j++) {
//                     synchronized (lock) {   // <-- fix: only one thread increments at a time
//                         counter[0]++;
//                     }
//                 }
//             });
//             racers[i].start();
//         }
//         for (Thread t : racers) t.join();
//         System.out.println("Counter (expected 2000): " + counter[0]);
//
//         // -----------------------------------------------------------------
//         // TASK 3 — ExecutorService with 5 tasks
//         // -----------------------------------------------------------------
//         System.out.println("\n=== TASK 3: ExecutorService with 5 tasks ===");
//
//         ExecutorService pool = Executors.newFixedThreadPool(3);
//         for (int i = 1; i <= 5; i++) {
//             final int taskId = i;
//             pool.submit(() -> System.out.printf("Task %d running on %s%n",
//                     taskId, Thread.currentThread().getName()));
//         }
//         pool.shutdown();
//         pool.awaitTermination(5, TimeUnit.SECONDS);
//
//         // -----------------------------------------------------------------
//         // TASK 4 — Producer-Consumer with BlockingQueue
//         // -----------------------------------------------------------------
//         System.out.println("\n=== TASK 4: Producer-Consumer ===");
//
//         BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
//
//         Thread producer = new Thread(() -> {
//             try {
//                 for (int i = 1; i <= 10; i++) {
//                     queue.put(i);
//                     System.out.println("  Produced: " + i);
//                 }
//                 queue.put(-1);   // sentinel: signals consumer to stop
//             } catch (InterruptedException e) {
//                 Thread.currentThread().interrupt();
//             }
//         }, "producer");
//
//         Thread consumer = new Thread(() -> {
//             try {
//                 while (true) {
//                     int value = queue.take();
//                     if (value == -1) break;   // sentinel received — stop
//                     System.out.println("  Consumed: " + value);
//                 }
//             } catch (InterruptedException e) {
//                 Thread.currentThread().interrupt();
//             }
//         }, "consumer");
//
//         producer.start();
//         consumer.start();
//         producer.join();
//         consumer.join();
//
//         // -----------------------------------------------------------------
//         // TASK 5 — 1000 virtual threads each sleeping 10 ms
//         // -----------------------------------------------------------------
//         System.out.println("\n=== TASK 5: 1000 virtual threads ===");
//
//         long start = System.currentTimeMillis();
//         Thread[] virtualThreads = new Thread[1000];
//
//         for (int i = 0; i < 1000; i++) {
//             final int id = i;
//             virtualThreads[i] = Thread.ofVirtual().start(() -> {
//                 try {
//                     Thread.sleep(10);
//                 } catch (InterruptedException e) {
//                     Thread.currentThread().interrupt();
//                 }
//                 // Uncomment to see each thread's output (very verbose):
//                 // System.out.println("  Virtual thread " + id + " done.");
//             });
//         }
//
//         for (Thread vt : virtualThreads) vt.join();
//
//         long elapsed = System.currentTimeMillis() - start;
//         System.out.println("1000 virtual threads completed in " + elapsed + " ms");
//         System.out.println("(All slept 10 ms concurrently — total wall time is ~10-20 ms, not 10,000 ms)");
//     }
// }
