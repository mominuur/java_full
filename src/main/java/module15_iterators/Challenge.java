package module15_iterators;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/**
 * Module 15 — Iterators: Challenge
 *
 * <p>Five hands-on tasks that cover the core iterator concepts taught in this module.
 * Complete every {@code TODO}, run {@code main}, and verify the expected output.
 * Once you are satisfied, compare your work against the fully-commented
 * {@code SOLUTION} block at the very bottom of this file.</p>
 *
 * <h2>Task overview</h2>
 * <ol>
 *   <li><b>NumberRange15</b> — implement a custom {@code Iterable<Integer>} that
 *       yields a closed integer range {@code [start, end]}.</li>
 *   <li><b>ListIterator in-place replacement</b> — use {@code ListIterator.set()}
 *       to replace every negative number with its absolute value.</li>
 *   <li><b>Safe removal</b> — remove all even numbers from an {@code ArrayList}
 *       using {@code Iterator.remove()} (no {@code removeIf}, no streams).</li>
 *   <li><b>SimpleStack15&lt;T&gt;</b> — implement a generic LIFO stack with
 *       {@code push}, {@code pop}, {@code peek}, and a top-first {@code Iterator}.</li>
 *   <li><b>Fail-fast demo &amp; fix</b> — trigger a
 *       {@code ConcurrentModificationException}, then fix it with
 *       {@code iterator.remove()}.</li>
 * </ol>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   Java 21
 */
public class Challenge {

    // =========================================================================
    // main — test harness
    // =========================================================================

