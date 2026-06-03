package module04_methods;

/**
 * Module 04 - Methods: Practical Examples
 *
 * <p>This class demonstrates the method concepts introduced in {@code Theory.java}
 * through concrete, runnable examples. Each section is self-contained and prints
 * labeled output so you can correlate the source code with what you see on the console.
 *
 * <p>Topics covered:
 * <ul>
 *   <li>Basic method definition and calling: {@code add}, {@code multiply}, {@code greet}</li>
 *   <li>Pass-by-value with a primitive ({@code int}) and with an object ({@link StringBuilder})</li>
 *   <li>Method overloading: {@code area(int)}, {@code area(int,int)}, {@code area(double)}</li>
 *   <li>Varargs: {@code sum(int...)} handling zero, one, two, and many arguments</li>
 *   <li>Return types: methods returning {@code int}, {@code String}, {@code boolean}, {@code void}</li>
 *   <li>Method chaining via {@link StringBuilder}</li>
 *   <li>Recursion preview: {@code factorial(int)} with a base case</li>
 * </ul>
 *
 * <p>Java version: 21 (LTS)
 *
 * @author  LearningApp - Module 04
 * @version 1.0
 * @since   2026-04-10
 */
public class Examples {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // -------------------------------------------------------------------------

    /** Separator line used to visually divide console sections. */
    private static final String SEPARATOR = "=".repeat(65);

    /** Sub-separator for nested points within a section. */
    private static final String SUB_SEP = "-".repeat(65);

    // -------------------------------------------------------------------------
    // ENTRY POINT
    // -------------------------------------------------------------------------

    /**
     * Runs every demonstration section in order and separates each with a
     * visual divider so the console output is easy to navigate.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        printSection("MODULE 04 - METHODS: EXAMPLES");
        System.out.println("  Source: src/main/java/module04_methods/Examples.java");

        showBasicMethods();
        showPassByValue();
        showOverloading();
        showVarargs();
        showReturnTypes();
        showMethodChaining();
        showRecursionPreview();

        printSection("END OF MODULE 04 - EXAMPLES");
        System.out.println("  Next: module04_methods.Challenge  ->  hands-on tasks");
        System.out.println();
    }

    // =========================================================================
    // SECTION 1 - BASIC METHODS
    // =========================================================================

    /**
     * Defines and calls three simple methods: {@link #add(int, int)},
     * {@link #multiply(int, int)}, and {@link #greet(String)}.
     *
     * <p>WHY start here? These three methods cover the two most common patterns:
     * methods that compute and return a value, and methods that produce output
     * (a side effect) and return void. Understanding both patterns is essential
     * before moving to more advanced topics.</p>
     */
    private static void showBasicMethods() {
        printSection("SECTION 1 - BASIC METHODS");

        System.out.println("  Three fundamental method patterns:\n");

        // --- add(int, int) ---
        // Takes two ints, returns their sum. The caller stores the result.
        System.out.println("  add(int a, int b) — returns int:");
        System.out.println(SUB_SEP);
        int sum1 = add(3, 4);
        int sum2 = add(100, 250);
        System.out.printf("  add(3, 4)     = %d%n", sum1);
        System.out.printf("  add(100, 250) = %d%n", sum2);
        System.out.println();

        // --- multiply(int, int) ---
        // Same structure as add but performs multiplication.
        // Showing two methods with the same shape reinforces the pattern.
        System.out.println("  multiply(int a, int b) — returns int:");
        System.out.println(SUB_SEP);
        int product1 = multiply(6, 7);
        int product2 = multiply(12, 12);
        System.out.printf("  multiply(6, 7)   = %d%n", product1);
        System.out.printf("  multiply(12, 12) = %d%n", product2);
        System.out.println();

        // --- greet(String) ---
        // Takes a name, prints a greeting, returns void.
        // Demonstrates that not every method needs to return a value.
        System.out.println("  greet(String name) — returns void (side effect: prints):");
        System.out.println(SUB_SEP);
        greet("Alice");
        greet("Bob");
        System.out.println();
    }

