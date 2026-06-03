/**
 * <h1>Module 01 - Java Foundations: Theory</h1>
 *
 * <p>This file is a living, runnable document. Every concept explained in the comments
 * is also demonstrated in the {@code main} method so you can read the theory and
 * immediately see its effect in the console output.</p>
 *
 * <hr>
 *
 * <h2>1. JDK / JRE / JVM - What are they and why do all three exist?</h2>
 *
 * <pre>
 *  +-------------------------------------------------------+
 *  |  JDK  (Java Development Kit)                          |
 *  |  - Everything a DEVELOPER needs to write Java code    |
 *  |  - Includes: compiler (javac), debugger, profiler,    |
 *  |    jar tool, Javadoc generator, and the JRE below     |
 *  |                                                       |
 *  |  +-----------------------------------------------+    |
 *  |  |  JRE  (Java Runtime Environment)              |    |
 *  |  |  - Everything needed to RUN a Java program    |    |
 *  |  |  - Includes: standard class libraries (rt.jar)|    |
 *  |  |    and the JVM below                          |    |
 *  |  |                                               |    |
 *  |  |  +---------------------------------------+    |    |
 *  |  |  |  JVM  (Java Virtual Machine)          |    |    |
 *  |  |  |  - Executes Java bytecode (.class)    |    |    |
 *  |  |  |  - Manages memory (heap, stack, GC)   |    |    |
 *  |  |  |  - Platform-specific implementation   |    |    |
 *  |  |  |    (Windows JVM != Linux JVM)         |    |    |
 *  |  |  +---------------------------------------+    |    |
 *  |  +-----------------------------------------------+    |
 *  +-------------------------------------------------------+
 * </pre>
 *
 * <p><b>Why three separate layers?</b><br>
 * Separation of concerns. End-users only need the JRE to run your app.
 * Developers need the JDK to build it. The JVM is the engine that makes
 * Java's "Write Once, Run Anywhere" promise possible: your source code
 * compiles to platform-neutral bytecode, and each OS has its own JVM
 * that translates that bytecode into native machine instructions.</p>
 *
 * <hr>
 *
 * <h2>2. Compilation vs Execution - The two-phase lifecycle of Java code</h2>
 *
 * <pre>
 *  PHASE 1 - COMPILATION (happens on the developer's machine)
 *  ----------------------------------------------------------
 *  Theory.java  --&gt;  [javac compiler]  --&gt;  Theory.class
 *  (source code)                           (bytecode)
 *
 *  PHASE 2 - EXECUTION (happens on any machine with a JVM)
 *  --------------------------------------------------------
 *  Theory.class  --&gt;  [JVM]  --&gt;  Native machine instructions
 *                      |
 *                      +-- Class Loader   : loads .class into memory
 *                      +-- Bytecode Verifier: security/integrity check
 *                      +-- Interpreter    : executes bytecode line by line
 *                      +-- JIT Compiler   : hot paths compiled to native code
 * </pre>
 *
 * <hr>
 *
 * <h2>3. Anatomy of a Java Class</h2>
 *
 * <pre>
 *  package module01_basics;          // (a) Package declaration
 *  import java.util.List;            // (b) Import statements
 *  public class Theory {             // (c) Class declaration
 *      private static final String TITLE = "Module 01"; // (d) Fields
 *      public Theory() { }           // (e) Constructors
 *      public void doSomething() { } // (f) Methods
 *      public static void main(String[] args) { } // (g) Entry point
 *  }
 * </pre>
 *
 * <hr>
 *
 * <h2>4. Dissecting {@code public static void main(String[] args)}</h2>
 *
 * <table border="1" cellpadding="4">
 *   <tr><th>Token</th><th>Meaning</th><th>Why it must be here</th></tr>
 *   <tr>
 *     <td>{@code public}</td>
 *     <td>Access modifier - visible to everyone</td>
 *     <td>The JVM is an external caller. If main were private, the JVM could not invoke it.</td>
 *   </tr>
 *   <tr>
 *     <td>{@code static}</td>
 *     <td>Belongs to the class, not to any instance</td>
 *     <td>The JVM calls main before any object of your class exists.
 *         There is no instance to call an instance method on, so main
 *         must be reachable without creating one.</td>
 *   </tr>
 *   <tr>
 *     <td>{@code void}</td>
 *     <td>Return type - this method returns nothing</td>
 *     <td>The JVM does not use a return value from main.</td>
 *   </tr>
 *   <tr>
 *     <td>{@code main}</td>
 *     <td>The method name</td>
 *     <td>Hard-coded contract with the JVM launcher.</td>
 *   </tr>
 *   <tr>
 *     <td>{@code String[] args}</td>
 *     <td>Array of Strings passed from the command line</td>
 *     <td>Allows the OS/user to pass runtime arguments to the program.</td>
 *   </tr>
 * </table>
 *
 * <hr>
 *
 * <h2>5. How {@code System.out.println} works</h2>
 *
 * <pre>
 *  System  (final class in java.lang, auto-imported)
 *    |
 *    +-- out  (public static PrintStream field, points to stdout)
 *         |
 *         +-- println(...)  1. converts arg to String
 *                           2. writes to output buffer
 *                           3. appends platform line separator
 *                           4. flushes buffer immediately
 * </pre>
 *
 * <hr>
 *
 * @author  LearningApp - Module 01
 * @version 1.0
 * @since   Java 21
 */
