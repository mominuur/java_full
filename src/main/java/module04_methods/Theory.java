package module04_methods;

/**
 * <h1>Module 04 - Methods: Theory</h1>
 *
 * <p>This file is a living, runnable document. Every concept explained in the
 * comments is also demonstrated in the {@code main} method so you can read the
 * theory and immediately see its effect in the console output.</p>
 *
 * <hr>
 *
 * <h2>1. Method Anatomy</h2>
 *
 * <p>A <b>method</b> is a named, reusable block of code that performs one task.
 * Every method declaration has six parts:</p>
 * <pre>
 *  access-modifier  return-type  method-name  ( parameter-list )  {
 *      body
 *  }
 *
 *  Example:
 *  public   static   int   add   ( int a, int b )   {
 *  ^^^^^^   ^^^^^^   ^^^   ^^^     ^^^^^^^^^^^^
 *    |        |       |     |           |
 *    |        |       |     |           +-- parameters (typed inputs)
 *    |        |       |     +------------- method name (camelCase)
 *    |        |       +------------------- return type
 *    |        +--------------------------- optional modifier (static)
 *    +------------------------------------ access modifier (public)
 *
 *      return a + b;   // body: the work the method performs
 *  }
 * </pre>
 *
 * <p><b>Method signature</b> = name + parameter types ONLY (return type excluded).<br>
 * <b>Method declaration</b> = the full definition including access modifier, return
 * type, name, parameters, and body.</p>
 *
 * <hr>
 *
 * <h2>2. Pass-by-Value</h2>
 *
 * <p>Java <b>always</b> passes arguments by value. The method receives a <em>copy</em>
 * of the value, never the original variable itself.</p>
 * <ul>
 *   <li><b>Primitive</b>: the copy IS the number/boolean/char. Changing it inside
 *       the method has NO effect on the caller's variable.</li>
 *   <li><b>Object reference</b>: the copy IS the reference (memory address). Both
 *       the caller and the method point to the same heap object, so mutating the
 *       object's content IS visible to the caller. Reassigning the reference itself
 *       inside the method does NOT affect the caller.</li>
 * </ul>
 *
 * <hr>
 *
 * <h2>3. Return Types</h2>
 *
 * <p>Every method must declare what it returns:</p>
 * <ul>
 *   <li>{@code void} — returns nothing; used for side-effect methods (e.g., printing).</li>
 *   <li>Any type — the method computes and hands back a value to the caller.</li>
 * </ul>
 * <p>The {@code return} statement immediately exits the method. Early returns
 * (guard clauses) handle edge cases at the top of a method and reduce nesting.</p>
 *
 * <hr>
 *
 * <h2>4. Method Overloading</h2>
 *
 * <p><b>Overloading</b> means defining multiple methods with the same name but
 * different parameter lists. The compiler selects the correct version at compile
 * time based on the argument types — this is called <em>static dispatch</em>.</p>
 * <pre>
 *  describe(int n)           -> selected when one int is passed
 *  describe(double d)        -> selected when one double is passed
 *  describe(String s)        -> selected when one String is passed
 *  describe(int a, int b)    -> selected when two ints are passed
 * </pre>
 *
 * <hr>
 *
 * <h2>5. Varargs</h2>
 *
 * <p>Varargs (variable-length arguments) let a method accept any number of
 * arguments of the same type. The syntax is {@code type... name}. Internally,
 * Java packs the arguments into an array, so you can iterate with a for-each loop.</p>
 * <pre>
 *  private static int sumAll(int... nums) {
 *      // nums is an int[] array inside the method body
 *      int total = 0;
 *      for (int n : nums) total += n;
 *      return total;
 *  }
 *
 *  sumAll()          -> nums.length == 0
 *  sumAll(5)         -> nums.length == 1
 *  sumAll(1, 2, 3)   -> nums.length == 3
 * </pre>
 * <p>Rules: varargs must be the <em>last</em> parameter; only one per method.</p>
 *
 * <hr>
 *
 * <h2>6. Static vs Instance Methods</h2>
 *
 * <pre>
 *  STATIC METHOD                        INSTANCE METHOD
 *  -------------                        ---------------
 *  Declared with 'static' keyword.      No 'static' keyword.
 *  Belongs to the CLASS itself.         Belongs to a specific OBJECT.
 *  Called via: ClassName.method()       Called via: object.method()
 *  Cannot access instance fields.       Can access both instance and static fields.
 *  'this' keyword does NOT exist.       'this' refers to the current object.
 *  Available when the class is loaded.  Requires 'new ClassName()' first.
 *
 *  Use static  when the method does NOT need per-object state.
 *  Use instance when the method reads or modifies object fields.
 * </pre>
 *
 * <hr>
 *
 * <h2>7. Scope</h2>
 *
 * <p><b>Scope</b> is the region of code where a variable is accessible.
 * Java uses block scope: a variable lives from its declaration to the closing
 * brace {@code }} of the block it was declared in.</p>
 * <ul>
 *   <li><b>Local variable</b>: declared inside a method; exists only during that call.</li>
 *   <li><b>Parameter scope</b>: parameters are local variables initialised by the caller.</li>
 *   <li><b>Shadowing</b>: a local variable with the same name as a field hides the field.
 *       Use {@code this.fieldName} to access the field when shadowing occurs.</li>
 * </ul>
 *
 * <hr>
 *
 * @author  LearningApp - Module 04
 * @version 2.0
 * @since   Java 21
 */
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;

