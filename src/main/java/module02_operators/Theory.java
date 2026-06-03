/**
 * <h1>Module 02 - Java Operators: Theory</h1>
 *
 * <p>This file is a living, runnable document. Every concept explained in the
 * comments is also demonstrated in the {@code main} method so you can read the
 * theory and immediately see its effect in the console output.</p>
 *
 * <hr>
 *
 * <h2>1. Operators and Operands</h2>
 *
 * <p>An <b>operator</b> is a symbol that tells the compiler to perform a specific
 * mathematical, relational, or logical operation. An <b>operand</b> is the value
 * (or variable) that the operator acts upon.</p>
 *
 * <pre>
 *       5   +   3
 *       ^   ^   ^
 *       |   |   +-- right operand
 *       |   +------ operator  (+)
 *       +---------- left operand
 *
 *  Result: 8  (the operator produces a new value from its operands)
 * </pre>
 *
 * <hr>
 *
 * <h2>2. Operator Precedence (highest to lowest)</h2>
 *
 * <pre>
 *  Level  Category          Operators
 *  -----  ----------------  -------------------------------------------
 *   15    Postfix           expr++  expr--
 *   14    Unary             ++expr  --expr  +expr  -expr  ~  !
 *   13    Multiplicative    *  /  %
 *   12    Additive          +  -
 *   11    Shift             &lt;&lt;  &gt;&gt;  &gt;&gt;&gt;
 *   10    Relational        &lt;  &gt;  &lt;=  &gt;=  instanceof
 *    9    Equality          ==  !=
 *    8    Bitwise AND       &amp;
 *    7    Bitwise XOR       ^
 *    6    Bitwise OR        |
 *    5    Logical AND       &amp;&amp;
 *    4    Logical OR        ||
 *    3    Ternary           ? :
 *    2    Assignment        =  +=  -=  *=  /=  %=  &amp;=  ^=  |=  &lt;&lt;=  &gt;&gt;=  &gt;&gt;&gt;=
 * </pre>
 *
 * <p><b>Rule of thumb:</b> Higher level = evaluated first. When in doubt, use
 * parentheses — they always override precedence and make intent explicit.</p>
 *
 * <hr>
 *
 * <h2>3. Short-Circuit Evaluation</h2>
 *
 * <p>The logical operators {@code &&} and {@code ||} are <em>short-circuit</em>
 * operators. They stop evaluating as soon as the result is determined:</p>
 * <ul>
 *   <li>{@code false && anything} — the right side is NEVER evaluated.</li>
 *   <li>{@code true  || anything} — the right side is NEVER evaluated.</li>
 * </ul>
 *
 * <p>This is not just an optimisation — it is a language guarantee. It allows
 * safe patterns like {@code obj != null && obj.getValue() > 0} where the second
 * operand would throw a {@link NullPointerException} if evaluated on a null
 * reference.</p>
 *
 * <hr>
 *
 * <h2>4. Integer Division Truncation</h2>
 *
 * <p>When both operands of {@code /} are integers, Java performs integer division:
 * the fractional part is discarded (truncated toward zero), not rounded.</p>
 *
 * <pre>
 *   7 / 2  ==  3   (not 3.5)
 *  -7 / 2  == -3   (truncated toward zero, not -4)
 * </pre>
 *
 * <hr>
 *
 * <h2>5. Integer Overflow</h2>
 *
 * <p>Java's {@code int} is a 32-bit signed two's-complement integer. Its range is
 * {@link Integer#MIN_VALUE} (-2,147,483,648) to {@link Integer#MAX_VALUE}
 * (2,147,483,647). Adding 1 to {@code MAX_VALUE} does not throw an exception —
 * the bit pattern wraps around silently to {@code MIN_VALUE}. This is called
 * <em>overflow</em>.</p>
 *
 * <hr>
 *
 * <h2>6. Pre vs Post Increment</h2>
 *
 * <pre>
 *  int i = 5;
 *
 *  ++i  (pre-increment)  : increments FIRST, then returns the NEW value  (6)
 *  i++  (post-increment) : returns the CURRENT value (5) FIRST, then increments
 * </pre>
 *
 * <p>Both forms change {@code i} by 1. The difference only matters when the
 * expression's value is used in a larger expression or assignment.</p>
 *
 * <hr>
 *
 * @author  LearningApp - Module 02
 * @version 1.0
 * @since   Java 21
 */
package module02_operators;

/**
 * Runnable theory class for Module 02 — Java Operators.
 *
 * <p>Run this class directly and the console output will walk you through each
 * operator concept in order, pairing every explanation with live printed output
 * so the behaviour is immediately observable.</p>
 */
public class Theory {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // 'static final' = compile-time constant shared by all methods in this class.
    // UPPER_SNAKE_CASE is the Java convention for constants.
    // -------------------------------------------------------------------------

    /** Wide separator used to visually divide major sections in the console. */
    private static final String SEPARATOR = "=".repeat(65);

    /** Narrower separator used for sub-sections within a concept. */
    private static final String SUB_SEP = "-".repeat(65);

    // -------------------------------------------------------------------------
    // ENTRY POINT
    // -------------------------------------------------------------------------

