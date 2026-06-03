package module02_operators;

/**
 * Comprehensive, runnable demonstration of every Java operator category.
 *
 * <p>Each operator group is isolated in its own private static method so the
 * examples remain easy to navigate and extend.  Run the {@code main} method to
 * see all output in sequence.
 *
 * <p>Operator categories covered:
 * <ol>
 *   <li>Arithmetic   – {@link #showArithmeticOperators()}</li>
 *   <li>Unary        – {@link #showUnaryOperators()}</li>
 *   <li>Assignment   – {@link #showAssignmentOperators()}</li>
 *   <li>Relational   – {@link #showRelationalOperators()}</li>
 *   <li>Logical      – {@link #showLogicalOperators()}</li>
 *   <li>Bitwise      – {@link #showBitwiseOperators()}</li>
 *   <li>Ternary      – {@link #showTernaryOperator()}</li>
 *   <li>instanceof   – {@link #showInstanceofOperator()}</li>
 * </ol>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   Java 21
 */
public class Examples {

    // -------------------------------------------------------------------------
    // Entry point
    // -------------------------------------------------------------------------

    /**
     * Application entry point.  Calls every demonstration method in order.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        showArithmeticOperators();
        showUnaryOperators();
        showAssignmentOperators();
        showRelationalOperators();
        showLogicalOperators();
        showBitwiseOperators();
        showTernaryOperator();
        showInstanceofOperator();
    }

    // -------------------------------------------------------------------------
    // 1. Arithmetic Operators
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the five arithmetic operators: {@code +}, {@code -},
     * {@code *}, {@code /}, and {@code %}.
     *
     * <p>Key points illustrated:
     * <ul>
     *   <li><strong>Integer division</strong> truncates toward zero – the
     *       fractional part is discarded entirely.</li>
     *   <li><strong>Floating-point division</strong> preserves the decimal
     *       result when at least one operand is a {@code double}.</li>
     *   <li><strong>Modulo</strong> ({@code %}) yields the remainder and is
     *       useful for even/odd checks and cyclic (clock) arithmetic.</li>
     * </ul>
     */
    private static void showArithmeticOperators() {
        printHeader("1. ARITHMETIC OPERATORS");

        int a = 17;
        int b = 5;

        System.out.println("  Operands  : a = " + a + ", b = " + b);
        System.out.println();

        // Basic operations on integers
        System.out.println("  a + b  = " + (a + b));
        System.out.println("  a - b  = " + (a - b));
        System.out.println("  a * b  = " + (a * b));

        // Integer division vs floating-point division
        System.out.println();
        System.out.println("  --- Division ---");
        System.out.println("  a / b  = " + (a / b)
                + "   <-- integer division: fractional part is TRUNCATED");

        double aDouble = a;                          // promote to double
        System.out.println("  (double) a / b = " + (aDouble / b)
                + "  <-- floating-point division: decimal preserved");

        // Modulo – remainder
        System.out.println();
        System.out.println("  --- Modulo (%) ---");
        System.out.println("  a % b  = " + (a % b) + "  (remainder of 17 / 5)");

        // Even / odd check
        for (int n : new int[]{0, 1, 6, 7, 100, 99}) {
            System.out.printf("  %3d %% 2 = %d  --> %s%n",
                    n, n % 2, (n % 2 == 0) ? "even" : "odd");
        }

        // Clock (cyclic) arithmetic – hours wrap around 12
        System.out.println();
        System.out.println("  --- Clock arithmetic (mod 12) ---");
        int currentHour = 10;
        for (int hoursToAdd = 0; hoursToAdd <= 5; hoursToAdd++) {
            int newHour = (currentHour + hoursToAdd) % 12;
            if (newHour == 0) newHour = 12;          // 0 o'clock -> 12
            System.out.printf("  %2d + %d hours = %2d o'clock%n",
                    currentHour, hoursToAdd, newHour);
        }

        // Double arithmetic
        System.out.println();
        System.out.println("  --- Double arithmetic ---");
        double x = 9.5;
        double y = 2.3;
        System.out.printf("  x = %.1f, y = %.1f%n", x, y);
        System.out.printf("  x + y = %.2f%n", x + y);
        System.out.printf("  x - y = %.2f%n", x - y);
        System.out.printf("  x * y = %.2f%n", x * y);
        System.out.printf("  x / y = %.4f%n", x / y);
        System.out.printf("  x %% y = %.4f%n", x % y);
    }

