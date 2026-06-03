/**
 * <h1>Module 05 — Recursion: Challenge</h1>
 *
 * <p>This is the hands-on challenge file for Module 05. Your goal is to implement
 * five recursive methods by replacing each {@code TODO} marker with working code.
 * Each method has a clearly stated base case, a recursive case, and a set of
 * expected results you can verify by running {@code main}.</p>
 *
 * <hr>
 *
 * <h2>Challenge Tasks</h2>
 * <ol>
 *   <li><b>power(int base, int exp)</b> — recursive exponentiation without
 *       {@code Math.pow}; base case {@code exp == 0} returns {@code 1}.</li>
 *   <li><b>sumDigits(int n)</b> — recursive digit sum using
 *       {@code n % 10 + sumDigits(n / 10)}; base case {@code n < 10}.</li>
 *   <li><b>countDown(int n)</b> — recursive countdown printing
 *       {@code n, n-1, ..., 1}, then {@code "Blast off!"}; base case
 *       {@code n == 0}.</li>
 *   <li><b>isSorted(int[] arr, int index)</b> — recursive ascending-order
 *       check; base case {@code index >= arr.length - 1} returns {@code true}.</li>
 *   <li><b>flattenString(String s, int depth)</b> — recursively concatenates
 *       {@code s} repeated {@code depth} times, e.g.
 *       {@code flattenString("ab", 3) = "ababab"}; base case {@code depth == 1}
 *       returns {@code s}.</li>
 * </ol>
 *
 * <hr>
 *
 * <h2>How to Use This File</h2>
 * <ol>
 *   <li>Read the Javadoc and inline comments for each method.</li>
 *   <li>Replace the {@code TODO} stub body with your implementation.</li>
 *   <li>Run {@code main} — compare "Your results" against "Expected results".</li>
 *   <li>Once all tasks pass, scroll to the bottom and read the full
 *       {@code ChallengeSolution} to compare approaches.</li>
 * </ol>
 *
 * <hr>
 *
 * <h2>Recursion Reminder</h2>
 * <p>Every correct recursive method must satisfy two laws:</p>
 * <pre>
 *  LAW 1 — BASE CASE:      at least one input for which the method returns
 *                           a result directly, without calling itself again.
 *  LAW 2 — RECURSIVE CASE: the method calls itself with an argument that is
 *                           strictly closer to the base case.
 * </pre>
 *
 * @author  LearningApp — Module 05
 * @version 1.0
 * @since   Java 21
 * @see     Theory
 * @see     Examples
 */
package module05_recursion;

/**
 * Hands-on challenge class for Module 05 — Recursion.
 *
 * <p>Each task has a stub method with a {@code TODO} comment. Implement the
 * method body, then run {@code main} to verify your output against the
 * expected results printed alongside each test.</p>
 *
 * <p>A fully commented-out {@code ChallengeSolution} class appears at the
 * bottom of this file. Read it only after attempting each task yourself.</p>
 */
public class Challenge {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // -------------------------------------------------------------------------

    /** Separator line used to visually divide console sections. */
    private static final String SEPARATOR = "=".repeat(60);

    // -------------------------------------------------------------------------
    // ENTRY POINT
    // -------------------------------------------------------------------------

