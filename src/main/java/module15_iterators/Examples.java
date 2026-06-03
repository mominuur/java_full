package module15_iterators;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/**
 * Module 15 – Iterators in Java.
 *
 * <p>Demonstrates the full iterator landscape available in the Java Collections Framework:
 * <ul>
 *   <li>{@link Iterator} on an {@link ArrayList}</li>
 *   <li>{@link ListIterator} traversal in both directions</li>
 *   <li>Safe element removal via {@link Iterator#remove()}</li>
 *   <li>Custom {@link Iterable} ({@link Range15}) used in an enhanced for-loop</li>
 *   <li>Fail-fast behaviour and {@link ConcurrentModificationException}</li>
 * </ul>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Examples {

    // -------------------------------------------------------------------------
    // Entry point
    // -------------------------------------------------------------------------

    /**
     * Runs all iterator demonstrations in sequence.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {

        // 1. Basic Iterator on ArrayList
        printHeader("1. Iterator on ArrayList");
        List<String> fruits = new ArrayList<>(List.of("Apple", "Banana", "Cherry", "Date", "Elderberry"));
        Iterator<String> it = fruits.iterator();
        while (it.hasNext()) {
            String fruit = it.next();
            System.out.println("  -> " + fruit);
        }

        // 2. ListIterator – forward pass
        printHeader("2. ListIterator – forward pass");
        List<Integer> numbers = new ArrayList<>(List.of(10, 20, 30, 40, 50));
        ListIterator<Integer> listIt = numbers.listIterator();
        while (listIt.hasNext()) {
            int index = listIt.nextIndex();
            int value = listIt.next();
            System.out.printf("  [%d] = %d%n", index, value);
        }

        // 3. ListIterator – backward pass (cursor is already at the end)
        printHeader("3. ListIterator – backward pass");
        while (listIt.hasPrevious()) {
            int index = listIt.previousIndex();
            int value = listIt.previous();
            System.out.printf("  [%d] = %d%n", index, value);
        }

        // 4. Safe removal with iterator.remove()
        printHeader("4. Safe removal – remove even numbers");
        List<Integer> data = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        System.out.println("  Before: " + data);
        Iterator<Integer> removeIt = data.iterator();
        while (removeIt.hasNext()) {
            if (removeIt.next() % 2 == 0) {
                removeIt.remove();          // safe – no ConcurrentModificationException
            }
        }
        System.out.println("  After (odds only): " + data);

        // 5. Custom Iterable – Range15 in enhanced for-loop
        printHeader("5. Range15 custom Iterable in for-each (3 .. 8)");
        for (int n : new Range15(3, 8)) {
            System.out.print("  " + n);
        }
        System.out.println();

        // 6. Fail-fast demo – ConcurrentModificationException
        printHeader("6. Fail-fast – ConcurrentModificationException");
        List<String> cities = new ArrayList<>(List.of("Paris", "Rome", "Berlin", "Madrid"));
        try {
            for (String city : cities) {           // uses iterator internally
                System.out.println("  Visiting: " + city);
                if (city.equals("Rome")) {
                    cities.add("Vienna");           // structural modification -> fail-fast
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("  Caught ConcurrentModificationException – list was modified during iteration!");
        }

        System.out.println("\nAll demonstrations complete.");
    }

    // -------------------------------------------------------------------------
    // Utility
    // -------------------------------------------------------------------------

    /**
     * Prints a formatted section header to {@code System.out}.
     *
     * @param title the section title to display
     */
    public static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  " + title);
        System.out.println("=".repeat(55));
    }
}

// =============================================================================
// Custom Iterable
// =============================================================================

/**
 * An inclusive integer range that supports the enhanced for-loop.
 *
 * <p>Example usage:
 * <pre>{@code
 * for (int n : new Range15(1, 5)) {
 *     System.out.println(n); // prints 1 2 3 4 5
 * }
 * }</pre>
 *
 * <p>The class is intentionally kept package-private so that it lives alongside
 * {@link Examples} without polluting the public API.
 *
 * @param start the first value yielded by the iterator (inclusive)
 * @param end   the last  value yielded by the iterator (inclusive)
 */
class Range15 implements Iterable<Integer> {

    private final int start;
    private final int end;

    /**
     * Constructs a new {@code Range15}.
     *
     * @param start first integer in the range (inclusive)
     * @param end   last  integer in the range (inclusive); must be &ge; {@code start}
     * @throws IllegalArgumentException if {@code end} is less than {@code start}
     */
    Range15(int start, int end) {
        if (end < start) {
            throw new IllegalArgumentException(
                    "end (%d) must be >= start (%d)".formatted(end, start));
        }
        this.start = start;
        this.end   = end;
    }

    /**
     * Returns a fresh {@link RangeIterator} positioned before the first element.
     *
     * @return a new iterator over this range
     */
    @Override
    public Iterator<Integer> iterator() {
        return new RangeIterator();
    }

    // -------------------------------------------------------------------------
    // Inner iterator
    // -------------------------------------------------------------------------

    /**
     * Stateful, single-use iterator that walks from {@code start} to {@code end}
     * (both inclusive) one step at a time.
     *
     * <p>{@link #remove()} is not supported because {@code Range15} is a
     * computed sequence, not a mutable collection.
     */
    private class RangeIterator implements Iterator<Integer> {

        /** The next value to be returned by {@link #next()}. */
        private int current = start;

        /**
         * Returns {@code true} while there are more integers to yield.
         *
         * @return {@code true} if {@link #next()} would return a value
         */
        @Override
        public boolean hasNext() {
            return current <= end;
        }

        /**
         * Returns the next integer in the range and advances the cursor.
         *
         * @return the next integer
         * @throws NoSuchElementException if the range is exhausted
         */
        @Override
        public Integer next() {
            if (!hasNext()) {
                throw new NoSuchElementException(
                        "Range15 exhausted – no element after %d".formatted(end));
            }
            return current++;
        }

        /**
         * Not supported – {@code Range15} is an immutable computed sequence.
         *
         * @throws UnsupportedOperationException always
         */
        @Override
        public void remove() {
            throw new UnsupportedOperationException("Range15 does not support removal.");
        }
    }
}