    /**
     * Program entry point.
     *
     * <p>Calls each concept method in order. Every method prints its own
     * section header via {@link #printSection(String)} and then demonstrates
     * the concept with live output.</p>
     *
     * @param args command-line arguments (not used in this lesson)
     */
    public static void main(String[] args) {

        printSection("MODULE 02 - JAVA OPERATORS: THEORY");
        System.out.println("  This program IS the lesson. Read the source and the output together.");
        System.out.println("  Source: src/main/java/module02_operators/Theory.java");

        explainOperatorsAndOperands();
        explainPrecedenceTable();
        demonstratePrecedenceLive();
        demonstrateShortCircuit();
        demonstrateIntegerDivision();
        demonstrateIntegerOverflow();
        demonstratePreVsPostIncrement();

        printSection("END OF MODULE 02 - THEORY");
        System.out.println("  Next: module02_operators.Examples  ->  hands-on examples");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 1 - OPERATORS AND OPERANDS
    // =========================================================================

    /**
     * Explains what an operator and an operand are, and classifies Java operators
     * by arity (how many operands they require).
     *
     * <p>Three arities exist in Java:</p>
     * <ul>
     *   <li><b>Unary</b>   — one operand  (e.g., {@code -x}, {@code !flag})</li>
     *   <li><b>Binary</b>  — two operands (e.g., {@code a + b}, {@code x == y})</li>
     *   <li><b>Ternary</b> — three operands (the {@code ? :} operator only)</li>
     * </ul>
     */
    private static void explainOperatorsAndOperands() {
        printSection("CONCEPT 1 - WHAT ARE OPERATORS AND OPERANDS?");

        System.out.println("  DEFINITION");
        System.out.println(SUB_SEP);
        System.out.println("  Operator : a symbol that instructs the compiler to perform an operation.");
        System.out.println("  Operand  : the value (literal, variable, or expression) the operator acts on.");
        System.out.println();

        // --- Anatomy of a simple expression ---
        System.out.println("  ANATOMY OF AN EXPRESSION");
        System.out.println(SUB_SEP);
        System.out.println("        5   +   3");
        System.out.println("        ^   ^   ^");
        System.out.println("        |   |   +-- right operand (the value on the right)");
        System.out.println("        |   +------ operator  (+) tells Java to add");
        System.out.println("        +---------- left operand  (the value on the left)");
        System.out.println();

        // Live proof: the expression 5 + 3 produces a new value
        int leftOperand  = 5;
        int rightOperand = 3;
        int result       = leftOperand + rightOperand; // '+' is the binary operator here
        System.out.println("  LIVE OUTPUT:");
        System.out.printf("    leftOperand=%d, operator='+', rightOperand=%d  =>  result=%d%n",
                leftOperand, rightOperand, result);
        System.out.println();

        // --- Arity classification ---
        System.out.println("  OPERATOR ARITY (how many operands does it need?)");
        System.out.println(SUB_SEP);

        // Unary: one operand
        int x = 10;
        int negated  = -x;       // unary minus: flips the sign
        boolean flag = false;
        boolean notFlag = !flag; // unary logical NOT: flips the boolean
        System.out.println("  Unary (1 operand):");
        System.out.printf("    -x       where x=%d          =>  %d%n", x, negated);
        System.out.printf("    !flag    where flag=%b     =>  %b%n", flag, notFlag);
        System.out.println();

        // Binary: two operands — the most common arity
        int a = 8, b = 3;
        System.out.println("  Binary (2 operands):");
        System.out.printf("    a + b    where a=%d, b=%d    =>  %d%n", a, b, a + b);
        System.out.printf("    a > b    where a=%d, b=%d    =>  %b%n", a, b, a > b);
        System.out.println();

        // Ternary: three operands — the only ternary operator in Java
        int age      = 20;
        // condition ? valueIfTrue : valueIfFalse
        String label = (age >= 18) ? "adult" : "minor"; // ternary operator
        System.out.println("  Ternary (3 operands) — the only one in Java:");
        System.out.printf("    (age >= 18) ? \"adult\" : \"minor\"   where age=%d  =>  \"%s\"%n",
                age, label);
        System.out.println();

        // --- Operators produce values ---
        System.out.println("  KEY INSIGHT: every operator expression produces a VALUE.");
        System.out.println("  That value can be stored, printed, or used as an operand in a larger expression.");
        System.out.printf("    (2 + 3) * 4  =>  the sub-expression (2+3) produces 5, then 5*4 produces %d%n",
                (2 + 3) * 4);
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 2 - OPERATOR PRECEDENCE TABLE
    // =========================================================================

    /**
     * Prints a formatted operator precedence table from highest to lowest priority.
     *
     * <p>Precedence determines which operator is evaluated first when multiple
     * operators appear in the same expression without parentheses. A higher
     * precedence level means the operator binds more tightly to its operands.</p>
     *
     * <p>Associativity determines the evaluation order when operators of the
     * <em>same</em> precedence appear together:</p>
     * <ul>
     *   <li><b>Left-to-right</b>: {@code a - b - c} is {@code (a - b) - c}</li>
     *   <li><b>Right-to-left</b>: {@code a = b = c} is {@code a = (b = c)}</li>
     * </ul>
     */
    private static void explainPrecedenceTable() {
        printSection("CONCEPT 2 - OPERATOR PRECEDENCE TABLE (highest to lowest)");

        System.out.println("  Higher level = evaluated FIRST (binds more tightly to its operands).");
        System.out.println("  When in doubt, use parentheses — they always win.\n");

        // Column headers
        System.out.printf("  %-5s  %-20s  %-38s  %-13s%n",
                "Level", "Category", "Operators", "Associativity");
        System.out.println("  " + "-".repeat(81));

        // Each row: level, category, operators, associativity
        // Levels follow the standard Java Language Specification ordering.
        Object[][] table = {
            { 15, "Postfix",          "expr++   expr--",                              "Left to right" },
            { 14, "Unary",            "++expr  --expr  +expr  -expr  ~  !",           "Right to left" },
            { 13, "Multiplicative",   "*   /   %",                                    "Left to right" },
            { 12, "Additive",         "+   -",                                        "Left to right" },
            { 11, "Shift",            "<<   >>   >>>",                                "Left to right" },
            { 10, "Relational",       "<   >   <=   >=   instanceof",                 "Left to right" },
            {  9, "Equality",         "==   !=",                                      "Left to right" },
            {  8, "Bitwise AND",      "&",                                            "Left to right" },
            {  7, "Bitwise XOR",      "^",                                            "Left to right" },
            {  6, "Bitwise OR",       "|",                                            "Left to right" },
            {  5, "Logical AND",      "&&",                                           "Left to right" },
            {  4, "Logical OR",       "||",                                           "Left to right" },
            {  3, "Ternary",          "? :",                                          "Right to left" },
            {  2, "Assignment",       "=  +=  -=  *=  /=  %=  &=  ^=  |=  <<=  >>=  >>>=", "Right to left" },
        };

        for (Object[] row : table) {
            System.out.printf("  %-5s  %-20s  %-38s  %-13s%n",
                    row[0], row[1], row[2], row[3]);
        }

        System.out.println();
        System.out.println("  NOTES:");
        System.out.println("  - Postfix ++ and -- have HIGHER precedence than prefix ++ and --.");
        System.out.println("    This means i++ is parsed as (i)++ not i(++), but the value returned");
        System.out.println("    is still the original value of i (see Concept 7).");
        System.out.println("  - Bitwise & (level 8) has LOWER precedence than == (level 9).");
        System.out.println("    So: a & b == 0  is parsed as  a & (b == 0)  — almost always a bug.");
        System.out.println("    Write: (a & b) == 0  to get the intended meaning.");
        System.out.println("  - Assignment (=) is right-to-left: a = b = 5 means a = (b = 5).");
        System.out.println("    Both a and b end up as 5.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 3 - LIVE PRECEDENCE DEMONSTRATION
    // =========================================================================

    /**
     * Demonstrates operator precedence with live computed values so the student
     * can see exactly how the Java compiler groups sub-expressions.
     *
     * <p>Two classic examples are shown:</p>
     * <ol>
     *   <li>{@code 2 + 3 * 4} — multiplicative binds before additive, giving 14.</li>
     *   <li>{@code (2 + 3) * 4} — parentheses override precedence, giving 20.</li>
     * </ol>
     */
    private static void demonstratePrecedenceLive() {
        printSection("CONCEPT 3 - LIVE PRECEDENCE DEMONSTRATION");

        // -----------------------------------------------------------------------
        // EXAMPLE A: 2 + 3 * 4
        //
        // Precedence table says: * (level 13) > + (level 12)
        // So the compiler sees: 2 + (3 * 4)
        //                       2 + 12
        //                       14
        //
        // A common beginner mistake is to read left-to-right and compute:
        //   (2 + 3) * 4 = 5 * 4 = 20  <-- WRONG without parentheses
        // -----------------------------------------------------------------------
        int exprA = 2 + 3 * 4; // Java evaluates 3*4 first because * has higher precedence than +
        System.out.println("  EXAMPLE A: 2 + 3 * 4");
        System.out.println(SUB_SEP);
        System.out.println("  Precedence rule: * (level 13) is higher than + (level 12).");
        System.out.println("  The compiler groups it as: 2 + (3 * 4)");
        System.out.println("  Step 1: 3 * 4 = 12");
        System.out.println("  Step 2: 2 + 12 = 14");
        System.out.printf("  RESULT: 2 + 3 * 4  ==  %d   (NOT 20)%n", exprA);
        System.out.println();

        // -----------------------------------------------------------------------
        // EXAMPLE B: (2 + 3) * 4
        //
        // Parentheses have the highest possible precedence — they always win.
        // The compiler must evaluate the parenthesised sub-expression first.
        //   (2 + 3) * 4
        //   5       * 4
        //   20
        // -----------------------------------------------------------------------
        int exprB = (2 + 3) * 4; // parentheses force addition to happen first
        System.out.println("  EXAMPLE B: (2 + 3) * 4");
        System.out.println(SUB_SEP);
        System.out.println("  Parentheses override all precedence rules.");
        System.out.println("  The compiler must evaluate (2 + 3) before multiplying.");
        System.out.println("  Step 1: (2 + 3) = 5");
        System.out.println("  Step 2: 5 * 4 = 20");
        System.out.printf("  RESULT: (2 + 3) * 4  ==  %d%n", exprB);
        System.out.println();

        // -----------------------------------------------------------------------
        // EXAMPLE C: Mixed relational and arithmetic
        //
        // 10 + 2 > 3 * 4 - 1
        //
        // Step-by-step by precedence:
        //   Level 13 (multiplicative): 3 * 4 = 12
        //   Level 12 (additive):       10 + 2 = 12,  12 - 1 = 11
        //   Level 10 (relational):     12 > 11 = true
        // -----------------------------------------------------------------------
        boolean exprC = 10 + 2 > 3 * 4 - 1;
        System.out.println("  EXAMPLE C: 10 + 2 > 3 * 4 - 1");
        System.out.println(SUB_SEP);
        System.out.println("  Operators present: +  >  *  -");
        System.out.println("  Precedence order:  * (13) > + and - (12) > > (10)");
        System.out.println("  Step 1 (level 13): 3 * 4          = 12");
        System.out.println("  Step 2 (level 12): 10 + 2         = 12");
        System.out.println("  Step 3 (level 12): 12 - 1         = 11");
        System.out.println("  Step 4 (level 10): 12 > 11        = true");
        System.out.printf("  RESULT: 10 + 2 > 3 * 4 - 1  ==  %b%n", exprC);
        System.out.println();

        // -----------------------------------------------------------------------
        // EXAMPLE D: Chained assignment (right-to-left associativity)
        //
        // a = b = 5
        // Because assignment is right-to-left: a = (b = 5)
        //   First: b = 5  (b becomes 5, expression value is 5)
        //   Then:  a = 5  (a becomes 5)
        // -----------------------------------------------------------------------
        int a, b;
        a = b = 5; // right-to-left: b is assigned 5 first, then a is assigned the result (5)
        System.out.println("  EXAMPLE D: a = b = 5  (right-to-left associativity of assignment)");
        System.out.println(SUB_SEP);
        System.out.println("  Assignment (=) is right-to-left associative.");
        System.out.println("  Parsed as: a = (b = 5)");
        System.out.println("  Step 1: b = 5  =>  b is now 5, expression value is 5");
        System.out.println("  Step 2: a = 5  =>  a is now 5");
        System.out.printf("  RESULT: a=%d, b=%d%n", a, b);
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 4 - SHORT-CIRCUIT EVALUATION
    // =========================================================================

    /**
     * Demonstrates short-circuit evaluation for {@code &&} and {@code ||}.
     *
     * <p>The helper methods {@link #checkLeft(String)} and {@link #checkRight(String)}
     * each print a message when called, creating a visible side effect. By watching
     * which messages appear, the student can see exactly which operands were
     * evaluated and which were skipped.</p>
     *
     * <p>Short-circuit rules:</p>
     * <ul>
     *   <li>{@code false && anything} — right side is NEVER evaluated.</li>
     *   <li>{@code true  || anything} — right side is NEVER evaluated.</li>
     * </ul>
     */
    private static void demonstrateShortCircuit() {
        printSection("CONCEPT 4 - SHORT-CIRCUIT EVALUATION (&& and ||)");

        System.out.println("  The helper methods checkLeft() and checkRight() PRINT when called.");
        System.out.println("  If a method's message does NOT appear, it was never evaluated.");
        System.out.println("  This makes the short-circuit behaviour directly observable.\n");

        // -----------------------------------------------------------------------
        // CASE 1: false && anything
        //
        // && needs BOTH sides to be true to return true.
        // If the LEFT side is already false, the result is guaranteed to be false
        // regardless of the right side. Java skips the right side entirely.
        // -----------------------------------------------------------------------
        System.out.println("  CASE 1: false && checkRight(\"B\")");
        System.out.println(SUB_SEP);
        System.out.println("  Left operand is false. && cannot possibly be true.");
        System.out.println("  Java will NOT evaluate the right operand.");
        System.out.println("  Watch: only the left side should print below --->");
        System.out.println();

        // checkLeft returns false; checkRight should never be called
        boolean result1 = checkLeft("A [returns false]") && checkRight("B [should NOT appear]");
        System.out.printf("%n  Result: %b%n", result1);
        System.out.println("  Notice: checkRight was NEVER called — 'B' did not appear above.");
        System.out.println();

        // -----------------------------------------------------------------------
        // CASE 2: true && anything
        //
        // If the left side is true, && MUST evaluate the right side to determine
        // the final result. Both sides are evaluated.
        // -----------------------------------------------------------------------
        System.out.println("  CASE 2: true && checkRight(\"D\")");
        System.out.println(SUB_SEP);
        System.out.println("  Left operand is true. && must check the right side too.");
        System.out.println("  Watch: BOTH sides should print below --->");
        System.out.println();

        boolean result2 = checkLeft("C [returns true]") && checkRight("D [SHOULD appear]");
        System.out.printf("%n  Result: %b%n", result2);
        System.out.println("  Notice: checkRight WAS called — 'D' appeared above.");
        System.out.println();

        // -----------------------------------------------------------------------
        // CASE 3: true || anything
        //
        // || needs only ONE side to be true to return true.
        // If the LEFT side is already true, the result is guaranteed to be true.
        // Java skips the right side entirely.
        // -----------------------------------------------------------------------
        System.out.println("  CASE 3: true || checkRight(\"F\")");
        System.out.println(SUB_SEP);
        System.out.println("  Left operand is true. || is already satisfied.");
        System.out.println("  Java will NOT evaluate the right operand.");
        System.out.println("  Watch: only the left side should print below --->");
        System.out.println();

        boolean result3 = checkLeft("E [returns true]") || checkRight("F [should NOT appear]");
        System.out.printf("%n  Result: %b%n", result3);
        System.out.println("  Notice: checkRight was NEVER called — 'F' did not appear above.");
        System.out.println();

        // -----------------------------------------------------------------------
        // CASE 4: false || anything
        //
        // If the left side is false, || MUST evaluate the right side because the
        // result depends entirely on the right operand.
        // -----------------------------------------------------------------------
        System.out.println("  CASE 4: false || checkRight(\"H\")");
        System.out.println(SUB_SEP);
        System.out.println("  Left operand is false. || must check the right side too.");
        System.out.println("  Watch: BOTH sides should print below --->");
        System.out.println();

        boolean result4 = checkLeft("G [returns false]") || checkRight("H [SHOULD appear]");
        System.out.printf("%n  Result: %b%n", result4);
        System.out.println("  Notice: checkRight WAS called — 'H' appeared above.");
        System.out.println();

        // -----------------------------------------------------------------------
        // PRACTICAL USE CASE: null-safe guard
        //
        // Short-circuit makes this pattern safe:
        //   obj != null && obj.length() > 0
        //
        // If obj is null, the left side (obj != null) is false, so && short-circuits
        // and obj.length() is NEVER called — no NullPointerException.
        // -----------------------------------------------------------------------
        System.out.println("  PRACTICAL PATTERN: null-safe guard using &&");
        System.out.println(SUB_SEP);
        String text = null;
        // Without short-circuit, obj.length() would throw NullPointerException.
        // With &&, the right side is skipped when text is null.
        boolean isSafe = (text != null) && (text.length() > 0);
        System.out.println("  String text = null;");
        System.out.println("  boolean isSafe = (text != null) && (text.length() > 0);");
        System.out.printf("  Result: %b  (no NullPointerException because && short-circuited)%n", isSafe);
        System.out.println();
    }

    /**
     * Helper for the short-circuit demonstration.
     *
     * <p>Prints a message to prove it was called, then returns {@code false}.
     * The printed side effect is the observable evidence of evaluation.</p>
     *
     * @param label a descriptive label printed to stdout when this method executes
     * @return always {@code false}, so it can act as a falsy left operand in demos
     */
    private static boolean checkLeft(String label) {
        // This print is the SIDE EFFECT we use to detect whether this method ran.
        System.out.println("    [checkLeft  called] label: " + label);
        // Return value alternates based on the label content for demo purposes.
        // Labels containing "true" return true; all others return false.
        return label.contains("true");
    }

    /**
     * Helper for the short-circuit demonstration.
     *
     * <p>Prints a message to prove it was called, then returns {@code true}.
     * If this method's message does NOT appear in the output, it was short-circuited.</p>
     *
     * @param label a descriptive label printed to stdout when this method executes
     * @return always {@code true}, so it can act as a truthy right operand in demos
     */
    private static boolean checkRight(String label) {
        // If this line prints, the operator did NOT short-circuit.
        // If this line is absent, the operator DID short-circuit.
        System.out.println("    [checkRight called] label: " + label);
        return true;
    }

    // =========================================================================
    // CONCEPT 5 - INTEGER DIVISION TRUNCATION
    // =========================================================================

    /**
     * Demonstrates that integer division in Java truncates (discards) the
     * fractional part rather than rounding it.
     *
     * <p>Truncation is toward zero for both positive and negative results:</p>
     * <ul>
     *   <li>{@code  7 / 2 ==  3} (mathematical result 3.5, truncated to 3)</li>
     *   <li>{@code -7 / 2 == -3} (mathematical result -3.5, truncated toward zero to -3)</li>
     * </ul>
     *
     * <p>To get a floating-point result, at least one operand must be a
     * {@code double} or {@code float}.</p>
     */
    private static void demonstrateIntegerDivision() {
        printSection("CONCEPT 5 - INTEGER DIVISION TRUNCATION");

        System.out.println("  When BOTH operands of / are integers, Java performs INTEGER division.");
        System.out.println("  The fractional part is DISCARDED (truncated toward zero), not rounded.\n");

        // -----------------------------------------------------------------------
        // Basic truncation: 7 / 2
        // Mathematical result: 3.5
        // Integer result:      3  (the .5 is simply dropped)
        // -----------------------------------------------------------------------
        int intResult = 7 / 2; // both operands are int -> integer division
        System.out.println("  EXAMPLE A: 7 / 2");
        System.out.println(SUB_SEP);
        System.out.println("  Mathematical result: 3.5");
        System.out.println("  Integer division:    the .5 fractional part is discarded");
        System.out.printf("  int result:          7 / 2  ==  %d   (NOT 3.5, NOT 4)%n", intResult);
        System.out.println();

        // -----------------------------------------------------------------------
        // Negative truncation: -7 / 2
        // Mathematical result: -3.5
        // Integer result:      -3  (truncated TOWARD ZERO, not toward negative infinity)
        // This surprises many beginners who expect -4 (floor division).
        // -----------------------------------------------------------------------
        int negResult = -7 / 2; // truncation is toward zero, so -3.5 becomes -3
        System.out.println("  EXAMPLE B: -7 / 2  (negative truncation)");
        System.out.println(SUB_SEP);
        System.out.println("  Mathematical result: -3.5");
        System.out.println("  Java truncates TOWARD ZERO (not toward negative infinity).");
        System.out.println("  -3.5 truncated toward zero  =>  -3  (not -4)");
        System.out.printf("  int result:          -7 / 2  ==  %d%n", negResult);
        System.out.println();

        // -----------------------------------------------------------------------
        // Fix: promote one operand to double to get a real result
        // Casting one operand to double forces floating-point division.
        // -----------------------------------------------------------------------
        double doubleResult = (double) 7 / 2; // cast makes left operand a double; right is promoted
        System.out.println("  EXAMPLE C: (double) 7 / 2  (floating-point division)");
        System.out.println(SUB_SEP);
        System.out.println("  Casting one operand to double forces floating-point division.");
        System.out.println("  The other operand is automatically promoted to double.");
        System.out.printf("  double result:       (double) 7 / 2  ==  %.1f%n", doubleResult);
        System.out.println();

        // -----------------------------------------------------------------------
        // Modulo operator: the remainder after integer division
        // 7 % 2 = 1  because 7 = 2*3 + 1
        // -----------------------------------------------------------------------
        int remainder = 7 % 2; // % gives the remainder, not the quotient
        System.out.println("  BONUS - MODULO OPERATOR (%)");
        System.out.println(SUB_SEP);
        System.out.println("  % returns the REMAINDER after integer division.");
        System.out.println("  7 = (2 * 3) + 1   =>   7 % 2 = 1");
        System.out.printf("  7 %% 2  ==  %d%n", remainder);
        System.out.printf("  10 %% 3 ==  %d   (10 = 3*3 + 1)%n", 10 % 3);
        System.out.printf("  9 %% 3  ==  %d   (9 = 3*3 + 0, divides evenly)%n", 9 % 3);
        System.out.println("  Common use: n % 2 == 0 checks if n is even.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 6 - INTEGER OVERFLOW
    // =========================================================================

    /**
     * Demonstrates integer overflow: what happens when arithmetic exceeds the
     * range of the {@code int} type.
     *
     * <p>Java's {@code int} is a 32-bit signed two's-complement integer:</p>
     * <ul>
     *   <li>Maximum value: {@link Integer#MAX_VALUE} = 2,147,483,647 (2^31 - 1)</li>
     *   <li>Minimum value: {@link Integer#MIN_VALUE} = -2,147,483,648 (-2^31)</li>
     * </ul>
     *
     * <p>Adding 1 to {@code MAX_VALUE} does not throw an exception. The 32-bit
     * pattern wraps around silently, producing {@code MIN_VALUE}. This is called
     * <em>overflow</em> and is a common source of subtle bugs.</p>
     *
     * <p>To avoid overflow, use {@code long} (64-bit) or
     * {@link Math#addExact(int, int)} which throws {@link ArithmeticException}
     * on overflow.</p>
     */
    private static void demonstrateIntegerOverflow() {
        printSection("CONCEPT 6 - INTEGER OVERFLOW");

        System.out.println("  Java's int is a 32-bit signed two's-complement integer.");
        System.out.printf("  Range: %,d  to  %,d%n", Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.println("  That is exactly 2^32 distinct values (4,294,967,296 total).\n");

        // -----------------------------------------------------------------------
        // Show MAX_VALUE in binary to make the wrap-around intuitive
        // MAX_VALUE in binary: 0111 1111 1111 1111 1111 1111 1111 1111
        // Adding 1 flips all bits:  1000 0000 0000 0000 0000 0000 0000 0000
        // That bit pattern IS MIN_VALUE in two's-complement.
        // -----------------------------------------------------------------------
        System.out.println("  BIT-LEVEL EXPLANATION");
        System.out.println(SUB_SEP);
        System.out.printf("  MAX_VALUE in binary: %s%n",
                formatBinary(Integer.MAX_VALUE));
        System.out.printf("  MAX_VALUE + 1 binary: %s%n",
                formatBinary(Integer.MAX_VALUE + 1));
        System.out.println("  The leading bit is the SIGN bit (0=positive, 1=negative).");
        System.out.println("  Adding 1 to all-ones flips the sign bit -> the value wraps to MIN_VALUE.");
        System.out.println();

        // -----------------------------------------------------------------------
        // Live overflow demonstration
        // -----------------------------------------------------------------------
        int max     = Integer.MAX_VALUE;
        int wrapped = max + 1; // overflow: no exception, silently wraps to MIN_VALUE

        System.out.println("  LIVE OVERFLOW DEMO");
        System.out.println(SUB_SEP);
        System.out.printf("  int max     = Integer.MAX_VALUE  =>  %,d%n", max);
        System.out.printf("  int wrapped = max + 1            =>  %,d%n", wrapped);
        System.out.printf("  Integer.MIN_VALUE                =>  %,d%n", Integer.MIN_VALUE);
        System.out.printf("  wrapped == Integer.MIN_VALUE     =>  %b%n", wrapped == Integer.MIN_VALUE);
        System.out.println();
        System.out.println("  No exception was thrown. Java silently wrapped around.");
        System.out.println("  This is a SILENT BUG — the program keeps running with a wrong value.");
        System.out.println();

        // -----------------------------------------------------------------------
        // Underflow: MIN_VALUE - 1 wraps to MAX_VALUE
        // -----------------------------------------------------------------------
        int min       = Integer.MIN_VALUE;
        int underflow = min - 1; // underflow: wraps to MAX_VALUE

        System.out.println("  UNDERFLOW (the opposite direction)");
        System.out.println(SUB_SEP);
        System.out.printf("  int min       = Integer.MIN_VALUE  =>  %,d%n", min);
        System.out.printf("  int underflow = min - 1            =>  %,d%n", underflow);
        System.out.printf("  underflow == Integer.MAX_VALUE     =>  %b%n", underflow == Integer.MAX_VALUE);
        System.out.println();

        // -----------------------------------------------------------------------
        // Solution 1: use long (64-bit) — much larger range
        // -----------------------------------------------------------------------
        long maxLong     = Long.MAX_VALUE;
        long wrappedLong = maxLong + 1L; // long also overflows, but at a much larger value

        System.out.println("  SOLUTION 1: Use long (64-bit, range up to ~9.2 * 10^18)");
        System.out.println(SUB_SEP);
        System.out.printf("  Long.MAX_VALUE          =>  %,d%n", maxLong);
        System.out.printf("  Long.MAX_VALUE + 1L     =>  %,d  (long also wraps, but much later)%n",
                wrappedLong);
        System.out.println();

        // -----------------------------------------------------------------------
        // Solution 2: Math.addExact — throws ArithmeticException on overflow
        // This is the safe option when you need to detect overflow at runtime.
        // -----------------------------------------------------------------------
        System.out.println("  SOLUTION 2: Math.addExact() — throws ArithmeticException on overflow");
        System.out.println(SUB_SEP);
        System.out.println("  Math.addExact(Integer.MAX_VALUE, 1) will throw ArithmeticException.");
        try {
            int safe = Math.addExact(Integer.MAX_VALUE, 1); // throws if overflow occurs
            System.out.println("  Result: " + safe); // this line will NOT be reached
        } catch (ArithmeticException e) {
            // The exception message is "integer overflow"
            System.out.println("  Caught ArithmeticException: " + e.getMessage());
            System.out.println("  Math.addExact detected the overflow and threw instead of wrapping.");
        }
        System.out.println();
    }

    /**
     * Formats an {@code int} as a 32-character binary string with spaces every
     * 4 bits for readability (e.g., {@code "0111 1111 ... 1111"}).
     *
     * @param value the integer to format
     * @return a 32-bit binary string with nibble separators
     */
    private static String formatBinary(int value) {
        // Integer.toBinaryString does not pad to 32 bits, so we do it manually.
        String raw = String.format("%32s", Integer.toBinaryString(value)).replace(' ', '0');
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 32; i++) {
            if (i > 0 && i % 4 == 0) sb.append(' ');
            sb.append(raw.charAt(i));
        }
        return sb.toString();
    }

    // =========================================================================
    // CONCEPT 7 - PRE vs POST INCREMENT
    // =========================================================================

    /**
     * Demonstrates the difference between pre-increment ({@code ++i}) and
     * post-increment ({@code i++}).
     *
     * <p>Both operators add 1 to the variable. The difference is the value
     * the expression itself evaluates to:</p>
     * <ul>
     *   <li>{@code ++i} — increments first, then the expression's value is the
     *       <em>new</em> (incremented) value.</li>
     *   <li>{@code i++} — the expression's value is the <em>original</em> value,
     *       then the variable is incremented.</li>
     * </ul>
     *
     * <p>The distinction only matters when the expression's value is used (e.g.,
     * in an assignment or as a method argument). As a standalone statement,
     * {@code i++;} and {@code ++i;} are identical in effect.</p>
     */
    private static void demonstratePreVsPostIncrement() {
        printSection("CONCEPT 7 - PRE vs POST INCREMENT (++i vs i++)");

        System.out.println("  Both ++i and i++ add 1 to the variable.");
        System.out.println("  The difference: WHEN the new value is made available to the expression.\n");

        // -----------------------------------------------------------------------
        // POST-INCREMENT: i++
        //
        // The JVM internally:
        //   1. Reads the current value of i (e.g., 5)
        //   2. Returns that original value as the result of the expression
        //   3. Increments i by 1 (i becomes 6)
        //
        // So: int captured = i++;
        //   captured gets the OLD value (5), i becomes 6.
        // -----------------------------------------------------------------------
        System.out.println("  POST-INCREMENT: i++");
        System.out.println(SUB_SEP);
        System.out.println("  Sequence: READ original value -> RETURN it -> INCREMENT i");
        System.out.println();

        int i = 5;
        System.out.printf("  Before:   i = %d%n", i);

        // The expression i++ evaluates to 5 (the original value),
        // and THEN i is incremented to 6.
        int capturedPost = i++; // capturedPost = 5, i becomes 6

        System.out.printf("  int capturedPost = i++;%n");
        System.out.printf("  capturedPost = %d   (the ORIGINAL value of i before increment)%n", capturedPost);
        System.out.printf("  i after i++  = %d   (i was incremented AFTER the value was captured)%n", i);
        System.out.println();

        // -----------------------------------------------------------------------
        // PRE-INCREMENT: ++i
        //
        // The JVM internally:
        //   1. Increments i by 1 (i becomes 7)
        //   2. Returns the NEW value as the result of the expression
        //
        // So: int captured = ++i;
        //   i becomes 7, captured gets the NEW value (7).
        // -----------------------------------------------------------------------
        System.out.println("  PRE-INCREMENT: ++i");
        System.out.println(SUB_SEP);
        System.out.println("  Sequence: INCREMENT i -> RETURN the new value");
        System.out.println();

        // i is currently 6 from the post-increment above
        System.out.printf("  Before:   i = %d%n", i);

        // The expression ++i increments i to 7 first,
        // then evaluates to 7 (the new value).
        int capturedPre = ++i; // i becomes 7, capturedPre = 7

        System.out.printf("  int capturedPre = ++i;%n");
        System.out.printf("  capturedPre = %d   (the NEW value of i after increment)%n", capturedPre);
        System.out.printf("  i after ++i = %d   (same as capturedPre — increment happened first)%n", i);
        System.out.println();

        // -----------------------------------------------------------------------
        // Side-by-side comparison
        // -----------------------------------------------------------------------
        System.out.println("  SIDE-BY-SIDE COMPARISON");
        System.out.println(SUB_SEP);
        System.out.printf("  %-30s  %-30s%n", "POST-INCREMENT (i++)", "PRE-INCREMENT (++i)");
        System.out.printf("  %-30s  %-30s%n", "-".repeat(28), "-".repeat(28));

        int post = 10;
        int pre  = 10;

        // Capture the expression values
        int postVal = post++; // postVal = 10, post = 11
        int preVal  = ++pre;  // pre = 11, preVal = 11

        System.out.printf("  %-30s  %-30s%n",
                "int post = 10;", "int pre = 10;");
        System.out.printf("  %-30s  %-30s%n",
                "int postVal = post++;", "int preVal = ++pre;");
        System.out.printf("  %-30s  %-30s%n",
                "postVal = " + postVal + "  (original value)", "preVal  = " + preVal + "  (new value)");
        System.out.printf("  %-30s  %-30s%n",
                "post    = " + post + "  (incremented after)", "pre     = " + pre + "  (incremented before)");
        System.out.println();

        // -----------------------------------------------------------------------
        // Standalone statement: no difference
        // When used alone (not inside a larger expression), both are identical.
        // -----------------------------------------------------------------------
        System.out.println("  STANDALONE STATEMENT: no difference");
        System.out.println(SUB_SEP);
        System.out.println("  When ++ is used as a standalone statement (not inside an expression),");
        System.out.println("  the returned value is discarded, so pre and post are identical in effect.");
        System.out.println();

        int standalone = 10;
        System.out.printf("  standalone = %d%n", standalone);
        standalone++; // equivalent to: standalone = standalone + 1
        System.out.printf("  After standalone++;   standalone = %d%n", standalone);
        ++standalone; // equivalent to: standalone = standalone + 1
        System.out.printf("  After ++standalone;   standalone = %d%n", standalone);
        System.out.println("  Both incremented by 1. No observable difference as standalone statements.");
        System.out.println();

        // -----------------------------------------------------------------------
        // Decrement operators: same rules apply
        // -----------------------------------------------------------------------
        System.out.println("  DECREMENT OPERATORS (-- follows the same rules)");
        System.out.println(SUB_SEP);

        int d = 10;
        int postDec = d--;  // postDec = 10, d = 9
        System.out.printf("  d=10; int postDec = d--;   postDec=%d, d=%d%n", postDec, d);

        int e = 10;
        int preDec = --e;   // e = 9, preDec = 9
        System.out.printf("  e=10; int preDec  = --e;   preDec=%d,  e=%d%n", preDec, e);
        System.out.println();
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
     *
     * <p>Centralising formatting logic here means changing the visual style
     * requires editing only this one method — the DRY principle (Don't Repeat
     * Yourself). Every concept method calls this instead of duplicating the
     * separator logic.</p>
     *
     * @param title the section title to display inside the header
     */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        // Centre the title within the separator width
        int padding = (SEPARATOR.length() - title.length() - 2) / 2;
        String pad = " ".repeat(Math.max(0, padding));
        System.out.println(pad + " " + title);
        System.out.println(SEPARATOR);
    }
}