    /**
     * Returns the sum of two integers.
     *
     * @param a the first addend
     * @param b the second addend
     * @return {@code a + b}
     */
    private static int add(int a, int b) {
        // The result of the expression is handed back to the caller via 'return'.
        return a + b;
    }

    /**
     * Returns the product of two integers.
     *
     * @param a the first factor
     * @param b the second factor
     * @return {@code a * b}
     */
    private static int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Prints a personalised greeting to standard output.
     *
     * <p>This is a void method: its purpose is the side effect (printing),
     * not a computed return value.</p>
     *
     * @param name the name to include in the greeting
     */
    private static void greet(String name) {
        // No return statement needed; the method exits at the closing brace.
        System.out.println("  Hello, " + name + "! Welcome to the methods module.");
    }

    // =========================================================================
    // SECTION 2 - PASS-BY-VALUE
    // =========================================================================

    /**
     * Demonstrates Java's pass-by-value semantics with two concrete cases.
     *
     * <p>Case 1 — primitive ({@code int}): the method receives a copy of the
     * number. Changing the copy inside the method does NOT affect the caller's
     * variable. The caller's {@code x} remains unchanged after the call.</p>
     *
     * <p>Case 2 — object ({@link StringBuilder}): the method receives a copy of
     * the <em>reference</em> (memory address). Both the caller and the method
     * point to the same object on the heap, so appending to the object IS visible
     * to the caller after the call returns.</p>
     */
    private static void showPassByValue() {
        printSection("SECTION 2 - PASS-BY-VALUE");

        // -----------------------------------------------------------------------
        // CASE 1: Primitive — changing the parameter does NOT affect the caller
        // -----------------------------------------------------------------------
        System.out.println("  CASE 1: Primitive (int) — change inside method does NOT affect caller");
        System.out.println(SUB_SEP);

        int x = 10;
        System.out.printf("  Before call: x = %d%n", x);
        // tryDoubleIt receives a copy of 10; it changes its local copy to 20.
        // The caller's 'x' is never touched.
        tryDoubleIt(x);
        System.out.printf("  After  call: x = %d  <-- unchanged (the method only changed its copy)%n", x);
        System.out.println();

        // -----------------------------------------------------------------------
        // CASE 2: Object — mutating the object IS visible to the caller
        // -----------------------------------------------------------------------
        System.out.println("  CASE 2: Object (StringBuilder) — mutation IS visible to caller");
        System.out.println(SUB_SEP);

        StringBuilder message = new StringBuilder("Java");
        System.out.printf("  Before call: message = \"%s\"%n", message);
        // appendExclamation receives a copy of the reference.
        // Both 'message' and the method's local copy point to the SAME StringBuilder.
        appendExclamation(message);
        System.out.printf("  After  call: message = \"%s\"  <-- content changed (same object on heap)%n", message);
        System.out.println();

        System.out.println("  KEY INSIGHT:");
        System.out.println("    Java always passes by value.");
        System.out.println("    For primitives, the value IS the number.");
        System.out.println("    For objects, the value IS the reference (memory address).");
        System.out.println("    Mutating the object changes the shared heap data.");
        System.out.println("    Reassigning the reference only changes the local copy.");
        System.out.println();
    }

    /**
     * Attempts to double the value of a primitive parameter.
     *
     * <p>The parameter {@code n} is a local copy of the caller's value.
     * Multiplying {@code n} by 2 only changes the local copy — the caller's
     * variable is completely unaffected.</p>
     *
     * @param n a copy of the caller's int value
     */
    private static void tryDoubleIt(int n) {
        // n is a local copy. Changing it here has no effect outside this method.
        n = n * 2;
        System.out.printf("  Inside tryDoubleIt: n = %d  (local copy doubled)%n", n);
    }

