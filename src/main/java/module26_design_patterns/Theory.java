package module26_design_patterns;

/**
 * Module 26 - Design Patterns: Theory
 *
 * <p>Run this class to walk through six core design-pattern concepts.
 * Each concept is explained in comments and demonstrated via console output.</p>
 *
 * <p>Topics covered:
 * <ul>
 *   <li>Creational patterns: Singleton, Factory, Builder, Prototype</li>
 *   <li>Structural patterns: Adapter, Decorator, Facade, Proxy</li>
 *   <li>Behavioral patterns: Observer, Strategy, Command, Template Method</li>
 *   <li>When to use which pattern (decision guide)</li>
 *   <li>Anti-patterns: God class, Singleton abuse, premature optimization</li>
 *   <li>Modern Java idioms: records, sealed classes, lambdas as Strategy</li>
 * </ul>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   Java 21
 */
public class Theory {

    private static final String SEPARATOR = "=".repeat(65);

    public static void main(String[] args) {
        printSection("MODULE 26 - DESIGN PATTERNS: THEORY");
        System.out.println("  Source: src/main/java/module26_design_patterns/Theory.java");

        explainCreational();
        explainStructural();
        explainBehavioral();
        explainWhenToUse();
        explainAntiPatterns();
        explainModernJava();

        printSection("END OF MODULE 26 - THEORY");
        System.out.println("  Next: module26_design_patterns.Examples");
    }

    // =========================================================================
    // CONCEPT 1 - CREATIONAL PATTERNS
    // =========================================================================

    /**
     * Creational patterns deal with object creation mechanisms, aiming to create
     * objects in a manner suitable to the situation.
     *
     * <pre>
     *  SINGLETON   - one instance, global access point
     *  FACTORY     - delegate instantiation to a subclass or method
     *  BUILDER     - construct complex objects step by step
     *  PROTOTYPE   - clone an existing object instead of creating from scratch
     * </pre>
     */
    private static void explainCreational() {
        printSection("CONCEPT 1 - CREATIONAL PATTERNS");

        System.out.println("  Goal: control HOW objects are created.\n");

        System.out.println("  SINGLETON");
        System.out.println("    Ensures only ONE instance of a class exists in the JVM.");
        System.out.println("    Use: shared config, connection pools, logging services.");
        System.out.println("    Key: private constructor + static getInstance() method.");
        System.out.println("    Thread-safe version uses double-checked locking or an enum.");
        System.out.println();

        System.out.println("  FACTORY METHOD");
        System.out.println("    Defines an interface for creating an object, but lets");
        System.out.println("    subclasses or a factory method decide which class to instantiate.");
        System.out.println("    Use: when the exact type is determined at runtime.");
        System.out.println("    Key: replaces 'new ConcreteType()' with factory.create(type).");
        System.out.println();

        System.out.println("  BUILDER");
        System.out.println("    Separates the construction of a complex object from its representation.");
        System.out.println("    Use: objects with many optional fields (avoids telescoping constructors).");
        System.out.println("    Key: fluent API — new Builder().setA(x).setB(y).build().");
        System.out.println("    Java records with compact constructors are a lightweight alternative.");
        System.out.println();

        System.out.println("  PROTOTYPE");
        System.out.println("    Creates new objects by copying (cloning) an existing instance.");
        System.out.println("    Use: when object creation is expensive and a similar object exists.");
        System.out.println("    Key: implement Cloneable or provide a copy constructor.");
        System.out.println("    Beware: shallow vs deep copy — nested objects may be shared.");
    }

    // =========================================================================
    // CONCEPT 2 - STRUCTURAL PATTERNS
    // =========================================================================

    /**
     * Structural patterns deal with object composition, creating relationships
     * between objects to form larger structures.
     *
     * <pre>
     *  ADAPTER   - convert one interface to another
     *  DECORATOR - add behaviour without subclassing
     *  FACADE    - simplified interface to a complex subsystem
     *  PROXY     - control access to another object
     * </pre>
     */
    private static void explainStructural() {
        printSection("CONCEPT 2 - STRUCTURAL PATTERNS");

        System.out.println("  Goal: compose objects into larger, flexible structures.\n");

        System.out.println("  ADAPTER");
        System.out.println("    Converts the interface of a class into another interface clients expect.");
        System.out.println("    Use: integrating legacy code or third-party libraries.");
        System.out.println("    Key: wraps the adaptee, exposes the target interface.");
        System.out.println("    Java example: Arrays.asList() adapts an array to a List.");
        System.out.println();

        System.out.println("  DECORATOR");
        System.out.println("    Attaches additional responsibilities to an object dynamically.");
        System.out.println("    Use: adding features (logging, caching, validation) without subclassing.");
        System.out.println("    Key: wraps the original object and delegates, then adds behaviour.");
        System.out.println("    Java example: BufferedReader wrapping FileReader.");
        System.out.println();

        System.out.println("  FACADE");
        System.out.println("    Provides a simplified interface to a complex subsystem.");
        System.out.println("    Use: hiding complexity of libraries, frameworks, or APIs.");
        System.out.println("    Key: one entry-point class that orchestrates many subsystem calls.");
        System.out.println("    Java example: javax.faces.context.FacesContext.");
        System.out.println();

        System.out.println("  PROXY");
        System.out.println("    Provides a surrogate or placeholder to control access to an object.");
        System.out.println("    Use: lazy loading, access control, remote objects, caching.");
        System.out.println("    Key: same interface as the real subject; client is unaware.");
        System.out.println("    Java example: java.lang.reflect.Proxy (dynamic proxies).");
    }

