package module07_inheritance;

/**
 * <h1>Module 07 — Inheritance: Theory</h1>
 *
 * <p>A runnable reference document. Every concept explained in the Javadoc is
 * also demonstrated live in {@link #main(String[])} so the reader can correlate
 * the theory with observable console output.</p>
 *
 * <h2>Concepts covered</h2>
 * <ol>
 *   <li>Inheritance — is-a relationship, {@code extends}, what is inherited</li>
 *   <li>The {@code super} keyword — constructor delegation and method extension</li>
 *   <li>Method overriding — {@code @Override}, rules, dynamic dispatch</li>
 *   <li>The {@link Object} class — root of every Java hierarchy</li>
 *   <li>The {@code final} keyword — locking classes and methods</li>
 *   <li>Abstract classes — contracts, instantiation prevention</li>
 *   <li>Inheritance chain — multi-level resolution order</li>
 *   <li>Constructor chaining — parent-first execution guarantee</li>
 * </ol>
 *
 * <p>Package-private helper classes ({@link Animal07}, {@link Dog07},
 * {@link GuideDog07}) are defined at the bottom of this file and form the
 * three-level hierarchy used throughout the demonstrations.</p>
 *
 * @author  LearningApp — Module 07
 * @version 1.0
 * @since   Java 21
 */
public class Theory {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // -------------------------------------------------------------------------

    /** Wide separator used to divide major sections in console output. */
    private static final String SEPARATOR = "=".repeat(60);

    // =========================================================================
    // ENTRY POINT
    // =========================================================================

    /**
     * Program entry point. Calls each concept method in sequence.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        printSection("MODULE 07 - INHERITANCE: THEORY");
        System.out.println("  Source: src/main/java/module07_inheritance/Theory.java");
        System.out.println("  Read the source and the output together.");

        explainInheritance();
        explainSuperKeyword();
        explainMethodOverriding();
        explainObjectClass();
        explainFinalKeyword();
        explainAbstractClasses();
        explainInheritanceChain();
        explainConstructorChaining();

        printSection("END OF MODULE 07 - THEORY");
        System.out.println("  Next: module07_inheritance.Examples");
        System.out.println();
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
     *
     * <p>Centralising formatting here means changing the visual style requires
     * editing only this one method — the DRY principle at work.</p>
     *
     * @param t the section title to display
     */
    private static void printSection(String t) {
        System.out.println();
        System.out.println(SEPARATOR);
        System.out.println("  " + t);
        System.out.println(SEPARATOR);
    }

    // =========================================================================
    // CONCEPT 1 — INHERITANCE
    // =========================================================================