    /**
     * Entry point. Uncomment each TODO block as you complete the corresponding
     * skeleton class or in-line task.
     *
     * @param args unused
     */
    public static void main(String[] args) {

        // =====================================================================
        // TASK 1 — NumberRange15 implements Iterable<Integer>
        // =====================================================================
        /*
         * Complete the NumberRange15 class defined below.
         *
         * Requirements:
         *   - Constructor: NumberRange15(int start, int end)
         *   - Implements Iterable<Integer>
         *   - iterator() returns integers from start to end INCLUSIVE
         *   - next() must throw NoSuchElementException when exhausted
         *   - The same NumberRange15 can be iterated multiple times
         *     (each call to iterator() must return a fresh cursor)
         *
         * Expected output:
         *   Task 1 — NumberRange15(3,7): 3 4 5 6 7
         *   Task 1 — sum of NumberRange15(1,10) = 55  (expected 55)
         */

        // TODO 1: complete NumberRange15 below, then uncomment these lines:
        // NumberRange15 range = new NumberRange15(3, 7);
        // System.out.print("Task 1 — NumberRange15(3,7): ");
        // for (int n : range) System.out.print(n + " ");
        // System.out.println();
        // int sum = 0;
        // for (int n : new NumberRange15(1, 10)) sum += n;
        // System.out.println("Task 1 — sum of NumberRange15(1,10) = " + sum + "  (expected 55)");


        // =====================================================================
        // TASK 2 — ListIterator: replace negatives with Math.abs in-place
        // =====================================================================
        /*
         * Given the list below, use a ListIterator to walk the list and replace
         * every negative number with its absolute value using lit.set().
         *
         * Requirements:
         *   - Obtain the iterator with listIterator() — do NOT create a new list
         *   - Call lit.set(Math.abs(value)) to replace in-place
         *   - Do NOT use removeIf, replaceAll, Collections.sort, or streams
         *
         * Expected result: [3, 5, 1, 8, 2, 7]
         */

        List<Integer> mixed = new ArrayList<>(List.of(3, -5, 1, -8, 2, -7));
        System.out.println("Task 2 — before: " + mixed);

        // TODO 2: use a ListIterator to replace negatives with Math.abs in-place
        // ListIterator<Integer> lit = mixed.listIterator();
        // while (lit.hasNext()) {
        //     int val = lit.next();
        //     if (val < 0) lit.set(Math.abs(val));
        // }

        System.out.println("Task 2 — after:  " + mixed + "  (expected [3, 5, 1, 8, 2, 7])");


        // =====================================================================
        // TASK 3 — Safe removal: remove all even numbers using an iterator
        // =====================================================================
        /*
         * Remove every even number from the list below using an explicit Iterator.
         *
         * Requirements:
         *   - Obtain the iterator with iterator()
         *   - Call it.remove() immediately after it.next() returns an even number
         *   - Do NOT use removeIf, streams, or a separate collection
         *   - The original list must be modified in-place
         *
         * Key insight: it.remove() keeps the iterator's internal modCount snapshot
         * in sync with the list, so no ConcurrentModificationException is thrown.
         *
         * Expected result: [1, 3, 5, 7, 9]
         */

        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        System.out.println("Task 3 — before: " + nums);

        // TODO 3: use an iterator to remove all even numbers
        // Iterator<Integer> it = nums.iterator();
        // while (it.hasNext()) {
        //     if (it.next() % 2 == 0) it.remove();
        // }

        System.out.println("Task 3 — after:  " + nums + "  (expected [1, 3, 5, 7, 9])");


        // =====================================================================
        // TASK 4 — SimpleStack15<T> with a custom Iterator<T>
        // =====================================================================
        /*
         * Complete the SimpleStack15<T> skeleton class defined below.
         *
         * Requirements:
         *   - push(T item)  — add item to the top of the stack
         *   - pop()         — remove and return the top element;
         *                     throw NoSuchElementException if empty
         *   - peek()        — return the top element without removing it;
         *                     throw NoSuchElementException if empty
         *   - isEmpty()     — return true if the stack contains no elements
         *   - iterator()    — return elements top-first (LIFO order)
         *
         * Hint: back the stack with an ArrayList where the last element is the top.
         *       The iterator starts its index at elements.size()-1 and decrements.
         *
         * Expected output:
         *   Task 4 — stack top-first: third second first
         *   Task 4 — pop():  third  (expected third)
         *   Task 4 — peek(): second (expected second)
         */

        // TODO 4: complete SimpleStack15 below, then uncomment these lines:
        // SimpleStack15<String> stack = new SimpleStack15<>();
        // stack.push("first");
        // stack.push("second");
        // stack.push("third");
        // System.out.print("Task 4 — stack top-first: ");
        // for (String s : stack) System.out.print(s + " ");
        // System.out.println();
        // System.out.println("Task 4 — pop():  " + stack.pop()  + "  (expected third)");
        // System.out.println("Task 4 — peek(): " + stack.peek() + "  (expected second)");


        // =====================================================================
        // TASK 5 — Fail-fast: demonstrate CME, then fix with iterator.remove()
        // =====================================================================
        /*
         * Part A — trigger a ConcurrentModificationException:
         *   Iterate a copy of 'fruits' with a for-each loop and call
         *   list.remove(element) inside the loop body.
         *   Wrap the loop in try/catch and print the exception class name.
         *
         *   Why it fails: the for-each loop uses an internal iterator whose
         *   modCount snapshot goes out of sync the moment list.remove() is called.
         *
         * Part B — fix it:
         *   Iterate 'fruits' with an explicit iterator and call it.remove()
         *   instead of list.remove(). No exception should be thrown.
         *
         * Target: remove all strings that contain the letter 'o'.
         *
         * Expected output:
         *   Task 5a — caught: ConcurrentModificationException
         *   Task 5 — after fix: [apple, grape, kiwi]  (expected [apple, grape, kiwi])
         */

        List<String> fruits = new ArrayList<>(List.of("apple", "mango", "grape", "avocado", "kiwi"));
        System.out.println("Task 5 — original: " + fruits);

        // TODO 5a: trigger CME — iterate a copy with for-each + list.remove()
        // List<String> copy = new ArrayList<>(fruits);
        // try {
        //     for (String f : copy) {
        //         if (f.contains("o")) copy.remove(f);
        //     }
        // } catch (ConcurrentModificationException e) {
        //     System.out.println("Task 5a — caught: " + e.getClass().getSimpleName());
        // }

        // TODO 5b: fix — iterate 'fruits' with an explicit iterator + it.remove()
        // Iterator<String> it2 = fruits.iterator();
        // while (it2.hasNext()) {
        //     if (it2.next().contains("o")) it2.remove();
        // }

        System.out.println("Task 5 — after fix: " + fruits + "  (expected [apple, grape, kiwi])");

        System.out.println();
        System.out.println("Complete the TODOs above, then uncomment the test lines.");

    } // end main


