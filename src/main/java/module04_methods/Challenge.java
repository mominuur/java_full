/**
 * Module 04 - Methods: Challenge
 *
 * <p>This is the hands-on challenge file for Module 04. Your goal is to practise
 * writing methods by completing each TODO task below. Each task has a clear
 * specification and a fully worked solution in the commented-out section at the
 * bottom of this file.</p>
 *
 * <p>Topics practised:</p>
 * <ul>
 *   <li>Task 1: String manipulation — {@code isPalindrome(String)}</li>
 *   <li>Task 2: Method overloading — {@code max(int,int)}, {@code max(int,int,int)},
 *               {@code max(double,double)}</li>
 *   <li>Task 3: Arithmetic methods — {@code celsiusToFahrenheit(double)},
 *               {@code fahrenheitToCelsius(double)}</li>
 *   <li>Task 4: Character iteration — {@code countVowels(String)}</li>
 *   <li>Task 5: Nested loops inside a method — {@code printMultiplicationTable(int)}</li>
 * </ul>
 *
 * <p>Work through each TODO in order. When you are done, compare your solution
 * against the SOLUTION section at the bottom of this file.</p>
 *
 * @author  LearningApp - Module 04
 * @version 1.0
 * @since   2026-04-10
 */
package module04_methods;

/**
 * Hands-on challenge class for Module 04 — Methods.
 *
 * <p>Complete each TODO task, then run {@code main} to verify your output.
 * A full solution is provided in the commented-out section at the bottom.</p>
 */
public class Challenge {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // -------------------------------------------------------------------------

    /** Separator line used to visually divide console sections. */
    private static final String SEPARATOR = "=".repeat(65);

    // -------------------------------------------------------------------------
    // ENTRY POINT
    // -------------------------------------------------------------------------

    /**
     * Runs all five challenge tasks in order.
     *
     * <p>Each task calls the method(s) you implement and prints the results.
     * Run this class to verify your implementations produce the expected output.</p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        printSection("MODULE 04 - METHODS: CHALLENGE");
        System.out.println("  Complete each TODO task, then run main() to verify your output.");
        System.out.println();

        // =====================================================================
        // TASK 1 — isPalindrome(String s)
        // =====================================================================
        /*
         * A palindrome is a word or phrase that reads the same forwards and backwards.
         * Examples: "racecar", "level", "madam", "noon"
         * Non-examples: "hello", "java", "world"
         *
         * Implement isPalindrome(String s) that returns true if the string reads
         * the same forwards and backwards, false otherwise.
         *
         * Approach A (recommended for beginners):
         *   Use a StringBuilder to reverse the string and compare with .equals().
         *   new StringBuilder(s).reverse().toString()
         *
         * Approach B (character-by-character):
         *   Use two indices (left=0, right=s.length()-1) moving toward the centre.
         *   Compare s.charAt(left) with s.charAt(right) at each step.
         *   If any pair differs, return false immediately.
         *
         * The method should be case-sensitive: "Racecar" is NOT a palindrome.
         */

        printSection("TASK 1 - isPalindrome(String s)");

        // TODO 1: Implement isPalindrome(String s) below main(), then uncomment these calls:
        // System.out.printf("  isPalindrome(\"racecar\") = %b  (expected: true)%n",  isPalindrome("racecar"));
        // System.out.printf("  isPalindrome(\"level\")   = %b  (expected: true)%n",  isPalindrome("level"));
        // System.out.printf("  isPalindrome(\"madam\")   = %b  (expected: true)%n",  isPalindrome("madam"));
        // System.out.printf("  isPalindrome(\"hello\")   = %b  (expected: false)%n", isPalindrome("hello"));
        // System.out.printf("  isPalindrome(\"a\")       = %b  (expected: true)%n",  isPalindrome("a"));
        // System.out.printf("  isPalindrome(\"\")        = %b  (expected: true)%n",  isPalindrome(""));

        System.out.println("  (Uncomment the test calls above after implementing isPalindrome)");
        System.out.println();

        // =====================================================================
        // TASK 2 — Overloaded max() methods
        // =====================================================================
        /*
         * Implement three overloaded versions of max() that each return the maximum value:
         *
         *   max(int a, int b)           -> returns the larger of two ints
         *   max(int a, int b, int c)    -> returns the largest of three ints
         *   max(double a, double b)     -> returns the larger of two doubles
         *
         * Do NOT use Math.max() — implement the comparison logic yourself using if/else
         * or the ternary operator (condition ? valueIfTrue : valueIfFalse).
         *
         * The three methods must have the same name 'max' — this is overloading.
         * The compiler will select the correct version based on the argument types.
         */

