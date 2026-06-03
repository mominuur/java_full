package module28_testing;

/**
 * Module 28 - Testing: Challenge
 *
 * <p>Five skeleton tasks that build your testing muscle memory.
 * Complete each TODO, then compare against the SOLUTION at the bottom.</p>
 *
 * <p>No JUnit dependency needed — use the assertion helpers already provided.
 * Run this class: every test you implement correctly will print [PASS].</p>
 *
 * @author  LearningApp - Module 28
 * @version 1.0
 * @since   Java 21
 */
public class Challenge {

    // -------------------------------------------------------------------------
    // Assertion helpers (same API as JUnit 5 — no external dependency needed)
    // -------------------------------------------------------------------------

    private static int passed = 0;
    private static int failed = 0;

    private static void run(String name, Runnable test) {
        try {
            test.run();
            System.out.printf("  [PASS] %s%n", name);
            passed++;
        } catch (AssertionError e) {
            System.out.printf("  [FAIL] %s  ->  %s%n", name, e.getMessage());
            failed++;
        } catch (Exception e) {
            System.out.printf("  [FAIL] %s  ->  unexpected: %s%n", name, e.getMessage());
            failed++;
        }
    }

    static void assertEquals(int expected, int actual) {
        if (expected != actual)
            throw new AssertionError("expected <" + expected + "> but was <" + actual + ">");
    }