    /**
     * Program entry point — runs all five challenge tasks in order.
     *
     * <p>Each task prints its expected results followed by your results so you
     * can compare them side by side. A mismatch means the implementation needs
     * to be revisited.</p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        printSection("MODULE 05 - RECURSION: CHALLENGE");
        System.out.println("  Implement each TODO method, then run this class to verify.");
        System.out.println();

        runTask1();
        runTask2();
        runTask3();
        runTask4();
        runTask5();

        printSection("END OF MODULE 05 - CHALLENGE");
        System.out.println("  Compare your output with the SOLUTION at the bottom of this file.");
        System.out.println();
    }

    // =========================================================================
    // TASK 1 - RECURSIVE EXPONENTIATION
    // =========================================================================

    /**
     * Runs the test harness for Task 1 — {@link #power(int, int)}.
     *
     * <p>Expected output:
     * <pre>
     *   power(2, 0)  = 1
     *   power(2, 1)  = 2
     *   power(2, 10) = 1024
     *   power(3, 4)  = 81
     *   power(5, 3)  = 125
     *   power(7, 0)  = 1
     * </pre>
     */
    private static void runTask1() {
        printSection("TASK 1 - power(base, exp)");
        System.out.println("  Implement recursive exponentiation WITHOUT using Math.pow.");
        System.out.println("  Base case:      exp == 0  -> return 1  (anything^0 = 1)");
        System.out.println("  Recursive case: base * power(base, exp - 1)");
        System.out.println();
        System.out.println("  Expected results:");
        System.out.println("    power(2, 0)  = 1");
        System.out.println("    power(2, 1)  = 2");
        System.out.println("    power(2, 10) = 1024");
        System.out.println("    power(3, 4)  = 81");
        System.out.println("    power(5, 3)  = 125");
        System.out.println("    power(7, 0)  = 1");
        System.out.println();
        System.out.println("  Your results:");
        System.out.printf("    power(2, 0)  = %d%n", power(2, 0));
        System.out.printf("    power(2, 1)  = %d%n", power(2, 1));
        System.out.printf("    power(2, 10) = %d%n", power(2, 10));
        System.out.printf("    power(3, 4)  = %d%n", power(3, 4));
        System.out.printf("    power(5, 3)  = %d%n", power(5, 3));
        System.out.printf("    power(7, 0)  = %d%n", power(7, 0));
        System.out.println();
    }

    /**
     * Computes {@code base} raised to the power {@code exp} using recursion.
     *
     * <p>Do NOT use {@code Math.pow}. Implement this purely with recursion.</p>
     *
     * <p><b>Recursive structure:</b>
     * <pre>
     *   power(base, 0)   = 1                        // base case
     *   power(base, exp) = base * power(base, exp-1) // recursive case
     * </pre>
     *
     * <p><b>Call trace for power(2, 3):</b>
     * <pre>
     *   power(2, 3) = 2 * power(2, 2)
     *               = 2 * (2 * power(2, 1))
     *               = 2 * (2 * (2 * power(2, 0)))
     *               = 2 * (2 * (2 * 1))
     *               = 8
     * </pre>
     *
     * <p><b>Hints:</b>
     * <ul>
     *   <li>Base case: any number raised to the power 0 equals 1.</li>
     *   <li>Recursive case: {@code base^exp = base * base^(exp-1)}.</li>
     *   <li>Each call reduces {@code exp} by 1, converging toward the base case.</li>
     * </ul>
     *
     * @param base the base number
     * @param exp  the exponent; must be non-negative
     * @return {@code base} raised to the power {@code exp}
     */
    private static long power(int base, int exp) {
        // TODO 1: implement recursive exponentiation
        // Step 1: write the base case  -> if (exp == 0) return 1;
        // Step 2: write the recursive case -> return base * power(base, exp - 1);
        return 0; // replace this line with your implementation
    }

    // =========================================================================
    // TASK 2 - RECURSIVE DIGIT SUM
    // =========================================================================