/**
 * Runnable theory class for Module 04 — Methods.
 *
 * <p>Run this class directly. The console output walks through each method
 * concept in order, pairing every explanation with live printed output so
 * the behaviour is immediately observable alongside the source code.</p>
 */
public class Theory {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // WHY static final? A compile-time constant shared by all methods in this
    // class. Declaring it once here means every printSection() call uses the
    // same width — change it in one place and the whole output updates.
    // UPPER_SNAKE_CASE is the Java convention for constants.
    // -------------------------------------------------------------------------

    /** Wide separator used to visually divide major sections in the console. */
    private static final String SEPARATOR = "=".repeat(65);

    /** Narrower separator used for sub-sections within a concept. */
    private static final String SUB_SEP = "-".repeat(65);

    // -------------------------------------------------------------------------
    // INSTANCE FIELD — used in Concept 6 (static vs instance) and Concept 7
    // (shadowing). Each Theory object has its own copy of this value.
    // A static method cannot access this field because static methods have no
    // 'this' reference — there is no object to read the field from.
    // -------------------------------------------------------------------------

    /**
     * An instance field: each {@code Theory} object has its own copy of this value.
     * Demonstrates the difference between instance state and static (class-level) state.
     */
    private String instanceLabel;

    // -------------------------------------------------------------------------
    // CONSTRUCTOR
    // -------------------------------------------------------------------------

    /**
     * Constructs a {@code Theory} instance with a descriptive label.
     *
     * <p>Used in Concepts 6 and 7 to demonstrate that instance methods require
     * an object to be created first, whereas static methods do not.</p>
     *
     * @param label a label stored as instance state for this object
     */
    public Theory(String label) {
        // WHY 'this.'? Without it, the parameter 'label' would shadow the field
        // 'instanceLabel' and the assignment would be a no-op on the field.
        this.instanceLabel = label;
    }

    // -------------------------------------------------------------------------
    // ENTRY POINT
    // -------------------------------------------------------------------------