        printSection("TASK 2 - Overloaded max() methods");

        // TODO 2: Implement max(int,int), max(int,int,int), max(double,double) below main(),
        //         then uncomment these calls:
        // System.out.printf("  max(3, 7)          = %d  (expected: 7)%n",    max(3, 7));
        // System.out.printf("  max(10, 10)        = %d  (expected: 10)%n",   max(10, 10));
        // System.out.printf("  max(5, 3, 9)       = %d  (expected: 9)%n",    max(5, 3, 9));
        // System.out.printf("  max(1, 8, 4)       = %d  (expected: 8)%n",    max(1, 8, 4));
        // System.out.printf("  max(2.5, 7.1)      = %.1f  (expected: 7.1)%n", max(2.5, 7.1));
        // System.out.printf("  max(-3.0, -1.5)    = %.1f  (expected: -1.5)%n", max(-3.0, -1.5));

        System.out.println("  (Uncomment the test calls above after implementing the max() overloads)");
        System.out.println();

        // =====================================================================
        // TASK 3 — Temperature conversion methods
        // =====================================================================
        /*
         * Implement two temperature conversion methods:
         *
         *   celsiusToFahrenheit(double c)
         *     Formula: F = (C * 9.0 / 5.0) + 32
         *     Example: 0°C -> 32°F,  100°C -> 212°F,  -40°C -> -40°F
         *
         *   fahrenheitToCelsius(double f)
         *     Formula: C = (F - 32) * 5.0 / 9.0
         *     Example: 32°F -> 0°C,  212°F -> 100°C,  98.6°F -> 37°C
         *
         * Both methods return a double.
         * Use 9.0 and 5.0 (not 9 and 5) to avoid integer division truncation.
         */

        printSection("TASK 3 - Temperature Conversion");

        // TODO 3: Implement celsiusToFahrenheit(double) and fahrenheitToCelsius(double)
        //         below main(), then uncomment these calls:
        // System.out.printf("  celsiusToFahrenheit(0)     = %.1f  (expected: 32.0)%n",   celsiusToFahrenheit(0));
        // System.out.printf("  celsiusToFahrenheit(100)   = %.1f  (expected: 212.0)%n",  celsiusToFahrenheit(100));
        // System.out.printf("  celsiusToFahrenheit(-40)   = %.1f  (expected: -40.0)%n",  celsiusToFahrenheit(-40));
        // System.out.printf("  fahrenheitToCelsius(32)    = %.1f  (expected: 0.0)%n",    fahrenheitToCelsius(32));
        // System.out.printf("  fahrenheitToCelsius(212)   = %.1f  (expected: 100.0)%n",  fahrenheitToCelsius(212));
        // System.out.printf("  fahrenheitToCelsius(98.6)  = %.1f  (expected: 37.0)%n",   fahrenheitToCelsius(98.6));

        System.out.println("  (Uncomment the test calls above after implementing the conversion methods)");
        System.out.println();

        // =====================================================================
        // TASK 4 — countVowels(String s)
        // =====================================================================
        /*
         * Implement countVowels(String s) that counts the number of vowels
         * (a, e, i, o, u) in the given string, case-insensitively.
         *
         * Steps:
         *   1. Convert the string to lowercase so you only need to check a,e,i,o,u.
         *   2. Use a for-each loop over the characters: for (char c : s.toCharArray())
         *   3. Inside the loop, check if c is one of the five vowels.
         *      You can use: c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'
         *      Or use: "aeiou".indexOf(c) >= 0
         *   4. Increment a counter for each vowel found.
         *   5. Return the counter.
         *
         * The method should be case-insensitive: "Hello" has 2 vowels (e, o).
         */

        printSection("TASK 4 - countVowels(String s)");

