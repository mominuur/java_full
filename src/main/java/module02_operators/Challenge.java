package module02_operators;

/**
 * Module 02 - Operators: Mini Challenge
 *
 * <p>This is the hands-on challenge file for Module 02. Your goal is to practise
 * every major Java operator category introduced in this module by completing the
 * five tasks below. Each task is isolated in its own private static method so
 * you can focus on one concept at a time.</p>
 *
 * <p>Challenge tasks:</p>
 * <ol>
 *   <li><strong>Task 1 - calculateBMI</strong>: Use arithmetic operators to
 *       compute BMI = weight / (height * height), print the result formatted to
 *       2 decimal places, and classify the result using the ternary operator
 *       (Underweight / Normal / Overweight / Obese).</li>
 *   <li><strong>Task 2 - isLeapYear</strong>: Use logical operators ({@code &&},
 *       {@code ||}, {@code !}) to determine whether a given year is a leap year
 *       according to the Gregorian calendar rule.</li>
 *   <li><strong>Task 3 - bitwiseFlags</strong>: Declare permission constants
 *       using the left-shift operator ({@code <<}), combine them with bitwise
 *       OR ({@code |}), test individual bits with bitwise AND ({@code &}), and
 *       revoke a permission with AND-NOT ({@code &~}). Print binary
 *       representations throughout.</li>
 *   <li><strong>Task 4 - shortCircuitDemo</strong>: Demonstrate short-circuit
 *       evaluation of {@code &&}: show that the right-hand operand is never
 *       evaluated when the left-hand operand is already {@code false}, thereby
 *       guarding against division by zero without an {@code if} statement.</li>
 *   <li><strong>Task 5 - operatorPrecedence</strong>: Predict, then verify, the
 *       result of a mixed arithmetic expression, and explain each step using
 *       intermediate variables.</li>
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

    public static void main(String[] args) {

        System.out.println("=================================================");
        System.out.println("  Module 02 – Operators: Mini Challenge");
        System.out.println("=================================================");
        System.out.println();

        System.out.println("--- Task 1: BMI Calculator ---");
        calculateBMI(70.0, 1.75);
        System.out.println();

        System.out.println("--- Task 2: Leap Year Checker ---");
        System.out.println("2000 is leap year: " + isLeapYear(2000));
        System.out.println("1900 is leap year: " + isLeapYear(1900));
        System.out.println("2024 is leap year: " + isLeapYear(2024));
        System.out.println("2023 is leap year: " + isLeapYear(2023));
        System.out.println();

        System.out.println("--- Task 3: Bitwise Permission Flags ---");
        bitwiseFlags();
        System.out.println();

        System.out.println("--- Task 4: Short-Circuit Evaluation ---");
        shortCircuitDemo();
        System.out.println();

        System.out.println("--- Task 5: Operator Precedence ---");
        operatorPrecedence();
        System.out.println();

        System.out.println("=================================================");
        System.out.println("  All tasks complete. Check the SOLUTION section");
        System.out.println("  at the bottom of this file to compare answers.");
        System.out.println("=================================================");
    }


    // =========================================================================
    // TASK 1 — BMI Calculator
    // =========================================================================
    /*
     * INSTRUCTIONS
     * ------------
     * Body Mass Index (BMI) is calculated with the formula:
     *
     *     BMI = weight (kg) / (height (m) * height (m))
     *
     * Steps to complete:
     *   1. Use the arithmetic operators /, * to compute the BMI value.
     *   2. Print the result using System.out.printf formatted to 2 decimal places.
     *   3. Classify the BMI using a CHAIN of ternary operators (?:):
     *        BMI < 18.5              -> "Underweight"
     *        BMI >= 18.5 && < 25.0  -> "Normal"
     *        BMI >= 25.0 && < 30.0  -> "Overweight"
     *        BMI >= 30.0            -> "Obese"
     *   4. Print the classification.
     *
     * Hint – ternary chain syntax:
     *   String category = (bmi < 18.5) ? "Underweight"
     *                   : (bmi < 25.0) ? "Normal"
     *                   : (bmi < 30.0) ? "Overweight"
     *                   :               "Obese";
     */
    private static void calculateBMI(double weightKg, double heightM) {

        // TODO 1a: Compute BMI using arithmetic operators (/, *)
        //          double bmi = ...;

        // TODO 1b: Print the BMI value formatted to 2 decimal places using printf
        //          System.out.printf("BMI: %.2f%n", bmi);

        // TODO 1c: Classify the BMI using a ternary operator chain
        //          String category = ...;

        // TODO 1d: Print the classification
        //          System.out.println("Category: " + category);
    }


    // =========================================================================
    // TASK 2 — Leap Year Checker
    // =========================================================================
    /*
     * INSTRUCTIONS
     * ------------
     * A year is a leap year in the Gregorian calendar when ALL of the
     * following conditions are true:
     *
     *   Rule: divisible by 4
     *         AND (NOT divisible by 100  OR  divisible by 400)
     *
     * In Java logical operators:
     *   (year % 4 == 0) && (year % 100 != 0 || year % 400 == 0)
     *
     * Steps to complete:
     *   1. Use the modulo operator (%) to test divisibility.
     *   2. Combine the conditions with && and || (and optionally !=).
     *   3. Return the boolean result directly — no if/else needed.
     *
     * Test cases (verify your logic):
     *   2000 -> true  (divisible by 400)
     *   1900 -> false (divisible by 100 but NOT by 400)
     *   2024 -> true  (divisible by 4, not by 100)
     *   2023 -> false (not divisible by 4)
     */
    private static boolean isLeapYear(int year) {

        // TODO 2a: Write a single boolean expression using &&, ||, and %
        //          that implements the leap-year rule described above.
        //          Return the result directly.
        //          return ...;

        return false; // placeholder — replace this line
    }


    // =========================================================================
    // TASK 3 — Bitwise Permission Flags
    // =========================================================================
    /*
     * INSTRUCTIONS
     * ------------
     * Bitwise operators work directly on the binary representation of integers.
     * A common real-world use is a compact permission/flag system where each
     * bit represents one permission.
     *
     * Steps to complete:
     *   1. Declare three int constants using the LEFT-SHIFT operator (<<):
     *        READ    = 1 << 0   (binary: 001)
     *        WRITE   = 1 << 1   (binary: 010)
     *        EXECUTE = 1 << 2   (binary: 100)
     *
     *   2. Combine READ and WRITE into a 'permissions' variable using | (OR).
     *      Print its binary representation with Integer.toBinaryString().
     *
     *   3. Check whether WRITE is set using & (AND):
     *        boolean canWrite = (permissions & WRITE) != 0;
     *      Print the result.
     *
     *   4. Revoke the WRITE permission using &~ (AND-NOT):
     *        permissions = permissions & ~WRITE;
     *      Print the updated binary representation.
     *
     *   5. Verify WRITE is no longer set and print the result.
     *
     * Operator quick-reference:
     *   |   bitwise OR  — sets a bit
     *   &   bitwise AND — tests a bit
     *   ~   bitwise NOT — inverts all bits (used with & to clear a bit)
     *   <<  left shift  — multiplies by powers of 2
     */
    private static void bitwiseFlags() {

        // TODO 3a: Declare READ, WRITE, EXECUTE using left-shift (<<)
        //          int READ    = 1 << 0;
        //          int WRITE   = 1 << 1;
        //          int EXECUTE = 1 << 2;

        // TODO 3b: Combine READ and WRITE with | and store in 'permissions'
        //          Print: "Permissions (binary): " + Integer.toBinaryString(permissions)

        // TODO 3c: Check if WRITE is set using & and print the boolean result
        //          boolean canWrite = (permissions & WRITE) != 0;

        // TODO 3d: Revoke WRITE using &~ and print the updated binary value
        //          permissions = permissions & ~WRITE;

        // TODO 3e: Verify WRITE is no longer set and print the result
    }


    // =========================================================================
    // TASK 4 — Short-Circuit Evaluation
    // =========================================================================
    /*
     * INSTRUCTIONS
     * ------------
     * Java's && (AND) and || (OR) operators are SHORT-CIRCUIT operators:
     *
     *   &&  — if the LEFT operand is FALSE, the right operand is NEVER evaluated.
     *   ||  — if the LEFT operand is TRUE,  the right operand is NEVER evaluated.
     *
     * This behaviour is not just an optimisation — it can prevent runtime errors.
     * The classic example is guarding against division by zero:
     *
     *   b != 0 && safeDiv(a, b) > 0
     *
     * When b == 0, the left side (b != 0) is false, so safeDiv is NEVER called,
     * and no ArithmeticException is thrown.
     *
     * Steps to complete:
     *   1. The helper method safeDiv(int a, int b) is already declared below.
     *      Add a print statement inside it so you can SEE when it is called.
     *      Then implement it to return a / b.
     *
     *   2. In shortCircuitDemo():
     *      a. Call the guard expression with b = 5 (safeDiv WILL be called).
     *         Print whether the result is positive.
     *      b. Call the guard expression with b = 0 (safeDiv must NOT be called).
     *         Print a message confirming short-circuit prevented the call.
     *
     * Hint:
     *   boolean isPositive = (b != 0) && (safeDiv(a, b) > 0);
     */
    private static void shortCircuitDemo() {

        int a = 10;

        // TODO 4a: Test with b = 5 — safeDiv SHOULD be called
        //          int b = 5;
        //          boolean isPositive = (b != 0) && (safeDiv(a, b) > 0);
        //          System.out.println("b=5  | isPositive: " + isPositive);

        // TODO 4b: Test with b = 0 — safeDiv must NOT be called (short-circuit)
        //          int b2 = 0;
        //          boolean isPositive2 = (b2 != 0) && (safeDiv(a, b2) > 0);
        //          System.out.println("b=0  | isPositive: " + isPositive2);
        //          System.out.println("(safeDiv was never called — short-circuit saved us!)");
    }

    /*
     * Helper for Task 4.
     * TODO 4c: Add a System.out.println inside this method so you can confirm
     *          when it is (and is not) invoked. Then implement the division.
     */
    private static int safeDiv(int a, int b) {
        // TODO: print "  [safeDiv called]" so execution is visible
        // TODO: return a / b
        return 0; // placeholder — replace this line
    }


    // =========================================================================
    // TASK 5 — Operator Precedence
    // =========================================================================
    /*
     * INSTRUCTIONS
     * ------------
     * Java evaluates operators in a defined precedence order (highest to lowest):
     *
     *   1. Parentheses ()
     *   2. Unary operators (++, --, !, ~)
     *   3. Multiplicative (*, /, %)
     *   4. Additive (+, -)
     *   5. Shift (<<, >>, >>>)
     *   6. Relational (<, >, <=, >=)
     *   7. Equality (==, !=)
     *   8. Bitwise AND (&), XOR (^), OR (|)
     *   9. Logical AND (&&), OR (||)
     *  10. Ternary (?:)
     *  11. Assignment (=, +=, -=, ...)
     *
     * Given expression:
     *   int result = 10 + 3 * 2 - 8 / 4 + 1;
     *
     * Steps to complete:
     *   1. Before running the code, write your predicted answer in the comment
     *      marked TODO 5a below.
     *
     *   2. Declare the expression and print the actual result.
     *
     *   3. Break the expression into intermediate variables to show each step:
     *        int step1 = 3 * 2;          // multiplication first
     *        int step2 = 8 / 4;          // division next (same precedence, left-to-right)
     *        int step3 = 10 + step1;     // addition
     *        int step4 = step3 - step2;  // subtraction
     *        int step5 = step4 + 1;      // final addition
     *      Print each intermediate value.
     *
     *   4. Confirm step5 matches result.
     */
    private static void operatorPrecedence() {

        // TODO 5a: PREDICT the result of the expression below BEFORE running it.
        //          Write your prediction here:
        //          My prediction: result = ???

        // TODO 5b: Declare the expression and print the actual result
        //          int result = 10 + 3 * 2 - 8 / 4 + 1;
        //          System.out.println("Actual result : " + result);

        // TODO 5c: Break it down step by step using intermediate variables
        //          int step1 = 3 * 2;          // = 6   (multiplication)
        //          int step2 = 8 / 4;          // = 2   (division)
        //          int step3 = 10 + step1;     // = 16  (addition, left-to-right)
        //          int step4 = step3 - step2;  // = 14  (subtraction)
        //          int step5 = step4 + 1;      // = 15  (final addition)
        //          System.out.printf("Step-by-step: 3*2=%d, 8/4=%d, 10+%d=%d, %d-%d=%d, %d+1=%d%n",
        //                  step1, step2, step1, step3, step3, step2, step4, step4, step5);

        // TODO 5d: Assert step5 equals result (optional but good practice)
        //          System.out.println("Step-by-step matches direct expression: " + (step5 == result));
    }


} // end Challenge