    // =========================================================================
    // SKELETON CLASSES — complete these to satisfy Tasks 1 and 4
    // =========================================================================

    /**
     * TASK 1 SKELETON — complete the {@code iterator()} method.
     *
     * <p>Represents a closed integer range {@code [start, end]}.
     * Implementing {@code Iterable<Integer>} allows instances to be used
     * directly in enhanced-for loops.</p>
     *
     * <p>Each call to {@code iterator()} must return a <em>new</em> cursor
     * so that the same {@code NumberRange15} object can be iterated multiple
     * times independently.</p>
     *
     * @param start first integer yielded (inclusive)
     * @param end   last integer yielded (inclusive); must be &ge; start
     */
    static class NumberRange15 implements Iterable<Integer> {

        private final int start;
        private final int end;

        /**
         * Constructs a range from {@code start} to {@code end} inclusive.
         *
         * @param start first value in the range
         * @param end   last value in the range (must be &ge; start)
         */
        NumberRange15(int start, int end) {
            this.start = start;
            this.end   = end;
        }

        /**
         * Returns a fresh {@code Iterator<Integer>} that yields every integer
         * from {@code start} to {@code end} inclusive.
         *
         * <p>TODO: replace the {@code UnsupportedOperationException} with a
         * working anonymous {@code Iterator} implementation.
         * Hints:
         * <ul>
         *   <li>Keep a {@code int current = start} field inside the anonymous class.</li>
         *   <li>{@code hasNext()} returns {@code current <= end}.</li>
         *   <li>{@code next()} checks {@code hasNext()}, then returns {@code current++}.</li>
         * </ul>
         * </p>
         *
         * @return an iterator over the range
         * @throws NoSuchElementException (from {@code next()}) when exhausted
         */
        @Override
        public Iterator<Integer> iterator() {
            // TODO 1: return an Iterator<Integer> that yields start..end inclusive
            throw new UnsupportedOperationException("TODO: implement iterator()");
        }
    }

    // -------------------------------------------------------------------------

    /**
     * TASK 4 SKELETON — complete all five methods.
     *
     * <p>A generic last-in-first-out (LIFO) stack backed by an {@link ArrayList}.
     * The <em>top</em> of the stack is the last element of the backing list,
     * which makes {@code push} and {@code pop} O(1) amortised.</p>
     *
     * <p>The {@code Iterator<T>} returned by {@code iterator()} must yield
     * elements in <em>top-first</em> order (i.e. LIFO), so that an enhanced-for
     * loop processes the most-recently-pushed element first.</p>
     *
     * @param <T> the type of elements held in this stack
     */
    static class SimpleStack15<T> implements Iterable<T> {

        /** Backing store; the last element is always the top of the stack. */
        private final ArrayList<T> elements = new ArrayList<>();

        /**
         * Pushes {@code item} onto the top of the stack.
         *
         * <p>TODO: append {@code item} to the end of {@code elements}.</p>
         *
         * @param item the element to push
         */
        void push(T item) {
            // TODO 4a: implement push — hint: elements.add(item)
        }

        /**
         * Removes and returns the top element of the stack.
         *
         * <p>TODO: remove and return the last element of {@code elements}.
         * Throw {@code NoSuchElementException} if the stack is empty.</p>
         *
         * @return the element at the top of the stack
         * @throws NoSuchElementException if the stack is empty
         */
        T pop() {
            // TODO 4b: implement pop — hint: elements.remove(elements.size() - 1)
            throw new UnsupportedOperationException("TODO: implement pop()");
        }

