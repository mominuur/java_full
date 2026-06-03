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
 * <p>Covers the full iterator story from the raw {@link Iterator} contract through
 * {@link Iterable}, {@link ListIterator}, for-each desugaring, fail-fast behaviour,
 * and building a custom {@code Iterable<T>} from scratch.
 *
 * <p>Run {@code main} to see annotated console output for every concept.
 */
public class Theory {

    /** Visual divider printed between sections. */
    private static final String SEPARATOR = "=".repeat(60);

    // -------------------------------------------------------------------------
    // Entry point
    // -------------------------------------------------------------------------

    /**
     * Runs all theory sections in order.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        explainIteratorPattern();
        explainIterable();
        explainListIterator();
        explainForEachDesugaring();
        explainFailFast();
        explainCustomIterable();
    }

    // -------------------------------------------------------------------------
    // Utility
    // -------------------------------------------------------------------------

    /**
     * Prints a titled section header followed by {@link #SEPARATOR}.
     *
     * @param title human-readable section name
     */
    private static void printSection(String title) {
        System.out.println("\n" + SEPARATOR);
        System.out.println("  " + title);
        System.out.println(SEPARATOR);
    }

    // -------------------------------------------------------------------------
    // 1. Iterator pattern – hasNext / next / remove
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the core {@link Iterator} contract.
     *
     * <ul>
     *   <li>{@code hasNext()} – returns {@code true} when more elements remain;
     *       safe to call repeatedly without advancing the cursor.</li>
     *   <li>{@code next()} – advances the cursor and returns the current element;
     *       throws {@link NoSuchElementException} when exhausted.</li>
     *   <li>{@code remove()} – removes the element last returned by {@code next()}
     *       from the underlying collection; must be called at most once per
     *       {@code next()} call.</li>
     * </ul>
     */
    private static void explainIteratorPattern() {
        printSection("1. Iterator Pattern  (hasNext / next / remove)");

        List<String> colours = new ArrayList<>(List.of("Red", "Green", "Blue", "Yellow"));
        Iterator<String> it = colours.iterator();

        System.out.println("Iterating and removing 'Green':");
        while (it.hasNext()) {
            String colour = it.next();          // advance + retrieve
            System.out.println("  visited -> " + colour);
            if ("Green".equals(colour)) {
                it.remove();                    // safe in-place removal
            }
        }
        System.out.println("List after remove: " + colours);
    }

    // -------------------------------------------------------------------------
    // 2. Iterable – for-each support
    // -------------------------------------------------------------------------