// =============================================================================
// SOLUTION — Read only after attempting the challenge yourself!
// =============================================================================
//
// package module02_operators;
//
// /**
//  * Module 02 Challenge — SOLUTION (fully annotated)
//  */
// public class ChallengeSolution {
//
//     public static void main(String[] args) {
//         calculateBMI(70.0, 1.75);
//         System.out.println();
//
//         System.out.println("2000 is leap year: " + isLeapYear(2000)); // true
//         System.out.println("1900 is leap year: " + isLeapYear(1900)); // false
//         System.out.println("2024 is leap year: " + isLeapYear(2024)); // true
//         System.out.println("2023 is leap year: " + isLeapYear(2023)); // false
//         System.out.println();
//
//         bitwiseFlags();
//         System.out.println();
//
//         shortCircuitDemo();
//         System.out.println();
//
//         operatorPrecedence();
//     }
//
//
//     // -------------------------------------------------------------------------
//     // TASK 1 SOLUTION — BMI Calculator
//     // -------------------------------------------------------------------------
//     // Key operators used: / (division), * (multiplication), ?: (ternary chain)
//     // -------------------------------------------------------------------------
//     private static void calculateBMI(double weightKg, double heightM) {
//
//         // STEP 1: Arithmetic — BMI formula uses / and *
//         // height is squared by multiplying it by itself (heightM * heightM).
//         double bmi = weightKg / (heightM * heightM);
//
//         // STEP 2: printf with %.2f formats the double to exactly 2 decimal places.
//         System.out.printf("BMI: %.2f%n", bmi);
//
//         // STEP 3: Ternary chain — evaluated left-to-right; first true branch wins.
//         // This replaces a verbose if/else-if/else block with a single expression.
//         String category = (bmi < 18.5) ? "Underweight"
//                         : (bmi < 25.0) ? "Normal"
//                         : (bmi < 30.0) ? "Overweight"
//                         :                "Obese";
//
//         // STEP 4: Print the classification.
//         System.out.println("Category: " + category);
//         // Expected output for (70.0, 1.75): BMI: 22.86 -> Normal
//     }
//
//
//     // -------------------------------------------------------------------------
//     // TASK 2 SOLUTION — Leap Year Checker
//     // -------------------------------------------------------------------------
//     // Key operators used: % (modulo), && (logical AND), || (logical OR), != (not-equal)
//     // -------------------------------------------------------------------------
//     private static boolean isLeapYear(int year) {
//
//         // The Gregorian leap-year rule in one boolean expression:
//         //
//         //   Divisible by 4                  -> candidate leap year
//         //   BUT NOT divisible by 100        -> century years are NOT leap years ...
//         //   UNLESS also divisible by 400    -> ... except every 400th year IS.
//         //
//         // Operator precedence: % binds tightest, then ==, then &&, then ||.
//         // The parentheses around the || sub-expression make the intent explicit.
//         return (year % 4 == 0) && (year % 100 != 0 || year % 400 == 0);
//     }
//
//
//     // -------------------------------------------------------------------------
//     // TASK 3 SOLUTION — Bitwise Permission Flags
//     // -------------------------------------------------------------------------
//     // Key operators used: << (left shift), | (bitwise OR), & (bitwise AND),
//     //                     ~ (bitwise NOT), &~ (AND-NOT to clear a bit)
//     // -------------------------------------------------------------------------
//     private static void bitwiseFlags() {
//
//         // STEP 1: Left-shift to create single-bit constants.
//         // 1 << 0 = 0b001 = 1   (READ  bit)
//         // 1 << 1 = 0b010 = 2   (WRITE bit)
//         // 1 << 2 = 0b100 = 4   (EXECUTE bit)
//         int READ    = 1 << 0;
//         int WRITE   = 1 << 1;
//         int EXECUTE = 1 << 2;
//
//         System.out.println("READ    (binary): " + Integer.toBinaryString(READ));    // 1
//         System.out.println("WRITE   (binary): " + Integer.toBinaryString(WRITE));   // 10
//         System.out.println("EXECUTE (binary): " + Integer.toBinaryString(EXECUTE)); // 100
//
//         // STEP 2: Combine READ and WRITE with bitwise OR.
//         // 001 | 010 = 011 (both bits set)
//         int permissions = READ | WRITE;
//         System.out.println("Permissions after READ|WRITE (binary): " + Integer.toBinaryString(permissions)); // 11
//
//         // STEP 3: Test whether WRITE is set using bitwise AND.
//         // 011 & 010 = 010 (non-zero means the bit IS set)
//         boolean canWrite = (permissions & WRITE) != 0;
//         System.out.println("Can write: " + canWrite); // true
//
//         // STEP 4: Revoke WRITE using AND-NOT.
//         // ~WRITE inverts all bits of WRITE (010 -> ...11111101)
//         // permissions & ~WRITE clears only the WRITE bit, leaving others intact.
//         permissions = permissions & ~WRITE;
//         System.out.println("Permissions after revoking WRITE (binary): " + Integer.toBinaryString(permissions)); // 1
//
//         // STEP 5: Verify WRITE is no longer set.
//         canWrite = (permissions & WRITE) != 0;
//         System.out.println("Can write after revocation: " + canWrite); // false
//     }
//
//
//     // -------------------------------------------------------------------------
//     // TASK 4 SOLUTION — Short-Circuit Evaluation
//     // -------------------------------------------------------------------------
//     // Key operators used: && (short-circuit AND), != (not-equal), > (greater-than)
//     // -------------------------------------------------------------------------
//     private static void shortCircuitDemo() {
//
//         int a = 10;
//
//         // TEST A: b = 5 — left side (b != 0) is TRUE, so right side IS evaluated.
//         int b = 5;
//         boolean isPositive = (b != 0) && (safeDiv(a, b) > 0);
//         // Console will show "[safeDiv called]" because b != 0 is true.
//         System.out.println("b=5  | isPositive: " + isPositive); // true
//
//         // TEST B: b = 0 — left side (b != 0) is FALSE, so right side is SKIPPED.
//         // safeDiv is NEVER invoked; no ArithmeticException is thrown.
//         int b2 = 0;
//         boolean isPositive2 = (b2 != 0) && (safeDiv(a, b2) > 0);
//         // Console will NOT show "[safeDiv called]" — proof of short-circuit.
//         System.out.println("b=0  | isPositive: " + isPositive2); // false
//         System.out.println("(safeDiv was never called — short-circuit saved us!)");
//     }
//
//     // Helper: prints a marker when called so short-circuit behaviour is visible.
//     private static int safeDiv(int a, int b) {
//         System.out.println("  [safeDiv called] computing " + a + " / " + b);
//         return a / b;
//     }
//
//
//     // -------------------------------------------------------------------------
//     // TASK 5 SOLUTION — Operator Precedence
//     // -------------------------------------------------------------------------
//     // Expression: int result = 10 + 3 * 2 - 8 / 4 + 1
//     //
//     // Precedence order applied:
//     //   1. 3 * 2  = 6   (multiplication, higher precedence than + or -)
//     //   2. 8 / 4  = 2   (division,       same precedence as *, left-to-right)
//     //   3. 10 + 6 = 16  (addition,       left-to-right)
//     //   4. 16 - 2 = 14  (subtraction,    left-to-right)
//     //   5. 14 + 1 = 15  (addition,       left-to-right)
//     //
//     // Predicted result: 15
//     // -------------------------------------------------------------------------
//     private static void operatorPrecedence() {
//
//         // Direct expression — Java applies precedence automatically.
//         int result = 10 + 3 * 2 - 8 / 4 + 1;
//         System.out.println("Actual result : " + result); // 15
//
//         // Step-by-step breakdown using intermediate variables.
//         int step1 = 3 * 2;          // 6   — multiplication evaluated first
//         int step2 = 8 / 4;          // 2   — division evaluated next (same level, L->R)
//         int step3 = 10 + step1;     // 16  — addition
//         int step4 = step3 - step2;  // 14  — subtraction
//         int step5 = step4 + 1;      // 15  — final addition
//
//         System.out.printf(
//             "Step-by-step: 3*2=%d, 8/4=%d, 10+%d=%d, %d-%d=%d, %d+1=%d%n",
//             step1, step2, step1, step3, step3, step2, step4, step4, step5
//         );
//
//         // Sanity check: both approaches must agree.
//         System.out.println("Step-by-step matches direct expression: " + (step5 == result));
//     }
//
// } // end ChallengeSolution