    /**
     * Program entry point.
     *
     * <p>Calls each concept method in order. Every method prints its own section
     * header via {@link #printSection(String)} and then demonstrates the concept
     * with live output so the reader can correlate source code with console output.</p>
     *
     * @param args command-line arguments (not used in this lesson)
     */
    public static void main(String[] args) {

        printSection("MODULE 04 - METHODS: THEORY");
        System.out.println("  This program IS the lesson. Read the source and the output together.");
        System.out.println("  Source: src/main/java/module04_methods/Theory.java");

        explainMethodAnatomy();
        explainPassByValue();
        explainReturnTypes();
        explainOverloading();
        explainVarargs();
        explainStaticVsInstance();
        explainScope();

        printSection("END OF MODULE 04 - THEORY");
        System.out.println("  Next: module04_methods.Examples  ->  hands-on examples");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 1 - METHOD ANATOMY
    // =========================================================================

    /**
     * Explains the anatomy of a method declaration — access modifier, return type,
     * name, parameters, and body — and clarifies the distinction between a method's
     * <em>signature</em> and its full <em>declaration</em>.
     *
     * <p>The six parts of a method declaration are:</p>
     * <ol>
     *   <li><b>Access modifier</b> ({@code public}, {@code private}, {@code protected},
     *       or package-private) — controls who can call this method.</li>
     *   <li><b>Optional modifier</b> ({@code static}, {@code final}, {@code abstract},
     *       etc.) — changes how the method behaves at the class/instance level.</li>
     *   <li><b>Return type</b> — the type of value the method hands back, or
     *       {@code void} if it returns nothing.</li>
     *   <li><b>Method name</b> — camelCase by convention; should be a verb.</li>
     *   <li><b>Parameter list</b> — zero or more typed inputs in parentheses.</li>
     *   <li><b>Body</b> — the block of statements between {@code { }}.</li>
     * </ol>
     *
     * <p><b>Signature vs Declaration:</b><br>
     * The <em>signature</em> is name + parameter types only. The return type is
     * deliberately excluded because two methods differing only in return type would
     * be ambiguous to the compiler when the result is discarded. The compiler uses
     * the signature to resolve overloaded method calls at compile time.</p>
     */
    private static void explainMethodAnatomy() {
        printSection("CONCEPT 1 - METHOD ANATOMY");

        System.out.println("  A method is a named, reusable block of code that performs one task.");
        System.out.println("  Methods are the primary unit of behaviour in Java.\n");

        // WHY print the diagram here? Seeing the visual annotation alongside the
        // running code reinforces the mapping between syntax and meaning.
        System.out.println("  ANATOMY OF A METHOD DECLARATION");
        System.out.println(SUB_SEP);
        System.out.println("  public   static   int   add   ( int a, int b )   {");
        System.out.println("  ^^^^^^   ^^^^^^   ^^^   ^^^     ^^^^^^^^^^^^");
        System.out.println("    |        |       |     |           |");
        System.out.println("    |        |       |     |           +-- parameter list (typed inputs)");
        System.out.println("    |        |       |     +------------- method name (camelCase verb)");
        System.out.println("    |        |       +------------------- return type (int)");
        System.out.println("    |        +--------------------------- optional modifier (static)");
        System.out.println("    +------------------------------------ access modifier (public)");
        System.out.println();
        System.out.println("      return a + b;   // body: the work the method performs");
        System.out.println("  }");
        System.out.println();

        System.out.println("  ACCESS MODIFIERS (four visibility levels)");
        System.out.println(SUB_SEP);
        // WHY four levels? They enforce encapsulation — hiding implementation details
        // and exposing only what callers need to know (principle of least privilege).
        System.out.printf("  %-18s %s%n", "public",     "Visible to ALL classes everywhere.");
        System.out.printf("  %-18s %s%n", "protected",  "Visible within the same package AND subclasses.");
        System.out.printf("  %-18s %s%n", "(package)",  "Visible only within the same package (no keyword).");
        System.out.printf("  %-18s %s%n", "private",    "Visible ONLY within the declaring class.");
        System.out.println();

        System.out.println("  METHOD SIGNATURE vs METHOD DECLARATION");
        System.out.println(SUB_SEP);
        System.out.println("  DECLARATION = the complete method definition:");
        System.out.println("    access-modifier  return-type  name  (parameters)  {  body  }");
        System.out.println();
        System.out.println("  SIGNATURE   = name + parameter types ONLY.");
        System.out.println("    The return type is NOT part of the signature.");
        System.out.println("    WHY? If two methods had the same name and params but different return");
        System.out.println("    types, the compiler could not decide which to call when the result is");
        System.out.println("    discarded. Java forbids this ambiguity — signatures must be unique.");
        System.out.println();
        System.out.printf("  %-50s  Signature: %s%n",
                "public static int    add(int a, int b)",       "add(int, int)");
        System.out.printf("  %-50s  Signature: %s%n",
                "public static double add(double a, double b)", "add(double, double)");
        System.out.printf("  %-50s  Signature: %s%n",
                "public static String add(String a, String b)", "add(String, String)");
        System.out.println();
        System.out.println("  All three have the same name 'add' but DIFFERENT signatures -> overloading.");
        System.out.println();

        // WHY use reflection here? It proves that method metadata is real and
        // inspectable at runtime — not just documentation. The JVM stores the
        // full structure of every loaded class in memory.
        System.out.println("  LIVE REFLECTION - methods declared in THIS class:");
        System.out.println(SUB_SEP);
        try {
            Method[] methods = Theory.class.getDeclaredMethods();
            // Sort alphabetically for consistent, readable output across JVM runs
            Arrays.sort(methods, Comparator.comparing(Method::getName));

            for (Method m : methods) {
                String mods       = Modifier.toString(m.getModifiers());
                String returnType = m.getReturnType().getSimpleName();
                String name       = m.getName();

                StringBuilder params = new StringBuilder();
                Class<?>[] paramTypes = m.getParameterTypes();
                for (int i = 0; i < paramTypes.length; i++) {
                    if (i > 0) params.append(", ");
                    params.append(paramTypes[i].getSimpleName());
                }
                System.out.printf("    %-22s %-8s %s(%s)%n", mods, returnType, name, params);
            }
        } catch (Exception e) {
            System.out.println("    (reflection unavailable: " + e.getMessage() + ")");
        }
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 2 - PASS-BY-VALUE
    // =========================================================================

    /**
     * Demonstrates Java's pass-by-value semantics for both primitives and objects.
     *
     * <p>This is one of the most misunderstood concepts in Java. The rule is simple
     * and absolute: <b>Java always passes by value</b>. What varies is what the
     * "value" is:</p>
     * <ul>
     *   <li>For a <b>primitive</b>, the value IS the number/boolean/char itself.
     *       Changing the copy inside the method has no effect on the caller.</li>
     *   <li>For an <b>object</b>, the value IS the reference (memory address).
     *       The copy still points to the same heap object, so mutating the object's
     *       content IS visible to the caller. However, reassigning the reference
     *       inside the method does NOT affect the caller's variable.</li>
     * </ul>
     *
     * <p>Three sub-demonstrations:</p>
     * <ol>
     *   <li>Primitive — the copy is the number; reassigning it is invisible to caller.</li>
     *   <li>Object mutation — both caller and method share the same heap object.</li>
     *   <li>Reference reassignment — pointing the local copy elsewhere is invisible to caller.</li>
     * </ol>
     */
    private static void explainPassByValue() {
        printSection("CONCEPT 2 - PASS-BY-VALUE");

        System.out.println("  Java ALWAYS passes arguments by value.");
        System.out.println("  The method receives a COPY of the value, never the original variable.\n");

        // -----------------------------------------------------------------
        // PART A: Primitive — the copy IS the number.
        // WHY does this matter? Beginners often expect the method to change
        // the caller's variable. Seeing the output proves it does not.
        // -----------------------------------------------------------------
        System.out.println("  PART A: Primitive argument (int)");
        System.out.println(SUB_SEP);
        System.out.println("  The method receives a copy of the int value.");
        System.out.println("  Reassigning the copy inside the method does NOT affect the caller.\n");

        int x = 42;
        System.out.printf("  Before tryChangePrimitive(x): x = %d%n", x);
        tryChangePrimitive(x);  // passes a copy of 42; the method changes its local copy to 99
        System.out.printf("  After  tryChangePrimitive(x): x = %d  <-- unchanged%n%n", x);

        // -----------------------------------------------------------------
        // PART B: Object reference — the copy IS the reference (address).
        // WHY StringBuilder? It is mutable, so we can clearly see the
        // mutation effect. String would not work here because String is
        // immutable — any "change" creates a new object.
        // -----------------------------------------------------------------
        System.out.println("  PART B: Object argument (StringBuilder) — content IS changed");
        System.out.println(SUB_SEP);
        System.out.println("  The method receives a copy of the REFERENCE (memory address).");
        System.out.println("  Both the caller and the method point to the SAME object on the heap.");
        System.out.println("  Mutating the object's content IS visible to the caller.\n");

        StringBuilder sb = new StringBuilder("Hello");
        System.out.printf("  Before appendToBuilder(sb): sb = \"%s\"%n", sb);
        appendToBuilder(sb);  // appends to the shared object; caller sees the change
        System.out.printf("  After  appendToBuilder(sb): sb = \"%s\"  <-- content changed%n%n", sb);

        // -----------------------------------------------------------------
        // PART C: Reassigning the reference inside the method.
        // WHY show this? It proves the reference itself is passed by value.
        // Pointing the local copy at a new object does not affect the caller.
        // -----------------------------------------------------------------
        System.out.println("  PART C: Reassigning the reference inside the method");
        System.out.println(SUB_SEP);
        System.out.println("  Even with objects, reassigning the local reference does NOT affect the caller.");
        System.out.println("  The caller's variable still points to the original object.\n");

        StringBuilder original = new StringBuilder("Original");
        System.out.printf("  Before tryReplaceReference(original): original = \"%s\"%n", original);
        tryReplaceReference(original);  // local copy is redirected; caller unaffected
        System.out.printf("  After  tryReplaceReference(original): original = \"%s\"  <-- unchanged%n%n", original);
    }

    /**
     * Attempts to change a primitive parameter.
     *
     * <p>{@code n} is a local copy of the caller's value. Reassigning it has
     * no effect outside this method — the caller's variable is untouched.</p>
     *
     * @param n a copy of the caller's {@code int} value
     */
    private static void tryChangePrimitive(int n) {
        // WHY assign 99? To make the change obvious in the output.
        // This local copy is discarded when the method returns.
        n = 99;
        System.out.printf("  Inside tryChangePrimitive: n = %d  (local copy changed, caller unaffected)%n", n);
    }

    /**
     * Appends text to a {@link StringBuilder} passed by reference value.
     *
     * <p>Because both the caller and this method hold references to the same
     * {@code StringBuilder} object on the heap, the mutation is visible to the caller.</p>
     *
     * @param s a copy of the reference pointing to the caller's {@code StringBuilder}
     */
    private static void appendToBuilder(StringBuilder s) {
        // WHY call s.append() instead of s = new StringBuilder(...)? 
        // append() mutates the existing object that both 's' and the caller's
        // variable point to. The caller will see the change.
        s.append(", World");
        System.out.printf("  Inside appendToBuilder: s = \"%s\"  (same heap object mutated)%n", s);
    }

    /**
     * Attempts to replace the object a reference points to.
     *
     * <p>Reassigning the local parameter {@code s} to a new object only changes
     * the local copy of the reference. The caller's variable is unaffected because
     * the reference itself was passed by value.</p>
     *
     * @param s a copy of the reference pointing to the caller's {@code StringBuilder}
     */
    private static void tryReplaceReference(StringBuilder s) {
        // WHY does this NOT affect the caller? Because 's' is a local copy of the
        // reference. Pointing it at a new object only changes the local copy.
        // The caller's variable still holds the original address.
        s = new StringBuilder("Replaced");
        System.out.printf("  Inside tryReplaceReference: s = \"%s\"  (local reference replaced, caller unaffected)%n", s);
    }

    // =========================================================================
    // CONCEPT 3 - RETURN TYPES
    // =========================================================================

    /**
     * Demonstrates the different return type options in Java: {@code void},
     * returning a computed value, and early return with guard clauses.
     *
     * <p>Key rules enforced by the compiler:</p>
     * <ul>
     *   <li>A {@code void} method may use a bare {@code return;} to exit early.</li>
     *   <li>A non-void method must have a {@code return} statement on every possible
     *       code path — the compiler rejects the class if any path is missing one.</li>
     *   <li>Early returns (guard clauses) at the top of a method handle edge cases
     *       cleanly and reduce nesting, improving readability.</li>
     * </ul>
     */
    private static void explainReturnTypes() {
        printSection("CONCEPT 3 - RETURN TYPES");

        System.out.println("  Every method must declare what it returns:\n");
        // WHY list all common types? Beginners often think only int and String exist.
        System.out.printf("  %-10s %s%n", "void",    "Returns nothing. Used for side-effect methods (e.g., printing).");
        System.out.printf("  %-10s %s%n", "int",     "Returns a 32-bit integer.");
        System.out.printf("  %-10s %s%n", "double",  "Returns a 64-bit floating-point number.");
        System.out.printf("  %-10s %s%n", "boolean", "Returns true or false.");
        System.out.printf("  %-10s %s%n", "String",  "Returns a String object.");
        System.out.printf("  %-10s %s%n", "T",       "Returns any type T — including your own classes.");
        System.out.println();

        // --- void ---
        System.out.println("  VOID METHOD (no return value):");
        System.out.println(SUB_SEP);
        printGreeting("Alice");  // side effect: prints to console; returns nothing
        System.out.println();

        // --- returning a computed value ---
        System.out.println("  METHOD RETURNING int:");
        System.out.println(SUB_SEP);
        int area = computeArea(6, 7);
        System.out.printf("  computeArea(6, 7) returned: %d%n%n", area);

        // --- early return / guard clause ---
        System.out.println("  EARLY RETURN — guard clause pattern:");
        System.out.println(SUB_SEP);
        // WHY guard clauses? They handle exceptional cases at the top of the method,
        // keeping the happy path unindented and easy to read. The alternative —
        // wrapping everything in an if-else — adds unnecessary nesting.
        System.out.println("  safeDivide(10, 2)  -> " + safeDivide(10, 2));
        System.out.println("  safeDivide(10, 0)  -> " + safeDivide(10, 0));
        System.out.println();
        System.out.println("  The guard clause 'if (b == 0) return 0;' exits immediately,");
        System.out.println("  preventing ArithmeticException without deep nesting.");
        System.out.println();
    }

    /**
     * A {@code void} method — performs a side effect (printing) and returns nothing.
     *
     * <p>Void methods are appropriate when the purpose is to produce output or
     * modify state, not to compute and hand back a value to the caller.</p>
     *
     * @param name the name to include in the greeting
     */
    private static void printGreeting(String name) {
        // No return statement needed; the method exits when it reaches the closing brace.
        // WHY void? The caller does not need a value back — the print IS the purpose.
        System.out.println("  Hello, " + name + "! Welcome to Module 04.");
    }

    /**
     * Computes the area of a rectangle and returns the result to the caller.
     *
     * @param width  the width of the rectangle (must be positive)
     * @param height the height of the rectangle (must be positive)
     * @return the area ({@code width * height})
     */
    private static int computeArea(int width, int height) {
        // WHY return instead of printing? Returning the value lets the caller
        // decide what to do with it — print it, store it, use it in a formula.
        // Printing inside the method would couple it to console output forever.
        return width * height;
    }

    /**
     * Divides two integers safely, returning {@code 0} if the divisor is zero.
     *
     * <p>The early {@code return 0} at the top is a <em>guard clause</em>: it
     * handles the exceptional case immediately and keeps the happy path unindented.</p>
     *
     * @param a the dividend
     * @param b the divisor
     * @return {@code a / b}, or {@code 0} if {@code b} is zero
     */
    private static int safeDivide(int a, int b) {
        // WHY return early here? If we let execution reach 'a / b' with b == 0,
        // the JVM throws ArithmeticException. The guard clause prevents that
        // without requiring a try-catch or a deeply nested if-else.
        if (b == 0) {
            return 0;  // early exit — the rest of the method is skipped
        }
        return a / b;
    }

    // =========================================================================
    // CONCEPT 4 - METHOD OVERLOADING
    // =========================================================================

    /**
     * Demonstrates method overloading: same method name, different parameter lists.
     *
     * <p>The compiler resolves which overload to call at <em>compile time</em> based
     * on the static types of the arguments — this is called <em>static dispatch</em>
     * (as opposed to dynamic dispatch used for method overriding in inheritance).</p>
     *
     * <p>Overloading improves API usability: callers use one intuitive name
     * ({@code describe}) regardless of the type they are describing.</p>
     *
     * <p>The four overloads demonstrated here:</p>
     * <ul>
     *   <li>{@code describe(int)}    — selected for a single {@code int} argument.</li>
     *   <li>{@code describe(double)} — selected for a single {@code double} argument.</li>
     *   <li>{@code describe(String)} — selected for a single {@code String} argument.</li>
     *   <li>{@code describe(int, int)} — selected for two {@code int} arguments.</li>
     * </ul>
     */
    private static void explainOverloading() {
        printSection("CONCEPT 4 - METHOD OVERLOADING");

        System.out.println("  Overloading: same method name, different parameter lists.");
        System.out.println("  The compiler picks the correct version at COMPILE TIME based on argument types.\n");

        System.out.println("  Four overloaded 'describe' methods:");
        System.out.println(SUB_SEP);
        System.out.printf("  %-35s -> %s%n", "describe(int n)",        "describes an integer");
        System.out.printf("  %-35s -> %s%n", "describe(double d)",     "describes a double");
        System.out.printf("  %-35s -> %s%n", "describe(String s)",     "describes a String");
        System.out.printf("  %-35s -> %s%n", "describe(int a, int b)", "describes two integers");
        System.out.println();

        System.out.println("  LIVE DEMO — compiler selects the right overload:");
        System.out.println(SUB_SEP);

        // WHY use describe() instead of area()? To show overloading is not limited
        // to numeric types — it works with any combination of parameter types.

        // Compiler sees one int -> picks describe(int)
        describe(42);

        // Compiler sees one double -> picks describe(double)
        // WHY not describe(int)? 3.14 is a double literal, not an int.
        describe(3.14);

        // Compiler sees one String -> picks describe(String)
        describe("Java 21");

        // Compiler sees two ints -> picks describe(int, int)
        describe(10, 20);

        System.out.println();
        System.out.println("  WHY overloading?");
        System.out.println("    Without overloading you would need: describeInt(), describeDouble(),");
        System.out.println("    describeString(), describeTwoInts() — four different names for one concept.");
        System.out.println("    Overloading lets callers use one intuitive name for related operations.");
        System.out.println();
    }

    /**
     * Describes an {@code int} value.
     *
     * <p>Overload 1 of 4 for {@code describe}. Selected when a single {@code int}
     * argument is passed. Signature: {@code describe(int)}.</p>
     *
     * @param n the integer to describe
     */
    private static void describe(int n) {
        // WHY print the type explicitly? So the student can see which overload was chosen.
        System.out.printf("  describe(int)       -> value = %d, type = int%n", n);
    }

    /**
     * Describes a {@code double} value.
     *
     * <p>Overload 2 of 4 for {@code describe}. Selected when a single {@code double}
     * argument is passed. Signature: {@code describe(double)}.</p>
     *
     * @param d the double to describe
     */
    private static void describe(double d) {
        System.out.printf("  describe(double)    -> value = %.2f, type = double%n", d);
    }

    /**
     * Describes a {@link String} value.
     *
     * <p>Overload 3 of 4 for {@code describe}. Selected when a single {@code String}
     * argument is passed. Signature: {@code describe(String)}.</p>
     *
     * @param s the String to describe
     */
    private static void describe(String s) {
        System.out.printf("  describe(String)    -> value = \"%s\", length = %d%n", s, s.length());
    }

    /**
     * Describes two {@code int} values and their sum.
     *
     * <p>Overload 4 of 4 for {@code describe}. Selected when two {@code int}
     * arguments are passed. Signature: {@code describe(int, int)}.</p>
     *
     * @param a the first integer
     * @param b the second integer
     */
    private static void describe(int a, int b) {
        System.out.printf("  describe(int, int)  -> a = %d, b = %d, sum = %d%n", a, b, a + b);
    }

    // =========================================================================
    // CONCEPT 5 - VARARGS
    // =========================================================================

    /**
     * Explains and demonstrates varargs (variable-length argument lists).
     *
     * <p>Varargs are syntactic sugar: the compiler converts the call-site arguments
     * into an array and passes that array to the method. Inside the method body,
     * the varargs parameter behaves exactly like a regular array — you can check
     * its length, iterate with for-each, or pass it to other array-accepting methods.</p>
     *
     * <p>Important rules:</p>
     * <ul>
     *   <li>The varargs parameter must be the <em>last</em> parameter in the list.</li>
     *   <li>Only one varargs parameter is allowed per method.</li>
     *   <li>You can also pass an explicit array — the compiler accepts both forms.</li>
     *   <li>Calling with zero arguments is valid; the array will have length 0.</li>
     * </ul>
     */
    private static void explainVarargs() {
        printSection("CONCEPT 5 - VARARGS (int... nums)");

        System.out.println("  Varargs let a method accept any number of arguments of the same type.");
        System.out.println("  Syntax: type... paramName");
        System.out.println("  Internally, Java packs the arguments into an array.\n");

        System.out.println("  Declaration:");
        System.out.println("    private static int sumAll(int... nums) {");
        System.out.println("        // nums is an int[] array inside the method body");
        System.out.println("        int total = 0;");
        System.out.println("        for (int n : nums) total += n;");
        System.out.println("        return total;");
        System.out.println("    }");
        System.out.println();

        System.out.println("  LIVE DEMO — calling sumAll with different argument counts:");
        System.out.println(SUB_SEP);

        // WHY test zero arguments? To prove the method handles the empty case
        // gracefully — nums.length == 0 and the loop body never executes.
        System.out.printf("  sumAll()              -> nums.length = 0  -> result: %d%n", sumAll());
        System.out.printf("  sumAll(7)             -> nums.length = 1  -> result: %d%n", sumAll(7));
        System.out.printf("  sumAll(3, 4)          -> nums.length = 2  -> result: %d%n", sumAll(3, 4));
        System.out.printf("  sumAll(1, 2, 3, 4, 5) -> nums.length = 5  -> result: %d%n", sumAll(1, 2, 3, 4, 5));

        // WHY pass an explicit array? To show that varargs and arrays are interchangeable
        // at the call site — the compiler accepts both forms.
        int[] explicitArray = {10, 20, 30};
        System.out.printf("  sumAll(int[]{10,20,30})-> nums.length = 3  -> result: %d%n", sumAll(explicitArray));
        System.out.println();

        System.out.println("  RULES:");
        System.out.println("    1. Varargs must be the LAST parameter: log(String label, int... values)");
        System.out.println("    2. Only ONE varargs parameter per method.");
        System.out.println("    3. You can pass an explicit array instead of individual values.");
        System.out.println("    4. Zero arguments is valid — the array will have length 0.");
        System.out.println();
    }

    /**
     * Returns the sum of any number of integer arguments.
     *
     * <p>The {@code int... nums} syntax means the caller can pass zero or more
     * {@code int} values. Internally, {@code nums} is an {@code int[]} array,
     * so all standard array operations apply.</p>
     *
     * @param nums zero or more integer values to sum
     * @return the total sum, or {@code 0} if no arguments are provided
     */
    private static int sumAll(int... nums) {
        int total = 0;
        // WHY for-each instead of a traditional for loop? For-each is cleaner
        // when we only need the values, not the indices. It also works identically
        // on both arrays and Iterable collections, making the intent clearer.
        for (int n : nums) {
            total += n;
        }
        return total;
    }

    // =========================================================================
    // CONCEPT 6 - STATIC VS INSTANCE METHODS
    // =========================================================================

    /**
     * Demonstrates the difference between static and instance methods with a
     * live runnable example using two {@code Theory} objects.
     *
     * <p>This concept was introduced in Module 01 (the {@code main} method must be
     * static because the JVM has no object at startup). Here we go deeper:</p>
     * <ul>
     *   <li><b>Static methods</b> belong to the <em>class</em>. They cannot access
     *       instance fields or use {@code this} because there is no object context.</li>
     *   <li><b>Instance methods</b> belong to a specific <em>object</em>. They can
     *       access both instance fields and static fields via {@code this}.</li>
     * </ul>
     *
     * <p>Decision rule:</p>
     * <ul>
     *   <li>Use {@code static} when the method does NOT need per-object state
     *       (e.g., utility/helper methods, factory methods, {@code main}).</li>
     *   <li>Use instance when the method reads or modifies object fields.</li>
     * </ul>
     */
    private static void explainStaticVsInstance() {
        printSection("CONCEPT 6 - STATIC vs INSTANCE METHODS");

        System.out.println("  STATIC METHOD");
        System.out.println(SUB_SEP);
        System.out.println("  - Declared with the 'static' keyword.");
        System.out.println("  - Belongs to the CLASS, not to any object.");
        System.out.println("  - Called via: ClassName.methodName() or just methodName() within the class.");
        System.out.println("  - Cannot access instance fields ('this' does not exist).");
        System.out.println("  - Available as soon as the class is loaded by the JVM.");
        System.out.println();

        System.out.println("  INSTANCE METHOD");
        System.out.println(SUB_SEP);
        System.out.println("  - No 'static' keyword.");
        System.out.println("  - Belongs to a specific OBJECT created with 'new'.");
        System.out.println("  - Called via: objectReference.methodName().");
        System.out.println("  - Can access instance fields via 'this'.");
        System.out.println("  - Requires 'new ClassName()' before it can be called.");
        System.out.println();

        System.out.println("  LIVE DEMO:");
        System.out.println(SUB_SEP);

        // WHY call staticGreet() without 'new Theory()'? To prove that static methods
        // are reachable via the class alone — no object is needed. This is exactly
        // how the JVM calls main() at startup.
        System.out.println("  Step 1: Call a static method — no object required:");
        staticGreet("Module 04");
        System.out.println();

        // WHY create 'new Theory(...)' before calling instanceGreet()? Because instance
        // methods need an object to operate on — they read 'this.instanceLabel'.
        // Without an object, there is no 'this' and no field to read.
        System.out.println("  Step 2: Call an instance method — must create an object first:");
        Theory t = new Theory("Theory-Object-1");
        t.instanceGreet();  // 'this' inside instanceGreet() refers to the object 't'
        System.out.println();

        // WHY create two objects? To show that each object has its own independent
        // instance state. t1.instanceLabel != t2.instanceLabel.
        System.out.println("  Step 3: Two objects — each has its own independent instance state:");
        Theory t1 = new Theory("Alpha");
        Theory t2 = new Theory("Beta");
        t1.instanceGreet();  // prints Alpha's label
        t2.instanceGreet();  // prints Beta's label — completely independent of t1
        System.out.println();

        System.out.println("  WHEN TO USE WHICH:");
        System.out.println("    Use static  when the method does NOT need per-object state.");
        System.out.println("    Use instance when the method reads or modifies object fields.");
        System.out.println();
    }

    /**
     * A static method — belongs to the class, not to any object.
     *
     * <p>Can be called without creating a {@code Theory} instance.
     * The {@code this} keyword does not exist inside this method because
     * there is no object context — only the class.</p>
     *
     * @param context a descriptive string printed to identify the call site
     */
    private static void staticGreet(String context) {
        // WHY no 'this'? Static methods are associated with the class, not with
        // any particular instance. There is no object whose fields to access.
        System.out.println("  [staticGreet] Called on the CLASS. Context: " + context);
        System.out.println("  [staticGreet] 'this' keyword does not exist in a static method.");
    }

    /**
     * An instance method — belongs to a specific {@code Theory} object.
     *
     * <p>Requires a {@code Theory} object to be created first. Uses {@code this}
     * to access the instance field {@link #instanceLabel}, which is unique to
     * each object.</p>
     */
    public void instanceGreet() {
        // WHY 'this.instanceLabel'? 'this' refers to the specific Theory object
        // this method was called on. Each object has its own 'instanceLabel' value,
        // so two Theory objects will print different labels here.
        System.out.println("  [instanceGreet] Called on OBJECT: " + this);
        System.out.println("  [instanceGreet] this.instanceLabel = \"" + this.instanceLabel + "\"");
    }

    // =========================================================================
    // CONCEPT 7 - SCOPE
    // =========================================================================

    /**
     * Explains variable scope: where a variable is accessible and how long it lives.
     *
     * <p>Java uses <em>block scope</em>: a variable is accessible from its declaration
     * to the closing brace of the block it was declared in. Three scope-related
     * concepts are demonstrated:</p>
     * <ol>
     *   <li><b>Local variable scope</b> — lives only inside the method (or inner block).</li>
     *   <li><b>Parameter scope</b> — parameters are local variables initialised by the caller.</li>
     *   <li><b>Shadowing</b> — a local variable hides a field with the same name;
     *       use {@code this.fieldName} to reach the field.</li>
     * </ol>
     */
    private static void explainScope() {
        printSection("CONCEPT 7 - SCOPE");

        System.out.println("  Scope = the region of code where a variable is accessible.");
        System.out.println("  Java uses BLOCK SCOPE: a variable lives from its declaration");
        System.out.println("  to the closing brace '}' of the block it was declared in.\n");

        // -----------------------------------------------------------------
        // LOCAL VARIABLE SCOPE
        // WHY use an inner block? To show that scope is not just method-level.
        // Any pair of braces creates a new scope. 'blockVar' is inaccessible
        // outside the inner block — the compiler would reject any reference to it.
        // -----------------------------------------------------------------
        System.out.println("  LOCAL VARIABLE SCOPE:");
        System.out.println(SUB_SEP);
        System.out.println("  Variables declared inside a method exist only during that method call.");
        System.out.println("  Variables declared inside a block {} exist only within that block.\n");

        {
            // This inner block creates its own scope.
            // 'blockVar' is only accessible within these braces.
            int blockVar = 100;
            System.out.println("  Inside inner block:  blockVar = " + blockVar);
        }
        // blockVar is now out of scope — the compiler would reject any reference to it here.
        // WHY not try to print it? Because the code would not compile. We document the
        // fact instead so the student understands the boundary without a compile error.
        System.out.println("  Outside inner block: blockVar is OUT OF SCOPE (compiler rejects any reference).");
        System.out.println();

        // -----------------------------------------------------------------
        // PARAMETER SCOPE
        // WHY show this separately? Beginners sometimes think parameters are
        // global or persist between calls. They are local variables — they
        // exist only for the duration of the single method call.
        // -----------------------------------------------------------------
        System.out.println("  PARAMETER SCOPE:");
        System.out.println(SUB_SEP);
        System.out.println("  Parameters are local variables initialised by the caller.");
        System.out.println("  They exist for the entire duration of the method call, then are discarded.\n");
        demonstrateParameterScope(55);
        System.out.println();

        // -----------------------------------------------------------------
        // SHADOWING
        // WHY is shadowing important? It is a common source of bugs. A developer
        // names a local variable the same as a field and accidentally reads/writes
        // the local copy instead of the field. 'this.' is the escape hatch.
        // -----------------------------------------------------------------
        System.out.println("  SHADOWING:");
        System.out.println(SUB_SEP);
        System.out.println("  A local variable with the same name as a field SHADOWS the field.");
        System.out.println("  Use 'this.fieldName' to access the field when shadowing occurs.\n");

        // Create an instance so we can call the instance method that demonstrates shadowing.
        // WHY an instance method? Shadowing of instance fields only makes sense in an
        // instance context where 'this' is available.
        Theory shadowDemo = new Theory("OriginalLabel");
        shadowDemo.demonstrateShadowing("ShadowedLabel");
        System.out.println();
    }

    /**
     * Demonstrates parameter scope by printing the parameter value and explaining
     * that it is a local variable initialised by the caller.
     *
     * @param value the value passed by the caller; exists only during this call
     */
    private static void demonstrateParameterScope(int value) {
        // WHY print 'value' here? To show it arrived correctly from the caller.
        // When this method returns, 'value' is discarded — it does not persist.
        System.out.println("  Inside demonstrateParameterScope: value = " + value);
        System.out.println("  'value' is a local variable. It ceases to exist when this method returns.");
    }

    /**
     * Demonstrates variable shadowing: a local variable (the parameter) hides an
     * instance field of the same name.
     *
     * <p>Inside this method, the parameter {@code instanceLabel} shadows the
     * instance field {@link #instanceLabel}. Using {@code this.instanceLabel}
     * bypasses the shadow and accesses the field directly.</p>
     *
     * @param instanceLabel a parameter that intentionally shadows the instance field
     *                      of the same name to demonstrate the shadowing effect
     */
    public void demonstrateShadowing(String instanceLabel) {
        // WHY does 'instanceLabel' here refer to the parameter, not the field?
        // The compiler resolves names from the innermost scope outward. The parameter
        // is in the innermost scope (the method), so it wins over the field.
        System.out.println("  Local parameter 'instanceLabel'  = \"" + instanceLabel + "\"");

        // WHY 'this.instanceLabel'? 'this.' explicitly tells the compiler to skip
        // the local scope and look directly at the current object's field.
        System.out.println("  Field  'this.instanceLabel'      = \"" + this.instanceLabel + "\"");
        System.out.println("  The local parameter shadows the field. Use 'this.' to reach the field.");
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
     * separator and padding logic inline.</p>
     *
     * @param title the section title to display inside the header
     */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        // WHY centre the title? Centred headers are easier to scan visually
        // when scrolling through long console output.
        int padding = (SEPARATOR.length() - title.length() - 2) / 2;
        String pad = " ".repeat(Math.max(0, padding));
        System.out.println(pad + " " + title);
        System.out.println(SEPARATOR);
    }
}
