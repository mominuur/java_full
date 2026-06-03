package module28_testing;

import java.util.List;

/**
 * Module 28 - Testing: Examples
 *
 * <p>Demonstrates core testing concepts without requiring JUnit on the classpath.
 * A minimal {@link MiniTestRunner} simulates the test framework: each "test"
 * method throws {@link AssertionError} on failure, exactly as JUnit does.
 * Run this class and every test should print PASS.</p>
 *
 * <p>Topics demonstrated:</p>
 * <ul>
 *   <li>Simple assertion helpers (assertEquals, assertTrue, assertThrows)</li>
 *   <li>The AAA pattern (Arrange - Act - Assert)</li>
 *   <li>Parameterized test concept</li>
 *   <li>assertThrows concept</li>
 *   <li>Test naming conventions</li>
 * </ul>
 *
 * @author  LearningApp - Module 28
 * @version 1.0
 * @since   Java 21
 */
public class Examples {

    // -------------------------------------------------------------------------
    // Minimal test runner — simulates JUnit without any dependency
    // -------------------------------------------------------------------------

    /** Tracks pass/fail counts across all test runs. */
    private static int passed = 0;
    private static int failed = 0;

    /**
     * Runs a named test and reports PASS or FAIL to the console.
     * Mirrors what JUnit does internally for every @Test method.
     *
     * @param name the test name (follows methodName_scenario_expected convention)
     * @param test a Runnable that throws AssertionError on failure
     */
    private static void run(String name, Runnable test) {
        try {
            test.run();
            System.out.printf("  [PASS] %s%n", name);
            passed++;
        } catch (AssertionError e) {
            System.out.printf("  [FAIL] %s  ->  %s%n", name, e.getMessage());
            failed++;
        } catch (Exception e) {
            System.out.printf("  [FAIL] %s  ->  unexpected exception: %s%n", name, e.getMessage());
            failed++;
        }
    }

    // -------------------------------------------------------------------------
    // Assertion helpers — mirrors JUnit 5 API signatures
    // -------------------------------------------------------------------------

