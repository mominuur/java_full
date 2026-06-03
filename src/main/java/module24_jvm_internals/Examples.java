package module24_jvm_internals;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

/**
 * Module 24 — JVM Internals: Examples
 *
 * <p>Six live demonstrations:
 * <ol>
 *   <li>Class.forName — load a class by name at runtime</li>
 *   <li>ClassLoader chain — walk the parent chain from application to bootstrap</li>
 *   <li>getDeclaredMethods — list all methods declared in a class</li>
 *   <li>Method.invoke — call a method reflectively</li>
 *   <li>Custom annotation @Logged — define and read at runtime</li>
 *   <li>Runtime memory stats — heap usage via Runtime.getRuntime()</li>
 * </ol>
 *
 * @since Java 21
 */
public class Examples {

    private static final String SEPARATOR = "=".repeat(60);

    // -------------------------------------------------------------------------
    // Custom annotation used in example 5
    // -------------------------------------------------------------------------

    /** Marks a method as logged; readable at runtime via reflection. */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface Logged {
        String level() default "INFO";
        String description() default "";
    }

    // -------------------------------------------------------------------------
    // Sample class used for reflection demonstrations
    // -------------------------------------------------------------------------

    /** Simple calculator used as a reflection target. */
    static class Calculator {
        public int add(int a, int b)      { return a + b; }
        public int multiply(int a, int b) { return a * b; }
        private int secret()              { return 99; }

        @Logged(level = "DEBUG", description = "Divides two numbers")
        public double divide(double a, double b) {
            if (b == 0) throw new ArithmeticException("Division by zero");
            return a / b;
        }
    }

    // -------------------------------------------------------------------------
    // MAIN
    // -------------------------------------------------------------------------