    /**
     * Explains the <b>is-a</b> relationship, the {@code extends} keyword, what
     * a subclass inherits (non-private fields and methods), and what it does
     * not inherit (constructors, private members). Demonstrates a minimal
     * two-class hierarchy with live output.
     *
     * <pre>
     *  SYNTAX:
     *    class Dog07 extends Animal07 { ... }
     *
     *  WHAT IS INHERITED:
     *    - All non-private fields
     *    - All non-private methods
     *    - Transitively: everything the parent inherited from its parent
     *
     *  WHAT IS NOT INHERITED:
     *    - private fields and methods (exist in memory, but inaccessible)
     *    - Constructors (must be invoked explicitly via super(...))
     *
     *  IS-A LITMUS TEST:
     *    Dog07    is-a Animal07  -> class Dog07 extends Animal07    [GOOD]
     *    GuideDog07 is-a Dog07   -> class GuideDog07 extends Dog07  [GOOD]
     *    Car      is-a Engine    -> class Car extends Engine        [BAD — use composition]
     *
     *  SINGLE INHERITANCE:
     *    class C extends A, B { }  // COMPILE ERROR — only one superclass allowed
     *    class C implements IA, IB { }  // VALID — multiple interfaces are fine
     * </pre>
     */
    private static void explainInheritance() {
        printSection("CONCEPT 1 - INHERITANCE (is-a, extends, what is inherited)");

        System.out.println("  Inheritance: a subclass acquires fields and methods of a superclass.");
        System.out.println("  Java keyword: extends. Java supports SINGLE class inheritance only.");
        System.out.println();
        System.out.println("  IS-A LITMUS TEST:");
        System.out.println("    Dog07      is-a Animal07   -> extends Animal07   [GOOD]");
        System.out.println("    GuideDog07 is-a Dog07      -> extends Dog07      [GOOD]");
        System.out.println("    Car        is-a Engine     -> extends Engine     [BAD - use composition]");
        System.out.println();
        System.out.println("  WHAT IS INHERITED: non-private fields, non-private methods,");
        System.out.println("  and transitively everything the parent inherited from its parent.");
        System.out.println();
        System.out.println("  WHAT IS NOT INHERITED: private members, constructors.");
        System.out.println();

        // Local classes keep the demo self-contained without polluting the package.
        class Vehicle {
            String type = "Vehicle";
            void describe() { System.out.println("    I am a " + type); }
        }
        class Car extends Vehicle {
            String brand = "Toyota";
            // describe() is inherited — no need to rewrite it
        }

        System.out.println("  LIVE DEMO — Car extends Vehicle:");
        Car car = new Car();
        car.describe();                                       // inherited from Vehicle
        System.out.println("    car.type  = " + car.type);   // inherited field
        System.out.println("    car.brand = " + car.brand);  // own field
        System.out.println();
        System.out.println("  Car did not define describe() — it inherited it. That is the core benefit.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 2 — super KEYWORD
    // =========================================================================

    /**
     * Explains both uses of the {@code super} keyword inside a subclass:
     *
     * <ol>
     *   <li>{@code super(args)} — calls the parent constructor; must be the
     *       <em>first</em> statement in the subclass constructor.</li>
     *   <li>{@code super.method()} — calls the parent's version of an overridden
     *       method, allowing the child to <em>extend</em> rather than replace
     *       the parent's behaviour.</li>
     * </ol>
     *
     * <pre>
     *  USE 1 — constructor delegation:
     *    Dog07(String name, String breed) {
     *        super(name);       // MUST be first — initialises Animal07.name
     *        this.breed = breed;
     *    }
     *
     *  USE 2 — method extension:
     *    {@literal @}Override
     *    public String toString() {
     *        return super.toString() + ", breed=" + breed;
     *        //     ^^^^^^^^^^^^^^^ calls Animal07.toString() first
     *    }
     *
     *  WHY super.method()?
     *    Avoids duplicating the parent's logic. The child adds its own output
     *    on top of what the parent already produces.
     * </pre>
     */
    private static void explainSuperKeyword() {
        printSection("CONCEPT 2 - THE super KEYWORD");

        System.out.println("  super has TWO uses inside a subclass:");
        System.out.println();
        System.out.println("  USE 1 — super(args): call the parent constructor.");
        System.out.println("    Must be the FIRST statement. If omitted, compiler inserts super().");
        System.out.println("    If the parent has no no-arg constructor, you MUST call super(args).");
        System.out.println();
        System.out.println("  USE 2 — super.method(): call the parent's overridden method.");
        System.out.println("    Used to EXTEND (not replace) the parent's behaviour.");
        System.out.println();

        // Live demo using the package-private hierarchy defined at the bottom.
        Dog07 dog = new Dog07("Rex", "Labrador");
        System.out.println("  LIVE DEMO — Dog07(\"Rex\", \"Labrador\"):");
        System.out.println("    dog.toString() = " + dog);
        System.out.println("    Notice: toString() starts with Animal07's text, then appends Dog07's.");
        System.out.println();
        System.out.println("  Dog07 constructor calls super(name) first -> Animal07 sets name.");
        System.out.println("  Dog07.toString() calls super.toString() -> Animal07.toString() runs first.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 3 — METHOD OVERRIDING
    // =========================================================================

    /**
     * Explains method overriding rules, the importance of the {@code @Override}
     * annotation, covariant return types, and demonstrates <b>dynamic dispatch</b>
     * (runtime polymorphism) — the JVM selects the method based on the actual
     * runtime type of the object, not the declared reference type.
     *
     * <pre>
     *  RULES FOR VALID OVERRIDING:
     *  1. Same method name.
     *  2. Same parameter list (number, types, order).
     *  3. Return type: same OR a subtype (covariant return type).
     *  4. Access modifier: same or WIDER (not narrower).
     *  5. Cannot override a final method.
     *  6. Static methods cannot be overridden (that is method hiding).
     *
     *  @Override ANNOTATION:
     *    Not required, but strongly recommended. The compiler verifies the
     *    signature matches a parent method — a typo without @Override silently
     *    creates a NEW method instead of overriding.
     *
     *  DYNAMIC DISPATCH:
     *    Animal07 ref = new Dog07("Rex", "Labrador");
     *    ref.speak();  // calls Dog07.speak(), not Animal07.speak()
     *    The JVM decides at runtime — not the compiler.
     * </pre>
     */
    private static void explainMethodOverriding() {
        printSection("CONCEPT 3 - METHOD OVERRIDING (@Override, dynamic dispatch)");

        System.out.println("  Overriding: a subclass provides its own implementation of a");
        System.out.println("  method that already exists in the superclass.");
        System.out.println();
        System.out.println("  @Override: not required, but strongly recommended.");
        System.out.println("  Without it, a typo silently creates a NEW method — invisible bug.");
        System.out.println("  With it, the compiler catches the mismatch immediately.");
        System.out.println();
        System.out.println("  RULES: same name, same params, return type same or subtype,");
        System.out.println("  access modifier same or wider, cannot override final or static.");
        System.out.println();

        // Dynamic dispatch demo — declared type is Animal07, runtime types vary.
        Animal07[] animals = {
            new Dog07("Rex", "Labrador"),
            new GuideDog07("Buddy", "Poodle", "Alice")
        };

        System.out.println("  LIVE DEMO — dynamic dispatch (declared type = Animal07):");
        for (Animal07 a : animals) {
            System.out.print("    [" + a.getClass().getSimpleName() + "] speak() -> ");
            a.speak();   // JVM dispatches to the runtime type's implementation
        }
        System.out.println();
        System.out.println("  Each call to speak() dispatches to the RUNTIME type's version.");
        System.out.println("  The JVM decides which method to call — not the compiler.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 4 — THE Object CLASS
    // =========================================================================

    /**
     * Explains that every class implicitly extends {@link Object} if no other
     * superclass is declared. Covers the key methods inherited from {@code Object}
     * and demonstrates the difference between default and overridden
     * {@code toString}, {@code equals}, and {@code hashCode}.
     *
     * <pre>
     *  KEY METHODS FROM Object:
     *
     *  toString()       — Default: "ClassName@hexHash". Override for readability.
     *  equals(Object o) — Default: reference equality (same as ==). Override for
     *                     logical equality based on field values.
     *  hashCode()       — Contract: if a.equals(b) then a.hashCode() == b.hashCode().
     *                     Always override hashCode() when you override equals().
     *  getClass()       — Returns the runtime Class object. Cannot be overridden (final).
     *  clone()          — Shallow copy. Requires implementing Cloneable.
     *  finalize()       — Deprecated in Java 9+.
     * </pre>
     */
    private static void explainObjectClass() {
        printSection("CONCEPT 4 - THE Object CLASS (root of every hierarchy)");

        System.out.println("  Every class implicitly extends java.lang.Object.");
        System.out.println("  'class Dog07 { }' is treated as 'class Dog07 extends Object { }'.");
        System.out.println();
        System.out.println("  KEY METHODS INHERITED FROM Object:");
        System.out.printf("  %-20s %s%n", "toString()",     "Default: ClassName@hexHash. Override for readability.");
        System.out.printf("  %-20s %s%n", "equals(Object)", "Default: reference equality (==). Override for value equality.");
        System.out.printf("  %-20s %s%n", "hashCode()",     "Contract: equals -> same hashCode. Override together with equals.");
        System.out.printf("  %-20s %s%n", "getClass()",     "Returns runtime Class. Cannot be overridden (final).");
        System.out.printf("  %-20s %s%n", "clone()",        "Shallow copy. Requires Cloneable.");
        System.out.printf("  %-20s %s%n", "finalize()",     "Deprecated in Java 9+.");
        System.out.println();

        // Class without overrides — shows the useless default output.
        class PointRaw {
            int x, y;
            PointRaw(int x, int y) { this.x = x; this.y = y; }
        }

        // Class with proper overrides — shows the improved output.
        class PointClean {
            int x, y;
            PointClean(int x, int y) { this.x = x; this.y = y; }

            @Override
            public String toString() { return "Point(" + x + ", " + y + ")"; }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof PointClean p)) return false;
                return x == p.x && y == p.y;
            }

            @Override
            public int hashCode() { return 31 * x + y; }
        }

        PointRaw r1 = new PointRaw(3, 4);
        PointRaw r2 = new PointRaw(3, 4);
        System.out.println("  WITHOUT overriding:");
        System.out.println("    r1.toString()  = " + r1);              // ClassName@hexHash
        System.out.println("    r1.equals(r2)  = " + r1.equals(r2));   // false — different objects

        PointClean p1 = new PointClean(3, 4);
        PointClean p2 = new PointClean(3, 4);
        System.out.println("  WITH overriding:");
        System.out.println("    p1.toString()  = " + p1);              // Point(3, 4)
        System.out.println("    p1.equals(p2)  = " + p1.equals(p2));   // true — same coordinates
        System.out.println("    p1.hashCode()  = " + p1.hashCode());
        System.out.println("    p2.hashCode()  = " + p2.hashCode());   // must match since equals() is true
        System.out.println("    p1.getClass()  = " + p1.getClass().getSimpleName());
        System.out.println();
        System.out.println("  RULE: always override toString(), equals(), and hashCode() together.");
        System.out.println("  Overriding equals() without hashCode() breaks HashMap and HashSet.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 5 — final KEYWORD
    // =========================================================================

    /**
     * Explains the {@code final} modifier applied to classes and methods.
     *
     * <pre>
     *  final CLASS — cannot be extended:
     *    public final class ImmutablePoint { ... }
     *    class Sub extends ImmutablePoint { }  // COMPILE ERROR
     *
     *    WHY?
     *    - Security: String is final — no subclass can override equals() to
     *      break security checks that compare strings.
     *    - Immutability: the class's contract cannot be weakened by a subclass.
     *    - Performance: the JVM can inline calls to final class methods.
     *    JDK examples: String, Integer, Double, Boolean, Math.
     *
     *  final METHOD — cannot be overridden:
     *    class Animal07 {
     *        public final void breathe() { ... }
     *    }
     *    class Dog07 extends Animal07 {
     *        {@literal @}Override
     *        public void breathe() { ... }  // COMPILE ERROR: cannot override final
     *    }
     *
     *    WHY?
     *    - Locks a specific algorithm that must never be altered by subclasses.
     *    - Common in the Template Method pattern: the template is final,
     *      but the steps it calls are overridable.
     *    - The class itself need not be final — only that one method is locked.
     * </pre>
     */
    private static void explainFinalKeyword() {
        printSection("CONCEPT 5 - THE final KEYWORD (final class / final method)");

        System.out.println("  final CLASS: cannot be extended.");
        System.out.println("    public final class ImmutablePoint { ... }");
        System.out.println("    class Sub extends ImmutablePoint { }  // COMPILE ERROR");
        System.out.println("    JDK examples: String, Integer, Double, Boolean, Math.");
        System.out.println();
        System.out.println("  WHY final class? Security, immutability, JVM inlining.");
        System.out.println();
        System.out.println("  final METHOD: cannot be overridden.");
        System.out.println("    class Animal07 { public final void breathe() { ... } }");
        System.out.println("    class Dog07 extends Animal07 {");
        System.out.println("        @Override void breathe() { }  // COMPILE ERROR");
        System.out.println("    }");
        System.out.println();
        System.out.println("  WHY final method? Locks an algorithm; common in Template Method pattern.");
        System.out.println("  The class itself need not be final — only that one method is locked.");
        System.out.println();

        // Live demo — final method is inherited but cannot be overridden.
        class LivingThing {
            final void breathe() {
                System.out.println("    [LivingThing.breathe()] Inhale... Exhale...");
            }
            void move() {
                System.out.println("    [LivingThing.move()] Moving in some way...");
            }
        }
        class Fish extends LivingThing {
            // breathe() is final — attempting @Override here would be a COMPILE ERROR.
            @Override
            void move() {
                System.out.println("    [Fish.move()] Swimming...");
            }
        }

        Fish fish = new Fish();
        System.out.println("  LIVE DEMO — Fish extends LivingThing:");
        System.out.print("    fish.breathe() -> ");
        fish.breathe();   // inherited final method — Fish cannot change this
        System.out.print("    fish.move()    -> ");
        fish.move();      // overridden by Fish
        System.out.println();
        System.out.println("  breathe() is final -> Fish inherits it but cannot override it.");
        System.out.println("  move() is not final -> Fish successfully overrides it.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 6 — ABSTRACT CLASSES
    // =========================================================================

    /**
     * Explains abstract classes and abstract methods. An abstract class cannot
     * be instantiated directly; it exists to be extended. It may mix concrete
     * methods (shared implementation) with abstract methods (forced contract).
     *
     * <pre>
     *  SYNTAX:
     *    abstract class Animal07 {
     *        abstract void speak();          // no body — subclass MUST implement
     *        String toString() { ... }       // concrete — shared by all subclasses
     *    }
     *    // new Animal07("Rex");  <- COMPILE ERROR: Animal07 is abstract
     *
     *  RULES:
     *  1. A class with at least one abstract method MUST be declared abstract.
     *  2. An abstract class MAY have zero abstract methods (still cannot be instantiated).
     *  3. A concrete subclass MUST implement ALL abstract methods, or it must
     *     also be declared abstract.
     *  4. Abstract classes CAN have constructors (called via super() from subclasses).
     *  5. Abstract classes CAN have fields, static methods, and final methods.
     *
     *  ABSTRACT CLASS vs INTERFACE (Java 8+):
     *    Abstract class: single inheritance, can have state (fields), constructors.
     *    Interface:      multiple implementation, no state, no constructors.
     *    Rule of thumb: use abstract class when subclasses share state or a common
     *    constructor; use interface for pure capability contracts.
     * </pre>
     */
    private static void explainAbstractClasses() {
        printSection("CONCEPT 6 - ABSTRACT CLASSES (cannot instantiate, must implement)");

        System.out.println("  An abstract class CANNOT be instantiated directly.");
        System.out.println("  It defines a contract (abstract methods) and may provide");
        System.out.println("  shared implementation (concrete methods).");
        System.out.println();
        System.out.println("  Animal07 is abstract — 'new Animal07(\"Rex\")' is a COMPILE ERROR.");
        System.out.println("  Dog07 is concrete — it implements speak() and CAN be instantiated.");
        System.out.println();

        // Demonstrate that an Animal07 reference can hold a Dog07 instance.
        Animal07 a = new Dog07("Rex", "Labrador");
        System.out.println("  LIVE DEMO — Animal07 reference holding a Dog07 instance:");
        System.out.println("    a.toString() = " + a);
        System.out.print("    a.speak()    -> ");
        a.speak();   // dispatches to Dog07.speak() at runtime
        System.out.println();

        Animal07 g = new GuideDog07("Buddy", "Poodle", "Alice");
        System.out.println("  Animal07 reference holding a GuideDog07 instance:");
        System.out.println("    g.toString() = " + g);
        System.out.print("    g.speak()    -> ");
        g.speak();   // dispatches to GuideDog07.speak() at runtime
        System.out.println();
        System.out.println("  Both Dog07 and GuideDog07 MUST implement speak() — the abstract");
        System.out.println("  method in Animal07 enforces this at compile time.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 7 — INHERITANCE CHAIN
    // =========================================================================

    /**
     * Explains multi-level inheritance, what each level inherits transitively,
     * and the method resolution order (MRO). Demonstrates {@code instanceof}
     * checks at every level of the {@code Animal07 -> Dog07 -> GuideDog07} chain.
     *
     * <pre>
     *  EXAMPLE CHAIN:
     *    abstract class Animal07 { void speak(); }
     *    class Dog07 extends Animal07 { void fetch(String item); }
     *    class GuideDog07 extends Dog07 { void guide(); }
     *
     *  WHAT GuideDog07 INHERITS:
     *    - All accessible members of Dog07 (directly)
     *    - All accessible members of Animal07 (transitively, through Dog07)
     *    - All members of Object (transitively, through Animal07)
     *
     *  METHOD RESOLUTION ORDER:
     *    When a method is called, the JVM searches:
     *    1. The runtime class (most specific)
     *    2. Its direct superclass
     *    3. Continues up the chain until Object
     *    The FIRST match found is the one that runs.
     *
     *  IMPORTANT LIMITS:
     *    class C extends A, B { }   // COMPILE ERROR — multiple class inheritance
     *    class C implements IA, IB { }  // VALID — multiple interface implementation
     *
     *  DESIGN ADVICE:
     *    Deep chains (more than 3-4 levels) are a design smell. They create tight
     *    coupling. Prefer composition or interfaces when the hierarchy grows too deep.
     * </pre>
     */
    private static void explainInheritanceChain() {
        printSection("CONCEPT 7 - INHERITANCE CHAIN (multi-level resolution)");

        System.out.println("  Chain: Animal07 -> Dog07 -> GuideDog07");
        System.out.println("  GuideDog07 inherits from Dog07, which inherits from Animal07.");
        System.out.println("  GuideDog07 therefore has access to all accessible members of both.");
        System.out.println();
        System.out.println("  METHOD RESOLUTION ORDER: JVM searches from the most specific");
        System.out.println("  (runtime) class upward until it finds the first matching method.");
        System.out.println();

        GuideDog07 guide = new GuideDog07("Buddy", "Labrador", "Alice");
        System.out.println();

        System.out.println("  guide.speak()         — resolved in GuideDog07:");
        System.out.print("    -> ");
        guide.speak();

        System.out.println("  guide.fetch(\"ball\")   — defined in Dog07, inherited by GuideDog07:");
        guide.fetch("ball");

        System.out.println("  guide.guide()         — defined only in GuideDog07:");
        guide.guide();
        System.out.println();

        System.out.println("  instanceof checks (every ancestor returns true):");
        System.out.println("    guide instanceof GuideDog07 = " + (guide instanceof GuideDog07));
        System.out.println("    guide instanceof Dog07      = " + (guide instanceof Dog07));
        System.out.println("    guide instanceof Animal07   = " + (guide instanceof Animal07));
        System.out.println("    guide instanceof Object     = " + (guide instanceof Object));
        System.out.println();
        System.out.println("  The is-a relationship is transitive through the entire chain.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 8 — CONSTRUCTOR CHAINING
    // =========================================================================

    /**
     * Explains constructor chaining in inheritance. The parent constructor always
     * runs first — this is guaranteed by the JVM and propagates all the way up
     * to {@link Object}.
     *
     * <pre>
     *  RULES:
     *  1. The first statement of every constructor is either:
     *       super(...)  — explicit call to a specific parent constructor, OR
     *       this(...)   — call to another constructor in the same class.
     *     If neither is written, the compiler inserts super() automatically.
     *  2. If the parent has no no-arg constructor, you MUST call super(args).
     *     Omitting it causes a compile error.
     *
     *  EXECUTION ORDER for new GuideDog07("Max", "Poodle", "Carol"):
     *    1. GuideDog07() -> Dog07() -> Animal07() -> Object()  [chain builds up]
     *    2. Object() body runs
     *    3. Animal07() body runs
     *    4. Dog07() body runs
     *    5. GuideDog07() body runs
     *
     *  WHY does the parent run first?
     *    The parent's constructor initialises the inherited fields. If the child
     *    ran first and tried to use those fields, they would be uninitialised.
     *    Running the parent first guarantees a fully initialised base before the
     *    child adds its own state.
     * </pre>
     */
    private static void explainConstructorChaining() {
        printSection("CONCEPT 8 - CONSTRUCTOR CHAINING (parent runs first, print order)");

        System.out.println("  When a subclass object is created, the PARENT constructor");
        System.out.println("  always runs FIRST. This propagates all the way up to Object.");
        System.out.println();
        System.out.println("  RULES:");
        System.out.println("  1. First statement is super(...) or this(...); compiler inserts");
        System.out.println("     super() automatically if neither is written.");
        System.out.println("  2. If the parent has no no-arg constructor, super(args) is mandatory.");
        System.out.println();
        System.out.println("  EXPECTED ORDER for new GuideDog07(...):");
        System.out.println("    Animal07 constructor -> Dog07 constructor -> GuideDog07 constructor");
        System.out.println();

        System.out.println("  LIVE DEMO — new GuideDog07(\"Max\", \"Poodle\", \"Carol\"):");
        System.out.println();
        GuideDog07 g = new GuideDog07("Max", "Poodle", "Carol");
        System.out.println();
        System.out.println("  Observation: Animal07 ran first, Dog07 second, GuideDog07 last.");
        System.out.println("  The deepest ancestor always initialises first — guaranteed by the JVM.");
        System.out.println();

        // Implicit super() demo with local classes.
        class Alpha {
            Alpha() { System.out.println("    [Alpha constructor] runs — compiler inserted super() in Beta"); }
        }
        class Beta extends Alpha {
            Beta() {
                // Compiler inserts: super();  <-- invisible but guaranteed
                System.out.println("    [Beta constructor] runs after Alpha");
            }
        }

        System.out.println("  IMPLICIT super() DEMO — new Beta() (no explicit super() written):");
        System.out.println();
        new Beta();
        System.out.println();
        System.out.println("  Alpha ran first even though Beta's constructor wrote nothing.");
        System.out.println("  The compiler silently inserted super() as the first statement.");
        System.out.println();
    }
}

// =============================================================================
// PACKAGE-PRIVATE HELPER CLASSES
// Placed at the bottom so Theory is the first thing a reader sees.
// Package-private (no 'public') — accessible within module07_inheritance only.
// The '07' suffix avoids name collisions with Animal/Dog/GuideDog in Examples.java.
// =============================================================================

/**
 * Abstract base class representing any animal in the Module 07 hierarchy.
 *
 * <p>Cannot be instantiated directly — {@code new Animal07("Rex")} is a compile
 * error. Every concrete subclass must implement {@link #speak()}, providing the
 * specific vocalisation for that animal type.</p>
 *
 * <p>Demonstrates:</p>
 * <ul>
 *   <li>Abstract class with one abstract and one concrete member</li>
 *   <li>Constructor that prints to make chaining order visible</li>
 *   <li>Protected field accessible to subclasses without a getter</li>
 * </ul>
 *
 * @see Dog07
 * @see GuideDog07
 */
abstract class Animal07 {

    /** The animal's name. Protected so subclasses can read it directly. */
    protected final String name;

    /**
     * Constructs an {@code Animal07} with the given name.
     *
     * <p>Prints a trace line so constructor chaining is visible in the console
     * when a subclass object is created.</p>
     *
     * @param name the animal's name; must not be {@code null}
     */
    Animal07(String name) {
        this.name = name;
        System.out.println("    [Animal07 constructor] name=" + name);
    }

    /**
     * Prints the animal's characteristic vocalisation to standard output.
     *
     * <p>Abstract — every concrete subclass must provide its own implementation.
     * This forces each animal type to vocalise in its own way.</p>
     */
    abstract void speak();

    /**
     * Returns a string representation of this animal.
     *
     * <p>Overrides {@link Object#toString()} to produce a readable description
     * instead of the default {@code ClassName@hexHash}.</p>
     *
     * @return a human-readable description of this animal
     */
    @Override
    public String toString() {
        return "Animal07[name=" + name + "]";
    }
}

// -----------------------------------------------------------------------------

/**
 * Second level of the hierarchy — a {@code Dog07} is-an {@code Animal07}.
 *
 * <p>Extends {@link Animal07} with a breed and the ability to fetch an item.
 * Implements the abstract {@link #speak()} method and overrides
 * {@link #toString()} by calling {@code super.toString()} first.</p>
 *
 * <p>Demonstrates:</p>
 * <ul>
 *   <li>{@code super(name)} — explicit parent constructor call (must be first)</li>
 *   <li>{@code @Override speak()} — implementing the abstract contract</li>
 *   <li>{@code super.toString()} — extending, not replacing, parent output</li>
 *   <li>{@link #fetch(String)} — a Dog07-specific method not in Animal07</li>
 * </ul>
 *
 * @see Animal07
 * @see GuideDog07
 */
class Dog07 extends Animal07 {

    /** The dog's breed (e.g., "Labrador", "Poodle"). */
    protected final String breed;

    /**
     * Constructs a {@code Dog07} with the given name and breed.
     *
     * <p>{@code super(name)} is the first statement — it runs
     * {@link Animal07#Animal07(String)} before any Dog07-specific
     * initialisation, guaranteeing that {@code name} is set before this
     * constructor body uses it.</p>
     *
     * @param name  the dog's name
     * @param breed the dog's breed
     */
    Dog07(String name, String breed) {
        super(name);   // WHY first? Animal07 must initialise name before Dog07 uses it.
        this.breed = breed;
        System.out.println("    [Dog07 constructor] breed=" + breed);
    }

    /**
     * Prints the dog's bark to standard output.
     *
     * <p>Implements the abstract method declared in {@link Animal07}.</p>
     */
    @Override
    void speak() {
        System.out.println(name + " barks: Woof! Woof!");
    }

    /**
     * Simulates the dog fetching an item.
     *
     * <p>This method is only accessible when the reference type is {@code Dog07}
     * or a subclass — it is not visible through an {@code Animal07} reference.</p>
     *
     * @param item the item the dog is fetching
     */
    void fetch(String item) {
        System.out.println("    " + name + " the " + breed + " fetches the " + item + "!");
    }

    /**
     * Returns a string representation of this dog.
     *
     * <p>Calls {@code super.toString()} to include the {@link Animal07} portion,
     * then appends breed information — extending, not replacing, the parent output.</p>
     *
     * @return a human-readable description of this dog
     */
    @Override
    public String toString() {
        return super.toString() + ", Dog07[breed=" + breed + "]";
    }
}

// -----------------------------------------------------------------------------

/**
 * Third level of the hierarchy — a {@code GuideDog07} is-a {@code Dog07}
 * is-an {@code Animal07}.
 *
 * <p>Extends {@link Dog07} with an owner and a guiding role. Overrides
 * {@link #speak()} to reflect the guide dog's trained, calm demeanour, and
 * overrides {@link #toString()} by calling {@code super.toString()} to build
 * the full three-level chain representation.</p>
 *
 * <p>Demonstrates:</p>
 * <ul>
 *   <li>Three-level constructor chaining via {@code super(name, breed)}</li>
 *   <li>{@code @Override speak()} — overriding an already-overridden method</li>
 *   <li>{@link #guide()} — a GuideDog07-specific method not in Dog07 or Animal07</li>
 *   <li>{@code super.toString()} — three-level chain in a single call</li>
 * </ul>
 *
 * @see Animal07
 * @see Dog07
 */
class GuideDog07 extends Dog07 {

    /** The name of the person this guide dog assists. */
    private final String owner;

    /**
     * Constructs a {@code GuideDog07} with the given name, breed, and owner.
     *
     * <p>{@code super(name, breed)} delegates to {@link Dog07#Dog07(String, String)},
     * which in turn calls {@link Animal07#Animal07(String)} — the full chain runs
     * before this constructor body executes.</p>
     *
     * @param name  the guide dog's name
     * @param breed the guide dog's breed
     * @param owner the name of the person the dog guides
     */
    GuideDog07(String name, String breed, String owner) {
        super(name, breed);   // WHY? Dog07 must initialise breed before GuideDog07 uses it.
        this.owner = owner;
        System.out.println("    [GuideDog07 constructor] owner=" + owner);
    }

    /**
     * Prints the guide dog's calm, focused vocalisation to standard output.
     *
     * <p>Overrides {@link Dog07#speak()} — a guide dog is trained to be quiet
     * and focused, so its speak() reflects that different behaviour.</p>
     */
    @Override
    void speak() {
        System.out.println(name + " gives a calm, focused bark to alert " + owner + ".");
    }

    /**
     * Simulates the guide dog leading its owner safely.
     *
     * <p>This method is only accessible when the reference type is
     * {@code GuideDog07} — it is not visible through {@code Animal07} or
     * {@code Dog07} references.</p>
     */
    void guide() {
        System.out.println("    " + name + " guides " + owner + " safely across the street.");
    }

    /**
     * Returns a string representation of this guide dog.
     *
     * <p>Calls {@code super.toString()} (which itself calls
     * {@code Animal07.toString()}) to build the full three-level chain
     * representation in a single, non-duplicating call.</p>
     *
     * @return a human-readable description of this guide dog
     */
    @Override
    public String toString() {
        return super.toString() + ", GuideDog07[owner=" + owner + "]";
    }
}