        /**
         * Returns the top element without removing it.
         *
         * <p>TODO: return the last element of {@code elements} without removing it.
         * Throw {@code NoSuchElementException} if the stack is empty.</p>
         *
         * @return the element at the top of the stack
         * @throws NoSuchElementException if the stack is empty
         */
        T peek() {
            // TODO 4c: implement peek — hint: elements.get(elements.size() - 1)
            throw new UnsupportedOperationException("TODO: implement peek()");
        }

        /**
         * Returns {@code true} if the stack contains no elements.
         *
         * <p>TODO: delegate to {@code elements.isEmpty()}.</p>
         *
         * @return {@code true} if empty
         */
        boolean isEmpty() {
            // TODO 4d: implement isEmpty — hint: return elements.isEmpty()
            return true;
        }

        /**
         * Returns an iterator that yields elements in top-first (LIFO) order.
         *
         * <p>TODO: return an anonymous {@code Iterator<T>} whose internal index
         * starts at {@code elements.size() - 1} and decrements on each call to
         * {@code next()}.
         * <ul>
         *   <li>{@code hasNext()} returns {@code index >= 0}.</li>
         *   <li>{@code next()} checks {@code hasNext()}, then returns
         *       {@code elements.get(index--)}.</li>
         * </ul>
         * </p>
         *
         * @return a top-first iterator over the stack
         * @throws NoSuchElementException (from {@code next()}) when exhausted
         */
        @Override
        public Iterator<T> iterator() {
            // TODO 4e: return an Iterator<T> that walks elements top-first
            throw new UnsupportedOperationException("TODO: implement iterator()");
        }
    }

} // end Challenge


// =============================================================================
// SOLUTION — Read only after attempting the challenge yourself!
// =============================================================================