    // -------------------------------------------------------------------------
    // 2. Unary Operators
    // -------------------------------------------------------------------------

    /**
     * Demonstrates unary operators: {@code +}, {@code -}, {@code ++} (pre and
     * post), {@code --} (pre and post), and logical NOT ({@code !}).
     *
     * <p>The critical distinction between <em>pre</em> and <em>post</em>
     * increment/decrement is shown by printing the variable value both before
     * and after the expression is evaluated, making the side-effect timing
     * explicit.
     */
    private static void showUnaryOperators() {
        printHeader("2. UNARY OPERATORS");

        // Unary + and -
        int positive = 42;
        int negative = -positive;
        System.out.println("  positive        = " + positive);
        System.out.println("  -positive       = " + negative);
        System.out.println("  +negative       = " + (+negative) + "  (unary + does not change sign)");

        // Pre-increment: ++i  (increment FIRST, then use the value)
        System.out.println();
        System.out.println("  --- Pre-increment (++i) ---");
        int i = 5;
        System.out.println("  i before        = " + i);
        int preResult = ++i;                         // i becomes 6, then assigned
        System.out.println("  result of (++i) = " + preResult + "  (incremented value)");
        System.out.println("  i after         = " + i);

        // Post-increment: i++  (use the value FIRST, then increment)
        System.out.println();
        System.out.println("  --- Post-increment (i++) ---");
        i = 5;
        System.out.println("  i before        = " + i);
        int postResult = i++;                        // 5 assigned, then i becomes 6
        System.out.println("  result of (i++) = " + postResult + "  (original value returned)");
        System.out.println("  i after         = " + i);

        // Pre-decrement: --i
        System.out.println();
        System.out.println("  --- Pre-decrement (--i) ---");
        i = 5;
        System.out.println("  i before        = " + i);
        int preDecResult = --i;
        System.out.println("  result of (--i) = " + preDecResult + "  (decremented value)");
        System.out.println("  i after         = " + i);

        // Post-decrement: i--
        System.out.println();
        System.out.println("  --- Post-decrement (i--) ---");
        i = 5;
        System.out.println("  i before        = " + i);
        int postDecResult = i--;
        System.out.println("  result of (i--) = " + postDecResult + "  (original value returned)");
        System.out.println("  i after         = " + i);

        // Logical NOT
        System.out.println();
        System.out.println("  --- Logical NOT (!) ---");
        boolean flag = true;
        System.out.println("  flag   = " + flag);
        System.out.println("  !flag  = " + !flag);
        System.out.println("  !!flag = " + !!flag + "  (double negation restores original)");
    }

    // -------------------------------------------------------------------------
    // 3. Assignment Operators
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the simple assignment operator ({@code =}) and all compound
     * assignment operators: {@code +=}, {@code -=}, {@code *=}, {@code /=},
     * and {@code %=}.
     *
     * <p>Each compound assignment is shown alongside its longhand equivalent to
     * make the shorthand relationship explicit.
     */
    private static void showAssignmentOperators() {
        printHeader("3. ASSIGNMENT OPERATORS");

        int x = 20;
        System.out.println("  Initial value : x = " + x);
        System.out.println();

        // +=
        System.out.println("  x += 5   is shorthand for   x = x + 5");
        x += 5;
        System.out.println("  x = " + x);

        // -=
        System.out.println();
        System.out.println("  x -= 3   is shorthand for   x = x - 3");
        x -= 3;
        System.out.println("  x = " + x);

        // *=
        System.out.println();
        System.out.println("  x *= 2   is shorthand for   x = x * 2");
        x *= 2;
        System.out.println("  x = " + x);

        // /=
        System.out.println();
        System.out.println("  x /= 4   is shorthand for   x = x / 4");
        x /= 4;
        System.out.println("  x = " + x);

        // %=
        System.out.println();
        System.out.println("  x %= 3   is shorthand for   x = x % 3");
        x %= 3;
        System.out.println("  x = " + x);

        // Chained assignment
        System.out.println();
        System.out.println("  --- Chained assignment ---");
        int a, b, c;
        a = b = c = 100;                             // right-to-left evaluation
        System.out.println("  a = b = c = 100  -->  a=" + a + ", b=" + b + ", c=" + c);
    }

