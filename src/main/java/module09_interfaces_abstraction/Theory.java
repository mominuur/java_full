/**
 * <h1>Module 09 — Interfaces and Abstraction: Theory</h1>
 *
 * <p>This file is a living, runnable document. Every concept explained in the
 * comments is also demonstrated in the {@code main} method so you can read the
 * theory and immediately see its effect in the console output.</p>
 *
 * <hr>
 *
 * <h2>1. Abstract Class Recap</h2>
 * <p>An <b>abstract class</b> cannot be instantiated directly. It may contain
 * abstract methods (no body) and concrete methods (with body). It can hold
 * instance fields — state shared across subclasses. A class can extend only
 * ONE abstract class (single inheritance).</p>
 *
 * <h2>2. Interfaces</h2>
 * <p>An <b>interface</b> is a pure contract. Methods are implicitly
 * {@code public abstract}. Fields are implicitly {@code public static final}.
 * No instance state. A class can implement MULTIPLE interfaces.</p>
 *
 * <h2>3. Default Methods (Java 8+)</h2>
 * <p>Interface methods with a body, marked {@code default}. Added for
 * <b>backward compatibility</b>: existing classes gain new interface methods
 * without being forced to implement them.</p>
 *
 * <h2>4. Static Interface Methods (Java 8+)</h2>
 * <p>Utility methods on the interface type itself. Called as
 * {@code InterfaceName.method()}. Cannot be overridden.</p>
 *
 * <h2>5. Multiple Interface Implementation</h2>
 * <p>A class can implement any number of interfaces. No diamond problem because
 * interfaces carry no instance state. Conflicting default methods must be
 * resolved by the implementing class.</p>
 *
 * <h2>6. Interface vs Abstract Class</h2>
 * <pre>
 *  CRITERION                  INTERFACE                  ABSTRACT CLASS
 *  -------------------------  -------------------------  -------------------------
 *  Instance state (fields)    No                         Yes
 *  Constructors               No                         Yes
 *  Multiple inheritance       Yes (implement many)       No (extend one)
 *  Relationship modelled      CAN-DO (capability)        IS-A (identity/type)
 *  Use when...                Defining a capability      Sharing state/behaviour
 * </pre>
 *
 * <h2>7. Functional Interfaces</h2>
 * <p>An interface with exactly one abstract method (SAM). The
 * {@code @FunctionalInterface} annotation enforces this. Enables lambda
 * expressions as concise implementations.</p>
 *
 * <h2>8. Sealed Interfaces (Java 17+)</h2>
 * <p>Restricts which classes may implement the interface via the
 * {@code permits} clause. Enables exhaustive {@code switch} expressions
 * without a {@code default} branch.</p>
 *
 * @author  LearningApp — Module 09
 * @version 1.0
 * @since   Java 21
 */
package module09_interfaces_abstraction;

/**
 * Runnable theory class for Module 09 — Interfaces and Abstraction.
 *
 * <p>Run this class directly and the console output will walk you through each
 * concept in order, pairing every explanation with live printed output.</p>
 */
public class Theory {

    /** Wide separator used to visually divide major sections in the console. */
    private static final String SEPARATOR = "=".repeat(65);

    /** Narrower separator used for sub-sections within a concept. */
    private static final String SUB_SEP = "-".repeat(65);

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        printSection("MODULE 09 - INTERFACES AND ABSTRACTION: THEORY");
        System.out.println("  This program IS the lesson. Read the source and the output together.");
        System.out.println("  Source: src/main/java/module09_interfaces_abstraction/Theory.java");

        explainAbstractClassRecap();
        explainInterfaces();
        explainDefaultMethods();
        explainStaticInterfaceMethods();
        explainMultipleImplementation();
        explainInterfaceVsAbstract();
        explainFunctionalInterfaces();
        explainSealedInterfaces();

        printSection("END OF MODULE 09 - THEORY");
        System.out.println("  Next: module09_interfaces_abstraction.Examples  ->  hands-on examples");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 1 - ABSTRACT CLASS RECAP
    // =========================================================================