    /** Asserts two ints are equal. Expected value goes first (JUnit convention). */
    static void assertEquals(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError("expected <" + expected + "> but was <" + actual + ">");
        }
    }

    /** Asserts two Strings are equal using .equals(). */
    static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("expected <" + expected + "> but was <" + actual + ">");
        }
    }

    /** Asserts a condition is true. */
    static void assertTrue(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    /** Asserts a condition is false. */
    static void assertFalse(boolean condition, String message) {
        if (condition) throw new AssertionError(message);
    }

    /**
     * Asserts that executing {@code action} throws an exception of {@code type}.
     * Returns the caught exception so callers can inspect its message.
     */
    static <T extends Throwable> T assertThrows(Class<T> type, Runnable action) {
        try {
            action.run();
        } catch (Throwable t) {
            if (type.isInstance(t)) return type.cast(t);
            throw new AssertionError("expected <" + type.getSimpleName()
                    + "> but got <" + t.getClass().getSimpleName() + ">");
        }
        throw new AssertionError("expected <" + type.getSimpleName() + "> but no exception was thrown");
    }

    // =========================================================================
    // Entry point
    // =========================================================================

    public static void main(String[] args) {
        printHeader("MODULE 28 - TESTING: EXAMPLES");
        System.out.println("  Each section runs real test methods and reports PASS / FAIL.");

        demoSimpleAssertions();
        demoAAAPattern();
        demoParameterizedConcept();
        demoAssertThrowsConcept();
        demoTestNamingConventions();

        printHeader("RESULTS");
        System.out.printf("  Passed: %d  |  Failed: %d  |  Total: %d%n",
                passed, failed, passed + failed);
        System.out.println();
    }

    // =========================================================================
    // DEMO 1 - Simple assertion helpers
    // =========================================================================

    /**
     * Shows assertEquals, assertTrue, and assertFalse in action.
     * These mirror the JUnit 5 Assertions class methods exactly.
     */
    private static void demoSimpleAssertions() {
        printHeader("DEMO 1 - SIMPLE ASSERTION HELPERS");

        // assertEquals: verifies an exact value
        run("assertEquals_intAddition_passes", () -> {
            assertEquals(5, 2 + 3);
        });

        // assertEquals: String content comparison (uses .equals internally)
        run("assertEquals_stringContent_passes", () -> {
            assertEquals("hello", "hel" + "lo");
        });

        // assertTrue: verifies a boolean condition
        run("assertTrue_positiveNumber_passes", () -> {
            int value = 42;
            assertTrue(value > 0, "value should be positive");
        });

        // assertFalse: verifies a condition is NOT true
        run("assertFalse_emptyList_passes", () -> {
            List<String> items = List.of("a", "b");
            assertFalse(items.isEmpty(), "list should not be empty");
        });

        // Intentional failure demo — shows what a failing assertion looks like
        System.out.println("  (next test intentionally fails to show failure output)");
        run("assertEquals_intentionalFailure_showsMessage", () -> {
            assertEquals(10, 2 + 3);   // 5 != 10 -> FAIL
        });
    }

    // =========================================================================
    // DEMO 2 - AAA Pattern
    // =========================================================================

    /**
     * Demonstrates the Arrange-Act-Assert pattern with explicit section comments.
     * Every professional test should follow this three-phase structure.
     */
    private static void demoAAAPattern() {
        printHeader("DEMO 2 - AAA PATTERN (Arrange - Act - Assert)");

        run("multiply_twoPositiveNumbers_returnsProduct", () -> {
            // ARRANGE — set up inputs and the object under test
            SimpleCalculator calc = new SimpleCalculator();
            int a = 6;
            int b = 7;

            // ACT — execute the single behaviour being tested
            int result = calc.multiply(a, b);

            // ASSERT — verify the outcome
            assertEquals(42, result);
        });

        run("reverse_normalString_returnsReversed", () -> {
            // ARRANGE
            String input = "Java";

            // ACT
            String result = new StringBuilder(input).reverse().toString();

            // ASSERT
            assertEquals("avaJ", result);
        });

        run("length_nonEmptyString_returnsCorrectLength", () -> {
            // ARRANGE
            String word = "Testing";

            // ACT
            int length = word.length();

            // ASSERT
            assertEquals(7, length);
        });
    }

    // =========================================================================
    // DEMO 3 - Parameterized test concept
    // =========================================================================

    /**
     * Simulates @ParameterizedTest by iterating over a data table.
     * In real JUnit 5 this would use @CsvSource or @MethodSource.
     */
    private static void demoParameterizedConcept() {
        printHeader("DEMO 3 - PARAMETERIZED TEST CONCEPT");

        System.out.println("  In JUnit 5: @ParameterizedTest + @CsvSource");
        System.out.println("  Here: same logic, driven by a data table loop.\n");

        // Each row: { a, b, expectedSum }
        int[][] additionCases = {
            {2,  3,  5},
            {0,  0,  0},
            {-1, 1,  0},
            {10, -3, 7},
            {Integer.MAX_VALUE, 0, Integer.MAX_VALUE}
        };

        SimpleCalculator calc = new SimpleCalculator();

        for (int[] row : additionCases) {
            int a = row[0], b = row[1], expected = row[2];
            run("add(" + a + "," + b + ")_returns_" + expected, () -> {
                assertEquals(expected, calc.add(a, b));
            });
        }
    }

    // =========================================================================
    // DEMO 4 - assertThrows concept
    // =========================================================================

    /**
     * Demonstrates verifying that code throws the correct exception type.
     * This is the pattern behind JUnit 5's assertThrows().
     */
    private static void demoAssertThrowsConcept() {
        printHeader("DEMO 4 - ASSERTTHROWS CONCEPT");

        SimpleCalculator calc = new SimpleCalculator();

        // Verify divide-by-zero throws ArithmeticException
        run("divide_byZero_throwsArithmeticException", () -> {
            ArithmeticException ex = assertThrows(ArithmeticException.class,
                    () -> calc.divide(10, 0));
            assertTrue(ex.getMessage().contains("zero"),
                    "message should mention 'zero'");
        });

        // Verify null input throws NullPointerException
        run("isPalindrome_nullInput_throwsNullPointerException", () -> {
            assertThrows(NullPointerException.class,
                    () -> StringUtils.isPalindrome(null));
        });

        // Verify negative array size throws NegativeArraySizeException
        run("newArray_negativeSize_throwsNegativeArraySizeException", () -> {
            assertThrows(NegativeArraySizeException.class,
                    () -> { int[] arr = new int[-1]; });
        });
    }

    // =========================================================================
    // DEMO 5 - Test naming conventions
    // =========================================================================

    /**
     * Shows the naming pattern: methodName_scenario_expectedResult.
     * Good names make failures self-explanatory without reading the body.
     */
    private static void demoTestNamingConventions() {
        printHeader("DEMO 5 - TEST NAMING CONVENTIONS");

        System.out.println("  Pattern: methodName_scenario_expectedResult\n");

        // Good names — each tells you method, scenario, and expected outcome
        run("add_twoPositiveIntegers_returnsCorrectSum", () -> {
            assertEquals(9, new SimpleCalculator().add(4, 5));
        });

        run("isPalindrome_singleCharacter_returnsTrue", () -> {
            assertTrue(StringUtils.isPalindrome("a"), "single char is a palindrome");
        });

        run("isPalindrome_emptyString_returnsTrue", () -> {
            assertTrue(StringUtils.isPalindrome(""), "empty string is a palindrome");
        });

        run("isPalindrome_evenLengthPalindrome_returnsTrue", () -> {
            assertTrue(StringUtils.isPalindrome("abba"), "abba is a palindrome");
        });

        run("isPalindrome_nonPalindrome_returnsFalse", () -> {
            assertFalse(StringUtils.isPalindrome("hello"), "hello is not a palindrome");
        });

        System.out.println();
        System.out.println("  Compare with BAD names (never use these):");
        System.out.println("    test1()       -- no information about what is tested");
        System.out.println("    testAdd()     -- missing scenario and expected result");
        System.out.println("    myTest()      -- completely meaningless");
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(65));
        System.out.println("  " + title);
        System.out.println("=".repeat(65));
    }
}

// =============================================================================
// HELPER CLASSES — production code that the tests exercise
// =============================================================================

/** Minimal calculator used as the subject under test in the examples. */
class SimpleCalculator {
    int add(int a, int b)      { return a + b; }
    int subtract(int a, int b) { return a - b; }
    int multiply(int a, int b) { return a * b; }
    int divide(int a, int b) {
        if (b == 0) throw new ArithmeticException("Division by zero");
        return a / b;
    }
}

/** String utility used to demonstrate exception and palindrome tests. */
class StringUtils {
    static boolean isPalindrome(String s) {
        if (s == null) throw new NullPointerException("input must not be null");
        String reversed = new StringBuilder(s).reverse().toString();
        return s.equals(reversed);
    }
}