    /**
     * Runs the test harness for Task 2 — {@link #sumDigits(int)}.
     *
     * <p>Expected output:
     * <pre>
     *   sumDigits(0)    = 0
     *   sumDigits(5)    = 5
     *   sumDigits(12)   = 3
     *   sumDigits(493)  = 16
     *   sumDigits(9999) = 36
     * </pre>
     */
    private static void runTask2() {
        printSection("TASK 2 - sumDigits(n)");
        System.out.println("  Compute the sum of all digits of n using recursion.");
        System.out.println("  Example: sumDigits(493) = 4 + 9 + 3 = 16");
        System.out.println();
        System.out.println("  Hints:");
        System.out.println("    - The last digit of n is:      n % 10");
        System.out.println("    - The remaining digits are:    n / 10  (integer division)");
        System.out.println("    - Base case:      n < 10 -> return n  (single digit)");
        System.out.println("    - Recursive case: (n % 10) + sumDigits(n / 10)");
        System.out.println();
        System.out.println("  Expected results:");
        System.out.println("    sumDigits(0)    = 0");
        System.out.println("    sumDigits(5)    = 5");
        System.out.println("    sumDigits(12)   = 3");
        System.out.println("    sumDigits(493)  = 16");
        System.out.println("    sumDigits(9999) = 36");
        System.out.println();
        System.out.println("  Your results:");
        System.out.printf("    sumDigits(0)    = %d%n", sumDigits(0));
        System.out.printf("    sumDigits(5)    = %d%n", sumDigits(5));
        System.out.printf("    sumDigits(12)   = %d%n", sumDigits(12));
        System.out.printf("    sumDigits(493)  = %d%n", sumDigits(493));
        System.out.printf("    sumDigits(9999) = %d%n", sumDigits(9999));
        System.out.println();
    }

    /**
     * Returns the sum of all decimal digits of {@code n} using recursion.
     *
     * <p>The key insight: peel off the last digit with {@code % 10}, then
     * recurse on the remaining digits obtained via integer division {@code / 10}.
     * The problem shrinks by one digit on every call.</p>
     *
     * <p><b>Recursive structure:</b>
     * <pre>
     *   sumDigits(n)   = n                          // base case: n < 10
     *   sumDigits(n)   = (n % 10) + sumDigits(n/10) // recursive case
     * </pre>
     *
     * <p><b>Call trace for sumDigits(493):</b>
     * <pre>
     *   sumDigits(493) = (493 % 10) + sumDigits(493 / 10)
     *                  = 3 + sumDigits(49)
     *                  = 3 + (9 + sumDigits(4))
     *                  = 3 + (9 + 4)   // base case: 4 < 10
     *                  = 16
     * </pre>
     *
     * @param n a non-negative integer
     * @return the sum of all digits of {@code n}
     */
    private static int sumDigits(int n) {
        // TODO 2: implement recursive digit sum
        // Step 1: base case  -> if (n < 10) return n;
        // Step 2: recursive case -> return (n % 10) + sumDigits(n / 10);
        return 0; // replace this line with your implementation
    }

    // =========================================================================
    // TASK 3 - RECURSIVE COUNTDOWN
    // =========================================================================

    /**
     * Runs the test harness for Task 3 — {@link #countDown(int)}.
     *
     * <p>Expected output for {@code countDown(5)}:
     * <pre>
     *   5
     *   4
     *   3
     *   2
     *   1
     *   Blast off!
     * </pre>
     */
    private static void runTask3() {
        printSection("TASK 3 - countDown(n)");
        System.out.println("  Print n, n-1, ..., 1, then print \"Blast off!\"");
        System.out.println("  Base case:      n == 0 -> print \"Blast off!\" and return");
        System.out.println("  Recursive case: print n, then call countDown(n - 1)");
        System.out.println();
        System.out.println("  Expected output for countDown(5):");
        System.out.println("    5");
        System.out.println("    4");
        System.out.println("    3");
        System.out.println("    2");
        System.out.println("    1");
        System.out.println("    Blast off!");
        System.out.println();
        System.out.println("  Your output for countDown(5):");
        countDown(5);
        System.out.println();
    }

