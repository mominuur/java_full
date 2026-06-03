package module24_jvm_internals;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

/**
 * Module 24 — JVM Internals: Theory
 *
 * <p>Six core JVM concepts:
 *
 * <ol>
 *   <li>Class Loading     — bootstrap / extension / application classloaders, delegation model</li>
 *   <li>Bytecode          — javap -c output, JVM instruction set overview</li>
 *   <li>JIT Compilation   — C1 / C2 compilers, tiered compilation, deoptimization</li>
 *   <li>Reflection        — Class.forName, getDeclaredMethods, invoke</li>
 *   <li>Annotations       — retention policies, custom annotation processing at runtime</li>
 *   <li>Module System     — Java 9+ JPMS, module-info.java overview</li>
 * </ol>
 *
 * @since Java 21
 */
public class Theory {

    private static final String SEPARATOR = "=".repeat(60);

    /** Entry point — runs all six concept explanations in order. */
    public static void main(String[] args) throws Exception {
        printSection("MODULE 24 — JVM INTERNALS: THEORY");
        explainClassLoading();
        explainBytecode();
        explainJIT();
        explainReflection();
        explainAnnotations();
        explainModuleSystem();
        printSection("END OF MODULE 24 — THEORY  |  Next: Examples");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 1 — CLASS LOADING
    // The JVM loads .class files on demand through a three-tier classloader hierarchy.
    //
    //   Bootstrap ClassLoader  — built into the JVM (C++); loads rt.jar / java.base
    //                            (java.lang.*, java.util.*, etc.). Has no Java parent.
    //   Extension ClassLoader  — (Platform CL in Java 9+) loads java.ext.dirs or
    //                            named platform modules (java.sql, java.xml, etc.).
    //   Application ClassLoader— loads classes from the user classpath (-cp / CLASSPATH).
    //                            This is the classloader for your own code.
    //
    // Delegation model (parent-first):
    //   When a class is requested, the classloader delegates UP to its parent first.
    //   Only if the parent cannot find the class does the child attempt to load it.
    //   This prevents user code from shadowing core JDK classes (e.g. java.lang.String).
    //
    // Custom ClassLoaders override findClass() to load bytes from non-standard sources
    // (network, encrypted jars, databases). Used by OSGi, app servers, hot-reload tools.
    // -------------------------------------------------------------------------
    private static void explainClassLoading() {
        printSection("CONCEPT 1 — CLASS LOADING");
        System.out.println("  Hierarchy (parent -> child):");
        System.out.println("    Bootstrap ClassLoader  : loads java.base (String, Object, ...)");
        System.out.println("    Platform ClassLoader   : loads platform modules (java.sql, ...)");
        System.out.println("    Application ClassLoader: loads your classpath classes");
        System.out.println();
        System.out.println("  Delegation model (parent-first):");
        System.out.println("    1. Child asks parent to load the class.");
        System.out.println("    2. Parent delegates to its own parent recursively.");
        System.out.println("    3. If no parent can load it, the child tries itself.");
        System.out.println("    -> Prevents user code from replacing java.lang.String.");
        System.out.println();
        ClassLoader cl = Theory.class.getClassLoader();
        System.out.println("  Theory.class loader      : " + cl);
        System.out.println("  Parent                   : " + (cl != null ? cl.getParent() : "Bootstrap"));
        System.out.println("  String.class loader      : " + String.class.getClassLoader()
                + " (null = Bootstrap)");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 2 — BYTECODE
    // Java source is compiled by javac into platform-neutral bytecode (.class files).
    // The JVM interprets or JIT-compiles this bytecode at runtime.
    //
    // Inspect bytecode with:  javap -c MyClass.class
    //                         javap -verbose MyClass.class  (full constant pool)
    //
    // Key JVM instructions (stack-based architecture):
    //   iconst_<n>   — push int constant n onto operand stack
    //   iload_<n>    — push local variable slot n (int) onto stack
    //   istore_<n>   — pop top of stack into local variable slot n
    //   iadd         — pop two ints, push their sum
    //   invokevirtual— call an instance method (virtual dispatch)
    //   invokestatic — call a static method (no dispatch)
    //   invokespecial— call constructor or super method
    //   invokedynamic— runtime-linked call site (lambdas, string concat in Java 9+)
    //   getstatic    — push a static field value
    //   return / ireturn / areturn — return void / int / reference from method
    //
    // Example: int add(int a, int b) { return a + b; }
    //   0: iload_1   (push a)
    //   1: iload_2   (push b)
    //   2: iadd      (pop a,b; push a+b)
    //   3: ireturn   (return top of stack)
    // -------------------------------------------------------------------------
    private static void explainBytecode() {
        printSection("CONCEPT 2 — BYTECODE");
        System.out.println("  javap -c MyClass.class  -> disassembles bytecode instructions.");
        System.out.println("  javap -verbose          -> includes constant pool, stack depth.");
        System.out.println();
        System.out.println("  Common instructions (stack-based VM):");
        System.out.println("    iconst_<n>    push int constant");
        System.out.println("    iload_<n>     push local variable (int)");
        System.out.println("    istore_<n>    pop into local variable");
        System.out.println("    iadd          pop two ints, push sum");
        System.out.println("    invokevirtual virtual method call (instance)");
        System.out.println("    invokestatic  static method call");
        System.out.println("    invokedynamic runtime-linked call (lambdas, concat)");
        System.out.println("    getstatic     push static field value");
        System.out.println("    ireturn       return int from method");
        System.out.println();
        System.out.println("  Example — int add(int a, int b) { return a + b; }");
        System.out.println("    0: iload_1   (push a)");
        System.out.println("    1: iload_2   (push b)");
        System.out.println("    2: iadd");
        System.out.println("    3: ireturn");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 3 — JIT COMPILATION
    // The JVM starts by interpreting bytecode, then identifies hot methods
    // (frequently executed) and compiles them to native machine code at runtime.
    //
    // Tiered compilation (default since Java 8):
    //   Level 0 — Interpreter: pure interpretation, no profiling overhead.
    //   Level 1 — C1 simple: compiled without profiling (trivial methods).
    //   Level 2 — C1 limited: compiled with limited profiling.
    //   Level 3 — C1 full:    compiled with full profiling data collection.
    //   Level 4 — C2:         server compiler; aggressive optimisations using
    //                         profile data (inlining, loop unrolling, escape analysis).
    //
    // Key optimisations performed by C2:
    //   Inlining         — replaces method call with method body (eliminates call overhead).
    //   Loop unrolling   — duplicates loop body to reduce branch overhead.
    //   Escape analysis  — if an object never leaves a method, allocate it on the stack.
    //   Dead code elim.  — removes branches that profiling shows are never taken.
    //
    // Deoptimization: if a speculative optimisation is invalidated (e.g. a new subclass
    // is loaded that breaks a monomorphic call site), the JVM reverts to interpreted mode
    // and recompiles with updated profile data. This is transparent to the programmer.
    //
    // Flags: -XX:+PrintCompilation  shows methods being JIT-compiled.
    //        -XX:+UnlockDiagnosticVMOptions -XX:+PrintInlining  shows inlining decisions.
    // -------------------------------------------------------------------------
    private static void explainJIT() {
        printSection("CONCEPT 3 — JIT COMPILATION");
        System.out.println("  Tiered compilation levels:");
        System.out.println("    0 — Interpreter (no compilation)");
        System.out.println("    1 — C1 simple   (no profiling)");
        System.out.println("    2 — C1 limited  (limited profiling)");
        System.out.println("    3 — C1 full     (full profiling)");
        System.out.println("    4 — C2 server   (aggressive native optimisation)");
        System.out.println();
        System.out.println("  C2 optimisations: inlining, loop unrolling,");
        System.out.println("    escape analysis, dead-code elimination.");
        System.out.println();
        System.out.println("  Deoptimization: speculative optimisation invalidated");
        System.out.println("    (e.g. new subclass loaded) -> revert to interpreter");
        System.out.println("    -> recompile with updated profile. Transparent.");
        System.out.println();
        System.out.println("  Useful flags:");
        System.out.println("    -XX:+PrintCompilation       (show compiled methods)");
        System.out.println("    -XX:+PrintInlining          (show inlining decisions)");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 4 — REFLECTION
    // Reflection allows inspecting and manipulating classes, methods, fields,
    // and constructors at runtime without knowing them at compile time.
    //
    //   Class.forName("pkg.MyClass")  — loads and returns the Class object.
    //   clazz.getDeclaredMethods()    — all methods declared in the class (any access).
    //   clazz.getMethods()            — all public methods including inherited ones.
    //   method.setAccessible(true)    — bypasses access control (private/protected).
    //   method.invoke(instance, args) — calls the method reflectively.
    //   clazz.getDeclaredFields()     — all fields (including private).
    //   clazz.getConstructor(...)     — get a specific constructor.
    //
    // Use cases: dependency injection (Spring), serialisation, test frameworks,
    //            ORM mapping, plugin systems, annotation processors.
    //
    // Cost: reflection is slower than direct calls due to security checks and
    //       lack of JIT inlining. Cache Method/Field objects; avoid in hot loops.
    // -------------------------------------------------------------------------
    private static void explainReflection() throws Exception {
        printSection("CONCEPT 4 — REFLECTION");
        System.out.println("  Class.forName(name)       — load class by fully-qualified name");
        System.out.println("  getDeclaredMethods()      — all methods in this class (any access)");
        System.out.println("  getMethods()              — all public methods incl. inherited");
        System.out.println("  method.setAccessible(true)— bypass private/protected access");
        System.out.println("  method.invoke(obj, args)  — call method reflectively");
        System.out.println();
        Class<?> clazz = Class.forName("java.lang.StringBuilder");
        Method appendInt = clazz.getMethod("append", int.class);
        System.out.println("  Class loaded             : " + clazz.getName());
        System.out.println("  Method found             : " + appendInt.getName()
                + "(" + appendInt.getParameterTypes()[0].getSimpleName() + ")");
        Object sb = clazz.getDeclaredConstructor().newInstance();
        appendInt.invoke(sb, 42);
        System.out.println("  invoke append(42) result : " + sb);
        System.out.println();
        System.out.println("  Cost: slower than direct calls — cache Method objects,");
        System.out.println("        avoid reflection in tight loops.");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 5 — ANNOTATIONS
    // Annotations are metadata attached to classes, methods, fields, or parameters.
    // They do not change program logic directly but are read by tools and frameworks.
    //
    // Retention policies (@Retention):
    //   SOURCE   — discarded by javac; only visible in source (e.g. @Override).
    //   CLASS    — stored in .class file but NOT available at runtime (default).
    //   RUNTIME  — stored in .class AND available via reflection at runtime.
    //              Required for Spring @Autowired, JUnit @Test, etc.
    //
    // @Target restricts where an annotation may be applied:
    //   ElementType.METHOD, FIELD, TYPE, PARAMETER, CONSTRUCTOR, ...
    //
    // Reading annotations at runtime:
    //   method.isAnnotationPresent(MyAnnotation.class)
    //   method.getAnnotation(MyAnnotation.class)
    //   method.getAnnotations()  — all annotations on the element
    //
    // Custom annotation example (see @Logged below):
    //   @Retention(RUNTIME) @Target(METHOD) public @interface Logged { String value(); }
    // -------------------------------------------------------------------------

    /** Example custom annotation used in the explainAnnotations() demonstration. */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface Logged {
        String value() default "INFO";
    }

    @Logged("DEBUG")
    private static void annotatedMethod() { /* marker method for demo */ }

    private static void explainAnnotations() throws Exception {
        printSection("CONCEPT 5 — ANNOTATIONS");
        System.out.println("  Retention policies:");
        System.out.println("    SOURCE  — javac discards it (e.g. @Override, @SuppressWarnings)");
        System.out.println("    CLASS   — in .class file, NOT at runtime (default)");
        System.out.println("    RUNTIME — in .class AND readable via reflection at runtime");
        System.out.println();
        System.out.println("  @Target restricts where annotation may appear:");
        System.out.println("    METHOD, FIELD, TYPE, PARAMETER, CONSTRUCTOR, ...");
        System.out.println();
        Method m = Theory.class.getDeclaredMethod("annotatedMethod");
        Logged logged = m.getAnnotation(Logged.class);
        System.out.println("  @Logged found on annotatedMethod : " + (logged != null));
        System.out.println("  @Logged value()                  : " + logged.value());
        System.out.println();
        System.out.println("  All annotations on annotatedMethod:");
        for (Annotation a : m.getAnnotations()) {
            System.out.println("    " + a);
        }
    }

    // -------------------------------------------------------------------------
    // CONCEPT 6 — MODULE SYSTEM (JPMS — Java Platform Module System, Java 9+)
    // Before Java 9, the JDK was a monolithic classpath with no encapsulation
    // between packages. Any code could access any public class in any jar.
    //
    // JPMS introduces named modules defined by module-info.java at the source root:
    //
    //   module com.example.myapp {
    //       requires java.sql;           // compile + runtime dependency
    //       requires transitive java.logging; // re-exported to dependents
    //       exports com.example.api;     // makes package visible to other modules
    //       opens   com.example.impl to spring.core; // allows reflection by spring
    //       uses    com.example.spi.Plugin;           // ServiceLoader consumer
    //       provides com.example.spi.Plugin           // ServiceLoader provider
    //           with com.example.impl.DefaultPlugin;
    //   }
    //
    // Key benefits:
    //   Strong encapsulation — internal packages are hidden unless explicitly exported.
    //   Reliable configuration — missing modules fail at startup, not at runtime.
    //   Smaller JREs — jlink can bundle only the modules your app needs.
    //
    // Unnamed module: code on the classpath (no module-info.java) lives in the
    // unnamed module, which can read all named modules but cannot be read by them.
    // -------------------------------------------------------------------------
    private static void explainModuleSystem() {
        printSection("CONCEPT 6 — MODULE SYSTEM (JPMS)");
        System.out.println("  module-info.java at source root defines a named module.");
        System.out.println();
        System.out.println("  Directives:");
        System.out.println("    requires <module>           — compile + runtime dependency");
        System.out.println("    requires transitive <module>— re-exported to dependents");
        System.out.println("    exports <package>           — makes package visible externally");
        System.out.println("    opens <package> to <module> — allows deep reflection");
        System.out.println("    uses / provides             — ServiceLoader integration");
        System.out.println();
        System.out.println("  Benefits:");
        System.out.println("    Strong encapsulation  — internals hidden unless exported");
        System.out.println("    Reliable config       — missing modules fail at startup");
        System.out.println("    Smaller JREs          — jlink bundles only needed modules");
        System.out.println();
        Module thisModule = Theory.class.getModule();
        System.out.println("  This class module         : " + thisModule.getName()
                + (thisModule.isNamed() ? " (named)" : " (unnamed — classpath)"));
        System.out.println("  java.lang module          : " + String.class.getModule().getName());
    }

    // -------------------------------------------------------------------------
    // UTILITY
    // -------------------------------------------------------------------------

    /** Prints a centred section header surrounded by separator lines. */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int pad = Math.max(0, (SEPARATOR.length() - title.length()) / 2);
        System.out.println(" ".repeat(pad) + title);
        System.out.println(SEPARATOR);
    }
}