/*

package module15_iterators;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class ChallengeSolution {

    public static void main(String[] args) {

        // -----------------------------------------------------------------
        // TASK 1 — NumberRange15
        // -----------------------------------------------------------------
        // NumberRange15 implements Iterable<Integer>. Its iterator() method
        // returns an anonymous Iterator whose 'current' field starts at
        // 'start' and increments until it exceeds 'end'. Because iterator()
        // creates a new anonymous instance every time it is called, the same
        // NumberRange15 object can be iterated independently multiple times.
        // -----------------------------------------------------------------
        NumberRange15 range = new NumberRange15(3, 7);
        System.out.print("Task 1 — NumberRange15(3,7): ");
        for (int n : range) System.out.print(n + " ");
        System.out.println();

        int sum = 0;
        for (int n : new NumberRange15(1, 10)) sum += n;
        System.out.println("Task 1 — sum of NumberRange15(1,10) = " + sum + "  (expected 55)");

        // -----------------------------------------------------------------
        // TASK 2 — ListIterator: replace negatives with Math.abs
        // -----------------------------------------------------------------
        // We obtain a ListIterator and call next() to get each value.
        // If the value is negative we call lit.set(Math.abs(value)) to
        // replace it in-place. set() does not advance the cursor or
        // increment modCount in a way that would cause a CME.
        // -----------------------------------------------------------------
        List<Integer> mixed = new ArrayList<>(List.of(3, -5, 1, -8, 2, -7));
        System.out.println("Task 2 — before: " + mixed);
        ListIterator<Integer> lit = mixed.listIterator();
        while (lit.hasNext()) {
            int val = lit.next();
            if (val < 0) lit.set(Math.abs(val));
        }
        System.out.println("Task 2 — after:  " + mixed + "  (expected [3, 5, 1, 8, 2, 7])");

        // -----------------------------------------------------------------
        // TASK 3 — Safe removal of even numbers
        // -----------------------------------------------------------------
        // We call it.remove() immediately after it.next() returns an even
        // number. The iterator updates its own modCount snapshot in sync
        // with the list's modCount, so no ConcurrentModificationException
        // is thrown. This is the canonical safe-removal pattern in Java.
        // -----------------------------------------------------------------
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        System.out.println("Task 3 — before: " + nums);
        Iterator<Integer> it = nums.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) it.remove();
        }
        System.out.println("Task 3 — after:  " + nums + "  (expected [1, 3, 5, 7, 9])");

        // -----------------------------------------------------------------
        // TASK 4 — SimpleStack15<T>
        // -----------------------------------------------------------------
        // push() appends to the end of the backing ArrayList (top = last).
        // pop() and peek() access elements.size()-1 (the last element).
        // The iterator starts its index at size-1 and decrements, yielding
        // elements in LIFO (top-first) order without copying the list.
        // -----------------------------------------------------------------
        SimpleStack15<String> stack = new SimpleStack15<>();
        stack.push("first");
        stack.push("second");
        stack.push("third");
        System.out.print("Task 4 — stack top-first: ");
        for (String s : stack) System.out.print(s + " ");
        System.out.println();
        System.out.println("Task 4 — pop():  " + stack.pop()  + "  (expected third)");
        System.out.println("Task 4 — peek(): " + stack.peek() + "  (expected second)");

        // -----------------------------------------------------------------
        // TASK 5 — Fail-fast demo and fix
        // -----------------------------------------------------------------
        // Part A: calling list.remove() inside a for-each increments the
        // list's modCount but not the iterator's snapshot, so the next
        // call to next() detects the mismatch and throws CME.
        //
        // Part B: it.remove() keeps the iterator's snapshot in sync with
        // the list's modCount, so no exception is thrown. This is the
        // correct way to remove elements while iterating.
        // -----------------------------------------------------------------
        List<String> fruits = new ArrayList<>(List.of("apple", "mango", "grape", "avocado", "kiwi"));
        System.out.println("Task 5 — original: " + fruits);

        // Part A — trigger CME (operate on a copy so 'fruits' stays intact for Part B)
        List<String> copy = new ArrayList<>(fruits);
        try {
            for (String f : copy) {
                if (f.contains("o")) copy.remove(f);
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Task 5a — caught: " + e.getClass().getSimpleName());
        }

        // Part B — fix with iterator.remove()
        Iterator<String> it2 = fruits.iterator();
        while (it2.hasNext()) {
            if (it2.next().contains("o")) it2.remove();
        }
        System.out.println("Task 5 — after fix: " + fruits + "  (expected [apple, grape, kiwi])");
    }

    // -----------------------------------------------------------------
    // TASK 1 SOLUTION — NumberRange15
    // -----------------------------------------------------------------
    static class NumberRange15 implements Iterable<Integer> {
        private final int start;
        private final int end;

        NumberRange15(int start, int end) {
            this.start = start;
            this.end   = end;
        }

        @Override
        public Iterator<Integer> iterator() {
            return new Iterator<>() {
                int current = start;

                @Override
                public boolean hasNext() {
                    return current <= end;
                }

                @Override
                public Integer next() {
                    if (!hasNext()) throw new NoSuchElementException(
                            "No more elements in range [" + start + ", " + end + "]");
                    return current++;
                }
            };
        }
    }

    // -----------------------------------------------------------------
    // TASK 4 SOLUTION — SimpleStack15<T>
    // -----------------------------------------------------------------
    static class SimpleStack15<T> implements Iterable<T> {
        private final ArrayList<T> elements = new ArrayList<>();

        void push(T item) {
            elements.add(item);
        }

        T pop() {
            if (isEmpty()) throw new NoSuchElementException("Stack is empty");
            return elements.remove(elements.size() - 1);
        }

        T peek() {
            if (isEmpty()) throw new NoSuchElementException("Stack is empty");
            return elements.get(elements.size() - 1);
        }

        boolean isEmpty() {
            return elements.isEmpty();
        }

        @Override
        public Iterator<T> iterator() {
            return new Iterator<>() {
                int index = elements.size() - 1;

                @Override
                public boolean hasNext() {
                    return index >= 0;
                }

                @Override
                public T next() {
                    if (!hasNext()) throw new NoSuchElementException("Stack iterator exhausted");
                    return elements.get(index--);
                }
            };
        }
    }
}

*/