    // -------------------------------------------------------------------------
    // 4. Relational Operators
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the six relational (comparison) operators: {@code ==},
     * {@code !=}, {@code >}, {@code <}, {@code >=}, and {@code <=}.
     *
     * <p>All examples use primitive {@code int} values.  A note is included
     * explaining why {@code ==} must <em>not</em> be used to compare object
     * references (e.g., {@link String}) when value equality is intended.
     */
    private static void showRelationalOperators() {
        printHeader("4. RELATIONAL OPERATORS");

        int a = 10;
        int b = 20;
        int c = 10;

        System.out.printf("  a = %d,  b = %d,  c = %d%n%n", a, b, c);

        System.out.printf("  a == c  : %b  (same value)%n",        a == c);
        System.out.printf("  a == b  : %b  (different values)%n",  a == b);
        System.out.printf("  a != b  : %b%n",                       a != b);
        System.out.printf("  a != c  : %b%n",                       a != c);
        System.out.printf("  a >  b  : %b%n",                       a > b);
        System.out.printf("  b >  a  : %b%n",                       b > a);
        System.out.printf("  a <  b  : %b%n",                       a < b);
        System.out.printf("  b <  a  : %b%n",                       b < a);
        System.out.printf("  a >= c  : %b  (equal, so true)%n",    a >= c);
        System.out.printf("  a >= b  : %b%n",                       a >= b);
        System.out.printf("  a <= c  : %b  (equal, so true)%n",    a <= c);
        System.out.printf("  b <= a  : %b%n",                       b <= a);

        // Object reference warning
        System.out.println();
        System.out.println("  --- WARNING: do NOT use == for object equality ---");
        String s1 = new String("hello");
        String s2 = new String("hello");
        System.out.println("  s1 = new String(\"hello\")");
        System.out.println("  s2 = new String(\"hello\")");
        System.out.println("  s1 == s2        : " + (s1 == s2)
                + "  <-- compares REFERENCES (memory addresses), not content!");
        System.out.println("  s1.equals(s2)   : " + s1.equals(s2)
                + "  <-- compares CONTENT (correct approach)");
    }