    static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual))
            throw new AssertionError("expected <" + expected + "> but was <" + actual + ">");
    }

    static void assertTrue(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    static void assertFalse(boolean condition, String message) {
        if (condition) throw new AssertionError(message);
    }

    static <T extends Throwable> T assertThrows(Class<T> type, Runnable action) {
        try {
            action.run();
        } catch (Throwable t) {
            if (type.isInstance(t)) return type.cast(t);
            throw new AssertionError("expected <" + type.getSimpleName()
                    + "> but got <" + t.getClass().getSimpleName() + ">");
        }
        throw new AssertionError("expected <" + type.getSimpleName() + "> but nothing was thrown");
    }

    // =========================================================================
    // ENTRY POINT
    // =========================================================================

    public static void main(String[] args) {
        System.out.println("=".repeat(65));
        System.out.println("  MODULE 28 - TESTING: CHALLENGE");
        System.out.println("=".repeat(65));

        task1_calculatorTests();
        task2_isPalindromeTests();
        task3_edgeCaseTests();
        task4_exceptionTests();
        task5_fizzBuzzParameterized();

        System.out.println();
        System.out.println("=".repeat(65));
        System.out.printf("  RESULTS  Passed: %d  |  Failed: %d  |  Total: %d%n",
                passed, failed, passed + failed);
        System.out.println("=".repeat(65));
    }

    // =========================================================================
    // TASK 1 — Write tests for a Calculator class (add/subtract/multiply/divide)
    // =========================================================================
    /*
     * The ChallengeCalculator class is defined at the bottom of this file.
     * Write at least ONE test for each of the four operations.
     * Follow the AAA pattern and the naming convention: method_scenario_expected.
     */
    private static void task1_calculatorTests() {
        System.out.println("\n--- TASK 1: Calculator Tests ---");

        // TODO 1a: test that add(3, 4) returns 7
        // run("add_twoPositiveNumbers_returns7", () -> { ... });

        // TODO 1b: test that subtract(10, 3) returns 7
        // run("subtract_positiveNumbers_returns7", () -> { ... });

        // TODO 1c: test that multiply(6, 7) returns 42
        // run("multiply_twoNumbers_returns42", () -> { ... });

        // TODO 1d: test that divide(20, 4) returns 5
        // run("divide_evenDivision_returns5", () -> { ... });
    }

    // =========================================================================
    // TASK 2 — Write tests for isPalindrome
    // =========================================================================
    /*
     * ChallengeStringUtils.isPalindrome(String) is defined at the bottom.
     * Write tests for: a known palindrome, a known non-palindrome,
     * a single character, and an empty string.
     */
    private static void task2_isPalindromeTests() {
        System.out.println("\n--- TASK 2: isPalindrome Tests ---");

        // TODO 2a: test that "racecar" is a palindrome
        // run("isPalindrome_racecar_returnsTrue", () -> { ... });

        // TODO 2b: test that "hello" is NOT a palindrome
        // run("isPalindrome_hello_returnsFalse", () -> { ... });

        // TODO 2c: test that a single character is a palindrome
        // run("isPalindrome_singleChar_returnsTrue", () -> { ... });

        // TODO 2d: test that an empty string is a palindrome
        // run("isPalindrome_emptyString_returnsTrue", () -> { ... });
    }

    // =========================================================================
    // TASK 3 — Write tests for edge cases (null, empty, negative)
    // =========================================================================
    /*
     * Edge cases are the inputs most likely to cause bugs.
     * Test: null input, empty string, zero, and negative numbers.
     */
    private static void task3_edgeCaseTests() {
        System.out.println("\n--- TASK 3: Edge Case Tests ---");

        // TODO 3a: test that add(0, 0) returns 0
        // run("add_zeros_returnsZero", () -> { ... });

        // TODO 3b: test that multiply(any, 0) returns 0
        // run("multiply_byZero_returnsZero", () -> { ... });

        // TODO 3c: test that add with a negative number works correctly
        // run("add_negativeAndPositive_returnsCorrectSum", () -> { ... });

        // TODO 3d: test that isPalindrome("") returns true (empty string edge case)
        // run("isPalindrome_emptyString_edgeCase_returnsTrue", () -> { ... });
    }

    // =========================================================================
    // TASK 4 — Write a test that verifies an exception is thrown
    // =========================================================================
    /*
     * Use assertThrows() to verify that dividing by zero throws ArithmeticException,
     * and that passing null to isPalindrome throws NullPointerException.
     */
    private static void task4_exceptionTests() {
        System.out.println("\n--- TASK 4: Exception Tests ---");

        // TODO 4a: verify divide(5, 0) throws ArithmeticException
        // run("divide_byZero_throwsArithmeticException", () -> {
        //     assertThrows(ArithmeticException.class, () -> new ChallengeCalculator().divide(5, 0));
        // });

        // TODO 4b: verify isPalindrome(null) throws NullPointerException
        // run("isPalindrome_null_throwsNullPointerException", () -> {
        //     assertThrows(NullPointerException.class, () -> ChallengeStringUtils.isPalindrome(null));
        // });
    }

    // =========================================================================
    // TASK 5 — Parameterized test concept for FizzBuzz
    // =========================================================================
    /*
     * ChallengeFizzBuzz.compute(int) is defined at the bottom.
     * Instead of writing one test per case, drive them from a data table.
     * Each row: { input, expectedOutput }.
     */
    private static void task5_fizzBuzzParameterized() {
        System.out.println("\n--- TASK 5: FizzBuzz Parameterized Tests ---");

        // TODO 5a: define a data table of { input, expected } pairs covering:
        //          - a multiple of 3 only  -> "Fizz"
        //          - a multiple of 5 only  -> "Buzz"
        //          - a multiple of 15      -> "FizzBuzz"
        //          - a plain number        -> the number as a String

        // TODO 5b: loop over the table and call run() for each row
        // Example structure:
        // Object[][] cases = { {3, "Fizz"}, {5, "Buzz"}, {15, "FizzBuzz"}, {7, "7"} };
        // for (Object[] row : cases) {
        //     int input = (int) row[0];
        //     String expected = (String) row[1];
        //     run("fizzBuzz(" + input + ")_returns_" + expected, () -> {
        //         assertEquals(expected, ChallengeFizzBuzz.compute(input));
        //     });
        // }
    }
}

// =============================================================================
// PRODUCTION CLASSES — the code under test
// =============================================================================

/** Calculator used in Tasks 1, 3, and 4. */
class ChallengeCalculator {
    int add(int a, int b)      { return a + b; }
    int subtract(int a, int b) { return a - b; }
    int multiply(int a, int b) { return a * b; }
    int divide(int a, int b) {
        if (b == 0) throw new ArithmeticException("Division by zero");
        return a / b;
    }
}