package module01_basics;

// java.lang is auto-imported, so System, String, Math etc. need no import.
// We import explicitly only what is NOT in java.lang.
import java.util.Arrays;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Comparator;

/**
 * Runnable theory class for Module 01.
 *
 * <p>Run this class directly and the console output will walk you through
 * each foundational concept in order.</p>
 */
public class Theory {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // 'static final' = compile-time constant.
    //   static -> belongs to the class, not any instance
    //   final  -> cannot be reassigned after initialisation
    // Convention: UPPER_SNAKE_CASE for constants.
    // -------------------------------------------------------------------------

    /** Separator line used to visually divide console sections. */
    private static final String SEPARATOR = "=".repeat(60);

    /** Sub-separator for nested points. */
    private static final String SUB_SEP = "-".repeat(60);

    // -------------------------------------------------------------------------
    // ENTRY POINT
    // public  -> JVM must be able to call this from outside the class
    // static  -> called before any Theory object is created; no instance needed
    // void    -> returns nothing to the JVM caller
    // main    -> the exact name the JVM launcher searches for
    // String[] args -> command-line arguments supplied at launch time
    // -------------------------------------------------------------------------

    /**
     * Program entry point.
     *
     * <p>Prints a structured walkthrough of Java foundational theory to stdout.</p>
     *
     * @param args command-line arguments (not required; demonstrated below)
     */
    public static void main(String[] args) {

        printSection("MODULE 01 - JAVA FOUNDATIONS: THEORY");
        System.out.println("  This program IS the lesson. Read the source and the output together.");
        System.out.println("  Source file: src/main/java/module01_basics/Theory.java");

        explainJvmJreJdk();
        explainCompilationVsExecution();
        explainClassAnatomy();
        explainMainSignature(args);
        explainSystemOutPrintln();

        printSection("END OF MODULE 01 - THEORY");
        System.out.println("  Next: module01_basics.Examples  ->  hands-on examples");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 1 - JVM / JRE / JDK
    // =========================================================================

    /**
     * Prints a console explanation of the JVM, JRE, and JDK layered model.
     *
     * <p>These three acronyms confuse almost every beginner. The key insight is
     * that they are nested: JDK contains JRE, JRE contains JVM.</p>
     */
    private static void explainJvmJreJdk() {
        printSection("CONCEPT 1 - JVM / JRE / JDK");

        System.out.println("  Three layers, three responsibilities:\n");

        System.out.println("  JVM  (Java Virtual Machine)");
        System.out.println("  |    The ENGINE. Executes bytecode (.class files).");
        System.out.println("  |    Manages memory: heap (objects), stack (method calls),");
        System.out.println("  |    metaspace (class metadata). Runs the Garbage Collector.");
        System.out.println("  |    Each OS has its own JVM - this is how 'Write Once, Run Anywhere' works.");
        System.out.println("  |");
        System.out.println("  JRE  (Java Runtime Environment)");
        System.out.println("  |    The JVM + the standard class library (java.lang, java.util, java.io...).");
        System.out.println("  |    Everything needed to RUN a Java program.");
        System.out.println("  |    End-users who only run your app need the JRE, not the JDK.");
        System.out.println("  |");
        System.out.println("  JDK  (Java Development Kit)");
        System.out.println("       The JRE + developer tools:");
        System.out.println("         javac    - the compiler (source -> bytecode)");
        System.out.println("         javadoc  - generates HTML docs from Javadoc comments");
        System.out.println("         jar      - packages .class files into a .jar archive");
        System.out.println("         jdb      - command-line debugger");
        System.out.println("         jshell   - interactive REPL (Java 9+)");
        System.out.println("         jconsole - JVM monitoring and management GUI");

        System.out.println();
        System.out.println("  RUNTIME CHECK - which JVM is running this code right now?");

        // System.getProperty() reads JVM system properties set at startup.
        String javaVersion = System.getProperty("java.version");
        String jvmName     = System.getProperty("java.vm.name");
        String jvmVendor   = System.getProperty("java.vendor");
        String osName      = System.getProperty("os.name");
        String osArch      = System.getProperty("os.arch");
        String javaHome    = System.getProperty("java.home");

        // %-20s = left-aligned string in a field of 20 characters
        System.out.printf("    %-20s %s%n", "Java Version:", javaVersion);
        System.out.printf("    %-20s %s%n", "JVM Name:",     jvmName);
        System.out.printf("    %-20s %s%n", "JVM Vendor:",   jvmVendor);
        System.out.printf("    %-20s %s%n", "OS / Arch:",    osName + " / " + osArch);
        System.out.printf("    %-20s %s%n", "Java Home:",    javaHome);
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 2 - COMPILATION VS EXECUTION
    // =========================================================================

    /**
     * Explains the two-phase lifecycle: source code to bytecode (compile),
     * then bytecode to native execution (run).
     *
     * <p>Compile-time errors are caught by {@code javac}.
     * Runtime errors (exceptions) are thrown by the JVM during execution.</p>
     */
    private static void explainCompilationVsExecution() {
        printSection("CONCEPT 2 - COMPILATION vs EXECUTION");

        System.out.println("  PHASE 1 - COMPILATION  (javac)");
        System.out.println(SUB_SEP);
        System.out.println("  Input  : Theory.java          (human-readable source code)");
        System.out.println("  Tool   : javac (part of JDK)");
        System.out.println("  Output : Theory.class         (platform-neutral bytecode)");
        System.out.println();
        System.out.println("  What javac does:");
        System.out.println("    1. Lexical analysis    - tokenises source into keywords, identifiers, literals");
        System.out.println("    2. Syntax analysis     - checks grammar rules (missing semicolons, braces...)");
        System.out.println("    3. Semantic analysis   - checks types, scopes, method signatures");
        System.out.println("    4. Bytecode generation - produces .class file with JVM instructions");
        System.out.println();
        System.out.println("  Compile-time errors are caught HERE. The program never runs.");
        System.out.println("  Example: int x = \"hello\";  // type mismatch - caught at compile time");
        System.out.println();

        System.out.println("  PHASE 2 - EXECUTION  (java / JVM)");
        System.out.println(SUB_SEP);
        System.out.println("  Input  : Theory.class");
        System.out.println("  Tool   : java launcher -> JVM");
        System.out.println();
        System.out.println("  JVM pipeline:");
        System.out.println("    1. Class Loader      - finds and loads Theory.class into memory");
        System.out.println("    2. Bytecode Verifier - ensures bytecode is safe and well-formed");
        System.out.println("    3. Interpreter       - executes bytecode instructions one by one");
        System.out.println("    4. JIT Compiler      - detects hot code paths, compiles to native machine code");
        System.out.println("    5. Garbage Collector - reclaims memory from unreachable objects");
        System.out.println();
        System.out.println("  Runtime errors (Exceptions) are thrown HERE during execution.");
        System.out.println("  Example: int[] a = new int[3]; a[5] = 1; // ArrayIndexOutOfBoundsException");
        System.out.println();

        // Live JVM memory stats — proves we are inside the JVM right now
        Runtime runtime = Runtime.getRuntime();
        long maxMemoryMB   = runtime.maxMemory()   / (1024 * 1024);
        long totalMemoryMB = runtime.totalMemory() / (1024 * 1024);
        long freeMemoryMB  = runtime.freeMemory()  / (1024 * 1024);
        int  cpuCores      = runtime.availableProcessors();

        System.out.println("  LIVE JVM RUNTIME STATS (this running process):");
        System.out.printf("    %-25s %d MB%n", "Max heap (-Xmx):",    maxMemoryMB);
        System.out.printf("    %-25s %d MB%n", "Current heap:",        totalMemoryMB);
        System.out.printf("    %-25s %d MB%n", "Free heap:",           freeMemoryMB);
        System.out.printf("    %-25s %d%n",    "Available CPU cores:", cpuCores);
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 3 - ANATOMY OF A JAVA CLASS
    // =========================================================================

    /**
     * Walks through the structural components every Java class can contain,
     * explaining the purpose and rules of each component.
     */
    private static void explainClassAnatomy() {
        printSection("CONCEPT 3 - ANATOMY OF A JAVA CLASS");

        System.out.println("  Every Java source file has this structure (in order):\n");

        System.out.println("  (a) PACKAGE DECLARATION  [optional, must be first non-comment line]");
        System.out.println("      package module01_basics;");
        System.out.println("      - Groups related classes together (like folders for classes)");
        System.out.println("      - Prevents naming collisions across large codebases");
        System.out.println("      - Must match the directory structure on disk");
        System.out.println();

        System.out.println("  (b) IMPORT STATEMENTS  [optional, after package]");
        System.out.println("      import java.util.Arrays;");
        System.out.println("      - Tells the compiler where to find classes you reference by short name");
        System.out.println("      - java.lang.* is always imported automatically (String, System, Math...)");
        System.out.println("      - Wildcard import (java.util.*) imports all public types in a package");
        System.out.println();

        System.out.println("  (c) CLASS DECLARATION");
        System.out.println("      public class Theory { ... }");
        System.out.println("      - 'public'  : visible to all other classes");
        System.out.println("      - 'class'   : keyword declaring this is a class");
        System.out.println("      - 'Theory'  : the class name; must match the filename (Theory.java)");
        System.out.println("      - Only ONE public class per .java file is allowed");
        System.out.println();

        System.out.println("  (d) FIELDS  (state / data)");
        System.out.println("      private static final String SEPARATOR = \"=\".repeat(60);");
        System.out.println("      - Declare data that the class holds");
        System.out.println("      - 'static' fields are shared across all instances");
        System.out.println("      - 'final' fields cannot be reassigned after initialisation");
        System.out.println();

        System.out.println("  (e) CONSTRUCTORS  (object creation)");
        System.out.println("      public Theory() { }");
        System.out.println("      - Called when 'new Theory()' is executed");
        System.out.println("      - Same name as the class, no return type");
        System.out.println("      - If you declare none, Java provides a default no-arg constructor");
        System.out.println();

        System.out.println("  (f) METHODS  (behaviour)");
        System.out.println("      private static void explainClassAnatomy() { ... }");
        System.out.println("      - Define what the class can DO");
        System.out.println("      - Signature = name + parameter types (not return type)");
        System.out.println("      - Overloading: same name, different parameter types");
        System.out.println();

        // Live reflection: the JVM knows the structure of every loaded class at runtime
        System.out.println("  LIVE REFLECTION - methods declared in THIS class right now:");
        try {
            // Theory.class is a class literal — gives us the Class object for Theory
            Method[] methods = Theory.class.getDeclaredMethods();

            // Sort by name for consistent output order
            Arrays.sort(methods, Comparator.comparing(Method::getName));

            for (Method method : methods) {
                String modifiers  = Modifier.toString(method.getModifiers());
                String returnType = method.getReturnType().getSimpleName();
                String name       = method.getName();

                StringBuilder params = new StringBuilder();
                Class<?>[] paramTypes = method.getParameterTypes();
                for (int i = 0; i < paramTypes.length; i++) {
                    if (i > 0) params.append(", ");
                    params.append(paramTypes[i].getSimpleName());
                }

                System.out.printf("    %-16s %-6s %s(%s)%n", modifiers, returnType, name, params);
            }
        } catch (Exception e) {
            System.out.println("    (reflection unavailable: " + e.getMessage() + ")");
        }
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 4 - THE MAIN METHOD SIGNATURE
    // =========================================================================

    /**
     * Dissects every token in {@code public static void main(String[] args)}
     * and demonstrates the {@code static} keyword with a live runnable example.
     *
     * <p>The {@code static} keyword is the most important one to understand here.
     * The live demo below uses {@link StaticDemo} to show exactly what the JVM
     * faces at startup: it has no object, so it can only call a static method.</p>
     *
     * @param args the command-line arguments forwarded from {@link #main(String[])}
     */
    private static void explainMainSignature(String[] args) {
        printSection("CONCEPT 4 - public static void main(String[] args)");

        System.out.println("  Token-by-token breakdown:\n");

        // --- public ---
        System.out.println("  public");
        System.out.println("    Access modifier. The JVM is an external caller - it lives outside");
        System.out.println("    your class. If main were private, the JVM could not invoke it.");
        System.out.println("    Rule: main MUST be public.");
        System.out.println();

        // --- static ---
        System.out.println("  static");
        System.out.println("    The JVM calls main before any object of your class is created.");
        System.out.println("    There is no instance to call an instance method on.");
        System.out.println("    'static' means: belongs to the class itself, not to any object.");
        System.out.println("    Rule: main MUST be static.");
        System.out.println();

        // -----------------------------------------------------------------------
        // LIVE DEMO: static vs instance method
        //
        // StaticDemo (defined at the bottom of this file, outside Theory) has:
        //   staticMethod()   -> belongs to the CLASS  -> callable without 'new'
        //   instanceMethod() -> belongs to an OBJECT  -> requires 'new StaticDemo()' first
        //
        // This mirrors exactly what the JVM faces at startup:
        //   - No object of your class exists yet
        //   - So main() MUST be static (reachable via the class, not an instance)
        // -----------------------------------------------------------------------
        System.out.println("  LIVE DEMO - static vs instance method:");
        System.out.println("  (See class StaticDemo at the bottom of Theory.java)");
        System.out.println();

        // Step 1: Call the static method — no object needed, class name is enough
        System.out.println("    Step 1: Call StaticDemo.staticMethod() -- no object created yet:");
        StaticDemo.staticMethod();   // works without 'new StaticDemo()' — just like main()
        System.out.println();

        // Step 2: Try to call the instance method — must create an object first
        System.out.println("    Step 2: Call instanceMethod() -- must create an object first:");
        StaticDemo demo = new StaticDemo();  // object is now allocated on the heap
        demo.instanceMethod();               // only now can we call the instance method
        System.out.println();

        System.out.println("    Conclusion:");
        System.out.println("      The JVM has NO object when it starts your program.");
        System.out.println("      It can only call a method that belongs to the CLASS (static).");
        System.out.println("      That is why main() must be static — same reason staticMethod()");
        System.out.println("      above needed no 'new', but instanceMethod() did.");
        System.out.println();

        // --- void ---
        System.out.println("  void");
        System.out.println("    Return type. The JVM does not use a return value from main.");
        System.out.println("    To signal an exit code to the operating system, use:");
        System.out.println("      System.exit(0);   // 0 = success");
        System.out.println("      System.exit(1);   // non-zero = error");
        System.out.println("    Rule: main MUST return void.");
        System.out.println();

        // --- main ---
        System.out.println("  main");
        System.out.println("    The method name. This is a hard-coded contract with the JVM launcher.");
        System.out.println("    The 'java' command specifically searches for a method named 'main'");
        System.out.println("    with exactly this signature. Any other name is ignored as an entry point.");
        System.out.println();

        // --- String[] args ---
        System.out.println("  String[] args");
        System.out.println("    An array of String values passed from the command line at launch.");
        System.out.println("    Example: java module01_basics.Theory hello world 42");
        System.out.println("    Gives:   args[0]=\"hello\", args[1]=\"world\", args[2]=\"42\"");
        System.out.println("    Note: args[0] is NOT the program name (unlike C/C++).");
        System.out.println("    The array is never null but may be empty (length 0).");
        System.out.println();

        // Live args check
        System.out.println("  LIVE ARGS CHECK - arguments received by this run:");
        if (args == null || args.length == 0) {
            System.out.println("    No arguments were passed. args.length = 0");
            System.out.println("    Try: java module01_basics.Theory hello world");
        } else {
            System.out.println("    args.length = " + args.length);
            for (int i = 0; i < args.length; i++) {
                System.out.println("    args[" + i + "] = \"" + args[i] + "\"");
            }
        }
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 5 - System.out.println
    // =========================================================================

    /**
     * Explains the chain {@code System -> out -> println} and demonstrates
     * the different print variants available on {@link java.io.PrintStream}.
     */
    private static void explainSystemOutPrintln() {
        printSection("CONCEPT 5 - How System.out.println Works");
        System.out.println("  Breaking down the chain: System . out . println(...)\n");

        System.out.println("  System");
        System.out.println("    A final class in java.lang (auto-imported).");
        System.out.println("    Contains utility fields and methods for interacting with the");
        System.out.println("    environment: standard streams, array copy, current time, GC, exit.");
        System.out.println("    You cannot instantiate System (its constructor is private).");
        System.out.println();

        System.out.println("  System.out");
        System.out.println("    A public static field of type java.io.PrintStream.");
        System.out.println("    Initialised by the JVM to point to the process's standard output (stdout).");
        System.out.println("    On most systems this is the terminal.");
        System.out.println("    System.err is the standard error stream (stderr) - same type.");
        System.out.println();

        System.out.println("  println(...)");
        System.out.println("    A method on PrintStream. Overloaded for every primitive type and Object.");
        System.out.println("    Steps:");
        System.out.println("      1. Converts argument to String (calls .toString() on objects)");
        System.out.println("      2. Writes characters to the output stream buffer");
        System.out.println("      3. Appends the platform line separator (\\n or \\r\\n)");
        System.out.println("      4. Flushes the buffer so output appears immediately");
        System.out.println();

        System.out.println("  LIVE DEMO - print variants:\n");

        System.out.print("    print() with no newline -> ");
        System.out.print("still on the same line -> ");
        System.out.println("println() ends the line here");

        System.out.println("    println(boolean) : " + true);
        System.out.println("    println(int)     : " + 42);
        System.out.println("    println(double)  : " + 3.14159);
        System.out.println("    println(char)    : " + 'J');
        System.out.println("    println(long)    : " + 9_876_543_210L);
        System.out.println("    println(Object)  : " + new Object());

        System.out.println();
        System.out.println("  printf() format specifiers:");
        System.out.printf("    %%s  (String)  : '%s'%n",   "hello");
        System.out.printf("    %%d  (integer) : '%d'%n",   42);
        System.out.printf("    %%f  (float)   : '%.2f'%n", 3.14159);
        System.out.printf("    %%b  (boolean) : '%b'%n",   true);
        System.out.printf("    %%10s (padded) : '%10s'%n", "right");
        System.out.printf("    %%-10s(padded) : '%-10s'%n","left");
        System.out.printf("    %%n  = platform line separator (use instead of \\n in printf)%n");

        System.out.println();
        System.out.println("  System.err - standard error stream:");
        System.err.println("    [STDERR] This line was written to System.err (standard error).");
        System.out.println("    In most terminals stderr and stdout appear interleaved.");
        System.out.println("    They can be redirected separately: java Theory 2>errors.log");
        System.out.println();

        String lineSep = System.lineSeparator();
        String lineSepDisplay = lineSep.replace("\r", "\\r").replace("\n", "\\n");
        System.out.println("  Platform line separator on this system: \"" + lineSepDisplay + "\"");
        System.out.println("  This is what println appends after every line.");
        System.out.println();
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
     *
     * <p>Keeping formatting logic in one place means changing the style
     * requires editing only this method — the DRY principle (Don't Repeat Yourself).</p>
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
// HELPER CLASS - StaticDemo
//
// Defined OUTSIDE the Theory class but in the SAME .java file.
// Java allows multiple non-public classes in one file.
// Only ONE class can be 'public', and it must match the filename (Theory.java).
//
// PURPOSE: Provide a concrete, runnable demonstration of the difference between
// a static method (belongs to the class) and an instance method (belongs to an
// object). This is used by explainMainSignature() to show WHY main() must be static.
// =============================================================================

/**
 * Minimal helper class used to demonstrate the {@code static} keyword.
 *
 * <p>The JVM faces this exact situation at startup: it has no object of your
 * class yet, so it can only invoke a method that belongs to the class itself
 * (i.e., a {@code static} method). That is why {@code main()} must be static.</p>
 */
class StaticDemo {

    /**
     * A STATIC method — belongs to the CLASS, not to any object.
     *
     * <p>Can be called as {@code StaticDemo.staticMethod()} without ever
     * writing {@code new StaticDemo()}. The JVM does the same with
     * {@code main()}: it calls it on the class before any object exists.</p>
     */
    static void staticMethod() {
        // 'this' does not exist here — there is no object, only the class.
        System.out.println("      [StaticDemo.staticMethod] Running on the CLASS directly.");
        System.out.println("      No StaticDemo object was created. 'this' keyword does not exist here.");
    }

    /**
     * An INSTANCE method — belongs to an OBJECT, not to the class.
     *
     * <p>Cannot be called until {@code new StaticDemo()} has been executed.
     * The JVM cannot call this at startup because no object exists yet —
     * which is exactly why {@code main()} cannot be an instance method.</p>
     */
    void instanceMethod() {
        // 'this' refers to the specific StaticDemo object created with 'new StaticDemo()'.
        // Each object gets its own execution context for instance methods.
        System.out.println("      [StaticDemo.instanceMethod] Running on an OBJECT (this = " + this + ").");
        System.out.println("      'new StaticDemo()' had to be called first before this could run.");
    }
}