    /**
     * Prints a countdown from {@code n} down to 1, then prints {@code "Blast off!"}.
     *
     * <p>The print statement must come <em>before</em> the recursive call so that
     * numbers appear in descending order ({@code n, n-1, ..., 1}). Placing the
     * print <em>after</em> the recursive call would produce ascending order
     * ({@code 1, 2, ..., n}) — try it to understand why.</p>
     *
     * <p><b>Recursive structure:</b>
     * <pre>
     *   countDown(0) -> prints "Blast off!" and returns   // base case
     *   countDown(n) -> prints n, then countDown(n - 1)   // recursive case
     * </pre>
     *
     * <p><b>Call trace for countDown(3):</b>
     * <pre>
     *   countDown(3): prints 3, calls countDown(2)
     *     countDown(2): prints 2, calls countDown(1)
     *       countDown(1): prints 1, calls countDown(0)
     *         countDown(0): prints "Blast off!", returns  // base case
     * </pre>
     *
     * @param n the starting countdown value; must be non-negative
     */
    private static void countDown(int n) {
        // TODO 3: implement recursive countdown
        // Step 1: base case  -> if (n == 0) { System.out.println("Blast off!"); return; }
        // Step 2: print n BEFORE the recursive call (so output is descending)
        // Step 3: recursive case -> countDown(n - 1);
    }

    // =========================================================================
    // TASK 4 - RECURSIVE SORTED CHECK
    // =========================================================================

    /**
     * Runs the test harness for Task 4 — {@link #isSorted(int[], int)}.
     *
     * <p>Expected output:
     * <pre>
     *   isSorted([1, 3, 5, 7, 9], 0) = true
     *   isSorted([1, 2, 2, 3], 0)    = true   (equal elements are fine)
     *   isSorted([5, 3, 1], 0)       = false
     *   isSorted([1, 2, 5, 4, 6], 0) = false
     *   isSorted([42], 0)            = true   (single element)
     *   isSorted([], 0)              = true   (empty array)
     * </pre>
     */
    private static void runTask4() {
        printSection("TASK 4 - isSorted(arr, index)");
        System.out.println("  Return true if arr is sorted in ascending (non-decreasing) order.");
        System.out.println("  Use an index parameter to track the current position.");
        System.out.println();
        System.out.println("  Hints:");
        System.out.println("    - Base case:      index >= arr.length - 1 -> return true");
        System.out.println("      (reached the last element without finding a violation)");
        System.out.println("    - Violation case: arr[index] > arr[index + 1] -> return false");
        System.out.println("    - Recursive case: return isSorted(arr, index + 1)");
        System.out.println();
        System.out.println("  Expected results:");
        System.out.println("    isSorted([1, 3, 5, 7, 9], 0) = true");
        System.out.println("    isSorted([1, 2, 2, 3], 0)    = true   (equal elements are fine)");
        System.out.println("    isSorted([5, 3, 1], 0)       = false");
        System.out.println("    isSorted([1, 2, 5, 4, 6], 0) = false");
        System.out.println("    isSorted([42], 0)            = true   (single element)");
        System.out.println("    isSorted([], 0)              = true   (empty array)");
        System.out.println();
        System.out.println("  Your results:");
        System.out.printf("    isSorted([1,3,5,7,9], 0) = %b%n", isSorted(new int[]{1, 3, 5, 7, 9}, 0));
        System.out.printf("    isSorted([1,2,2,3], 0)   = %b%n", isSorted(new int[]{1, 2, 2, 3}, 0));
        System.out.printf("    isSorted([5,3,1], 0)     = %b%n", isSorted(new int[]{5, 3, 1}, 0));
        System.out.printf("    isSorted([1,2,5,4,6], 0) = %b%n", isSorted(new int[]{1, 2, 5, 4, 6}, 0));
        System.out.printf("    isSorted([42], 0)        = %b%n", isSorted(new int[]{42}, 0));
        System.out.printf("    isSorted([], 0)          = %b%n", isSorted(new int[]{}, 0));
        System.out.println();
    }