    // =========================================================================
    // CONCEPT 3 - BEHAVIORAL PATTERNS
    // =========================================================================

    /**
     * Behavioral patterns deal with communication and responsibility between objects.
     *
     * <pre>
     *  OBSERVER        - notify dependents of state changes
     *  STRATEGY        - swap algorithms at runtime
     *  COMMAND         - encapsulate a request as an object
     *  TEMPLATE METHOD - define skeleton of algorithm, defer steps to subclasses
     * </pre>
     */
    private static void explainBehavioral() {
        printSection("CONCEPT 3 - BEHAVIORAL PATTERNS");

        System.out.println("  Goal: define how objects communicate and share responsibility.\n");

        System.out.println("  OBSERVER");
        System.out.println("    Defines a one-to-many dependency: when one object changes state,");
        System.out.println("    all its dependents are notified automatically.");
        System.out.println("    Use: event systems, MVC (Model notifies View), reactive streams.");
        System.out.println("    Key: Subject holds a list of Observers; calls observer.update().");
        System.out.println();

        System.out.println("  STRATEGY");
        System.out.println("    Defines a family of algorithms, encapsulates each one, and makes");
        System.out.println("    them interchangeable at runtime.");
        System.out.println("    Use: sorting, compression, payment processing, routing.");
        System.out.println("    Key: in modern Java, a @FunctionalInterface + lambda replaces");
        System.out.println("         the concrete Strategy class entirely.");
        System.out.println();

        System.out.println("  COMMAND");
        System.out.println("    Encapsulates a request as an object, allowing parameterization,");
        System.out.println("    queuing, logging, and undo/redo operations.");
        System.out.println("    Use: undo stacks, job queues, macro recording, transactional ops.");
        System.out.println("    Key: Command interface with execute() and optionally undo().");
        System.out.println();

        System.out.println("  TEMPLATE METHOD");
        System.out.println("    Defines the skeleton of an algorithm in a base class, deferring");
        System.out.println("    some steps to subclasses without changing the algorithm's structure.");
        System.out.println("    Use: frameworks that define a workflow with customizable hooks.");
        System.out.println("    Key: abstract base class with final template method + abstract hooks.");
    }

    // =========================================================================
    // CONCEPT 4 - WHEN TO USE (DECISION GUIDE)
    // =========================================================================

    /**
     * A practical decision guide for choosing the right pattern.
     */
    private static void explainWhenToUse() {
        printSection("CONCEPT 4 - WHEN TO USE WHICH PATTERN");

        System.out.println("  Ask yourself these questions:\n");

        System.out.println("  Q: Do I need exactly ONE instance shared across the app?");
        System.out.println("     -> SINGLETON (but prefer dependency injection in frameworks)");
        System.out.println();
        System.out.println("  Q: Do I need to create objects without specifying the exact class?");
        System.out.println("     -> FACTORY METHOD or ABSTRACT FACTORY");
        System.out.println();
        System.out.println("  Q: Does my object have many optional configuration fields?");
        System.out.println("     -> BUILDER (or a Java record with a static factory)");
        System.out.println();
        System.out.println("  Q: Do I need to add behaviour to an object without changing its class?");
        System.out.println("     -> DECORATOR");
        System.out.println();
        System.out.println("  Q: Do I need to hide a complex subsystem behind a simple API?");
        System.out.println("     -> FACADE");
        System.out.println();
        System.out.println("  Q: Do I need to notify multiple objects when state changes?");
        System.out.println("     -> OBSERVER");
        System.out.println();
        System.out.println("  Q: Do I need to swap algorithms or behaviours at runtime?");
        System.out.println("     -> STRATEGY (use a lambda in modern Java)");
        System.out.println();
        System.out.println("  Q: Do I need undo/redo or a queue of operations?");
        System.out.println("     -> COMMAND");
        System.out.println();
        System.out.println("  Q: Do I need to control access, add caching, or lazy-load?");
        System.out.println("     -> PROXY");
        System.out.println();
        System.out.println("  Q: Do I have a fixed algorithm with customizable steps?");
        System.out.println("     -> TEMPLATE METHOD");
    }