    /**
     * Explains the {@link Iterable} interface and its role in enabling the
     * enhanced for-each loop.
     *
     * <p>Any class that implements {@code Iterable<T>} must supply an
     * {@link Iterator} via {@code iterator()}.  The JVM calls that method once
     * at the start of every for-each loop over the object.
     */
    private static void explainIterable() {
        printSection("2. Iterable  (for-each support)");

        List<Integer> numbers = List.of(10, 20, 30);

        System.out.println("for-each (uses Iterable.iterator() under the hood):");
        for (int n : numbers) {
            System.out.println("  " + n);
        }

        System.out.println("Arrays are NOT Iterable but for-each still works via compiler magic.");
        int[] arr = {1, 2, 3};
        for (int v : arr) {
            System.out.print("  " + v);
        }
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // 3. ListIterator – bidirectional traversal
    // -------------------------------------------------------------------------

    /**
     * Demonstrates {@link ListIterator}, which extends {@link Iterator} with
     * bidirectional movement and in-place mutation.
     *
     * <p>Key additions over plain {@code Iterator}:
     * <ul>
     *   <li>{@code hasPrevious()} / {@code previous()} – walk backwards.</li>
     *   <li>{@code nextIndex()} / {@code previousIndex()} – inspect cursor position.</li>
     *   <li>{@code set(E)} – replace the last element returned.</li>
     *   <li>{@code add(E)} – insert before the implicit cursor.</li>
     * </ul>
     */
    private static void explainListIterator() {
        printSection("3. ListIterator  (bidirectional)");

        List<String> items = new ArrayList<>(List.of("A", "B", "C", "D"));
        ListIterator<String> lit = items.listIterator(items.size()); // start at end

        System.out.println("Reverse traversal:");
        while (lit.hasPrevious()) {
            System.out.println("  " + lit.previous());
        }

        // Forward pass – replace each element
        while (lit.hasNext()) {
            lit.set(lit.next().toLowerCase());
        }
        System.out.println("After set() to lowercase: " + items);
    }

    // -------------------------------------------------------------------------
    // 4. For-each desugaring – what the compiler generates
    // -------------------------------------------------------------------------

    /**
     * Shows the exact bytecode-equivalent expansion the Java compiler performs
     * when it encounters a for-each loop over an {@link Iterable}.
     *
     * <p>The enhanced loop {@code for (T x : collection)} is strictly equivalent
     * to obtaining an {@code Iterator}, checking {@code hasNext()}, and calling
     * {@code next()} on every iteration – nothing more.
     */
    private static void explainForEachDesugaring() {
        printSection("4. For-each Desugaring  (compiler converts)");

        List<String> words = List.of("hello", "world");

        System.out.println("Sugar  : for (String w : words)");
        System.out.println("Desugar: Iterator<String> it = words.iterator();");
        System.out.println("         while (it.hasNext()) { String w = it.next(); ... }");

        // Desugared form executed explicitly
        Iterator<String> it = words.iterator();
        while (it.hasNext()) {
            String w = it.next();
            System.out.println("  desugared -> " + w);
        }
    }

    // -------------------------------------------------------------------------
    // 5. Fail-fast – ConcurrentModificationException
    // -------------------------------------------------------------------------

    /**
     * Illustrates fail-fast iterators and {@link ConcurrentModificationException}.
     *
     * <p>Most {@code java.util} collection iterators are <em>fail-fast</em>: they
     * track an internal {@code modCount} on the collection.  If the collection is
     * structurally modified (add/remove) through any means other than the iterator's
     * own {@code remove()} / {@code add()} methods while iteration is in progress,
     * the iterator throws {@link ConcurrentModificationException} on the next call
     * to {@code hasNext()} or {@code next()}.
     */
    private static void explainFailFast() {
        printSection("5. Fail-Fast  (ConcurrentModificationException)");

        List<String> list = new ArrayList<>(List.of("X", "Y", "Z"));
        Iterator<String> it = list.iterator();
        it.next();                  // consume "X"
        list.add("W");              // structural modification outside iterator

        try {
            it.next();              // triggers modCount check -> exception
        } catch (ConcurrentModificationException e) {
            System.out.println("Caught ConcurrentModificationException – fail-fast triggered.");
            System.out.println("Fix: use it.remove() or switch to CopyOnWriteArrayList.");
        }
    }

    // -------------------------------------------------------------------------
    // 6. Custom Iterable<T>
    // -------------------------------------------------------------------------

    /**
     * Demonstrates implementing {@link Iterable}{@code <T>} from scratch.
     *
     * <p>The inner class {@code Range} wraps a closed integer interval and exposes
     * it as an {@code Iterable<Integer>}, making it usable directly in for-each
     * loops without any external library support.
     */
    private static void explainCustomIterable() {
        printSection("6. Custom Iterable<T>  (implement Iterable<T>)");

        Range range = new Range(1, 5);
        System.out.println("for-each over custom Range(1, 5):");
        for (int n : range) {
            System.out.print("  " + n);
        }
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // Helper – custom Iterable implementation
    // -------------------------------------------------------------------------

    /**
     * A closed integer range {@code [start, end]} that implements
     * {@link Iterable}{@code <Integer>}, enabling direct use in for-each loops.
     *
     * @param start first value (inclusive)
     * @param end   last value (inclusive)
     */
    private record Range(int start, int end) implements Iterable<Integer> {

        /** Returns an iterator that walks from {@code start} to {@code end}. */
        @Override
        public Iterator<Integer> iterator() {
            return new Iterator<>() {
                private int current = start;

                @Override public boolean hasNext() { return current <= end; }

                @Override public Integer next() {
                    if (!hasNext()) throw new NoSuchElementException();
                    return current++;
                }
            };
        }
    }
}