        // TODO 4: Implement countVowels(String s) below main(), then uncomment these calls:
        // System.out.printf("  countVowels(\"hello\")       = %d  (expected: 2)%n", countVowels("hello"));
        // System.out.printf("  countVowels(\"Java\")        = %d  (expected: 2)%n", countVowels("Java"));
        // System.out.printf("  countVowels(\"AEIOU\")       = %d  (expected: 5)%n", countVowels("AEIOU"));
        // System.out.printf("  countVowels(\"rhythm\")      = %d  (expected: 0)%n", countVowels("rhythm"));
        // System.out.printf("  countVowels(\"\")            = %d  (expected: 0)%n", countVowels(""));
        // System.out.printf("  countVowels(\"Education\")   = %d  (expected: 5)%n", countVowels("Education"));

        System.out.println("  (Uncomment the test calls above after implementing countVowels)");
        System.out.println();

        // =====================================================================
        // TASK 5 — printMultiplicationTable(int n)
        // =====================================================================
        /*
         * Implement printMultiplicationTable(int n) that prints an n x n
         * multiplication table to the console.
         *
         * Example output for n=4:
         *    1   2   3   4
         *    2   4   6   8
         *    3   6   9  12
         *    4   8  12  16
         *
         * Steps:
         *   1. Use an outer loop for rows: for (int row = 1; row <= n; row++)
         *   2. Use an inner loop for columns: for (int col = 1; col <= n; col++)
         *   3. Print row * col with right-aligned formatting: System.out.printf("%4d", row * col)
         *   4. After the inner loop, print a newline: System.out.println()
         *
         * The method returns void — its purpose is the side effect of printing.
         */

        printSection("TASK 5 - printMultiplicationTable(int n)");

        // TODO 5: Implement printMultiplicationTable(int n) below main(), then uncomment:
        // System.out.println("  Multiplication table for n=5:");
        // printMultiplicationTable(5);
        // System.out.println();
        // System.out.println("  Multiplication table for n=3:");
        // printMultiplicationTable(3);

        System.out.println("  (Uncomment the test calls above after implementing printMultiplicationTable)");
        System.out.println();

        printSection("END OF CHALLENGE");
        System.out.println("  When all tasks are complete, compare your solutions with the");
        System.out.println("  SOLUTION section at the bottom of this file.");
        System.out.println();
    }

    // =========================================================================
    // TODO METHODS — implement each one below
    // =========================================================================

    // TODO 1: isPalindrome(String s)
    // private static boolean isPalindrome(String s) { ... }

    // TODO 2: max(int a, int b)
    // private static int max(int a, int b) { ... }

    // TODO 2: max(int a, int b, int c)
    // private static int max(int a, int b, int c) { ... }

    // TODO 2: max(double a, double b)
    // private static double max(double a, double b) { ... }

    // TODO 3: celsiusToFahrenheit(double c)
    // private static double celsiusToFahrenheit(double c) { ... }

    // TODO 3: fahrenheitToCelsius(double f)
    // private static double fahrenheitToCelsius(double f) { ... }

    // TODO 4: countVowels(String s)
    // private static int countVowels(String s) { ... }

    // TODO 5: printMultiplicationTable(int n)
    // private static void printMultiplicationTable(int n) { ... }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
     *
     * <p>Keeping formatting logic in one place means changing the style requires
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