    // =========================================================================
    // CONCEPT 5 - ANTI-PATTERNS
    // =========================================================================

    /**
     * Common anti-patterns that arise from misusing or overusing design patterns.
     */
    private static void explainAntiPatterns() {
        printSection("CONCEPT 5 - ANTI-PATTERNS TO AVOID");

        System.out.println("  GOD CLASS");
        System.out.println("    A single class that knows too much and does too much.");
        System.out.println("    Symptoms: hundreds of fields, methods spanning unrelated concerns,");
        System.out.println("              impossible to test in isolation.");
        System.out.println("    Fix: apply Single Responsibility Principle (SRP). Extract cohesive");
        System.out.println("         groups of behaviour into dedicated classes.");
        System.out.println();

        System.out.println("  SINGLETON ABUSE");
        System.out.println("    Using Singleton as a global variable store for everything.");
        System.out.println("    Symptoms: hidden dependencies, untestable code (cannot mock),");
        System.out.println("              concurrency bugs from shared mutable state.");
        System.out.println("    Fix: prefer dependency injection (Spring @Bean, constructor injection).");
        System.out.println("         Reserve Singleton for truly unique resources (e.g. thread pool).");
        System.out.println();

        System.out.println("  PREMATURE OPTIMIZATION");
        System.out.println("    Applying complex patterns (Flyweight, Object Pool, Proxy) before");
        System.out.println("    profiling proves a performance problem exists.");
        System.out.println("    Symptoms: over-engineered code that is hard to read and maintain.");
        System.out.println("    Fix: write clear, simple code first. Measure with a profiler.");
        System.out.println("         Optimize only the proven bottleneck, and document why.");
        System.out.println();

        System.out.println("  PATTERN OBSESSION");
        System.out.println("    Forcing a pattern onto every problem because it 'looks professional'.");
        System.out.println("    Fix: patterns are solutions to recurring problems. If the problem");
        System.out.println("         does not exist, the pattern adds complexity without benefit.");
    }

    // =========================================================================
    // CONCEPT 6 - MODERN JAVA IDIOMS
    // =========================================================================

    /**
     * How Java 16+ features replace or simplify classic design patterns.
     *
     * <pre>
     *  records       -> immutable value objects (replaces Builder boilerplate)
     *  sealed classes -> algebraic data types (replaces Visitor pattern)
     *  lambdas       -> inline Strategy implementations
     * </pre>
     */
    private static void explainModernJava() {
        printSection("CONCEPT 6 - MODERN JAVA IDIOMS FOR PATTERNS");

        System.out.println("  RECORDS AS VALUE OBJECTS (Java 16+)");
        System.out.println("    Classic pattern: Builder or immutable class with many fields.");
        System.out.println("    Modern Java:     record Point(int x, int y) {}");
        System.out.println("    Records auto-generate: constructor, getters, equals, hashCode, toString.");
        System.out.println("    Use for: DTOs, coordinates, money, range objects.");
        System.out.println("    Limitation: records are implicitly final and cannot extend classes.");
        System.out.println();

        System.out.println("  SEALED CLASSES AS ALGEBRAIC DATA TYPES (Java 17+)");
        System.out.println("    Classic pattern: Visitor pattern to handle a closed type hierarchy.");
        System.out.println("    Modern Java:     sealed interface Shape permits Circle, Rectangle {}");
        System.out.println("    Combined with pattern matching switch (Java 21), the compiler");
        System.out.println("    enforces exhaustive handling of all permitted subtypes.");
        System.out.println("    Use for: AST nodes, result types (Success/Failure), state machines.");
        System.out.println();

        System.out.println("  LAMBDAS AS STRATEGY (Java 8+)");
        System.out.println("    Classic pattern: Strategy interface + one concrete class per algorithm.");
        System.out.println("    Modern Java:     pass a lambda directly where the interface is expected.");
        System.out.println("    Example:");
        System.out.println("      // Classic");
        System.out.println("      Sorter sorter = new Sorter(new AscendingStrategy());");
        System.out.println("      // Modern");
        System.out.println("      Sorter sorter = new Sorter((a, b) -> a - b);");
        System.out.println("    Any @FunctionalInterface (Comparator, Runnable, Predicate, etc.)");
        System.out.println("    is already a Strategy slot — no extra interface needed.");
        System.out.println();

        System.out.println("  PATTERN MATCHING SWITCH (Java 21)");
        System.out.println("    Replaces chains of instanceof checks (classic Visitor/Command dispatch).");
        System.out.println("    Example:");
        System.out.println("      String describe(Shape s) {");
        System.out.println("          return switch (s) {");
        System.out.println("              case Circle c    -> \"circle r=\" + c.radius();");
        System.out.println("              case Rectangle r -> \"rect \" + r.w() + \"x\" + r.h();");
        System.out.println("          };");
        System.out.println("      }");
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