    /**
     * Returns {@code true} if {@code arr} is sorted in non-decreasing order,
     * starting the check from {@code index}.
     *
     * <p>The index parameter advances by 1 on each recursive call, comparing
     * adjacent pairs until either a violation is found or the end is reached.
     * No new arrays are created — only the index changes, making this O(1)
     * extra space per call.</p>
     *
     * <p><b>Recursive structure:</b>
     * <pre>
     *   isSorted(arr, index) = true                        // base case: index >= arr.length-1
     *   isSorted(arr, index) = false                       // violation: arr[index] > arr[index+1]
     *   isSorted(arr, index) = isSorted(arr, index + 1)   // recursive case
     * </pre>
     *
     * <p><b>Call trace for isSorted([1, 3, 2], 0):</b>
     * <pre>
     *   isSorted([1,3,2], 0): 1 <= 3, recurse
     *     isSorted([1,3,2], 1): 3 > 2 -> return false  // violation found
     *   returns false
     * </pre>
     *
     * @param arr   the integer array to check
     * @param index the current position; start with {@code 0} for a full array check
     * @return {@code true} if {@code arr[index..arr.length-1]} is non-decreasing,
     *         {@code false} otherwise
     */
    private static boolean isSorted(int[] arr, int index) {
        // TODO 4: implement recursive sorted check
        // Step 1: base case  -> if (index >= arr.length - 1) return true;
        // Step 2: violation  -> if (arr[index] > arr[index + 1]) return false;
        // Step 3: recursive case -> return isSorted(arr, index + 1);
        return false; // replace this line with your implementation
    }

    // =========================================================================
    // TASK 5 - RECURSIVE STRING FLATTENING
    // =========================================================================

    /**
     * Runs the test harness for Task 5 — {@link #flattenString(String, int)}.
     *
     * <p>Expected output:
     * <pre>
     *   flattenString("ab", 1) = "ab"
     *   flattenString("ab", 2) = "abab"
     *   flattenString("ab", 3) = "ababab"
     *   flattenString("x",  5) = "xxxxx"
     *   flattenString("hi", 4) = "hihihihi"
     *   flattenString("z",  1) = "z"
     * </pre>
     */
    private static void runTask5() {
        printSection("TASK 5 - flattenString(s, depth)");

        // -----------------------------------------------------------------------
        // FLATTEN THOUGHT EXERCISE
        //
        // Imagine you have a nested structure like a Russian doll:
        //   Doll(Doll(Doll("core")))
        //
        // To "flatten" it means to extract the innermost value by unwrapping
        // each layer one at a time. This is a recursive process:
        //
        //   flatten(Doll(Doll(Doll("core"))))
        //     = flatten(Doll(Doll("core")))       // unwrap one layer
        //       = flatten(Doll("core"))            // unwrap one layer
        //         = "core"                         // base case: no more layers
        //
        // Applied to flattenString("ab", 3):
        //   flattenString("ab", 3) = "ab" + flattenString("ab", 2)
        //                          = "ab" + ("ab" + flattenString("ab", 1))
        //                          = "ab" + ("ab" + "ab")   // base case: depth == 1
        //                          = "ababab"
        //
        // Recursive thinking steps:
        //   1. IDENTIFY the base case: depth == 1 -> return s (one copy of s)
        //   2. IDENTIFY the recursive case: s + flattenString(s, depth - 1)
        //   3. VERIFY convergence: depth - 1 always moves toward depth == 1
        //   4. VERIFY correctness: flattenString("ab", 1) = "ab" -- correct
        //   5. VERIFY the recursive case: flattenString("ab", 2)
        //        = "ab" + flattenString("ab", 1)
        //        = "ab" + "ab"
        //        = "abab" -- correct
        // -----------------------------------------------------------------------

        System.out.println("  Repeat string s exactly depth times using recursion.");
        System.out.println("  Base case:      depth == 1 -> return s  (one copy)");
        System.out.println("  Recursive case: s + flattenString(s, depth - 1)");
        System.out.println();
        System.out.println("  Recursive thinking steps (see comments in source):");
        System.out.println("    1. Base case:   depth == 1 -> return s");
        System.out.println("    2. Recursive:   prepend s, recurse with depth - 1");
        System.out.println("    3. Convergence: depth shrinks by 1 each call -> reaches 1");
        System.out.println("    4. Correctness: flattenString(\"ab\", 1) = \"ab\" (one copy)");
        System.out.println("    5. Verify:      flattenString(\"ab\", 2) = \"ab\" + \"ab\" = \"abab\"");
        System.out.println();
        System.out.println("  Expected results:");
        System.out.println("    flattenString(\"ab\", 1) = \"ab\"");
        System.out.println("    flattenString(\"ab\", 2) = \"abab\"");
        System.out.println("    flattenString(\"ab\", 3) = \"ababab\"");
        System.out.println("    flattenString(\"x\",  5) = \"xxxxx\"");
        System.out.println("    flattenString(\"hi\", 4) = \"hihihihi\"");
        System.out.println("    flattenString(\"z\",  1) = \"z\"");
        System.out.println();
        System.out.println("  Your results:");
        System.out.printf("    flattenString(\"ab\", 1) = \"%s\"%n", flattenString("ab", 1));
        System.out.printf("    flattenString(\"ab\", 2) = \"%s\"%n", flattenString("ab", 2));
        System.out.printf("    flattenString(\"ab\", 3) = \"%s\"%n", flattenString("ab", 3));
        System.out.printf("    flattenString(\"x\",  5) = \"%s\"%n", flattenString("x",  5));
        System.out.printf("    flattenString(\"hi\", 4) = \"%s\"%n", flattenString("hi", 4));
        System.out.printf("    flattenString(\"z\",  1) = \"%s\"%n", flattenString("z",  1));
        System.out.println();
    }