    /**
     * Appends an exclamation mark to a {@link StringBuilder}.
     *
     * <p>Because the caller and this method share the same {@code StringBuilder}
     * object on the heap, the mutation is visible to the caller after this
     * method returns.</p>
     *
     * @param sb a copy of the reference pointing to the caller's StringBuilder
     */
    private static void appendExclamation(StringBuilder sb) {
        // sb is a copy of the reference, but it points to the SAME object.
        // Calling a mutating method on sb changes the shared object.
        sb.append("!");
        System.out.printf("  Inside appendExclamation: sb = \"%s\"  (same object mutated)%n", sb);
    }

    // =========================================================================
    // SECTION 3 - METHOD OVERLOADING
    // =========================================================================

    /**
     * Demonstrates method overloading with three versions of {@code area}.
     *
     * <p>The compiler performs <em>static dispatch</em>: it inspects the types of
     * the arguments at compile time and selects the matching overload. No runtime
     * check is needed — the decision is baked into the bytecode.</p>
     *
     * <p>This example also shows a practical benefit of overloading: callers use
     * one intuitive name ({@code area}) for all shape calculations instead of
     * remembering {@code squareArea}, {@code rectangleArea}, and {@code circleArea}.</p>
     */
    private static void showOverloading() {
        printSection("SECTION 3 - METHOD OVERLOADING");

        System.out.println("  Three overloaded 'area' methods — same name, different parameters:");
        System.out.println(SUB_SEP);
        System.out.printf("  %-35s -> %s%n", "area(int side)",      "square:    side * side");
        System.out.printf("  %-35s -> %s%n", "area(int w, int h)",  "rectangle: w * h");
        System.out.printf("  %-35s -> %s%n", "area(double radius)", "circle:    PI * r * r");
        System.out.println();

        System.out.println("  LIVE DEMO — compiler selects the correct overload:");
        System.out.println(SUB_SEP);

        // area(5): one int argument -> compiler picks area(int side)
        int squareArea = area(5);
        System.out.printf("  area(5)        -> area(int side)       = %d%n", squareArea);

        // area(4, 6): two int arguments -> compiler picks area(int w, int h)
        int rectArea = area(4, 6);
        System.out.printf("  area(4, 6)     -> area(int w, int h)   = %d%n", rectArea);

        // area(3.0): one double argument -> compiler picks area(double radius)
        double circleArea = area(3.0);
        System.out.printf("  area(3.0)      -> area(double radius)  = %.4f%n", circleArea);
        System.out.println();

        System.out.println("  The compiler chose the right version each time based on argument types.");
        System.out.println("  This is called STATIC DISPATCH — resolved at compile time, not runtime.");
        System.out.println();
    }

    /**
     * Computes the area of a square.
     *
     * <p>Overload 1 of 3 for {@code area}. Selected when a single {@code int} is passed.</p>
     *
     * @param side the side length of the square
     * @return {@code side * side}
     */
    private static int area(int side) {
        // A square's area is the side length squared.
        return side * side;
    }

    /**
     * Computes the area of a rectangle.
     *
     * <p>Overload 2 of 3 for {@code area}. Selected when two {@code int} values are passed.</p>
     *
     * @param w the width of the rectangle
     * @param h the height of the rectangle
     * @return {@code w * h}
     */
    private static int area(int w, int h) {
        return w * h;
    }

    /**
     * Computes the area of a circle.
     *
     * <p>Overload 3 of 3 for {@code area}. Selected when a single {@code double} is passed.</p>
     *
     * @param radius the radius of the circle
     * @return {@code Math.PI * radius * radius}
     */
    private static double area(double radius) {
        // Math.PI is a constant in java.lang.Math — no import needed.
        return Math.PI * radius * radius;
    }

    // =========================================================================
    // SECTION 4 - VARARGS
    // =========================================================================