/** String utilities used in Tasks 2, 3, and 4. */
class ChallengeStringUtils {
    static boolean isPalindrome(String s) {
        if (s == null) throw new NullPointerException("input must not be null");
        return s.equals(new StringBuilder(s).reverse().toString());
    }
}

/** FizzBuzz implementation used in Task 5. */
class ChallengeFizzBuzz {
    static String compute(int n) {
        if (n % 15 == 0) return "FizzBuzz";
        if (n % 3  == 0) return "Fizz";
        if (n % 5  == 0) return "Buzz";
        return String.valueOf(n);
    }
}

// =============================================================================
// SOLUTION — read only after attempting the challenge yourself!
// =============================================================================
//
// private static void task1_calculatorTests() {
//     System.out.println("\n--- TASK 1: Calculator Tests ---");
//     ChallengeCalculator calc = new ChallengeCalculator();
//
//     run("add_twoPositiveNumbers_returns7", () ->
//         assertEquals(7, calc.add(3, 4)));
//
//     run("subtract_positiveNumbers_returns7", () ->
//         assertEquals(7, calc.subtract(10, 3)));
//
//     run("multiply_twoNumbers_returns42", () ->
//         assertEquals(42, calc.multiply(6, 7)));
//
//     run("divide_evenDivision_returns5", () ->
//         assertEquals(5, calc.divide(20, 4)));
// }
//
// private static void task2_isPalindromeTests() {
//     System.out.println("\n--- TASK 2: isPalindrome Tests ---");
//
//     run("isPalindrome_racecar_returnsTrue", () ->
//         assertTrue(ChallengeStringUtils.isPalindrome("racecar"), "racecar is a palindrome"));
//
//     run("isPalindrome_hello_returnsFalse", () ->
//         assertFalse(ChallengeStringUtils.isPalindrome("hello"), "hello is not a palindrome"));
//
//     run("isPalindrome_singleChar_returnsTrue", () ->
//         assertTrue(ChallengeStringUtils.isPalindrome("x"), "single char is a palindrome"));
//
//     run("isPalindrome_emptyString_returnsTrue", () ->
//         assertTrue(ChallengeStringUtils.isPalindrome(""), "empty string is a palindrome"));
// }
//
// private static void task3_edgeCaseTests() {
//     System.out.println("\n--- TASK 3: Edge Case Tests ---");
//     ChallengeCalculator calc = new ChallengeCalculator();
//
//     run("add_zeros_returnsZero", () ->
//         assertEquals(0, calc.add(0, 0)));
//
//     run("multiply_byZero_returnsZero", () ->
//         assertEquals(0, calc.multiply(99, 0)));
//
//     run("add_negativeAndPositive_returnsCorrectSum", () ->
//         assertEquals(3, calc.add(-7, 10)));
//
//     run("isPalindrome_emptyString_edgeCase_returnsTrue", () ->
//         assertTrue(ChallengeStringUtils.isPalindrome(""), "empty string is a palindrome"));
// }
//
// private static void task4_exceptionTests() {
//     System.out.println("\n--- TASK 4: Exception Tests ---");
//
//     run("divide_byZero_throwsArithmeticException", () ->
//         assertThrows(ArithmeticException.class,
//                      () -> new ChallengeCalculator().divide(5, 0)));
//
//     run("isPalindrome_null_throwsNullPointerException", () ->
//         assertThrows(NullPointerException.class,
//                      () -> ChallengeStringUtils.isPalindrome(null)));
// }
//
// private static void task5_fizzBuzzParameterized() {
//     System.out.println("\n--- TASK 5: FizzBuzz Parameterized Tests ---");
//
//     Object[][] cases = {
//         {3,  "Fizz"},
//         {5,  "Buzz"},
//         {15, "FizzBuzz"},
//         {7,  "7"},
//         {1,  "1"},
//         {30, "FizzBuzz"}
//     };
//
//     for (Object[] row : cases) {
//         int    input    = (int)    row[0];
//         String expected = (String) row[1];
//         run("fizzBuzz(" + input + ")_returns_" + expected, () ->
//             assertEquals(expected, ChallengeFizzBuzz.compute(input)));
//     }
// }
