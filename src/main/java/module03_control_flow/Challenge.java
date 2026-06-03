package module03_control_flow;

/**
 * Module 03 - Control Flow: Mini Challenge
 *
 * <p>This is the hands-on challenge file for Module 03. Your goal is to practise
 * every major control-flow construct introduced in this module by completing the
 * five tasks below. Each task is isolated in its own private static method so
 * you can focus on one concept at a time.</p>
 *
 * <p>Challenge tasks:</p>
 * <ol>
 *   <li><strong>Task 1 - fizzBuzz</strong>: Print numbers 1 to n, replacing
 *       multiples of 3 with "Fizz", multiples of 5 with "Buzz", and multiples
 *       of both with "FizzBuzz". Use an if-else chain.</li>
 *   <li><strong>Task 2 - switchDayType</strong>: Use a switch expression to
 *       return "Weekday", "Weekend", or "Invalid" for a given day number (1-7).</li>
 *   <li><strong>Task 3 - sumOfDigits</strong>: Use a while loop with the modulo
 *       ({@code %}) and integer division ({@code /}) operators to extract and
 *       sum the individual digits of a non-negative integer.</li>
 *   <li><strong>Task 4 - printPattern</strong>: Use nested for loops to print a
 *       right-triangle pattern of stars, where row {@code i} contains {@code i}
 *       stars.</li>
 *   <li><strong>Task 5 - findFirstPrime</strong>: Use a for loop with
 *       {@code break} to find and return the first prime number in a given
 *       inclusive range [from, to].</li>
 * </ol>
 *
 * <p>Work through each TODO in order. When you are done, compare your solution
 * against the fully annotated SOLUTION section at the bottom of this file.</p>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Challenge {

    // =========================================================================
    // Entry point
    // =========================================================================

    /**
     * Runs all five challenge tasks and prints their output to the console.
     *
     * <p>Each task method is called with representative inputs so you can verify
     * your implementation produces the expected results.</p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        System.out.println("=================================================");
        System.out.println("  Module 03 - Control Flow: Mini Challenge");
        System.out.println("=================================================");
        System.out.println();

        System.out.println("--- Task 1: FizzBuzz (n = 20) ---");
        fizzBuzz(20);
        System.out.println();

        System.out.println("--- Task 2: Switch Day Type ---");
        for (int day = 0; day <= 8; day++) {
            System.out.printf("  day = %d  ->  \"%s\"%n", day, switchDayType(day));
        }
        System.out.println();

        System.out.println("--- Task 3: Sum of Digits ---");
        int[] numbers = { 0, 9, 123, 9999, 12345 };
        for (int n : numbers) {
            System.out.printf("  sumOfDigits(%5d) = %d%n", n, sumOfDigits(n));
        }
        System.out.println();

        System.out.println("--- Task 4: Print Pattern (rows = 5) ---");
        printPattern(5);
        System.out.println();

        System.out.println("--- Task 5: Find First Prime ---");
        System.out.println("  findFirstPrime(10, 20)  = " + findFirstPrime(10, 20));
        System.out.println("  findFirstPrime(14, 16)  = " + findFirstPrime(14, 16));
        System.out.println("  findFirstPrime(1,  10)  = " + findFirstPrime(1, 10));
        System.out.println("  findFirstPrime(90, 100) = " + findFirstPrime(90, 100));
        System.out.println();

        System.out.println("=================================================");
        System.out.println("  All tasks complete. Check the SOLUTION section");
        System.out.println("  at the bottom of this file to compare answers.");
        System.out.println("=================================================");
    }


    // =========================================================================
    // TASK 1 — FizzBuzz
    // =========================================================================
    /*
     * INSTRUCTIONS
     * ------------
     * Print every integer from 1 to n (inclusive), one per line, with these rules:
     *
     *   - If the number is divisible by BOTH 3 and 5, print "FizzBuzz".
     *   - If the number is divisible by 3 only,       print "Fizz".
     *   - If the number is divisible by 5 only,       print "Buzz".
     *   - Otherwise,                                  print the number itself.
     *
     * Use an if / else-if / else chain (not a switch).
     * Use the modulo operator (%) to test divisibility: n % d == 0 means n is divisible by d.
     *
     * IMPORTANT: check the "divisible by both" condition FIRST.
     * If you check "divisible by 3" first, a number like 15 would print "Fizz"
     * instead of "FizzBuzz" because the first matching branch wins.
     *
     * Expected output for n = 15 (first 15 lines):
     *   1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz, 11, Fizz, 13, 14, FizzBuzz
     */
    private static void fizzBuzz(int n) {

        // TODO 1a: Write a for loop from 1 to n (inclusive).
        //          for (int i = 1; i <= n; i++) { ... }

        // TODO 1b: Inside the loop, use an if / else-if / else chain:
        //          Check divisible by BOTH 3 and 5 first (i % 3 == 0 && i % 5 == 0).
        //          Then check divisible by 3 only.
        //          Then check divisible by 5 only.
        //          Otherwise print i.

        // TODO 1c: Print each result on its own line with System.out.println().
    }


    // =========================================================================
    // TASK 2 — Switch Day Type
    // =========================================================================
    /*
     * INSTRUCTIONS
     * ------------
     * Given a day number (1 = Monday, 2 = Tuesday, ..., 7 = Sunday), return
     * a String describing the type of day:
     *
     *   - Days 1-5  -> "Weekday"
     *   - Days 6-7  -> "Weekend"
     *   - Any other -> "Invalid"
     *
     * Use a SWITCH EXPRESSION (arrow syntax, Java 14+), NOT a traditional switch statement.
     * The switch expression must yield the String value directly — assign it to a
     * variable and return it.
     *
     * Hint — multiple labels on one arm:
     *   case 1, 2, 3, 4, 5 -> "Weekday";
     *
     * Expected results:
     *   day = 1  ->  "Weekday"
     *   day = 6  ->  "Weekend"
     *   day = 0  ->  "Invalid"
     *   day = 8  ->  "Invalid"
     */
    private static String switchDayType(int day) {

        // TODO 2a: Write a switch expression that maps day to "Weekday", "Weekend", or "Invalid".
        //          String dayType = switch (day) {
        //              case 1, 2, 3, 4, 5 -> "Weekday";
        //              case 6, 7          -> "Weekend";
        //              default            -> "Invalid";
        //          };

        // TODO 2b: Return the result.
        //          return dayType;

        return ""; // placeholder — replace this line
    }


    // =========================================================================
    // TASK 3 — Sum of Digits
    // =========================================================================
    /*
     * INSTRUCTIONS
     * ------------
     * Given a non-negative integer n, return the sum of its individual digits.
     *
     * Examples:
     *   sumOfDigits(0)     = 0
     *   sumOfDigits(9)     = 9
     *   sumOfDigits(123)   = 1 + 2 + 3 = 6
     *   sumOfDigits(9999)  = 9 + 9 + 9 + 9 = 36
     *   sumOfDigits(12345) = 1 + 2 + 3 + 4 + 5 = 15
     *
     * Algorithm (use a while loop):
     *   1. Start with sum = 0.
     *   2. While n > 0:
     *        a. Extract the last digit:  int digit = n % 10;
     *           (% 10 gives the remainder when dividing by 10, which is the units digit)
     *        b. Add it to sum:           sum += digit;
     *        c. Remove the last digit:   n = n / 10;
     *           (integer division by 10 drops the units digit)
     *   3. Return sum.
     *
     * Edge case: if n == 0, the while loop body never runs and sum stays 0. Correct!
     *
     * Trace for n = 123:
     *   Iteration 1: digit = 123 % 10 = 3,  sum = 3,  n = 123 / 10 = 12
     *   Iteration 2: digit =  12 % 10 = 2,  sum = 5,  n =  12 / 10 =  1
     *   Iteration 3: digit =   1 % 10 = 1,  sum = 6,  n =   1 / 10 =  0
     *   Loop ends (n == 0). Return 6.
     */
    private static int sumOfDigits(int n) {

        // TODO 3a: Declare int sum = 0;

        // TODO 3b: Write a while loop: while (n > 0) { ... }
        //          Inside the loop:
        //            int digit = n % 10;   // extract last digit
        //            sum += digit;          // add to running total
        //            n = n / 10;            // remove last digit

        // TODO 3c: Return sum.

        return 0; // placeholder — replace this line
    }


    // =========================================================================
    // TASK 4 — Print Pattern (Right Triangle of Stars)
    // =========================================================================
    /*
     * INSTRUCTIONS
     * ------------
     * Print a right-triangle pattern of asterisks (*) with the given number of rows.
     * Row i (starting from 1) contains exactly i stars.
     *
     * Expected output for rows = 5:
     *   *
     *   **
     *   ***
     *   ****
     *   *****
     *
     * Use NESTED for loops:
     *   - Outer loop: iterates over rows (1 to rows inclusive).
     *   - Inner loop: iterates over columns (1 to current row number inclusive),
     *                 printing one '*' per iteration WITHOUT a newline.
     *   - After the inner loop finishes, print a newline to move to the next row.
     *
     * Hint:
     *   for (int row = 1; row <= rows; row++) {
     *       for (int col = 1; col <= row; col++) {
     *           System.out.print("*");
     *       }
     *       System.out.println();   // newline after each row
     *   }
     */
    private static void printPattern(int rows) {

        // TODO 4a: Write the outer for loop: for (int row = 1; row <= rows; row++) { ... }

        // TODO 4b: Inside the outer loop, write the inner for loop:
        //          for (int col = 1; col <= row; col++) { System.out.print("*"); }

        // TODO 4c: After the inner loop, print a newline: System.out.println();
    }


    // =========================================================================
    // TASK 5 — Find First Prime in Range
    // =========================================================================
    /*
     * INSTRUCTIONS
     * ------------
     * Return the first prime number in the inclusive range [from, to].
     * If no prime exists in the range, return -1.
     *
     * A prime number is a natural number greater than 1 that has no positive
     * divisors other than 1 and itself.
     *
     * Examples:
     *   findFirstPrime(10, 20)  = 11
     *   findFirstPrime(14, 16)  = -1  (14=2x7, 15=3x5, 16=2^4 — none are prime)
     *   findFirstPrime(1,  10)  = 2
     *   findFirstPrime(90, 100) = 97
     *
     * Algorithm:
     *   Outer loop: iterate candidate from 'from' to 'to' (inclusive).
     *     Inner loop: check if candidate is prime using isPrime(candidate).
     *     If isPrime returns true, return candidate immediately (use return, not break).
     *   If the outer loop finishes without finding a prime, return -1.
     *
     * The helper method isPrime(int n) is declared below.
     * Complete it first, then use it in findFirstPrime.
     *
     * isPrime algorithm:
     *   - Numbers <= 1 are NOT prime.
     *   - For divisors d from 2 up to sqrt(n) (i.e. d * d <= n):
     *       If n % d == 0, n is NOT prime (return false).
     *   - If no divisor was found, n IS prime (return true).
     *
     * WHY only check up to sqrt(n)?
     *   If n has a factor larger than sqrt(n), it must also have a corresponding
     *   factor smaller than sqrt(n). So checking up to sqrt(n) is sufficient.
     */
    private static int findFirstPrime(int from, int to) {

        // TODO 5a: Write a for loop from 'from' to 'to' (inclusive).
        //          for (int candidate = from; candidate <= to; candidate++) { ... }

        // TODO 5b: Inside the loop, call isPrime(candidate).
        //          If it returns true, return candidate immediately.

        // TODO 5c: After the loop, return -1 (no prime found in range).

        return -1; // placeholder — replace this line
    }

    /*
     * Helper for Task 5.
     *
     * TODO 5d: Implement isPrime(int n):
     *   - Return false if n <= 1.
     *   - Loop d from 2 while d * d <= n:
     *       If n % d == 0, return false.
     *       d++
     *   - Return true (no divisor found).
     */
    private static boolean isPrime(int n) {

        // TODO: implement primality check as described above.

        return false; // placeholder — replace this line
    }


} // end Challenge