    /**
     * Demonstrates the {@code sum(int... nums)} varargs method handling zero,
     * one, two, and many arguments.
     *
     * <p>Varargs are syntactic sugar: the compiler packs the arguments into an
     * {@code int[]} array and passes it to the method. Inside the method, the
     * parameter behaves exactly like a regular array — you can check its length,
     * iterate with for-each, or index into it directly.</p>
     */
    private static void showVarargs() {
        printSection("SECTION 4 - VARARGS");

        System.out.println("  sum(int... nums) — accepts any number of int arguments:");
        System.out.println(SUB_SEP);

        // Zero arguments: nums is an empty array (length 0); the loop never runs
        System.out.printf("  sum()              -> nums.length=0  -> %d%n", sum());

        // One argument: nums is a one-element array
        System.out.printf("  sum(5)             -> nums.length=1  -> %d%n", sum(5));

        // Two arguments: nums is a two-element array
        System.out.printf("  sum(3, 7)          -> nums.length=2  -> %d%n", sum(3, 7));

        // Many arguments: nums is a five-element array
        System.out.printf("  sum(1,2,3,4,5)     -> nums.length=5  -> %d%n", sum(1, 2, 3, 4, 5));

        // Ten arguments: shows the method scales to any count
        System.out.printf("  sum(1..10)         -> nums.length=10 -> %d%n",
                sum(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        System.out.println();

        System.out.println("  You can also pass an explicit array — the compiler accepts both:");
        int[] prebuilt = {100, 200, 300};
        System.out.printf("  int[] prebuilt = {100, 200, 300};%n");
        System.out.printf("  sum(prebuilt)      -> nums.length=3  -> %d%n", sum(prebuilt));
        System.out.println();
    }

    /**
     * Returns the sum of any number of integer arguments.
     *
     * <p>The {@code int... nums} parameter is an {@code int[]} array inside the
     * method body. Passing zero arguments results in an empty array and a return
     * value of {@code 0}.</p>
     *
     * @param nums zero or more integer values to sum
     * @return the total sum, or {@code 0} if no arguments are provided
     */
    private static int sum(int... nums) {
        int total = 0;
        // A for-each loop works on the varargs array exactly like a regular array.
        for (int n : nums) {
            total += n;
        }
        return total;
    }

    // =========================================================================
    // SECTION 5 - RETURN TYPES
    // =========================================================================

    /**
     * Demonstrates methods with four different return types: {@code int},
     * {@code String}, {@code boolean}, and {@code void}.
     *
     * <p>Choosing the right return type is part of good method design:</p>
     * <ul>
     *   <li>Return a value when the method computes something the caller needs.</li>
     *   <li>Return {@code boolean} for yes/no questions (predicate methods).</li>
     *   <li>Return {@code void} when the method's purpose is a side effect.</li>
     * </ul>
     */
    private static void showReturnTypes() {
        printSection("SECTION 5 - RETURN TYPES");

        System.out.println("  Methods can return any type — or void for side-effect-only methods.\n");

        // --- int ---
        System.out.println("  Returning int:");
        System.out.println(SUB_SEP);
        int doubled = doubleValue(21);
        System.out.printf("  doubleValue(21)          = %d%n", doubled);
        System.out.println();

        // --- String ---
        System.out.println("  Returning String:");
        System.out.println(SUB_SEP);
        String label = buildLabel("Module", 4);
        System.out.printf("  buildLabel(\"Module\", 4)  = \"%s\"%n", label);
        System.out.println();

        // --- boolean ---
        System.out.println("  Returning boolean (predicate method):");
        System.out.println(SUB_SEP);
        // Predicate methods conventionally start with 'is', 'has', 'can', 'should', etc.
        System.out.printf("  isEven(10)               = %b%n", isEven(10));
        System.out.printf("  isEven(7)                = %b%n", isEven(7));
        System.out.println();

        // --- void ---
        System.out.println("  Returning void (side-effect method):");
        System.out.println(SUB_SEP);
        // The method prints a banner; it does not return a value.
        printBanner("Methods Module");
        System.out.println();
    }

    /**
     * Returns double the given value.
     *
     * @param n the value to double
     * @return {@code n * 2}
     */
    private static int doubleValue(int n) {
        return n * 2;
    }

    /**
     * Builds a formatted label string from a prefix and a number.
     *
     * @param prefix the text prefix (e.g., "Module")
     * @param number the numeric suffix
     * @return a formatted label such as {@code "Module 04"}
     */
    private static String buildLabel(String prefix, int number) {
        // String.format produces a new String without printing it.
        // The caller decides what to do with the result.
        return String.format("%s %02d", prefix, number);
    }

    /**
     * Returns {@code true} if the given integer is even.
     *
     * <p>Predicate methods return a boolean and are conventionally named with
     * a verb prefix such as {@code is}, {@code has}, {@code can}, or {@code should}.</p>
     *
     * @param n the integer to test
     * @return {@code true} if {@code n % 2 == 0}, {@code false} otherwise
     */
    private static boolean isEven(int n) {
        // The modulo operator gives the remainder after division.
        // If the remainder when dividing by 2 is 0, the number is even.
        return n % 2 == 0;
    }

    /**
     * Prints a decorative banner containing the given title.
     *
     * <p>This is a void method: its sole purpose is the side effect of printing.
     * It does not compute or return any value.</p>
     *
     * @param title the text to display inside the banner
     */
    private static void printBanner(String title) {
        String border = "*".repeat(title.length() + 4);
        System.out.println("  " + border);
        System.out.println("  * " + title + " *");
        System.out.println("  " + border);
    }

    // =========================================================================
    // SECTION 6 - METHOD CHAINING
    // =========================================================================

    /**
     * Demonstrates method chaining using {@link StringBuilder}.
     *
     * <p>Method chaining works because each mutating method on {@code StringBuilder}
     * returns {@code this} — the same {@code StringBuilder} object. This allows
     * multiple method calls to be written as a single fluent expression without
     * storing intermediate results in temporary variables.</p>
     *
     * <p>This pattern is widely used in Java APIs: {@link StringBuilder},
     * {@link java.util.stream.Stream}, and many builder-pattern classes all
     * return {@code this} (or a new instance) to enable chaining.</p>
     */
    private static void showMethodChaining() {
        printSection("SECTION 6 - METHOD CHAINING");

        System.out.println("  Method chaining: each method returns 'this', enabling fluent calls.\n");

        // -----------------------------------------------------------------------
        // WITHOUT chaining — verbose, requires temporary variables
        // -----------------------------------------------------------------------
        System.out.println("  WITHOUT chaining (verbose):");
        System.out.println(SUB_SEP);
        StringBuilder sb1 = new StringBuilder();
        sb1.append("Hello");
        sb1.append(", ");
        sb1.append("World");
        sb1.append("!");
        sb1.insert(0, "[");
        sb1.append("]");
        System.out.println("  Result: " + sb1.toString());
        System.out.println();

        // -----------------------------------------------------------------------
        // WITH chaining — concise, reads like a sentence
        // Each append/insert returns the same StringBuilder, so the next call
        // is made on the same object without a new variable.
        // -----------------------------------------------------------------------
        System.out.println("  WITH chaining (fluent):");
        System.out.println(SUB_SEP);
        String result = new StringBuilder()
                .append("[")
                .append("Hello")
                .append(", ")
                .append("World")
                .append("!")
                .append("]")
                .toString(); // toString() converts the StringBuilder to a String
        System.out.println("  Result: " + result);
        System.out.println();

        // -----------------------------------------------------------------------
        // Practical example: building a CSV row
        // -----------------------------------------------------------------------
        System.out.println("  Practical example — building a CSV row:");
        System.out.println(SUB_SEP);
        String csv = new StringBuilder()
                .append("Alice")
                .append(",")
                .append(30)
                .append(",")
                .append("Engineer")
                .append(",")
                .append("true")
                .toString();
        System.out.println("  CSV row: " + csv);
        System.out.println();

        System.out.println("  WHY chaining?");
        System.out.println("    Reduces temporary variables, improves readability,");
        System.out.println("    and is the foundation of the Builder design pattern.");
        System.out.println();
    }

    // =========================================================================
    // SECTION 7 - RECURSION PREVIEW
    // =========================================================================

    /**
     * Provides a preview of recursion using the classic factorial example.
     *
     * <p>A recursive method calls itself. Every recursive solution requires:</p>
     * <ol>
     *   <li><b>Base case</b>: the condition that stops the recursion (here: {@code n <= 1}).</li>
     *   <li><b>Recursive case</b>: the method calls itself with a smaller input,
     *       moving toward the base case.</li>
     * </ol>
     *
     * <p><b>Note:</b> Module 05 covers recursion in depth — call stacks, stack overflow,
     * tail recursion, and when to prefer iteration. This section is intentionally brief.</p>
     */
    private static void showRecursionPreview() {
        printSection("SECTION 7 - RECURSION PREVIEW");

        System.out.println("  A recursive method calls itself with a smaller input.");
        System.out.println("  Every recursive method needs a BASE CASE to stop the recursion.\n");

        System.out.println("  factorial(int n):");
        System.out.println("    if (n <= 1) return 1;          // BASE CASE: stop here");
        System.out.println("    return n * factorial(n - 1);   // RECURSIVE CASE: call self");
        System.out.println();

        System.out.println("  How factorial(4) unwinds:");
        System.out.println(SUB_SEP);
        System.out.println("  factorial(4)");
        System.out.println("    -> 4 * factorial(3)");
        System.out.println("         -> 3 * factorial(2)");
        System.out.println("              -> 2 * factorial(1)");
        System.out.println("                   -> 1  (base case reached)");
        System.out.println("              <- 2 * 1 = 2");
        System.out.println("         <- 3 * 2 = 6");
        System.out.println("    <- 4 * 6 = 24");
        System.out.println();

        System.out.println("  LIVE DEMO:");
        System.out.println(SUB_SEP);
        // Compute and print factorials for 0 through 10
        for (int i = 0; i <= 10; i++) {
            System.out.printf("  factorial(%2d) = %,d%n", i, factorial(i));
        }
        System.out.println();

        System.out.println("  NOTE: Module 05 covers recursion in depth:");
        System.out.println("    - The call stack and how each recursive call uses stack memory");
        System.out.println("    - StackOverflowError when the base case is missing or unreachable");
        System.out.println("    - Tail recursion and when to prefer an iterative solution");
        System.out.println("    - Classic recursive problems: Fibonacci, binary search, tree traversal");
        System.out.println();
    }

    /**
     * Computes the factorial of a non-negative integer using recursion.
     *
     * <p>The factorial of {@code n} (written {@code n!}) is the product of all
     * positive integers from 1 to {@code n}. By convention, {@code 0! = 1}.</p>
     *
     * <p><b>Base case</b>: {@code n <= 1} returns {@code 1}, stopping the recursion.<br>
     * <b>Recursive case</b>: returns {@code n * factorial(n - 1)}, reducing {@code n}
     * by 1 on each call until the base case is reached.</p>
     *
     * @param n a non-negative integer
     * @return {@code n!} (n factorial)
     */
    private static long factorial(int n) {
        // Base case: factorial of 0 or 1 is 1 by mathematical definition.
        // Without this, the method would call itself forever (stack overflow).
        if (n <= 1) {
            return 1;
        }
        // Recursive case: n! = n * (n-1)!
        // Each call reduces n by 1, moving toward the base case.
        return n * factorial(n - 1);
    }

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