    /**
     * Returns the string {@code s} repeated {@code depth} times using recursion.
     *
     * <p>This method models the "flatten" thought exercise: each recursive call
     * peels off one repetition (one layer of the nested structure) until only
     * one repetition remains (the base case).</p>
     *
     * <p><b>Recursive structure:</b>
     * <pre>
     *   flattenString(s, 1)     = s                              // base case
     *   flattenString(s, depth) = s + flattenString(s, depth-1)  // recursive case
     * </pre>
     *
     * <p><b>Call trace for flattenString("ab", 3):</b>
     * <pre>
     *   flattenString("ab", 3) = "ab" + flattenString("ab", 2)
     *                          = "ab" + ("ab" + flattenString("ab", 1))
     *                          = "ab" + ("ab" + "ab")   // base case: depth == 1
     *                          = "ababab"
     * </pre>
     *
     * <p><b>Recursive thinking steps:</b>
     * <ol>
     *   <li>Base case: {@code depth == 1} — one copy of {@code s}, return {@code s}.</li>
     *   <li>Recursive case: prepend {@code s} to the result of repeating {@code s}
     *       {@code depth - 1} more times.</li>
     *   <li>Convergence: {@code depth - 1} is strictly less than {@code depth},
     *       so the base case ({@code depth == 1}) is always reached.</li>
     * </ol>
     *
     * @param s     the string to repeat; must not be {@code null}
     * @param depth the number of times to repeat {@code s}; must be {@code >= 1}
     * @return {@code s} concatenated {@code depth} times
     */
    private static String flattenString(String s, int depth) {
        // TODO 5: implement recursive string repetition
        // Step 1: base case  -> if (depth == 1) return s;
        // Step 2: recursive case -> return s + flattenString(s, depth - 1);
        return ""; // replace this line with your implementation
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
     *
     * <p>Centralising formatting logic here means changing the visual style
     * requires editing only this one method — the DRY principle
     * (Don't Repeat Yourself).</p>
     *
     * @param title the section title to display inside the header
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


// =============================================================================
// SOLUTION — Read only after attempting the challenge yourself!
// =============================================================================
//
// package module05_recursion;
//
// /**
//  * Module 05 — Recursion: Challenge SOLUTION (fully commented out).
//  *
//  * <p>Each solution method is annotated with:
//  * <ul>
//  *   <li>KEY INSIGHT — the core recursive idea</li>
//  *   <li>BASE CASE — what stops the recursion</li>
//  *   <li>RECURSIVE CASE — how the problem shrinks each call</li>
//  *   <li>CONVERGENCE — why the base case is always reached</li>
//  * </ul>
//  */
// class ChallengeSolution {
//
//     public static void main(String[] args) {
//         // TASK 1 - power
//         System.out.println(power(2, 0));   // 1
//         System.out.println(power(2, 10));  // 1024
//         System.out.println(power(3, 4));   // 81
//         System.out.println(power(5, 3));   // 125
//         System.out.println(power(7, 0));   // 1
//
//         // TASK 2 - sumDigits
//         System.out.println(sumDigits(0));    // 0
//         System.out.println(sumDigits(5));    // 5
//         System.out.println(sumDigits(12));   // 3
//         System.out.println(sumDigits(493));  // 16
//         System.out.println(sumDigits(9999)); // 36
//
//         // TASK 3 - countDown
//         countDown(5);  // 5 4 3 2 1 Blast off!
//
//         // TASK 4 - isSorted
//         System.out.println(isSorted(new int[]{1, 3, 5, 7, 9}, 0)); // true
//         System.out.println(isSorted(new int[]{1, 2, 2, 3}, 0));    // true
//         System.out.println(isSorted(new int[]{5, 3, 1}, 0));       // false
//         System.out.println(isSorted(new int[]{1, 2, 5, 4, 6}, 0)); // false
//         System.out.println(isSorted(new int[]{42}, 0));            // true
//         System.out.println(isSorted(new int[]{}, 0));              // true
//
//         // TASK 5 - flattenString
//         System.out.println(flattenString("ab", 1)); // ab
//         System.out.println(flattenString("ab", 2)); // abab
//         System.out.println(flattenString("ab", 3)); // ababab
//         System.out.println(flattenString("x",  5)); // xxxxx
//         System.out.println(flattenString("hi", 4)); // hihihihi
//     }
//
//     // -------------------------------------------------------------------------
//     // TASK 1 SOLUTION - power(base, exp)
//     // -------------------------------------------------------------------------
//     // KEY INSIGHT: base^exp = base * base^(exp-1)
//     // Each call reduces exp by 1, converging toward the base case (exp == 0).
//     // base^0 = 1 by mathematical definition (any number to the power 0 is 1).
//     //
//     // BASE CASE:      exp == 0 -> return 1
//     // RECURSIVE CASE: return base * power(base, exp - 1)
//     // CONVERGENCE:    exp decreases by 1 each call; reaches 0 after exp calls.
//     //
//     private static long power(int base, int exp) {
//         // Base case: anything raised to the power 0 equals 1.
//         if (exp == 0) return 1;
//
//         // Recursive case: multiply base by the result of base^(exp-1).
//         // exp - 1 guarantees we move toward the base case on every call.
//         return base * power(base, exp - 1);
//     }
//
//     // -------------------------------------------------------------------------
//     // TASK 2 SOLUTION - sumDigits(n)
//     // -------------------------------------------------------------------------
//     // KEY INSIGHT: peel off the last digit with % 10, recurse on the rest with / 10.
//     // The number of digits shrinks by one on every call.
//     //
//     // BASE CASE:      n < 10 -> return n  (single digit is its own digit sum)
//     // RECURSIVE CASE: return (n % 10) + sumDigits(n / 10)
//     // CONVERGENCE:    n / 10 removes one digit each call; reaches a single digit.
//     //
//     // Call trace for sumDigits(493):
//     //   sumDigits(493) = 3 + sumDigits(49)
//     //                  = 3 + (9 + sumDigits(4))
//     //                  = 3 + (9 + 4)   <- base case: 4 < 10
//     //                  = 16
//     //
//     private static int sumDigits(int n) {
//         // Base case: a single digit is its own digit sum.
//         if (n < 10) return n;
//
//         // Recursive case: last digit + sum of remaining digits.
//         // n / 10 removes the last digit, shrinking the problem each call.
//         return (n % 10) + sumDigits(n / 10);
//     }
//
//     // -------------------------------------------------------------------------
//     // TASK 3 SOLUTION - countDown(n)
//     // -------------------------------------------------------------------------
//     // KEY INSIGHT: print BEFORE the recursive call to get descending order.
//     // If you print AFTER the call, the output would be ascending (1, 2, ..., n)
//     // because the deepest frame (n=1) would print first during the unwind phase.
//     //
//     // BASE CASE:      n == 0 -> print "Blast off!" and return
//     // RECURSIVE CASE: print n, then countDown(n - 1)
//     // CONVERGENCE:    n decreases by 1 each call; reaches 0 after n calls.
//     //
//     private static void countDown(int n) {
//         // Base case: countdown is complete — announce launch.
//         if (n == 0) {
//             System.out.println("Blast off!");
//             return;
//         }
//
//         // Print BEFORE recursing so n appears before n-1, n-2, etc.
//         System.out.println(n);
//
//         // Recursive case: count down from n-1.
//         // n - 1 guarantees convergence toward the base case (n == 0).
//         countDown(n - 1);
//     }
//
//     // -------------------------------------------------------------------------
//     // TASK 4 SOLUTION - isSorted(arr, index)
//     // -------------------------------------------------------------------------
//     // KEY INSIGHT: check one adjacent pair per call.
//     // If arr[index] > arr[index+1], the array is NOT sorted — return false immediately.
//     // If we reach the last element without finding a violation, the array IS sorted.
//     //
//     // BASE CASE:      index >= arr.length - 1 -> return true
//     //                 (empty and single-element arrays are trivially sorted)
//     // VIOLATION CASE: arr[index] > arr[index + 1] -> return false
//     // RECURSIVE CASE: return isSorted(arr, index + 1)
//     // CONVERGENCE:    index increases by 1 each call; reaches arr.length - 1.
//     //
//     private static boolean isSorted(int[] arr, int index) {
//         // Base case: reached the last element (or beyond) without a violation.
//         // An empty array or single-element array is trivially sorted.
//         if (index >= arr.length - 1) return true;
//
//         // Violation: current element is greater than the next — not sorted.
//         // Return false immediately; no need to check further elements.
//         if (arr[index] > arr[index + 1]) return false;
//
//         // Recursive case: current pair is fine, check the rest of the array.
//         // index + 1 moves us one step closer to the base case.
//         return isSorted(arr, index + 1);
//     }
//
//     // -------------------------------------------------------------------------
//     // TASK 5 SOLUTION - flattenString(s, depth)
//     // -------------------------------------------------------------------------
//     // KEY INSIGHT: repeating s depth times = s + (s repeated depth-1 times).
//     // This mirrors the "flatten" thought exercise: each call unwraps one layer
//     // (one repetition) until only one layer remains (depth == 1 -> return s).
//     //
//     // BASE CASE:      depth == 1 -> return s  (one copy of s)
//     // RECURSIVE CASE: return s + flattenString(s, depth - 1)
//     // CONVERGENCE:    depth - 1 < depth; always reaches depth == 1.
//     //
//     // Recursive thinking steps applied:
//     //   1. Base case:   depth == 1 -> "ab"
//     //   2. Recursive:   s + flattenString(s, depth - 1)
//     //   3. Convergence: depth shrinks by 1 each call -> reaches 1
//     //   4. Correctness: flattenString("ab", 1) = "ab" -- correct
//     //   5. Verify:      flattenString("ab", 3)
//     //                     = "ab" + flattenString("ab", 2)
//     //                     = "ab" + ("ab" + flattenString("ab", 1))
//     //                     = "ab" + ("ab" + "ab")
//     //                     = "ababab" -- correct
//     //
//     private static String flattenString(String s, int depth) {
//         // Base case: one repetition remaining — return s directly.
//         if (depth == 1) return s;
//
//         // Recursive case: one copy of s prepended to depth-1 more copies.
//         // depth - 1 guarantees convergence toward the base case.
//         return s + flattenString(s, depth - 1);
//     }
// }
