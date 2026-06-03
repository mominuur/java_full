package module28_testing;

/**
 * Module 28 - Testing: Theory
 *
 * <p>Six core concepts in software testing, each explained with motivation,
 * mechanics, and a live console demonstration. Run this class and read the
 * source alongside the output.</p>
 *
 * @author  LearningApp - Module 28
 * @version 1.0
 * @since   Java 21
 */
public class Theory {

    private static final String SEPARATOR = "=".repeat(65);

    public static void main(String[] args) {
        printSection("MODULE 28 - TESTING: THEORY");
        System.out.println("  Six concepts that every professional Java developer must know.");
        System.out.println("  Source: src/main/java/module28_testing/Theory.java");

        explainWhyTest(95, true, true);
        explainUnitVsIntegration("method/class", "milliseconds", "fully isolated");
        explainJUnit5();
        explainAssertions();
        explainTDD();
        explainTestDesign();

        printSection("END OF MODULE 28 - THEORY");
        System.out.println("  Next: module28_testing.Examples  ->  hands-on demonstrations");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 1 - WHY TEST?
    // =========================================================================

    /**
     * Explains the three pillars that justify writing automated tests.
     *
     * @param confidence  percentage confidence a passing suite gives you (e.g. 95)
     * @param regression  whether tests catch regressions automatically
     * @param documentation whether tests serve as living documentation
     */
    private static void explainWhyTest(int confidence, boolean regression, boolean documentation) {
        printSection("CONCEPT 1 - WHY WRITE TESTS?");

        System.out.println("  Three pillars of automated testing:\n");

        System.out.println("  1. CONFIDENCE  (confidence level: " + confidence + "%)");
        System.out.println("     A passing test suite tells you the code does what you intended.");
        System.out.println("     Without tests, every change is a leap of faith.");
        System.out.println("     With tests, you refactor boldly — the suite catches breakage.");
        System.out.println();

        System.out.println("  2. REGRESSION PROTECTION  (enabled: " + regression + ")");
        System.out.println("     A regression is a bug introduced by a change that broke working code.");
        System.out.println("     Automated tests run on every commit (CI/CD) and catch regressions");
        System.out.println("     within seconds — before they reach production.");
        System.out.println("     Without tests: bugs discovered by users, days or weeks later.");
        System.out.println();

        System.out.println("  3. LIVING DOCUMENTATION  (enabled: " + documentation + ")");
        System.out.println("     A well-named test describes EXACTLY what the code should do.");
        System.out.println("     Unlike comments, tests cannot go stale — a failing test is");
        System.out.println("     immediately visible. New team members read tests to understand");
        System.out.println("     expected behaviour without reading every line of production code.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 2 - UNIT vs INTEGRATION TESTS
    // =========================================================================

    /**
     * Contrasts unit tests and integration tests across three dimensions.
     *
     * @param scope      what a unit test covers (e.g. "method/class")
     * @param speed      typical execution time (e.g. "milliseconds")
     * @param isolation  how dependencies are handled (e.g. "fully isolated")
     */
    private static void explainUnitVsIntegration(String scope, String speed, String isolation) {
        printSection("CONCEPT 2 - UNIT vs INTEGRATION TESTS");

        System.out.println("  UNIT TESTS");
        System.out.println("  ----------");
        System.out.printf("  Scope     : %s%n", scope);
        System.out.printf("  Speed     : %s%n", speed);
        System.out.printf("  Isolation : %s (dependencies replaced with mocks/stubs)%n", isolation);
        System.out.println("  Goal      : verify one unit of logic in complete isolation.");
        System.out.println("  Example   : test that Calculator.add(2, 3) returns 5.");
        System.out.println("  Tools     : JUnit 5, Mockito");
        System.out.println();

        System.out.println("  INTEGRATION TESTS");
        System.out.println("  -----------------");
        System.out.println("  Scope     : multiple components working together");
        System.out.println("  Speed     : seconds to minutes (real DB, network, filesystem)");
        System.out.println("  Isolation : real dependencies — database, HTTP, message queues");
        System.out.println("  Goal      : verify that components integrate correctly end-to-end.");
        System.out.println("  Example   : test that a REST endpoint saves data to a real database.");
        System.out.println("  Tools     : Spring Boot Test, Testcontainers, WireMock");
        System.out.println();

        System.out.println("  THE TEST PYRAMID");
        System.out.println("       /\\  E2E (few, slow, expensive)");
        System.out.println("      /  \\ Integration (moderate)");
        System.out.println("     /____\\ Unit (many, fast, cheap)");
        System.out.println("  Write mostly unit tests. They are fast and pinpoint failures exactly.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 3 - JUNIT 5 ANNOTATIONS
    // =========================================================================

    /**
     * Explains the four most important JUnit 5 annotations and their lifecycle roles.
     * Annotations covered: @Test, @BeforeEach, @AfterEach, @ParameterizedTest.
     */
    private static void explainJUnit5() {
        printSection("CONCEPT 3 - JUNIT 5 ANNOTATIONS");

        System.out.println("  JUnit 5 (Jupiter) is the standard Java testing framework.");
        System.out.println("  Annotations drive the test lifecycle:\n");

        System.out.println("  @Test");
        System.out.println("    Marks a method as a test case. JUnit discovers and runs it.");
        System.out.println("    The method must be non-private, non-static, and return void.");
        System.out.println("    Example:");
        System.out.println("      @Test");
        System.out.println("      void add_twoPositiveNumbers_returnsSum() { ... }");
        System.out.println();

        System.out.println("  @BeforeEach");
        System.out.println("    Runs BEFORE every @Test method in the class.");
        System.out.println("    Use it to set up fresh state (instantiate objects, open resources).");
        System.out.println("    Prevents test pollution — each test starts from a clean slate.");
        System.out.println("    Example:");
        System.out.println("      @BeforeEach");
        System.out.println("      void setUp() { calculator = new Calculator(); }");
        System.out.println();

        System.out.println("  @AfterEach");
        System.out.println("    Runs AFTER every @Test method, even if the test failed.");
        System.out.println("    Use it to release resources (close files, DB connections).");
        System.out.println("    Example:");
        System.out.println("      @AfterEach");
        System.out.println("      void tearDown() { connection.close(); }");
        System.out.println();

        System.out.println("  @ParameterizedTest");
        System.out.println("    Runs the same test logic with multiple input sets.");
        System.out.println("    Eliminates copy-paste test methods for similar scenarios.");
        System.out.println("    Paired with a source annotation: @ValueSource, @CsvSource, etc.");
        System.out.println("    Example:");
        System.out.println("      @ParameterizedTest");
        System.out.println("      @CsvSource({\"2,3,5\", \"0,0,0\", \"-1,1,0\"})");
        System.out.println("      void add_variousInputs_returnsSum(int a, int b, int expected) { ... }");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 4 - ASSERTIONS
    // =========================================================================

    /**
     * Explains the four most commonly used JUnit 5 assertion methods.
     * Covers: assertEquals, assertTrue, assertThrows, assertAll.
     */
    private static void explainAssertions() {
        printSection("CONCEPT 4 - ASSERTIONS");

        System.out.println("  Assertions are the verification step of a test.");
        System.out.println("  A test passes only if all its assertions hold.\n");

        System.out.println("  assertEquals(expected, actual)");
        System.out.println("    Checks that two values are equal using .equals().");
        System.out.println("    Always put the EXPECTED value first — this matters for error messages.");
        System.out.println("    Example: assertEquals(5, calculator.add(2, 3));");
        System.out.println();

        System.out.println("  assertTrue(condition) / assertFalse(condition)");
        System.out.println("    Checks that a boolean expression is true (or false).");
        System.out.println("    Example: assertTrue(result > 0);");
        System.out.println("    Example: assertFalse(list.isEmpty());");
        System.out.println();

        System.out.println("  assertThrows(ExceptionType.class, executable)");
        System.out.println("    Verifies that a block of code throws a specific exception.");
        System.out.println("    The test FAILS if no exception is thrown.");
        System.out.println("    Example:");
        System.out.println("      assertThrows(ArithmeticException.class,");
        System.out.println("                   () -> calculator.divide(10, 0));");
        System.out.println();

        System.out.println("  assertAll(executables...)");
        System.out.println("    Groups multiple assertions — ALL are evaluated even if one fails.");
        System.out.println("    Without assertAll, the first failure stops the test immediately.");
        System.out.println("    Example:");
        System.out.println("      assertAll(");
        System.out.println("        () -> assertEquals(\"Alice\", user.getName()),");
        System.out.println("        () -> assertEquals(30,      user.getAge()),");
        System.out.println("        () -> assertTrue(user.isActive())");
        System.out.println("      );");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 5 - TDD
    // =========================================================================

    /**
     * Explains Test-Driven Development and the Red-Green-Refactor cycle.
     */
    private static void explainTDD() {
        printSection("CONCEPT 5 - TEST-DRIVEN DEVELOPMENT (TDD)");

        System.out.println("  TDD inverts the usual workflow: write the TEST before the code.\n");

        System.out.println("  THE RED-GREEN-REFACTOR CYCLE");
        System.out.println("  ----------------------------");
        System.out.println();
        System.out.println("  RED    -> Write a failing test for the next small piece of behaviour.");
        System.out.println("            The test MUST fail first — this proves the test is real.");
        System.out.println("            If it passes without any code, the test is wrong.");
        System.out.println();
        System.out.println("  GREEN  -> Write the MINIMUM code needed to make the test pass.");
        System.out.println("            Do not over-engineer. Ugly code is fine at this stage.");
        System.out.println("            Goal: get to green as fast as possible.");
        System.out.println();
        System.out.println("  REFACTOR -> Clean up the code without changing its behaviour.");
        System.out.println("              Extract methods, rename variables, remove duplication.");
        System.out.println("              The test suite is your safety net — it catches regressions.");
        System.out.println();
        System.out.println("  WHY TDD?");
        System.out.println("    - Forces you to think about the API before implementation.");
        System.out.println("    - Produces 100% test coverage by construction.");
        System.out.println("    - Keeps code simple — you only write what the test demands.");
        System.out.println("    - Gives instant feedback: the cycle is typically under 2 minutes.");
        System.out.println();
        System.out.println("  LIVE CYCLE TRACE:");
        System.out.println("    Step 1 [RED]      Write: void add_returnsSum() { assertEquals(5, add(2,3)); }");
        System.out.println("                      Run  : FAIL (add() does not exist yet)");
        System.out.println("    Step 2 [GREEN]    Write: int add(int a, int b) { return a + b; }");
        System.out.println("                      Run  : PASS");
        System.out.println("    Step 3 [REFACTOR] Rename, extract constants, remove duplication.");
        System.out.println("                      Run  : PASS (still green after cleanup)");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 6 - TEST DESIGN
    // =========================================================================

    /**
     * Explains the AAA pattern, the one-assertion-per-test guideline,
     * and the standard test naming convention.
     */
    private static void explainTestDesign() {
        printSection("CONCEPT 6 - TEST DESIGN PRINCIPLES");

        System.out.println("  THE AAA PATTERN  (Arrange - Act - Assert)");
        System.out.println("  -----------------------------------------");
        System.out.println("  Every test has three clearly separated phases:\n");
        System.out.println("  ARRANGE  Set up the objects and data needed for the test.");
        System.out.println("           Example: Calculator calc = new Calculator();");
        System.out.println();
        System.out.println("  ACT      Execute the single behaviour under test.");
        System.out.println("           Example: int result = calc.add(2, 3);");
        System.out.println();
        System.out.println("  ASSERT   Verify the outcome matches expectations.");
        System.out.println("           Example: assertEquals(5, result);");
        System.out.println();

        System.out.println("  ONE ASSERTION PER TEST (guideline)");
        System.out.println("  -----------------------------------");
        System.out.println("  Each test should verify ONE behaviour.");
        System.out.println("  When a test fails, you know EXACTLY what broke.");
        System.out.println("  Multiple assertions in one test hide which one failed.");
        System.out.println("  Use assertAll() when you genuinely need to check related fields.");
        System.out.println();

        System.out.println("  TEST NAMING CONVENTION");
        System.out.println("  ----------------------");
        System.out.println("  Pattern: methodName_scenario_expectedResult");
        System.out.println();
        System.out.println("  Good names:");
        System.out.println("    add_twoPositiveNumbers_returnsCorrectSum()");
        System.out.println("    divide_byZero_throwsArithmeticException()");
        System.out.println("    isPalindrome_emptyString_returnsTrue()");
        System.out.println("    isPalindrome_nullInput_throwsNullPointerException()");
        System.out.println();
        System.out.println("  Bad names (avoid):");
        System.out.println("    test1()          -- tells you nothing about what is tested");
        System.out.println("    testAdd()        -- missing scenario and expected result");
        System.out.println("    addTest()        -- reversed, still missing context");
        System.out.println();
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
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