    /**
     * Recaps abstract classes: partial implementation, instance state, and the
     * single-inheritance constraint.
     */
    private static void explainAbstractClassRecap() {
        printSection("CONCEPT 1 - ABSTRACT CLASS RECAP");

        System.out.println("  An abstract class CANNOT be instantiated directly.");
        System.out.println("  It provides PARTIAL implementation — some methods have bodies,");
        System.out.println("  some are abstract and must be implemented by subclasses.");
        System.out.println("  It CAN hold instance fields (state shared across subclasses).");
        System.out.println("  A class can extend ONLY ONE abstract class — single inheritance.");
        System.out.println();

        System.out.println("  KEY CHARACTERISTICS:");
        System.out.println(SUB_SEP);
        System.out.printf("  %-30s %s%n", "Feature", "Abstract Class");
        System.out.println("  " + "-".repeat(63));
        System.out.printf("  %-30s %s%n", "Instantiable directly?",   "No — abstract keyword prevents it");
        System.out.printf("  %-30s %s%n", "Instance fields (state)?", "Yes — shared across subclasses");
        System.out.printf("  %-30s %s%n", "Constructors?",            "Yes — called via super()");
        System.out.printf("  %-30s %s%n", "Abstract methods?",        "Yes — subclass must implement");
        System.out.printf("  %-30s %s%n", "Concrete methods?",        "Yes — shared behaviour");
        System.out.printf("  %-30s %s%n", "Multiple inheritance?",    "No — extend only one class");
        System.out.printf("  %-30s %s%n", "Models relationship?",     "IS-A (identity/type)");
        System.out.println();

        System.out.println("  LIVE DEMO — abstract Vehicle hierarchy:");
        System.out.println(SUB_SEP);

        TheoryCar  car  = new TheoryCar("Toyota", "Corolla");
        TheoryBike bike = new TheoryBike("Yamaha", true);

        System.out.println("  car.getBrand()  -> \"" + car.getBrand()  + "\"  (from abstract Vehicle)");
        System.out.println("  car.start()     -> \"" + car.start()     + "\"  (Car's implementation)");
        System.out.println("  car.describe()  -> \"" + car.describe()  + "\"  (shared concrete method)");
        System.out.println();
        System.out.println("  bike.getBrand() -> \"" + bike.getBrand() + "\"  (from abstract Vehicle)");
        System.out.println("  bike.start()    -> \"" + bike.start()    + "\"  (Bike's implementation)");
        System.out.println("  bike.describe() -> \"" + bike.describe() + "\"  (shared concrete method)");
        System.out.println();

        System.out.println("  CANNOT DO: new TheoryVehicle(\"X\") -> compile error (abstract class)");
        System.out.println("  The abstract class enforces the contract without being instantiable.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 2 - INTERFACES
    // =========================================================================

    /**
     * Explains interfaces as pure contracts with no instance state. Demonstrates
     * the implicit modifiers on interface members.
     */
    private static void explainInterfaces() {
        printSection("CONCEPT 2 - INTERFACES");

        System.out.println("  An interface is a PURE CONTRACT — it defines WHAT a class can do,");
        System.out.println("  not HOW it does it. Interfaces hold NO instance state.");
        System.out.println();

        System.out.println("  IMPLICIT MODIFIERS ON INTERFACE MEMBERS:");
        System.out.println(SUB_SEP);
        System.out.println("  Methods  -> implicitly 'public abstract'");
        System.out.println("             (unless marked default, static, or private)");
        System.out.println("  Fields   -> implicitly 'public static final' (constants)");
        System.out.println("             (you cannot declare instance fields in an interface)");
        System.out.println();

        System.out.println("  EXAMPLE INTERFACE DECLARATION:");
        System.out.println(SUB_SEP);
        System.out.println("  interface Flyable {");
        System.out.println("      int MAX_ALTITUDE = 40000;  // public static final int MAX_ALTITUDE");
        System.out.println("      void fly();                // public abstract void fly()");
        System.out.println("  }");
        System.out.println();

        System.out.println("  LIVE DEMO — accessing interface constants and calling interface methods:");
        System.out.println(SUB_SEP);

        System.out.println("  TheoryFlyable.MAX_ALTITUDE -> " + TheoryFlyable.MAX_ALTITUDE
                + "  (public static final constant)");
        System.out.println();

        TheoryEagle eagle = new TheoryEagle();
        System.out.println("  eagle.fly() -> \"" + eagle.fly() + "\"");

        TheoryFlyable flyableRef = eagle;
        System.out.println("  flyableRef.fly() -> \"" + flyableRef.fly() + "\"  (same dispatch)");
        System.out.println();

        System.out.println("  KEY POINT: the interface reference type restricts the visible API");
        System.out.println("  to the interface contract, but dynamic dispatch still calls the");
        System.out.println("  actual implementation in TheoryEagle.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 3 - DEFAULT METHODS (Java 8+)
    // =========================================================================

    /**
     * Explains default methods: what they are, why they were added (backward
     * compatibility), and how implementing classes may optionally override them.
     */
    private static void explainDefaultMethods() {
        printSection("CONCEPT 3 - DEFAULT METHODS (Java 8+)");

        System.out.println("  Java 8 introduced DEFAULT METHODS — interface methods with a body.");
        System.out.println("  Marked with the 'default' keyword.");
        System.out.println("  Implementing classes may use the default or override it.");
        System.out.println();

        System.out.println("  WHY WERE DEFAULT METHODS ADDED?");
        System.out.println(SUB_SEP);
        System.out.println("  BACKWARD COMPATIBILITY:");
        System.out.println("  Java 8 needed to add new methods to existing interfaces");
        System.out.println("  (e.g. List.sort(), Iterable.forEach(), Collection.stream()).");
        System.out.println("  Adding abstract methods would have broken every class that");
        System.out.println("  implemented those interfaces across the entire Java ecosystem.");
        System.out.println("  Default methods provide a fallback implementation so existing");
        System.out.println("  classes continue to compile and run unchanged.");
        System.out.println();

        System.out.println("  LIVE DEMO — default method inherited vs overridden:");
        System.out.println(SUB_SEP);

        TheorySquare      square = new TheorySquare(5.0);
        TheoryCircleShape circle = new TheoryCircleShape(3.0);

        System.out.println("  TheorySquare (does NOT override resizeInfo()):");
        System.out.println("    square.resizeInfo() -> \"" + square.resizeInfo() + "\"  (default)");
        square.resize(2.0);
        System.out.println();

        System.out.println("  TheoryCircleShape (DOES override resizeInfo()):");
        System.out.println("    circle.resizeInfo() -> \"" + circle.resizeInfo() + "\"  (overridden)");
        circle.resize(1.5);
        System.out.println();

        System.out.println("  KEY RULE: default methods are inherited like concrete methods,");
        System.out.println("  but implementing classes always have the option to override them.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 4 - STATIC INTERFACE METHODS (Java 8+)
    // =========================================================================

    /**
     * Explains static methods in interfaces: called on the interface name,
     * cannot be overridden, useful for utility or factory methods.
     */
    private static void explainStaticInterfaceMethods() {
        printSection("CONCEPT 4 - STATIC INTERFACE METHODS (Java 8+)");

        System.out.println("  Java 8 also introduced STATIC METHODS in interfaces.");
        System.out.println("  They belong to the INTERFACE TYPE itself, not to any instance.");
        System.out.println("  Called as: InterfaceName.methodName()");
        System.out.println("  Cannot be overridden by implementing classes.");
        System.out.println();

        System.out.println("  LIVE DEMO — calling static interface methods:");
        System.out.println(SUB_SEP);

        System.out.println("  TheoryMathUtils.add(10, 5)        -> " + TheoryMathUtils.add(10, 5));
        System.out.println("  TheoryMathUtils.multiply(4, 7)    -> " + TheoryMathUtils.multiply(4, 7));
        System.out.println("  TheoryMathUtils.clamp(15, 0, 10)  -> " + TheoryMathUtils.clamp(15, 0, 10));
        System.out.println("  TheoryMathUtils.clamp(-3, 0, 10)  -> " + TheoryMathUtils.clamp(-3, 0, 10));
        System.out.println("  TheoryMathUtils.clamp(5, 0, 10)   -> " + TheoryMathUtils.clamp(5, 0, 10));
        System.out.println();

        System.out.println("  KEY RULE: static interface methods are NOT inherited by implementing");
        System.out.println("  classes. You must call them on the interface name, not on an instance.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 5 - MULTIPLE INTERFACE IMPLEMENTATION
    // =========================================================================

    /**
     * Explains how a class can implement multiple interfaces and why this does
     * not cause the diamond problem.
     */
    private static void explainMultipleImplementation() {
        printSection("CONCEPT 5 - MULTIPLE INTERFACE IMPLEMENTATION");

        System.out.println("  A class can implement ANY NUMBER of interfaces simultaneously.");
        System.out.println("  Syntax: class Duck implements Flyable, Swimmable, Walkable { }");
        System.out.println();

        System.out.println("  WHY NO DIAMOND PROBLEM?");
        System.out.println(SUB_SEP);
        System.out.println("  Interfaces have NO instance fields — no conflicting state to inherit.");
        System.out.println("  If two interfaces provide conflicting DEFAULT methods, the compiler");
        System.out.println("  FORCES the implementing class to override and resolve the conflict.");
        System.out.println("  The class always has the final say — no ambiguity.");
        System.out.println();

        System.out.println("  CONFLICT RESOLUTION RULE:");
        System.out.println(SUB_SEP);
        System.out.println("  If InterfaceA and InterfaceB both declare default void move(),");
        System.out.println("  and class C implements both, then C MUST override move().");
        System.out.println("  Inside the override, C can delegate to either:");
        System.out.println("    InterfaceA.super.move();  // call InterfaceA's default");
        System.out.println("    InterfaceB.super.move();  // call InterfaceB's default");
        System.out.println();

        System.out.println("  LIVE DEMO — TheoryDuck implements Flyable2, Swimmable, Walkable:");
        System.out.println(SUB_SEP);

        TheoryDuck duck = new TheoryDuck("Donald");

        System.out.println("  duck.fly()   -> \"" + duck.fly()   + "\"");
        System.out.println("  duck.swim()  -> \"" + duck.swim()  + "\"");
        System.out.println("  duck.walk()  -> \"" + duck.walk()  + "\"");
        System.out.println("  duck.move()  -> \"" + duck.move()  + "\"  (resolved conflict)");
        System.out.println();

        TheoryFlyable2  asFlyer   = duck;
        TheorySwimmable asSwimmer = duck;
        System.out.println("  Same duck object through different interface references:");
        System.out.println("  asFlyer.fly()    -> \"" + asFlyer.fly()    + "\"");
        System.out.println("  asSwimmer.swim() -> \"" + asSwimmer.swim() + "\"");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 6 - INTERFACE VS ABSTRACT CLASS
    // =========================================================================

    /**
     * Presents a decision table comparing interfaces and abstract classes.
     */
    private static void explainInterfaceVsAbstract() {
        printSection("CONCEPT 6 - INTERFACE VS ABSTRACT CLASS");

        System.out.println("  DECISION TABLE:");
        System.out.println(SUB_SEP);
        System.out.printf("  %-28s %-20s %s%n", "Criterion", "Interface", "Abstract Class");
        System.out.println("  " + "-".repeat(63));
        System.out.printf("  %-28s %-20s %s%n", "Instance state (fields)",  "No",                    "Yes");
        System.out.printf("  %-28s %-20s %s%n", "Constructors",             "No",                    "Yes");
        System.out.printf("  %-28s %-20s %s%n", "Multiple inheritance",     "Yes (implement many)",  "No (extend one)");
        System.out.printf("  %-28s %-20s %s%n", "Relationship modelled",    "CAN-DO (capability)",   "IS-A (identity)");
        System.out.printf("  %-28s %-20s %s%n", "Partial implementation",   "Default methods only",  "Full concrete methods");
        System.out.printf("  %-28s %-20s %s%n", "Use when...",              "Defining a capability", "Sharing state/behaviour");
        System.out.println();

        System.out.println("  RULE OF THUMB:");
        System.out.println(SUB_SEP);
        System.out.println("  Use an INTERFACE for capabilities:");
        System.out.println("    Flyable, Serializable, Comparable, Runnable, Printable");
        System.out.println("  Use an ABSTRACT CLASS for shared state and partial behaviour:");
        System.out.println("    Vehicle (has brand, speed), Shape (has color, area())");
        System.out.println("  PREFER INTERFACES — they are more flexible.");
        System.out.println();

        System.out.println("  LIVE DEMO — same object satisfying both an interface and abstract class:");
        System.out.println(SUB_SEP);

        TheoryRobot robot = new TheoryRobot("R2D2", "Industrial");
        System.out.println("  robot.getBrand()  -> \"" + robot.getBrand()  + "\"  (from abstract TheoryMachine)");
        System.out.println("  robot.operate()   -> \"" + robot.operate()   + "\"  (from TheoryOperable interface)");
        System.out.println("  robot.powerOn()   -> \"" + robot.powerOn()   + "\"  (from abstract TheoryMachine)");
        System.out.println("  robot.getType()   -> \"" + robot.getType()   + "\"  (Robot-specific)");
        System.out.println();

        TheoryMachine  asMachine  = robot;
        TheoryOperable asOperable = robot;
        System.out.println("  As TheoryMachine:  asMachine.getBrand()  -> \"" + asMachine.getBrand()  + "\"");
        System.out.println("  As TheoryOperable: asOperable.operate()  -> \"" + asOperable.operate() + "\"");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 7 - FUNCTIONAL INTERFACES
    // =========================================================================

    /**
     * Explains functional interfaces, the SAM constraint, and how lambdas are
     * syntactic sugar for anonymous implementations.
     */
    private static void explainFunctionalInterfaces() {
        printSection("CONCEPT 7 - FUNCTIONAL INTERFACES");

        System.out.println("  A FUNCTIONAL INTERFACE has exactly ONE abstract method (SAM).");
        System.out.println("  The @FunctionalInterface annotation asks the compiler to enforce this.");
        System.out.println("  Default and static methods are allowed — they do not count.");
        System.out.println();

        System.out.println("  VERBOSE (anonymous class):");
        System.out.println("    TheoryMathOp add = new TheoryMathOp() {");
        System.out.println("        @Override public int operate(int a, int b) { return a + b; }");
        System.out.println("    };");
        System.out.println();
        System.out.println("  CONCISE (lambda — same thing):");
        System.out.println("    TheoryMathOp add = (a, b) -> a + b;");
        System.out.println();

        System.out.println("  LIVE DEMO — lambdas as strategy implementations:");
        System.out.println(SUB_SEP);

        TheoryMathOp add      = (a, b) -> a + b;
        TheoryMathOp subtract = (a, b) -> a - b;
        TheoryMathOp multiply = (a, b) -> a * b;
        TheoryMathOp max      = (a, b) -> Math.max(a, b);

        System.out.println("  add.operate(10, 3)      -> " + add.operate(10, 3));
        System.out.println("  subtract.operate(10, 3) -> " + subtract.operate(10, 3));
        System.out.println("  multiply.operate(10, 3) -> " + multiply.operate(10, 3));
        System.out.println("  max.operate(10, 3)      -> " + max.operate(10, 3));
        System.out.println();

        System.out.println("  Passing lambdas to a method that accepts TheoryMathOp:");
        System.out.println(SUB_SEP);
        applyOperation("add",      add,      12, 8);
        applyOperation("subtract", subtract, 12, 8);
        applyOperation("multiply", multiply, 12, 8);
        applyOperation("max",      max,      12, 8);
        System.out.println();

        System.out.println("  BUILT-IN FUNCTIONAL INTERFACES (java.util.function):");
        System.out.println(SUB_SEP);
        System.out.printf("  %-20s %s%n", "Predicate<T>",      "boolean test(T t)");
        System.out.printf("  %-20s %s%n", "Function<T,R>",     "R apply(T t)");
        System.out.printf("  %-20s %s%n", "Consumer<T>",       "void accept(T t)");
        System.out.printf("  %-20s %s%n", "Supplier<T>",       "T get()");
        System.out.printf("  %-20s %s%n", "BiFunction<T,U,R>", "R apply(T t, U u)");
        System.out.println();
    }

    /**
     * Applies a {@link TheoryMathOp} to two operands and prints the result.
     *
     * @param name the label for the operation
     * @param op   the operation to apply; must not be {@code null}
     * @param a    the first operand
     * @param b    the second operand
     */
    private static void applyOperation(String name, TheoryMathOp op, int a, int b) {
        System.out.printf("  applyOperation(\"%s\", op, %d, %d) -> %d%n",
                name, a, b, op.operate(a, b));
    }

    // =========================================================================
    // CONCEPT 8 - SEALED INTERFACES (Java 17+)
    // =========================================================================

    /**
     * Explains sealed interfaces: the {@code permits} clause, rules for permitted
     * subtypes, and exhaustive switch expressions.
     */
    private static void explainSealedInterfaces() {
        printSection("CONCEPT 8 - SEALED INTERFACES (Java 17+)");

        System.out.println("  A SEALED INTERFACE restricts which classes may implement it.");
        System.out.println("  The 'permits' clause lists the exhaustive set of permitted subtypes.");
        System.out.println("  Introduced in Java 17 as a standard feature.");
        System.out.println();

        System.out.println("  SYNTAX:");
        System.out.println(SUB_SEP);
        System.out.println("  sealed interface Shape permits Circle, Rectangle, Triangle { }");
        System.out.println();

        System.out.println("  RULES FOR PERMITTED SUBTYPES:");
        System.out.println(SUB_SEP);
        System.out.println("  Each permitted subtype must be declared as one of:");
        System.out.println("    final      — no further subclassing allowed");
        System.out.println("    sealed     — further restricts its own subtypes");
        System.out.println("    non-sealed — opens the hierarchy back up (opt-out of sealing)");
        System.out.println("  All permitted subtypes must be in the same package (or module).");
        System.out.println();

        System.out.println("  WHY SEALED INTERFACES?");
        System.out.println(SUB_SEP);
        System.out.println("  1. EXHAUSTIVE PATTERN MATCHING — compiler knows all subtypes,");
        System.out.println("     so a switch expression can cover all cases without a default.");
        System.out.println("  2. CLOSED HIERARCHY — no unexpected implementations from outside.");
        System.out.println("  3. ALGEBRAIC DATA TYPES — models sum types (one of a fixed set).");
        System.out.println();

        System.out.println("  LIVE DEMO — sealed TheoryNotification hierarchy:");
        System.out.println(SUB_SEP);

        TheoryNotification[] notifications = {
            new TheoryEmailNotification("alice@example.com", "Welcome!"),
            new TheorySmsNotification("+1-555-0100", "Your code: 4821"),
            new TheoryPushNotification("device-token-xyz", "New message")
        };

        System.out.println("  Processing notifications with exhaustive switch (no default needed):");
        System.out.println();
        for (TheoryNotification n : notifications) {
            String description = switch (n) {
                case TheoryEmailNotification e ->
                        "EMAIL  to " + e.getRecipient() + ": \"" + e.getSubject() + "\"";
                case TheorySmsNotification s ->
                        "SMS    to " + s.getPhoneNumber() + ": \"" + s.getMessage() + "\"";
                case TheoryPushNotification p ->
                        "PUSH   to device " + p.getDeviceToken() + ": \"" + p.getAlert() + "\"";
            };
            System.out.println("  -> " + description);
        }
        System.out.println();

        System.out.println("  KEY ADVANTAGE: if you add a new permitted subtype and forget to");
        System.out.println("  handle it in the switch, the COMPILER will report an error.");
        System.out.println();
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
     *
     * @param title the section title to display inside the header
     */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int padding = (SEPARATOR.length() - title.length() - 2) / 2;
        String pad = " ".repeat(Math.max(0, padding));
        System.out.println(pad + " " + title);
        System.out.println(SEPARATOR);
    }

    // =========================================================================
    // INNER TYPES — self-contained for live demonstrations
    // =========================================================================

    // --- Concept 1: Abstract class hierarchy ---

    private static abstract class TheoryVehicle {
        private final String brand;
        TheoryVehicle(String brand) { this.brand = brand; }
        String getBrand() { return brand; }
        String describe() { return brand + " — " + start(); }
        abstract String start();
    }

    private static class TheoryCar extends TheoryVehicle {
        private final String model;
        TheoryCar(String brand, String model) { super(brand); this.model = model; }
        @Override String start() { return model + " engine roars to life!"; }
    }

    private static class TheoryBike extends TheoryVehicle {
        private final boolean electric;
        TheoryBike(String brand, boolean electric) { super(brand); this.electric = electric; }
        @Override String start() { return electric ? "silently hums (electric)" : "kicks into gear"; }
    }

    // --- Concept 2: Interface with constant and abstract method ---

    private interface TheoryFlyable {
        /** Maximum altitude in feet — implicitly public static final. */
        int MAX_ALTITUDE = 40000;
        /** Returns a description of the flying action — implicitly public abstract. */
        String fly();
    }

    private static class TheoryEagle implements TheoryFlyable {
        @Override public String fly() { return "Eagle soars at up to " + MAX_ALTITUDE + " ft"; }
    }

    // --- Concept 3: Default methods ---

    private interface TheoryResizable {
        void resize(double factor);
        default String resizeInfo() { return "Resizable object"; }
    }

    private static class TheorySquare implements TheoryResizable {
        private double side;
        TheorySquare(double side) { this.side = side; }
        @Override public void resize(double factor) {
            side *= factor;
            System.out.println("    TheorySquare resized: side is now " + side);
        }
    }

    private static class TheoryCircleShape implements TheoryResizable {
        private double radius;
        TheoryCircleShape(double radius) { this.radius = radius; }
        @Override public void resize(double factor) {
            radius *= factor;
            System.out.println("    TheoryCircleShape resized: radius is now " + radius);
        }
        @Override public String resizeInfo() { return "Circle with radius " + radius + " — fully resizable"; }
    }

    // --- Concept 4: Static interface methods ---

    private interface TheoryMathUtils {
        static int add(int a, int b)                        { return a + b; }
        static int multiply(int a, int b)                   { return a * b; }
        static int clamp(int value, int min, int max)       { return Math.min(Math.max(value, min), max); }
    }

    // --- Concept 5: Multiple interface implementation ---

    private interface TheoryFlyable2  { String fly();  default String move() { return "moving by flying"; } }
    private interface TheorySwimmable { String swim(); default String move() { return "moving by swimming"; } }
    private interface TheoryWalkable  { String walk(); }

    private static class TheoryDuck implements TheoryFlyable2, TheorySwimmable, TheoryWalkable {
        private final String name;
        TheoryDuck(String name) { this.name = name; }
        @Override public String fly()  { return name + " flaps wings and takes off!"; }
        @Override public String swim() { return name + " paddles across the pond!"; }
        @Override public String walk() { return name + " waddles along the path!"; }
        @Override public String move() { return name + " chooses to " + TheoryFlyable2.super.move() + " (resolved conflict)"; }
    }

    // --- Concept 6: Interface vs Abstract Class ---

    private static abstract class TheoryMachine {
        private final String brand;
        TheoryMachine(String brand) { this.brand = brand; }
        String getBrand() { return brand; }
        abstract String powerOn();
    }

    private interface TheoryOperable { String operate(); }

    private static class TheoryRobot extends TheoryMachine implements TheoryOperable {
        private final String type;
        TheoryRobot(String brand, String type) { super(brand); this.type = type; }
        String getType() { return type; }
        @Override public String powerOn()  { return getBrand() + " robot powering on... systems nominal"; }
        @Override public String operate()  { return type + " robot performing assigned task"; }
    }

    // --- Concept 7: Functional interface ---

    /**
     * Functional interface with a single abstract method.
     *
     * @since Java 8
     */
    @FunctionalInterface
    private interface TheoryMathOp {
        /**
         * Performs an integer operation on two operands.
         *
         * @param a the first operand
         * @param b the second operand
         * @return the result
         */
        int operate(int a, int b);
    }

    // --- Concept 8: Sealed interface hierarchy ---

    private sealed interface TheoryNotification
            permits TheoryEmailNotification, TheorySmsNotification, TheoryPushNotification { }

    private static final class TheoryEmailNotification implements TheoryNotification {
        private final String recipient;
        private final String subject;
        TheoryEmailNotification(String recipient, String subject) { this.recipient = recipient; this.subject = subject; }
        String getRecipient() { return recipient; }
        String getSubject()   { return subject; }
    }

    private static final class TheorySmsNotification implements TheoryNotification {
        private final String phoneNumber;
        private final String message;
        TheorySmsNotification(String phoneNumber, String message) { this.phoneNumber = phoneNumber; this.message = message; }
        String getPhoneNumber() { return phoneNumber; }
        String getMessage()     { return message; }
    }

    private static final class TheoryPushNotification implements TheoryNotification {
        private final String deviceToken;
        private final String alert;
        TheoryPushNotification(String deviceToken, String alert) { this.deviceToken = deviceToken; this.alert = alert; }
        String getDeviceToken() { return deviceToken; }
        String getAlert()       { return alert; }
    }
}