// =============================================================================
// SOLUTION — Read only after attempting the challenge yourself!
// =============================================================================
//
// package module03_control_flow;
//
// /**
//  * Module 03 Challenge — SOLUTION (fully annotated)
//  */
// class ChallengeSolution {
//
//     public static void main(String[] args) {
//
//         System.out.println("--- Task 1: FizzBuzz (n = 20) ---");
//         fizzBuzz(20);
//         System.out.println();
//
//         System.out.println("--- Task 2: Switch Day Type ---");
//         for (int day = 0; day <= 8; day++) {
//             System.out.printf("  day = %d  ->  \"%s\"%n", day, switchDayType(day));
//         }
//         System.out.println();
//
//         System.out.println("--- Task 3: Sum of Digits ---");
//         int[] numbers = { 0, 9, 123, 9999, 12345 };
//         for (int n : numbers) {
//             System.out.printf("  sumOfDigits(%5d) = %d%n", n, sumOfDigits(n));
//         }
//         System.out.println();
//
//         System.out.println("--- Task 4: Print Pattern (rows = 5) ---");
//         printPattern(5);
//         System.out.println();
//
//         System.out.println("--- Task 5: Find First Prime ---");
//         System.out.println("  findFirstPrime(10, 20)  = " + findFirstPrime(10, 20));
//         System.out.println("  findFirstPrime(14, 16)  = " + findFirstPrime(14, 16));
//         System.out.println("  findFirstPrime(1,  10)  = " + findFirstPrime(1, 10));
//         System.out.println("  findFirstPrime(90, 100) = " + findFirstPrime(90, 100));
//     }
//
//
//     // -------------------------------------------------------------------------
//     // TASK 1 SOLUTION — FizzBuzz
//     // -------------------------------------------------------------------------
//     // Key constructs: for loop, if / else-if / else, modulo operator (%)
//     // -------------------------------------------------------------------------
//     private static void fizzBuzz(int n) {
//
//         for (int i = 1; i <= n; i++) {
//
//             // CRITICAL: check divisible by BOTH 3 and 5 FIRST.
//             // If we checked "% 3 == 0" first, the number 15 would print "Fizz"
//             // instead of "FizzBuzz" because the first true branch wins and the
//             // rest are skipped.
//             if (i % 3 == 0 && i % 5 == 0) {
//                 System.out.println("FizzBuzz");   // divisible by both 3 and 5
//             } else if (i % 3 == 0) {
//                 System.out.println("Fizz");       // divisible by 3 only
//             } else if (i % 5 == 0) {
//                 System.out.println("Buzz");       // divisible by 5 only
//             } else {
//                 System.out.println(i);            // not divisible by 3 or 5
//             }
//         }
//     }
//
//
//     // -------------------------------------------------------------------------
//     // TASK 2 SOLUTION — Switch Day Type
//     // -------------------------------------------------------------------------
//     // Key construct: switch expression (Java 14+) with arrow syntax
//     // -------------------------------------------------------------------------
//     private static String switchDayType(int day) {
//
//         // The switch expression yields a value directly — no mutable variable
//         // declared before the switch, no break statements needed.
//         // Multiple case labels on one arm replace intentional fall-through.
//         String dayType = switch (day) {
//             case 1, 2, 3, 4, 5 -> "Weekday";   // Monday through Friday
//             case 6, 7           -> "Weekend";   // Saturday and Sunday
//             default             -> "Invalid";   // any value outside 1-7
//         };
//
//         return dayType;
//     }
//
//
//     // -------------------------------------------------------------------------
//     // TASK 3 SOLUTION — Sum of Digits
//     // -------------------------------------------------------------------------
//     // Key construct: while loop, modulo (%), integer division (/)
//     // -------------------------------------------------------------------------
//     private static int sumOfDigits(int n) {
//
//         int sum = 0;
//
//         // Each iteration extracts the rightmost digit and removes it from n.
//         // The loop terminates when n reaches 0 (all digits have been processed).
//         while (n > 0) {
//             int digit = n % 10;   // % 10 gives the units digit (e.g. 123 % 10 = 3)
//             sum += digit;          // add the extracted digit to the running total
//             n = n / 10;            // integer division drops the units digit (123 / 10 = 12)
//         }
//
//         // Edge case: if the original n was 0, the loop never ran and sum is 0. Correct.
//         return sum;
//     }
//
//
//     // -------------------------------------------------------------------------
//     // TASK 4 SOLUTION — Print Pattern (Right Triangle)
//     // -------------------------------------------------------------------------
//     // Key construct: nested for loops
//     // -------------------------------------------------------------------------
//     private static void printPattern(int rows) {
//
//         // Outer loop: one iteration per row (row 1 has 1 star, row 2 has 2, etc.)
//         for (int row = 1; row <= rows; row++) {
//
//             // Inner loop: print exactly 'row' stars on this line, no spaces between them.
//             // The inner loop runs completely for each single outer iteration.
//             for (int col = 1; col <= row; col++) {
//                 System.out.print("*");   // print without newline
//             }
//
//             // After all stars for this row are printed, move to the next line.
//             System.out.println();
//         }
//     }
//
//
//     // -------------------------------------------------------------------------
//     // TASK 5 SOLUTION — Find First Prime in Range
//     // -------------------------------------------------------------------------
//     // Key constructs: for loop, break (via early return), helper method
//     // -------------------------------------------------------------------------
//     private static int findFirstPrime(int from, int to) {
//
//         // Iterate every candidate in the range [from, to].
//         for (int candidate = from; candidate <= to; candidate++) {
//             if (isPrime(candidate)) {
//                 // Found the first prime — return immediately (equivalent to break + return).
//                 return candidate;
//             }
//         }
//
//         // No prime was found in the range.
//         return -1;
//     }
//
//     // Helper: determines whether n is a prime number.
//     private static boolean isPrime(int n) {
//
//         // Numbers <= 1 are not prime by definition.
//         if (n <= 1) {
//             return false;
//         }
//
//         // Check divisors from 2 up to sqrt(n).
//         // WHY sqrt(n)? If n has a factor > sqrt(n), it must also have a corresponding
//         // factor < sqrt(n). So checking up to sqrt(n) is sufficient and efficient.
//         // We use d * d <= n to avoid the floating-point cost of Math.sqrt().
//         for (int d = 2; d * d <= n; d++) {
//             if (n % d == 0) {
//                 return false;   // d divides n evenly -> n is not prime
//             }
//         }
//
//         // No divisor found in [2, sqrt(n)] -> n is prime.
//         return true;
//     }
//
// } // end ChallengeSolution
