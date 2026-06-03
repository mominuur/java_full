package module05_recursion;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Module 05 - Recursion: Practical Examples
 *
 * <p>This class provides seven fully runnable recursive algorithms. Each section
 * is self-contained and prints labeled output so you can correlate the source
 * code with what you see on the console.</p>
 *
 * <p>Topics covered:
 * <ul>
 *   <li>{@link #showFactorial()} — recursive factorial with entry/exit call trace</li>
 *   <li>{@link #showFibonacci()} — naive recursive Fibonacci with exponential call counts</li>
 *   <li>{@link #showMemoizedFibonacci()} — memoized Fibonacci with HashMap cache; call count comparison</li>
 *   <li>{@link #showBinarySearch()} — recursive binary search on a sorted array</li>
 *   <li>{@link #showTowerOfHanoi()} — classic Tower of Hanoi for 3 disks</li>
 *   <li>{@link #showSumOfArray()} — recursive array sum using an index parameter</li>
 *   <li>{@link #showReverseString()} — recursive string reversal</li>
 * </ul>
 *
 * @author  LearningApp - Module 05
 * @version 1.0
 * @since   Java 21
 */
public class Examples {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // -------------------------------------------------------------------------

    /** Separator line used to visually divide console sections. */
    private static final String SEPARATOR = "=".repeat(60);

    // -------------------------------------------------------------------------
    // ENTRY POINT
    // -------------------------------------------------------------------------

    /**
     * Runs every demonstration section in order.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        printSection("MODULE 05 - RECURSION: EXAMPLES");

        showFactorial();
        showFibonacci();
        showMemoizedFibonacci();
        showBinarySearch();
        showTowerOfHanoi();
        showSumOfArray();
        showReverseString();

        printSection("END OF MODULE 05 - EXAMPLES");
        System.out.println("  Next: module05_recursion.Challenge  ->  hands-on tasks");
        System.out.println();
    }

    // =========================================================================
    // EXAMPLE 1 - FACTORIAL WITH CALL TRACE
    // =========================================================================

    /**
     * Demonstrates recursive factorial computation with a full entry/exit trace.
     *
     * <p>The trace makes the call stack visible: each "ENTER" line corresponds
     * to a frame being pushed, and each "EXIT" line corresponds to a frame
     * being popped and its return value being passed back up.</p>
     */
    private static void showFactorial() {
        printSection("EXAMPLE 1 - FACTORIAL WITH CALL TRACE");

        System.out.println("  factorial(n) = n * (n-1) * ... * 2 * 1");
        System.out.println("  Base case:      factorial(0) = 1");
        System.out.println("  Recursive case: factorial(n) = n * factorial(n-1)");
        System.out.println();

        // WHY trace n=4? Small enough to read every frame, large enough to be interesting.
        System.out.println("  Call trace for factorial(4):");
        System.out.println();
        long result = factorial(4, 0);
        System.out.println();
        System.out.println("  Result: factorial(4) = " + result);
        System.out.println();

        // Show a table of results without the trace for larger values.
        System.out.println("  Results table (no trace):");
        for (int n = 0; n <= 10; n++) {
            // WHY suppress trace here? The table would be unreadable with full traces.
            System.out.printf("    factorial(%2d) = %d%n", n, factorialClean(n));
        }
        System.out.println();
    }

    /**
     * Computes {@code n!} recursively and prints an indented entry/exit trace
     * that mirrors the actual call stack structure.
     *
     * @param n     the value to compute factorial for; must be non-negative
     * @param depth the current recursion depth, used only for indentation
     * @return {@code n!}
     */
    private static long factorial(int n, int depth) {
        String indent = "  ".repeat(depth + 1);

        // Print ENTERING — this happens as the frame is pushed onto the stack.
        System.out.println(indent + "--> ENTER factorial(" + n + ")");

        long result;

        // BASE CASE: 0! is defined as 1 by mathematical convention.
        // This stops the recursion and begins the unwinding phase.
        if (n == 0) {
            result = 1;
            System.out.println(indent + "    BASE CASE: factorial(0) = 1");
        } else {
            // RECURSIVE CASE: n! = n * (n-1)!
            // We must wait for factorial(n-1) to return before we can multiply.
            // This is why the multiplication happens on the way BACK UP the stack.
            long subResult = factorial(n - 1, depth + 1);
            result = n * subResult;
        }

        // Print EXITING — this happens as the frame is popped from the stack.
        System.out.println(indent + "<-- EXIT  factorial(" + n + ") = " + result);
        return result;
    }

    /**
     * Computes {@code n!} recursively without any trace output.
     *
     * <p>Used for the results table where trace output would obscure the data.</p>
     *
     * @param n the value to compute factorial for; must be non-negative
     * @return {@code n!}
     */
    private static long factorialClean(int n) {
        // Base case: 0! = 1
        if (n == 0) return 1;
        // Recursive case: n! = n * (n-1)!
        return n * factorialClean(n - 1);
    }

    // =========================================================================
    // EXAMPLE 2 - NAIVE FIBONACCI WITH CALL COUNT
    // =========================================================================

    /**
     * Demonstrates naive recursive Fibonacci and exposes its exponential call
     * count to make the performance problem concrete and measurable.
     *
     * <p>The call counter is stored in a single-element array so the recursive
     * method can mutate it without needing a field or a wrapper class.</p>
     */
    private static void showFibonacci() {
        printSection("EXAMPLE 2 - NAIVE FIBONACCI (EXPONENTIAL GROWTH)");

        System.out.println("  fib(n) = fib(n-1) + fib(n-2)");
        System.out.println("  Base cases: fib(0) = 0,  fib(1) = 1");
        System.out.println();
        System.out.println("  Each call spawns TWO more calls -> exponential call tree.");
        System.out.println();
        System.out.printf("  %-8s %-12s %-12s%n", "n", "fib(n)", "calls made");
        System.out.println("  " + "-".repeat(32));

        // WHY stop at 20? fib(30) already requires ~2.7 million calls.
        // Keeping it at 20 keeps the demo fast while still showing the explosion.
        for (int n = 0; n <= 20; n++) {
            int[] callCount = {0};
            int result = naiveFib(n, callCount);
            System.out.printf("  %-8d %-12d %-12d%n", n, result, callCount[0]);
        }
        System.out.println();
        System.out.println("  Notice: call count roughly DOUBLES with each increment of n.");
        System.out.println("  This is O(2^n) — exponential time complexity.");
        System.out.println();
    }

    /**
     * Computes the nth Fibonacci number using naive recursion, counting every call.
     *
     * <p>The single-element array trick allows the recursive method to mutate
     * the counter without needing a mutable field or a wrapper object.</p>
     *
     * @param n         the Fibonacci index; must be non-negative
     * @param callCount a single-element array; element [0] is incremented on each call
     * @return the nth Fibonacci number
     */
    private static int naiveFib(int n, int[] callCount) {
        // Count every invocation — this is what reveals the exponential explosion.
        callCount[0]++;

        // Base cases: the sequence is defined to start with 0 and 1.
        if (n <= 1) return n;

        // Recursive case: each call spawns two sub-calls, doubling the work.
        return naiveFib(n - 1, callCount) + naiveFib(n - 2, callCount);
    }

    // =========================================================================
    // EXAMPLE 3 - MEMOIZED FIBONACCI
    // =========================================================================

    /**
     * Demonstrates memoized Fibonacci using a {@link HashMap} cache and
     * compares its call count directly against the naive version.
     *
     * <p>Memoization stores each computed result the first time it is needed.
     * Subsequent requests for the same value return the cached answer in O(1),
     * collapsing the exponential call tree into a linear sequence.</p>
     */
    private static void showMemoizedFibonacci() {
        printSection("EXAMPLE 3 - MEMOIZED FIBONACCI (LINEAR TIME)");

        System.out.println("  Same formula: fib(n) = fib(n-1) + fib(n-2)");
        System.out.println("  Difference: results are CACHED in a HashMap after first computation.");
        System.out.println("  Cache hit -> return instantly, no further recursion.");
        System.out.println();
        System.out.printf("  %-8s %-12s %-14s %-14s %-10s%n",
                "n", "fib(n)", "naive calls", "memo calls", "speedup");
        System.out.println("  " + "-".repeat(58));

        for (int n = 0; n <= 20; n++) {
            // Naive call count
            int[] naiveCount = {0};
            int naiveResult = naiveFib(n, naiveCount);

            // Memoized call count — fresh cache per n so counts are comparable
            int[] memoCount = {0};
            Map<Integer, Long> cache = new HashMap<>();
            long memoResult = memoFib(n, cache, memoCount);

            // WHY verify equality? To prove memoization produces the same answer.
            assert naiveResult == memoResult : "Mismatch at n=" + n;

            // Speedup ratio: how many times fewer calls does memoization make?
            double speedup = naiveCount[0] == 0 ? 1.0 : (double) naiveCount[0] / memoCount[0];

            System.out.printf("  %-8d %-12d %-14d %-14d %.1fx%n",
                    n, memoResult, naiveCount[0], memoCount[0], speedup);
        }

        System.out.println();
        System.out.println("  Memoized call count grows by exactly 2 per increment of n (O(n)).");
        System.out.println("  Naive call count roughly doubles per increment (O(2^n)).");
        System.out.println();
        System.out.println("  The cache (HashMap) trades memory for time:");
        System.out.println("    Space: O(n) to store n cached values.");
        System.out.println("    Time:  O(n) — each unique sub-problem solved exactly once.");
        System.out.println();
    }

    /**
     * Computes the nth Fibonacci number using memoization (top-down dynamic programming).
     *
     * <p>Before computing, the cache is checked. If the result is already stored,
     * it is returned immediately without any further recursion. Otherwise the
     * result is computed, stored, and then returned.</p>
     *
     * @param n         the Fibonacci index; must be non-negative
     * @param cache     a map from index to previously computed Fibonacci values
     * @param callCount a single-element array; element [0] is incremented on each call
     * @return the nth Fibonacci number
     */
    private static long memoFib(int n, Map<Integer, Long> cache, int[] callCount) {
        // Count every invocation — even cache hits count as one call.
        callCount[0]++;

        // Base cases: defined values that anchor the recursion.
        if (n <= 1) return n;

        // CACHE CHECK: if we have already computed fib(n), return it immediately.
        // This is the key step that eliminates redundant sub-tree recomputation.
        if (cache.containsKey(n)) {
            return cache.get(n);
        }

        // COMPUTE: first time we see this n, recurse normally.
        long result = memoFib(n - 1, cache, callCount) + memoFib(n - 2, cache, callCount);

        // STORE: save the result so future calls for the same n are instant.
        cache.put(n, result);

        return result;
    }

    // =========================================================================
    // EXAMPLE 4 - RECURSIVE BINARY SEARCH
    // =========================================================================

    /**
     * Demonstrates recursive binary search on a sorted integer array.
     *
     * <p>Binary search is a natural fit for recursion: at each step the problem
     * is halved, and the base cases (found or not found) are trivially simple.
     * Time complexity: O(log n).</p>
     */
    private static void showBinarySearch() {
        printSection("EXAMPLE 4 - RECURSIVE BINARY SEARCH");

        System.out.println("  Binary search requires a SORTED array.");
        System.out.println("  At each step: compare target with the middle element.");
        System.out.println("    - Equal   -> found, return index");
        System.out.println("    - Target < middle -> search LEFT half");
        System.out.println("    - Target > middle -> search RIGHT half");
        System.out.println("  Base case: low > high -> target not in array, return -1");
        System.out.println("  Time complexity: O(log n)");
        System.out.println();

        int[] sorted = {2, 5, 8, 12, 16, 23, 38, 45, 56, 72, 91};
        System.out.println("  Array: " + Arrays.toString(sorted));
        System.out.println();

        // Test several targets: present values, missing values, boundary values.
        int[] targets = {2, 23, 91, 56, 7, 100, 1};
        for (int target : targets) {
            int index = binarySearch(sorted, target, 0, sorted.length - 1);
            if (index >= 0) {
                System.out.printf("    Search for %3d -> FOUND at index %d%n", target, index);
            } else {
                System.out.printf("    Search for %3d -> NOT FOUND (returned %d)%n", target, index);
            }
        }
        System.out.println();
    }

    /**
     * Searches for {@code target} in the sorted sub-array {@code arr[low..high]}
     * using recursive binary search.
     *
     * @param arr    a sorted integer array
     * @param target the value to search for
     * @param low    the inclusive lower bound of the current search range
     * @param high   the inclusive upper bound of the current search range
     * @return the index of {@code target} in {@code arr}, or {@code -1} if not found
     */
    private static int binarySearch(int[] arr, int target, int low, int high) {
        // BASE CASE: the search range is empty — target is not in the array.
        // This happens when every element has been eliminated by halving.
        if (low > high) return -1;

        // Compute the middle index. Using low + (high - low) / 2 instead of
        // (low + high) / 2 avoids integer overflow for very large indices.
        int mid = low + (high - low) / 2;

        if (arr[mid] == target) {
            // BASE CASE: found the target at the midpoint.
            return mid;
        } else if (target < arr[mid]) {
            // RECURSIVE CASE: target must be in the LEFT half — discard right half.
            return binarySearch(arr, target, low, mid - 1);
        } else {
            // RECURSIVE CASE: target must be in the RIGHT half — discard left half.
            return binarySearch(arr, target, mid + 1, high);
        }
    }

    // =========================================================================
    // EXAMPLE 5 - TOWER OF HANOI
    // =========================================================================

    /**
     * Solves and prints every move for the classic Tower of Hanoi puzzle
     * with 3 disks.
     *
     * <p>Tower of Hanoi is the canonical example of a problem that is
     * <em>trivial</em> to express recursively but very difficult to express
     * iteratively. The recursive insight: to move n disks from A to C,
     * first move n-1 disks out of the way to B, move disk n to C, then
     * move the n-1 disks from B to C.</p>
     *
     * <p>Number of moves required: 2^n - 1. For 3 disks: 7 moves.</p>
     */
    private static void showTowerOfHanoi() {
        printSection("EXAMPLE 5 - TOWER OF HANOI (3 DISKS)");

        System.out.println("  Rules:");
        System.out.println("    1. Move all disks from peg A to peg C.");
        System.out.println("    2. Only one disk may be moved at a time.");
        System.out.println("    3. A larger disk may never be placed on a smaller disk.");
        System.out.println();
        System.out.println("  Recursive insight:");
        System.out.println("    To move n disks from source to target using auxiliary:");
        System.out.println("      1. Move n-1 disks from source to auxiliary.");
        System.out.println("      2. Move disk n from source to target.");
        System.out.println("      3. Move n-1 disks from auxiliary to target.");
        System.out.println();
        System.out.println("  Base case: n == 1 -> move the single disk directly.");
        System.out.println("  Moves required for n disks: 2^n - 1");
        System.out.println();

        int disks = 3;
        int[] moveCount = {0};

        System.out.println("  Solving for " + disks + " disks (expect " + ((1 << disks) - 1) + " moves):");
        System.out.println();

        hanoi(disks, 'A', 'C', 'B', moveCount);

        System.out.println();
        System.out.println("  Total moves: " + moveCount[0]);
        System.out.println("  Formula check: 2^" + disks + " - 1 = " + ((1 << disks) - 1));
        System.out.println();
    }

    /**
     * Recursively solves the Tower of Hanoi and prints each move.
     *
     * @param n         the number of disks to move
     * @param source    the peg to move disks from
     * @param target    the peg to move disks to
     * @param auxiliary the peg used as temporary storage
     * @param moveCount a single-element array tracking the total number of moves
     */
    private static void hanoi(int n, char source, char target, char auxiliary, int[] moveCount) {
        // BASE CASE: only one disk — move it directly from source to target.
        if (n == 1) {
            moveCount[0]++;
            System.out.printf("  Move %2d: disk 1  from %c -> %c%n", moveCount[0], source, target);
            return;
        }

        // STEP 1: Move the top n-1 disks from source to auxiliary, using target as temp.
        // WHY? We need to expose the largest disk (disk n) at the bottom of source.
        hanoi(n - 1, source, auxiliary, target, moveCount);

        // STEP 2: Move the largest disk (disk n) directly from source to target.
        // This is always valid because all smaller disks are now on auxiliary.
        moveCount[0]++;
        System.out.printf("  Move %2d: disk %d  from %c -> %c%n", moveCount[0], n, source, target);

        // STEP 3: Move the n-1 disks from auxiliary to target, using source as temp.
        // WHY? Reassemble the tower on top of disk n at the target peg.
        hanoi(n - 1, auxiliary, target, source, moveCount);
    }

    // =========================================================================
    // EXAMPLE 6 - RECURSIVE SUM OF ARRAY
    // =========================================================================

    /**
     * Computes the sum of an integer array recursively using an index parameter
     * to track the current position.
     *
     * <p>This pattern — passing an index rather than slicing the array — is
     * efficient because it avoids creating new array objects on each call.
     * The same technique applies to many array-based recursive algorithms.</p>
     */
    private static void showSumOfArray() {
        printSection("EXAMPLE 6 - RECURSIVE SUM OF ARRAY");

        System.out.println("  Strategy: pass the current index as a parameter.");
        System.out.println("  Base case:      index == arr.length -> return 0 (nothing left to add)");
        System.out.println("  Recursive case: arr[index] + sumArray(arr, index + 1)");
        System.out.println();
        System.out.println("  WHY use an index instead of slicing the array?");
        System.out.println("    Array slicing (Arrays.copyOfRange) allocates a new array each call.");
        System.out.println("    Passing an index is O(1) — no allocation, no copying.");
        System.out.println();

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {10, 20, 30};
        int[] arr3 = {};
        int[] arr4 = {-5, 15, -3, 8, 2};

        System.out.println("  Test cases:");
        System.out.printf("    sumArray(%s) = %d%n", Arrays.toString(arr1), sumArray(arr1, 0));
        System.out.printf("    sumArray(%s) = %d%n", Arrays.toString(arr2), sumArray(arr2, 0));
        System.out.printf("    sumArray(%s) = %d  (empty array)%n", Arrays.toString(arr3), sumArray(arr3, 0));
        System.out.printf("    sumArray(%s) = %d  (mixed signs)%n", Arrays.toString(arr4), sumArray(arr4, 0));
        System.out.println();

        // Show the call trace for a small array to make the index progression visible.
        System.out.println("  Call trace for sumArray([3, 7, 2], 0):");
        System.out.println("    sumArray([3,7,2], 0) = 3 + sumArray([3,7,2], 1)");
        System.out.println("                              = 3 + (7 + sumArray([3,7,2], 2))");
        System.out.println("                                        = 3 + (7 + (2 + sumArray([3,7,2], 3)))");
        System.out.println("                                                        = 3 + (7 + (2 + 0))");
        System.out.println("                                                        = 3 + (7 + 2)");
        System.out.println("                                                        = 3 + 9");
        System.out.println("                                                        = 12");
        System.out.println();
    }

    /**
     * Returns the sum of all elements in {@code arr} starting from {@code index}.
     *
     * <p>The index parameter advances by 1 on each recursive call, moving
     * toward the base case ({@code index == arr.length}) without modifying
     * the original array.</p>
     *
     * @param arr   the integer array to sum
     * @param index the current position in the array; start with 0
     * @return the sum of {@code arr[index], arr[index+1], ..., arr[arr.length-1]}
     */
    private static int sumArray(int[] arr, int index) {
        // BASE CASE: we have processed every element — the sum of nothing is 0.
        if (index == arr.length) return 0;

        // RECURSIVE CASE: add the current element to the sum of the remaining elements.
        // index + 1 moves us one step closer to the base case on every call.
        return arr[index] + sumArray(arr, index + 1);
    }

    // =========================================================================
    // EXAMPLE 7 - RECURSIVE STRING REVERSAL
    // =========================================================================

    /**
     * Reverses a string recursively by peeling off the first character and
     * appending it after the reversal of the remaining substring.
     *
     * <p>This demonstrates that recursion works on strings just as naturally
     * as on numbers and arrays. The base case is an empty or single-character
     * string, which is already its own reverse.</p>
     */
    private static void showReverseString() {
        printSection("EXAMPLE 7 - RECURSIVE STRING REVERSAL");

        System.out.println("  Strategy: peel the first character, reverse the rest, append first at end.");
        System.out.println("  Base case:      s.length() <= 1 -> return s (already reversed)");
        System.out.println("  Recursive case: reverse(s.substring(1)) + s.charAt(0)");
        System.out.println();
        System.out.println("  Call trace for reverse(\"hello\"):");
        System.out.println("    reverse(\"hello\") = reverse(\"ello\") + 'h'");
        System.out.println("                     = (reverse(\"llo\") + 'e') + 'h'");
        System.out.println("                     = ((reverse(\"lo\") + 'l') + 'e') + 'h'");
        System.out.println("                     = (((reverse(\"o\") + 'l') + 'l') + 'e') + 'h'");
        System.out.println("                     = ((((\"o\") + 'l') + 'l') + 'e') + 'h'");
        System.out.println("                     = \"olleh\"");
        System.out.println();

        String[] testStrings = {"hello", "Java", "recursion", "a", "", "racecar", "12345"};

        System.out.println("  Test cases:");
        for (String s : testStrings) {
            String reversed = reverseString(s);
            // WHY check palindrome? It's a natural bonus insight — a string that
            // equals its own reverse is a palindrome.
            boolean isPalindrome = s.equals(reversed);
            System.out.printf("    reverse(\"%-10s\") = \"%-10s\"%s%n",
                    s + "\"", reversed + "\"",
                    isPalindrome && !s.isEmpty() ? "  <- palindrome" : "");
        }
        System.out.println();
    }

    /**
     * Returns the reverse of the given string using recursion.
     *
     * <p>Each call peels off the first character ({@code charAt(0)}) and
     * appends it to the end of the reversal of the remaining substring.
     * The recursion depth equals the length of the string.</p>
     *
     * @param s the string to reverse; must not be null
     * @return the characters of {@code s} in reverse order
     */
    private static String reverseString(String s) {
        // BASE CASE: a string of length 0 or 1 is already its own reverse.
        if (s.length() <= 1) return s;

        // RECURSIVE CASE: reverse everything after the first character,
        // then append the first character at the very end.
        // s.substring(1) is strictly shorter than s, guaranteeing convergence.
        return reverseString(s.substring(1)) + s.charAt(0);
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
     *
     * <p>Centralising formatting logic here means changing the style requires
     * editing only this method — the DRY principle (Don't Repeat Yourself).</p>
     *
     * @param title the section title to display
     */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int padding = (SEPARATOR.length() - title.length() - 2) / 2;
        String pad = " ".repeat(Math.max(0, padding));
        System.out.println(pad + " " + title);
        System.out.println(SEPARATOR);
    }
}
