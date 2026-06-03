package module14_generics;

import java.util.List;
import java.util.function.Predicate;

/**
 * Module 14 — Generics: Challenge
 *
 * <p>Five skeleton methods to implement. Complete each TODO, then compare
 * your work against the SOLUTION section at the bottom of this file.</p>
 *
 * <p>Tasks:
 * <ol>
 *   <li>{@code <T extends Comparable<T>> T min(T[] arr)}</li>
 *   <li>{@code <T> List<T> filter(List<T>, Predicate<T>)}</li>
 *   <li>{@code <A,B> List<Pair14<A,B>> zip(List<A>, List<B>)}</li>
 *   <li>{@code <T> void reverse(List<T>)} — in-place, two-pointer</li>
 *   <li>{@code double sum(List<? extends Number>)}</li>
 * </ol>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   Java 21
 */
public class Challenge {

    public static void main(String[] args) {

        // =====================================================================
        // TASK 1 — <T extends Comparable<T>> T min(T[] arr)
        // Iterate the array; return the smallest element.
        // Throw IllegalArgumentException if null or empty.
        // =====================================================================
        // TODO 1: implement min() in the skeleton section, then uncomment:
        // Integer[] nums  = {5, 1, 9, 3, 7};
        // String[]  words = {"banana", "apple", "cherry"};
        // Double[]  dubs  = {2.5, 0.1, 8.8};
        // System.out.println("min(nums)  -> " + min(nums));    // 1
        // System.out.println("min(words) -> " + min(words));   // apple
        // System.out.println("min(dubs)  -> " + min(dubs));    // 0.1

        // =====================================================================
        // TASK 2 — <T> List<T> filter(List<T> list, Predicate<T> pred)
        // Return a NEW list of elements for which pred.test(element) is true.
        // Do NOT modify the original list.
        // =====================================================================
        // TODO 2: implement filter() below, then uncomment:
        // List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        // List<String>  names   = List.of("Alice", "Bob", "Anna", "Charlie", "Amy");
        // System.out.println("evens        -> " + filter(numbers, n -> n % 2 == 0));
        // System.out.println("names with A -> " + filter(names, s -> s.startsWith("A")));

        // =====================================================================
        // TASK 3 — <A,B> List<Pair14<A,B>> zip(List<A> as, List<B> bs)
        // Combine elements at the same index into a Pair14.
        // Stop at the shorter list — do not throw on unequal lengths.
        // =====================================================================
        // TODO 3: implement zip() below, then uncomment:
        // List<String>  keys  = List.of("name", "age", "city");
        // List<String>  vals  = List.of("Alice", "30", "Tokyo");
        // List<Integer> ids   = List.of(1, 2, 3);
        // List<Boolean> flags = List.of(true, false, true, false);
        // System.out.println("zip(keys,vals) -> " + zip(keys, vals));
        // System.out.println("zip(ids,flags) -> " + zip(ids, flags));

        // =====================================================================
        // TASK 4 — <T> void reverse(List<T> list)
        // Reverse IN PLACE. Do NOT use Collections.reverse().
        // Two-pointer: swap indices i and (size-1-i) until they meet.
        // =====================================================================
        // TODO 4: implement reverse() below, then uncomment:
        // List<Integer> rNums  = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        // List<String>  rWords = new ArrayList<>(List.of("a", "b", "c", "d"));
        // reverse(rNums);  reverse(rWords);
        // System.out.println("reversed nums  -> " + rNums);
        // System.out.println("reversed words -> " + rWords);

        // =====================================================================
        // TASK 5 — double sum(List<? extends Number> nums)
        // Accept any list of Number subtypes; sum via doubleValue().
        // No type parameter needed — the wildcard is sufficient.
        // =====================================================================
        // TODO 5: implement sum() below, then uncomment:
        // List<Integer> ints  = List.of(1, 2, 3, 4, 5);
        // List<Double>  dubs  = List.of(1.5, 2.5, 3.0);
        // List<Long>    longs = List.of(100L, 200L, 300L);
        // System.out.println("sum(ints)  -> " + sum(ints));    // 15.0
        // System.out.println("sum(dubs)  -> " + sum(dubs));    // 7.0
        // System.out.println("sum(longs) -> " + sum(longs));   // 600.0

        System.out.println("Implement the TODOs, then uncomment the test lines.");
    }

    // =========================================================================
    // SKELETON — implement your solutions here
    // =========================================================================

    // TODO 1
    static <T extends Comparable<T>> T min(T[] arr) {
        throw new UnsupportedOperationException("TODO 1: implement min()");
    }

    // TODO 2
    static <T> List<T> filter(List<T> list, Predicate<T> pred) {
        throw new UnsupportedOperationException("TODO 2: implement filter()");
    }

    // TODO 3
    static <A, B> List<Pair14<A, B>> zip(List<A> as, List<B> bs) {
        throw new UnsupportedOperationException("TODO 3: implement zip()");
    }

    // TODO 4
    static <T> void reverse(List<T> list) {
        throw new UnsupportedOperationException("TODO 4: implement reverse()");
    }

    // TODO 5
    static double sum(List<? extends Number> nums) {
        throw new UnsupportedOperationException("TODO 5: implement sum()");
    }

    // =========================================================================
    // Pair14 record — used by zip()
    // =========================================================================

    /**
     * Immutable generic pair used by {@link #zip}.
     *
     * @param <A>    type of the first element
     * @param <B>    type of the second element
     * @param first  the first element
     * @param second the second element
     */
    record Pair14<A, B>(A first, B second) {
        @Override public String toString() { return "(" + first + ", " + second + ")"; }
    }
}

// =============================================================================
// SOLUTION — read only after attempting the challenge yourself!
// =============================================================================
/*
TASK 1 — min(): start with arr[0]; update whenever arr[i].compareTo(smallest) < 0.
    static <T extends Comparable<T>> T min(T[] arr) {
        if (arr == null || arr.length == 0) throw new IllegalArgumentException("null or empty");
        T smallest = arr[0];
        for (int i = 1; i < arr.length; i++) if (arr[i].compareTo(smallest) < 0) smallest = arr[i];
        return smallest;
    }

TASK 2 — filter(): iterate source; collect elements where pred.test(element) is true.
    static <T> List<T> filter(List<T> list, Predicate<T> pred) {
        List<T> result = new ArrayList<>();
        for (T e : list) if (pred.test(e)) result.add(e);
        return result;
    }

TASK 3 — zip(): iterate up to Math.min(as.size(), bs.size()); pair same-index elements.
    static <A, B> List<Pair14<A, B>> zip(List<A> as, List<B> bs) {
        List<Pair14<A, B>> result = new ArrayList<>();
        int size = Math.min(as.size(), bs.size());
        for (int i = 0; i < size; i++) result.add(new Pair14<>(as.get(i), bs.get(i)));
        return result;
    }

TASK 4 — reverse(): two-pointer swap with list.set(); stop when left >= right.
    static <T> void reverse(List<T> list) {
        int left = 0, right = list.size() - 1;
        while (left < right) {
            T tmp = list.get(left); list.set(left, list.get(right)); list.set(right, tmp);
            left++; right--;
        }
    }

TASK 5 — sum(): call doubleValue() on each Number; no type parameter needed.
    static double sum(List<? extends Number> nums) {
        double total = 0.0;
        for (Number n : nums) total += n.doubleValue();
        return total;
    }
*/