    public static void main(String[] args) throws Exception {
        printHeader();
        showClassForName();
        showClassLoaderChain();
        showGetDeclaredMethods();
        showMethodInvoke();
        showAnnotationReading();
        showMemoryStats();
        printSection("END OF MODULE 24 — EXAMPLES  |  Next: Challenge");
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 1 — Class.forName
    // Loads a class by its fully-qualified name at runtime.
    // Returns the Class<?> object; triggers static initializers.
    // Throws ClassNotFoundException if the name is wrong or class is not on classpath.
    // -------------------------------------------------------------------------
    private static void showClassForName() throws Exception {
        printSection("EXAMPLE 1 — Class.forName");
        Class<?> stringClass  = Class.forName("java.lang.String");
        Class<?> calcClass    = Class.forName("module24_jvm_internals.Examples$Calculator");

        System.out.println("  Loaded class             : " + stringClass.getName());
        System.out.println("  Simple name              : " + stringClass.getSimpleName());
        System.out.println("  Is interface?            : " + stringClass.isInterface());
        System.out.println("  Superclass               : " + stringClass.getSuperclass().getName());
        System.out.println();
        System.out.println("  Loaded inner class       : " + calcClass.getName());
        System.out.println("  Declared methods count   : " + calcClass.getDeclaredMethods().length);
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 2 — ClassLoader chain
    // Every class has a classloader. Walking getParent() reveals the hierarchy:
    //   Application -> Platform -> Bootstrap (null in Java 9+).
    // -------------------------------------------------------------------------
    private static void showClassLoaderChain() {
        printSection("EXAMPLE 2 — ClassLoader Chain");
        ClassLoader cl = Examples.class.getClassLoader();
        int level = 0;
        while (cl != null) {
            System.out.printf("  Level %d: %s%n", level++, cl);
            cl = cl.getParent();
        }
        System.out.printf("  Level %d: Bootstrap ClassLoader (null — built into JVM)%n", level);
        System.out.println();
        System.out.println("  String.class loader      : " + String.class.getClassLoader()
                + " (null = Bootstrap)");
        System.out.println("  int[].class loader       : " + int[].class.getClassLoader()
                + " (primitives have no loader)");
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 3 — getDeclaredMethods
    // Returns all methods declared directly in the class (any access modifier).
    // Does NOT include inherited methods. Use getMethods() for public + inherited.
    // -------------------------------------------------------------------------
    private static void showGetDeclaredMethods() {
        printSection("EXAMPLE 3 — getDeclaredMethods");
        Method[] methods = Calculator.class.getDeclaredMethods();
        System.out.println("  Calculator declared methods (" + methods.length + "):");
        for (Method m : methods) {
            StringBuilder sig = new StringBuilder("    ");
            sig.append(m.getReturnType().getSimpleName()).append("  ");
            sig.append(m.getName()).append("(");
            Class<?>[] params = m.getParameterTypes();
            for (int i = 0; i < params.length; i++) {
                if (i > 0) sig.append(", ");
                sig.append(params[i].getSimpleName());
            }
            sig.append(")");
            System.out.println(sig);
        }
        System.out.println();
        System.out.println("  getMethods() count (public + inherited): "
                + Calculator.class.getMethods().length);
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 4 — Method.invoke
    // Calls a method reflectively on an instance.
    // setAccessible(true) bypasses private/protected access control.
    // invoke() returns Object; cast or unbox as needed.
    // -------------------------------------------------------------------------
    private static void showMethodInvoke() throws Exception {
        printSection("EXAMPLE 4 — Method.invoke");
        Calculator calc = new Calculator();

        // Public method — no setAccessible needed
        Method addMethod = Calculator.class.getMethod("add", int.class, int.class);
        Object result = addMethod.invoke(calc, 15, 27);
        System.out.println("  invoke add(15, 27)       : " + result);

        // Private method — must call setAccessible(true)
        Method secretMethod = Calculator.class.getDeclaredMethod("secret");
        secretMethod.setAccessible(true);
        Object secret = secretMethod.invoke(calc);
        System.out.println("  invoke private secret()  : " + secret);

        // Method with return type double
        Method divMethod = Calculator.class.getMethod("divide", double.class, double.class);
        Object divResult = divMethod.invoke(calc, 10.0, 4.0);
        System.out.println("  invoke divide(10.0, 4.0) : " + divResult);

        // Reflective exception wrapping
        try {
            divMethod.invoke(calc, 5.0, 0.0);
        } catch (java.lang.reflect.InvocationTargetException ite) {
            System.out.println("  InvocationTargetException: "
                    + ite.getCause().getClass().getSimpleName()
                    + " — " + ite.getCause().getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 5 — Custom annotation @Logged read at runtime
    // @Retention(RUNTIME) makes the annotation available via reflection.
    // isAnnotationPresent() checks existence; getAnnotation() retrieves it.
    // -------------------------------------------------------------------------
    private static void showAnnotationReading() throws Exception {
        printSection("EXAMPLE 5 — Custom @Logged Annotation");
        Method[] methods = Calculator.class.getDeclaredMethods();
        System.out.println("  Scanning Calculator methods for @Logged:");
        for (Method m : methods) {
            if (m.isAnnotationPresent(Logged.class)) {
                Logged logged = m.getAnnotation(Logged.class);
                System.out.println("    Found on : " + m.getName());
                System.out.println("    level    : " + logged.level());
                System.out.println("    desc     : " + logged.description());
            }
        }
        System.out.println();
        System.out.println("  Methods WITHOUT @Logged:");
        for (Method m : methods) {
            if (!m.isAnnotationPresent(Logged.class)) {
                System.out.println("    " + m.getName() + " — no @Logged");
            }
        }
    }

    // -------------------------------------------------------------------------
    // EXAMPLE 6 — Runtime memory stats
    // Runtime.getRuntime() provides JVM process-level information:
    //   totalMemory() — current heap size committed to the JVM process
    //   freeMemory()  — unused portion of the committed heap
    //   maxMemory()   — maximum heap the JVM will ever use (-Xmx)
    //   usedMemory    — totalMemory - freeMemory (currently in use)
    //   availableProcessors() — logical CPU cores visible to the JVM
    // -------------------------------------------------------------------------
    private static void showMemoryStats() {
        printSection("EXAMPLE 6 — Runtime Memory Stats");
        Runtime rt = Runtime.getRuntime();
        long mb = 1024L * 1024L;
        long total = rt.totalMemory();
        long free  = rt.freeMemory();
        long max   = rt.maxMemory();
        long used  = total - free;

        System.out.printf("  maxMemory   (-Xmx)       : %6d MB%n", max   / mb);
        System.out.printf("  totalMemory (committed)  : %6d MB%n", total / mb);
        System.out.printf("  freeMemory  (unused heap): %6d MB%n", free  / mb);
        System.out.printf("  usedMemory  (total-free) : %6d MB%n", used  / mb);
        System.out.printf("  availableProcessors      : %6d%n",    rt.availableProcessors());
        System.out.println();
        System.out.println("  Tip: call System.gc() before measuring to reduce noise,");
        System.out.println("       but GC is only a hint — the JVM may ignore it.");
    }

    // -------------------------------------------------------------------------
    // UTILITY
    // -------------------------------------------------------------------------

    /** Prints the module header. */
    private static void printHeader() {
        System.out.println();
        System.out.println(SEPARATOR);
        String title = "MODULE 24 — JVM INTERNALS: EXAMPLES";
        int pad = Math.max(0, (SEPARATOR.length() - title.length()) / 2);
        System.out.println(" ".repeat(pad) + title);
        System.out.println(SEPARATOR);
    }

    /** Prints a centred section header surrounded by separator lines. */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int pad = Math.max(0, (SEPARATOR.length() - title.length()) / 2);
        System.out.println(" ".repeat(pad) + title);
        System.out.println(SEPARATOR);
    }
}