// =============================================================================
// SOLUTION — Read only after attempting the challenge yourself!
// =============================================================================
//
// package module04_methods;
//
// /**
//  * Module 04 Challenge — SOLUTION
//  *
//  * <p>This class contains fully implemented solutions for all five challenge tasks.
//  * Study each method to understand the approach, then compare it with your own.</p>
//  */
// public class ChallengeSolution {
//
//     private static final String SEPARATOR = "=".repeat(65);
//
//     public static void main(String[] args) {
//
//         printSection("MODULE 04 - CHALLENGE SOLUTION");
//
//         // -----------------------------------------------------------------
//         // TASK 1 — isPalindrome
//         // -----------------------------------------------------------------
//         printSection("TASK 1 - isPalindrome(String s)");
//         System.out.printf("  isPalindrome(\"racecar\") = %b  (expected: true)%n",  isPalindrome("racecar"));
//         System.out.printf("  isPalindrome(\"level\")   = %b  (expected: true)%n",  isPalindrome("level"));
//         System.out.printf("  isPalindrome(\"madam\")   = %b  (expected: true)%n",  isPalindrome("madam"));
//         System.out.printf("  isPalindrome(\"hello\")   = %b  (expected: false)%n", isPalindrome("hello"));
//         System.out.printf("  isPalindrome(\"a\")       = %b  (expected: true)%n",  isPalindrome("a"));
//         System.out.printf("  isPalindrome(\"\")        = %b  (expected: true)%n",  isPalindrome(""));
//
//         // -----------------------------------------------------------------
//         // TASK 2 — Overloaded max()
//         // -----------------------------------------------------------------
//         printSection("TASK 2 - Overloaded max() methods");
//         System.out.printf("  max(3, 7)          = %d  (expected: 7)%n",    max(3, 7));
//         System.out.printf("  max(10, 10)        = %d  (expected: 10)%n",   max(10, 10));
//         System.out.printf("  max(5, 3, 9)       = %d  (expected: 9)%n",    max(5, 3, 9));
//         System.out.printf("  max(1, 8, 4)       = %d  (expected: 8)%n",    max(1, 8, 4));
//         System.out.printf("  max(2.5, 7.1)      = %.1f  (expected: 7.1)%n", max(2.5, 7.1));
//         System.out.printf("  max(-3.0, -1.5)    = %.1f  (expected: -1.5)%n", max(-3.0, -1.5));
//
//         // -----------------------------------------------------------------
//         // TASK 3 — Temperature conversion
//         // -----------------------------------------------------------------
//         printSection("TASK 3 - Temperature Conversion");
//         System.out.printf("  celsiusToFahrenheit(0)     = %.1f  (expected: 32.0)%n",   celsiusToFahrenheit(0));
//         System.out.printf("  celsiusToFahrenheit(100)   = %.1f  (expected: 212.0)%n",  celsiusToFahrenheit(100));
//         System.out.printf("  celsiusToFahrenheit(-40)   = %.1f  (expected: -40.0)%n",  celsiusToFahrenheit(-40));
//         System.out.printf("  fahrenheitToCelsius(32)    = %.1f  (expected: 0.0)%n",    fahrenheitToCelsius(32));
//         System.out.printf("  fahrenheitToCelsius(212)   = %.1f  (expected: 100.0)%n",  fahrenheitToCelsius(212));
//         System.out.printf("  fahrenheitToCelsius(98.6)  = %.1f  (expected: 37.0)%n",   fahrenheitToCelsius(98.6));
//
//         // -----------------------------------------------------------------
//         // TASK 4 — countVowels
//         // -----------------------------------------------------------------
//         printSection("TASK 4 - countVowels(String s)");
//         System.out.printf("  countVowels(\"hello\")       = %d  (expected: 2)%n", countVowels("hello"));
//         System.out.printf("  countVowels(\"Java\")        = %d  (expected: 2)%n", countVowels("Java"));
//         System.out.printf("  countVowels(\"AEIOU\")       = %d  (expected: 5)%n", countVowels("AEIOU"));
//         System.out.printf("  countVowels(\"rhythm\")      = %d  (expected: 0)%n", countVowels("rhythm"));
//         System.out.printf("  countVowels(\"\")            = %d  (expected: 0)%n", countVowels(""));
//         System.out.printf("  countVowels(\"Education\")   = %d  (expected: 5)%n", countVowels("Education"));
//
//         // -----------------------------------------------------------------
//         // TASK 5 — printMultiplicationTable
//         // -----------------------------------------------------------------
//         printSection("TASK 5 - printMultiplicationTable(int n)");
//         System.out.println("  Multiplication table for n=5:");
//         printMultiplicationTable(5);
//         System.out.println();
//         System.out.println("  Multiplication table for n=3:");
//         printMultiplicationTable(3);
//
//         printSection("END OF SOLUTION");
//     }
//
//     // -----------------------------------------------------------------
//     // TASK 1 SOLUTION: isPalindrome
//     // -----------------------------------------------------------------
//     //
//     // APPROACH: Use StringBuilder.reverse() to reverse the string, then
//     // compare the reversed version with the original using .equals().
//     //
//     // WHY StringBuilder? String is immutable — you cannot reverse it in place.
//     // StringBuilder wraps the characters in a mutable buffer and provides
//     // a built-in reverse() method that swaps characters from both ends inward.
//     //
//     // ALTERNATIVE (character-by-character):
//     //   int left = 0, right = s.length() - 1;
//     //   while (left < right) {
//     //       if (s.charAt(left) != s.charAt(right)) return false;
//     //       left++;
//     //       right--;
//     //   }
//     //   return true;
//     //
//     private static boolean isPalindrome(String s) {
//         // An empty string or single character is trivially a palindrome.
//         if (s.length() <= 1) return true;
//
//         // Reverse the string using StringBuilder and compare with the original.
//         // .equals() compares content, not references — always use .equals() for Strings.
//         String reversed = new StringBuilder(s).reverse().toString();
//         return s.equals(reversed);
//     }
//
//     // -----------------------------------------------------------------
//     // TASK 2 SOLUTION: Overloaded max() methods
//     // -----------------------------------------------------------------
//     //
//     // Three overloads — same name, different parameter lists.
//     // The compiler selects the correct version at compile time (static dispatch).
//     //
//     // WHY ternary operator? It is concise for simple two-branch decisions.
//     // Equivalent if/else:
//     //   if (a >= b) return a; else return b;
//     //
//     private static int max(int a, int b) {
//         // Ternary: condition ? valueIfTrue : valueIfFalse
//         return (a >= b) ? a : b;
//     }
//
//     private static int max(int a, int b, int c) {
//         // Reuse the two-argument overload: find the max of a and b, then compare with c.
//         // This avoids duplicating the comparison logic.
//         return max(max(a, b), c);
//     }
//
//     private static double max(double a, double b) {
//         return (a >= b) ? a : b;
//     }
//
//     // -----------------------------------------------------------------
//     // TASK 3 SOLUTION: Temperature conversion
//     // -----------------------------------------------------------------
//     //
//     // WHY 9.0 and 5.0 instead of 9 and 5?
//     // In Java, dividing two int literals performs INTEGER division (truncation).
//     // 9 / 5 == 1 (not 1.8). Using 9.0 / 5.0 forces floating-point division.
//     //
//     private static double celsiusToFahrenheit(double c) {
//         // Standard formula: multiply by 9/5 then add 32.
//         return (c * 9.0 / 5.0) + 32;
//     }
//
//     private static double fahrenheitToCelsius(double f) {
//         // Inverse formula: subtract 32 then multiply by 5/9.
//         return (f - 32) * 5.0 / 9.0;
//     }
//
//     // -----------------------------------------------------------------
//     // TASK 4 SOLUTION: countVowels
//     // -----------------------------------------------------------------
//     //
//     // WHY toLowerCase() first?
//     // It normalises the input so we only need to check five lowercase characters
//     // instead of ten (a, A, e, E, i, I, o, O, u, U).
//     //
//     // WHY "aeiou".indexOf(c) >= 0?
//     // String.indexOf(int ch) returns the index of the first occurrence of the
//     // character, or -1 if not found. Checking >= 0 is a concise way to test
//     // membership in a small set without a long chain of || conditions.
//     //
//     private static int countVowels(String s) {
//         int count = 0;
//         // Convert to lowercase once so the loop only checks five characters.
//         String lower = s.toLowerCase();
//         // toCharArray() converts the String to a char[] so we can use for-each.
//         for (char c : lower.toCharArray()) {
//             // indexOf returns -1 if c is not in "aeiou"; >= 0 means it IS a vowel.
//             if ("aeiou".indexOf(c) >= 0) {
//                 count++;
//             }
//         }
//         return count;
//     }
//
//     // -----------------------------------------------------------------
//     // TASK 5 SOLUTION: printMultiplicationTable
//     // -----------------------------------------------------------------
//     //
//     // WHY %4d? The format specifier %4d right-aligns the integer in a field
//     // of width 4. This keeps columns aligned even when products have different
//     // numbers of digits (e.g., 1 vs 100).
//     //
//     // WHY nested loops? The outer loop controls the row (which multiplier we
//     // are on), and the inner loop controls the column (which number we multiply
//     // by). The product at position (row, col) is row * col.
//     //
//     private static void printMultiplicationTable(int n) {
//         // Outer loop: one iteration per row
//         for (int row = 1; row <= n; row++) {
//             // Inner loop: one iteration per column within the current row
//             for (int col = 1; col <= n; col++) {
//                 // %4d right-aligns the product in a 4-character wide field.
//                 System.out.printf("%4d", row * col);
//             }
//             // After printing all columns in a row, move to the next line.
//             System.out.println();
//         }
//     }
//
//     private static void printSection(String title) {
//         System.out.println();
//         System.out.println(SEPARATOR);
//         int padding = (SEPARATOR.length() - title.length() - 2) / 2;
//         String pad = " ".repeat(Math.max(0, padding));
//         System.out.println(pad + " " + title);
//         System.out.println(SEPARATOR);
//     }
// }