    // -------------------------------------------------------------------------
    // 5. Logical Operators
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the logical operators {@code &&} (AND), {@code ||} (OR),
     * and {@code !} (NOT) using printed truth tables.
     *
     * <p>Short-circuit evaluation is highlighted by calling
     * {@link #evaluate(String)} — a helper that prints a message when it is
     * actually invoked — and showing that:
     * <ul>
     *   <li>With {@code &&}, the right operand is <em>skipped</em> when the
     *       left operand is {@code false}.</li>
     *   <li>With {@code ||}, the right operand is <em>skipped</em> when the
     *       left operand is {@code true}.</li>
     * </ul>
     */
    private static void showLogicalOperators() {
        printHeader("5. LOGICAL OPERATORS");

        // Truth table – AND (&&)
        System.out.println("  --- AND (&&) truth table ---");
        System.out.println("  A       B       A && B");
        System.out.println("  ------  ------  ------");
        boolean[] values = {true, false};
        for (boolean a : values) {
            for (boolean b : values) {
                System.out.printf("  %-6b  %-6b  %b%n", a, b, a && b);
            }
        }

        // Truth table – OR (||)
        System.out.println();
        System.out.println("  --- OR (||) truth table ---");
        System.out.println("  A       B       A || B");
        System.out.println("  ------  ------  ------");
        for (boolean a : values) {
            for (boolean b : values) {
                System.out.printf("  %-6b  %-6b  %b%n", a, b, a || b);
            }
        }

        // Truth table – NOT (!)
        System.out.println();
        System.out.println("  --- NOT (!) truth table ---");
        System.out.println("  A       !A");
        System.out.println("  ------  ------");
        for (boolean a : values) {
            System.out.printf("  %-6b  %b%n", a, !a);
        }

        // Short-circuit: && skips right operand when left is false
        System.out.println();
        System.out.println("  --- Short-circuit with && ---");
        System.out.println("  Evaluating: false && evaluate(\"RIGHT\")");
        boolean result1 = false && evaluate("RIGHT");
        System.out.println("  Result: " + result1
                + "  (RIGHT was never evaluated -- short-circuit)");

        System.out.println();
        System.out.println("  Evaluating: true && evaluate(\"RIGHT\")");
        boolean result2 = true && evaluate("RIGHT");
        System.out.println("  Result: " + result2
                + "  (RIGHT WAS evaluated -- both sides needed)");

        // Short-circuit: || skips right operand when left is true
        System.out.println();
        System.out.println("  --- Short-circuit with || ---");
        System.out.println("  Evaluating: true || evaluate(\"RIGHT\")");
        boolean result3 = true || evaluate("RIGHT");
        System.out.println("  Result: " + result3
                + "  (RIGHT was never evaluated -- short-circuit)");

        System.out.println();
        System.out.println("  Evaluating: false || evaluate(\"RIGHT\")");
        boolean result4 = false || evaluate("RIGHT");
        System.out.println("  Result: " + result4
                + "  (RIGHT WAS evaluated -- both sides needed)");
    }

    /**
     * Helper used by {@link #showLogicalOperators()} to make short-circuit
     * evaluation visible.  Prints a message when called so the caller can
     * observe whether the expression was actually evaluated.
     *
     * @param label a descriptive label printed to standard output
     * @return {@code true} always, so it can be used in boolean expressions
     */
    private static boolean evaluate(String label) {
        System.out.println("    [evaluating " + label + "]");
        return true;
    }

    // -------------------------------------------------------------------------
    // 6. Bitwise Operators
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the bitwise and bit-shift operators: {@code &}, {@code |},
     * {@code ^}, {@code ~}, {@code <<}, {@code >>}, and {@code >>>}.
     *
     * <p>Binary representations are printed via
     * {@link Integer#toBinaryString(int)} so the bit-level effects are visible.
     * Practical patterns shown include:
     * <ul>
     *   <li>Left shift ({@code <<}) as a fast multiply-by-2.</li>
     *   <li>Signed right shift ({@code >>}) as a fast divide-by-2.</li>
     *   <li>XOR swap trick – swapping two integers without a temporary
     *       variable.</li>
     * </ul>
     */
    private static void showBitwiseOperators() {
        printHeader("6. BITWISE OPERATORS");

        int a = 0b1010_1100;   // 172
        int b = 0b0011_1010;   //  58

        System.out.printf("  a = %4d  binary: %s%n", a, padBinary(a, 8));
        System.out.printf("  b = %4d  binary: %s%n", b, padBinary(b, 8));
        System.out.println();

        // AND
        int andResult = a & b;
        System.out.printf("  a & b  = %4d  binary: %s  (bit is 1 only where BOTH are 1)%n",
                andResult, padBinary(andResult, 8));

        // OR
        int orResult = a | b;
        System.out.printf("  a | b  = %4d  binary: %s  (bit is 1 where EITHER is 1)%n",
                orResult, padBinary(orResult, 8));

        // XOR
        int xorResult = a ^ b;
        System.out.printf("  a ^ b  = %4d  binary: %s  (bit is 1 where they DIFFER)%n",
                xorResult, padBinary(xorResult, 8));

        // Bitwise NOT
        int notA = ~a;
        System.out.printf("  ~a     = %4d  binary: %s  (all bits flipped, two's complement)%n",
                notA, padBinary(notA, 8));

        // Left shift – multiply by 2
        System.out.println();
        System.out.println("  --- Left shift (<<) = multiply by 2 ---");
        int val = 3;
        for (int shift = 0; shift <= 4; shift++) {
            int shifted = val << shift;
            System.out.printf("  %2d << %d = %3d  (3 * 2^%d)%n", val, shift, shifted, shift);
        }

        // Signed right shift – divide by 2
        System.out.println();
        System.out.println("  --- Signed right shift (>>) = divide by 2 ---");
        int big = 96;
        for (int shift = 0; shift <= 4; shift++) {
            System.out.printf("  %2d >> %d = %3d%n", big, shift, big >> shift);
        }

        // Signed right shift preserves sign bit (negative numbers)
        System.out.println();
        System.out.println("  --- >> preserves sign bit ---");
        int neg = -96;
        System.out.printf("  %4d >> 1 = %4d  (still negative)%n", neg, neg >> 1);
        System.out.printf("  %4d >>> 1 = %d  (>>> fills with 0, result is positive)%n",
                neg, neg >>> 1);

        // XOR swap trick
        System.out.println();
        System.out.println("  --- XOR swap trick (no temp variable) ---");
        int x = 42;
        int y = 99;
        System.out.println("  Before: x = " + x + ", y = " + y);
        x = x ^ y;
        y = x ^ y;
        x = x ^ y;
        System.out.println("  After : x = " + x + ", y = " + y + "  (swapped!)");
    }

    /**
     * Formats an integer as a zero-padded binary string of the given width.
     *
     * @param value the integer to format
     * @param width the minimum number of binary digits (zero-padded on the left)
     * @return a binary string representation padded to {@code width} characters
     */
    private static String padBinary(int value, int width) {
        // For negative values, show the last 'width' bits to keep output readable
        String raw = value < 0
                ? Integer.toBinaryString(value).substring(Integer.toBinaryString(value).length() - width)
                : Integer.toBinaryString(value);
        return String.format("%" + width + "s", raw).replace(' ', '0');
    }

    // -------------------------------------------------------------------------
    // 7. Ternary Operator
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the ternary (conditional) operator
     * {@code condition ? valueIfTrue : valueIfFalse}.
     *
     * <p>The ternary operator is a compact inline alternative to an
     * {@code if-else} statement.  A nested ternary example is also shown,
     * along with a readability warning — deeply nested ternaries should be
     * replaced with {@code if-else} chains or switch expressions.
     */
    private static void showTernaryOperator() {
        printHeader("7. TERNARY OPERATOR");

        // Basic usage
        int score = 73;
        String grade = (score >= 50) ? "PASS" : "FAIL";
        System.out.println("  score = " + score);
        System.out.println("  (score >= 50) ? \"PASS\" : \"FAIL\"  -->  " + grade);

        // Equivalent if-else for comparison
        System.out.println();
        System.out.println("  Equivalent if-else:");
        System.out.println("    if (score >= 50) { grade = \"PASS\"; }");
        System.out.println("    else             { grade = \"FAIL\"; }");

        // Ternary in an expression context
        System.out.println();
        int a = 15, b = 28;
        int max = (a > b) ? a : b;
        System.out.println("  a = " + a + ", b = " + b);
        System.out.println("  max = (a > b) ? a : b  -->  " + max);

        // Ternary with method call
        System.out.println();
        int number = -7;
        System.out.println("  number = " + number);
        System.out.println("  Math.abs equivalent: (number < 0) ? -number : number  -->  "
                + ((number < 0) ? -number : number));

        // Nested ternary – letter grade
        System.out.println();
        System.out.println("  --- Nested ternary (use sparingly) ---");
        System.out.println("  NOTE: nested ternaries hurt readability; prefer if-else for 3+ branches.");
        int s = 85;
        // Formatted across multiple lines for readability in source, but it is one expression
        String letterGrade = (s >= 90) ? "A"
                           : (s >= 80) ? "B"
                           : (s >= 70) ? "C"
                           : (s >= 60) ? "D"
                           :             "F";
        System.out.println("  score = " + s + "  -->  letter grade = " + letterGrade);
    }

    // -------------------------------------------------------------------------
    // 8. instanceof Operator
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the {@code instanceof} operator in two forms:
     * <ol>
     *   <li><strong>Classic instanceof</strong> – tests the runtime type and
     *       requires an explicit cast before the object can be used as that
     *       type.</li>
     *   <li><strong>Pattern matching instanceof</strong> (Java 16+) – combines
     *       the type test and the cast into a single expression, binding the
     *       result to a new pattern variable and eliminating the redundant
     *       cast.</li>
     * </ol>
     */
    private static void showInstanceofOperator() {
        printHeader("8. INSTANCEOF OPERATOR");

        Object[] objects = {
            "Hello, Java 21",
            Integer.valueOf(42),
            Double.valueOf(3.14),
            new int[]{1, 2, 3},
            null
        };

        // Classic instanceof (pre-Java 16 style)
        System.out.println("  --- Classic instanceof (requires explicit cast) ---");
        for (Object obj : objects) {
            if (obj instanceof String) {
                String s = (String) obj;             // explicit cast needed
                System.out.println("  String  : \"" + s + "\"  length=" + s.length());
            } else if (obj instanceof Integer) {
                Integer n = (Integer) obj;
                System.out.println("  Integer : " + n + "  doubled=" + (n * 2));
            } else if (obj instanceof Double) {
                Double d = (Double) obj;
                System.out.printf("  Double  : %.2f  squared=%.2f%n", d, d * d);
            } else if (obj instanceof int[]) {
                int[] arr = (int[]) obj;
                System.out.println("  int[]   : length=" + arr.length);
            } else {
                System.out.println("  null    : instanceof always returns false for null");
            }
        }

        // Pattern matching instanceof (Java 16+)
        System.out.println();
        System.out.println("  --- Pattern matching instanceof (Java 16+, no cast needed) ---");
        for (Object obj : objects) {
            if (obj instanceof String s) {           // 's' is bound automatically
                System.out.println("  String  : \"" + s + "\"  length=" + s.length());
            } else if (obj instanceof Integer n) {   // 'n' is bound automatically
                System.out.println("  Integer : " + n + "  doubled=" + (n * 2));
            } else if (obj instanceof Double d) {    // 'd' is bound automatically
                System.out.printf("  Double  : %.2f  squared=%.2f%n", d, d * d);
            } else if (obj instanceof int[] arr) {   // 'arr' is bound automatically
                System.out.println("  int[]   : length=" + arr.length);
            } else {
                System.out.println("  null    : instanceof always returns false for null");
            }
        }

        // Demonstrate that instanceof returns false for null
        System.out.println();
        System.out.println("  --- null check ---");
        Object nullRef = null;
        System.out.println("  null instanceof Object  : " + (nullRef instanceof Object)
                + "  (always false, never throws NullPointerException)");

        // instanceof in a boolean expression
        System.out.println();
        System.out.println("  --- instanceof in a condition ---");
        Object value = "pattern matching is concise";
        if (value instanceof String s && s.length() > 10) {
            System.out.println("  Long string detected: \"" + s + "\"");
            System.out.println("  (pattern variable 's' is in scope for the entire && expression)");
        }
    }

    // -------------------------------------------------------------------------
    // Utility
    // -------------------------------------------------------------------------

    /**
     * Prints a formatted section header to standard output, making it easy to
     * locate each operator category in the console output.
     *
     * @param title the section title to display
     */
    private static void printHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(60));
        System.out.println("  " + title);
        System.out.println("=".repeat(60));
    }
}
