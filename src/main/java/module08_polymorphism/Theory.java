/**
 * <h1>Module 08 — Polymorphism: Theory</h1>
 *
 * <p>This file is a living, runnable document. Every concept explained in the
 * comments is also demonstrated in the {@code main} method so you can read the
 * theory and immediately see its effect in the console output.</p>
 *
 * <hr>
 *
 * <h2>1. What Is Polymorphism?</h2>
 *
 * <p><b>Polymorphism</b> (from Greek: <em>poly</em> = many, <em>morphe</em> = form)
 * is the ability of a single reference or method name to take on <em>many forms</em>
 * depending on the actual type of the object or the arguments supplied at the call site.</p>
 *
 * <p>Java supports two distinct kinds of polymorphism:</p>
 * <pre>
 *  KIND                  RESOLVED AT    MECHANISM
 *  --------------------  -------------  -------------------------------------------
 *  Runtime polymorphism  Runtime        Method overriding + dynamic dispatch (JVM)
 *  Compile-time poly.    Compile time   Method overloading (compiler picks overload)
 * </pre>
 *
 * <p><b>Why does it matter?</b> Polymorphism lets you write code that works on the
 * <em>supertype</em> (e.g. {@code Animal}) and automatically does the right thing
 * for every subtype ({@code Dog}, {@code Cat}, {@code Bird}) — without a single
 * {@code if/else} or {@code switch} on the type. Adding a new subtype requires
 * zero changes to the calling code.</p>
 *
 * <hr>
 *
 * <h2>2. Method Overriding — Runtime Polymorphism</h2>
 *
 * <p>A subclass <b>overrides</b> a superclass method by declaring a method with the
 * same name, same parameter list, and a return type that is the same or a subtype
 * (covariant return). The {@code @Override} annotation asks the compiler to verify
 * that an override is actually happening — use it always.</p>
 *
 * <p><b>Dynamic dispatch</b>: when you call an overridden method through a superclass
 * reference, the JVM looks up the <em>actual runtime type</em> of the object and
 * invokes <em>that</em> class's version of the method. The declared type of the
 * reference is irrelevant at runtime.</p>
 *
 * <pre>
 *  Animal a = new Dog();   // declared type: Animal, actual type: Dog
 *  a.speak();              // JVM dispatches to Dog.speak(), NOT Animal.speak()
 *
 *  HOW THE JVM DOES IT — Virtual Method Table (vtable):
 *  Every class has a vtable: a table of pointers to its method implementations.
 *  When a method is overridden, the subclass vtable entry points to the subclass
 *  method. The JVM follows the vtable of the ACTUAL object, not the reference type.
 * </pre>
 *
 * <hr>
 *
 * <h2>3. Method Overloading — Compile-Time Polymorphism</h2>
 *
 * <p>A class can define multiple methods with the <em>same name</em> but
 * <em>different parameter lists</em> (different number, types, or order of parameters).
 * The compiler selects the correct overload at compile time based on the static types
 * of the arguments. Return type alone is NOT sufficient to distinguish overloads.</p>
 *
 * <pre>
 *  void describe(Animal a)  { ... }   // overload 1
 *  void describe(String s)  { ... }   // overload 2
 *  void describe(int n)     { ... }   // overload 3
 *
 *  describe(new Dog());   // compiler picks overload 1 (Dog IS-A Animal)
 *  describe("hello");     // compiler picks overload 2
 *  describe(42);          // compiler picks overload 3
 * </pre>
 *
 * <hr>
 *
 * <h2>4. Upcasting</h2>
 *
 * <p><b>Upcasting</b> is assigning a subclass object to a superclass reference.
 * It is always safe and always implicit — no cast syntax required. The object
 * does not change; only the reference type narrows the visible API to the
 * superclass interface.</p>
 *
 * <pre>
 *  Dog dog = new Dog();
 *  Animal a = dog;        // upcast — implicit, always safe
 *
 *  WHY is it always safe?
 *  Because every Dog IS-A Animal (Liskov Substitution Principle).
 *  The compiler can verify this at compile time from the class hierarchy.
 * </pre>
 *
 * <hr>
 *
 * <h2>5. Downcasting</h2>
 *
 * <p><b>Downcasting</b> is casting a superclass reference back to a subclass type.
 * It requires an explicit cast and can fail at runtime with a
 * {@link ClassCastException} if the actual object is not of the target type.</p>
 *
 * <pre>
 *  Animal a = new Dog();
 *  Dog d = (Dog) a;       // downcast — explicit, safe here because a IS a Dog
 *
 *  Animal a2 = new Cat();
 *  Dog d2 = (Dog) a2;     // THROWS ClassCastException at runtime!
 *                         // a2 holds a Cat, not a Dog
 *
 *  SAFE PATTERN — always guard with instanceof before downcasting:
 *  if (a instanceof Dog) {
 *      Dog d = (Dog) a;   // safe: we verified the actual type first
 *  }
 * </pre>
 *
 * <hr>
 *
 * <h2>6. Pattern Matching instanceof (Java 16+)</h2>
 *
 * <p>Java 16 introduced <b>pattern matching for instanceof</b>, which combines the
 * type check and the cast into a single expression, eliminating the redundant
 * explicit cast and the risk of a mismatch between the check and the cast.</p>
 *
 * <pre>
 *  BEFORE (Java 15 and earlier):
 *  if (a instanceof Dog) {
 *      Dog d = (Dog) a;       // redundant cast — we already know it's a Dog
 *      d.fetch();
 *  }
 *
 *  AFTER (Java 16+):
 *  if (a instanceof Dog d) {  // check AND bind in one step
 *      d.fetch();             // d is already typed as Dog, no cast needed
 *  }
 *
 *  WHY is this better?
 *  1. No redundant cast — the compiler handles it.
 *  2. No risk of copy-paste error between the instanceof type and the cast type.
 *  3. The bound variable (d) is only in scope where the check is true.
 * </pre>
 *
 * <hr>
 *
 * <h2>7. Polymorphic Arrays and Collections</h2>
 *
 * <p>Because every subclass IS-A superclass, an array or collection declared with
 * the superclass type can hold objects of any subtype. Iterating over such a
 * collection and calling an overridden method automatically invokes the correct
 * subtype implementation via dynamic dispatch.</p>
 *
 * <pre>
 *  Animal[] zoo = { new Dog(), new Cat(), new Bird() };
 *
 *  for (Animal a : zoo) {
 *      a.speak();   // Dog says "Woof!", Cat says "Meow!", Bird says "Tweet!"
 *  }
 *
 *  WHY is this powerful?
 *  Adding a new subtype (e.g. Fish) requires only creating the Fish class.
 *  The loop above works unchanged — zero modifications to calling code.
 * </pre>
 *
 * <hr>
 *
 * <h2>8. The Liskov Substitution Principle (LSP)</h2>
 *
 * <p>Formulated by Barbara Liskov (1987), the LSP states:</p>
 *
 * <blockquote>
 * <em>If S is a subtype of T, then objects of type T may be replaced with objects
 * of type S without altering any of the desirable properties of the program.</em>
 * </blockquote>
 *
 * <p>In plain terms: <b>a subclass must be usable wherever its superclass is expected,
 * without breaking the program's correctness.</b></p>
 *
 * <pre>
 *  LSP REQUIREMENTS for a subclass:
 *  1. Preconditions cannot be strengthened  — accept at least what the superclass accepts.
 *  2. Postconditions cannot be weakened     — guarantee at least what the superclass guarantees.
 *  3. Invariants must be preserved          — maintain the superclass's invariants.
 *  4. No new exceptions                     — do not throw exceptions the superclass does not.
 *
 *  LSP VIOLATION EXAMPLE:
 *  class Rectangle { setWidth(w); setHeight(h); }
 *  class Square extends Rectangle {
 *      setWidth(w)  { this.w = w; this.h = w; }  // VIOLATION: changes height too
 *      setHeight(h) { this.w = h; this.h = h; }  // VIOLATION: changes width too
 *  }
 *  Code that sets width and height independently on a Rectangle will break
 *  when given a Square — Square is NOT a valid substitute for Rectangle.
 *
 *  LSP CORRECT EXAMPLE:
 *  class Animal { speak(); }
 *  class Dog extends Animal { speak() { "Woof!"; } }
 *  class Cat extends Animal { speak() { "Meow!"; } }
 *  Any code expecting an Animal works correctly with Dog or Cat.
 * </pre>
 *
 * <hr>
 *
 * @author  LearningApp — Module 08
 * @version 1.0
 * @since   Java 21
 */
package module08_polymorphism;

/**
 * Runnable theory class for Module 08 — Polymorphism.
 *
 * <p>Run this class directly and the console output will walk you through each
 * polymorphism concept in order, pairing every explanation with live printed
 * output so the behaviour is immediately observable.</p>
 */
public class Theory {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // WHY constants? Centralising the separator string means changing the visual
    // style requires editing only one place — the DRY principle.
    // -------------------------------------------------------------------------

    /** Wide separator used to visually divide major sections in the console. */
    private static final String SEPARATOR = "=".repeat(65);

    /** Narrower separator used for sub-sections within a concept. */
    private static final String SUB_SEP = "-".repeat(65);

    // =========================================================================
    // ENTRY POINT
    // =========================================================================

    /**
     * Program entry point.
     *
     * <p>Calls each concept method in order. Every method prints its own section
     * header via {@link #printSection(String)} and then demonstrates the concept
     * with live output.</p>
     *
     * @param args command-line arguments (not used in this lesson)
     */
    public static void main(String[] args) {

        printSection("MODULE 08 - POLYMORPHISM: THEORY");
        System.out.println("  This program IS the lesson. Read the source and the output together.");
        System.out.println("  Source: src/main/java/module08_polymorphism/Theory.java");

        explainWhatIsPolymorphism();
        explainMethodOverriding();
        explainMethodOverloading();
        explainUpcasting();
        explainDowncasting();
        explainPatternMatchingInstanceof();
        explainPolymorphicArrays();
        explainLiskovSubstitutionPrinciple();

        printSection("END OF MODULE 08 - THEORY");
        System.out.println("  Next: module08_polymorphism.Examples  ->  hands-on examples");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 1 - WHAT IS POLYMORPHISM?
    // =========================================================================

    /**
     * Introduces polymorphism, its etymology, and the two kinds Java supports,
     * with a live demonstration showing the same reference producing different
     * behaviour depending on the actual object it holds.
     */
    private static void explainWhatIsPolymorphism() {
        printSection("CONCEPT 1 - WHAT IS POLYMORPHISM?");

        System.out.println("  ETYMOLOGY: poly (many) + morphe (form) = many forms.");
        System.out.println("  A single reference or method name behaves differently");
        System.out.println("  depending on the actual type of the object or arguments.");
        System.out.println();

        System.out.println("  TWO KINDS IN JAVA:");
        System.out.println(SUB_SEP);
        System.out.printf("  %-28s %-12s %s%n", "Kind", "Resolved at", "Mechanism");
        System.out.println("  " + "-".repeat(63));
        System.out.printf("  %-28s %-12s %s%n",
                "Runtime polymorphism",  "Runtime",  "Method overriding + dynamic dispatch");
        System.out.printf("  %-28s %-12s %s%n",
                "Compile-time polymorphism", "Compile", "Method overloading");
        System.out.println();

        System.out.println("  WHY DOES IT MATTER?");
        System.out.println(SUB_SEP);
        System.out.println("  Write code against the SUPERTYPE (Animal).");
        System.out.println("  It automatically does the right thing for every SUBTYPE");
        System.out.println("  (Dog, Cat, Bird) — without if/else chains on the type.");
        System.out.println("  Adding a new subtype requires ZERO changes to calling code.");
        System.out.println();

        // Live demo: same variable 'a', different actual types, different output.
        System.out.println("  LIVE DEMO - same reference, different actual types:");
        System.out.println(SUB_SEP);

        // WHY use an array here? To show the same loop works for all subtypes.
        TheoryAnimal[] animals = { new TheoryDog(), new TheoryCat(), new TheoryBird() };
        for (TheoryAnimal a : animals) {
            // The JVM dispatches to the actual type's speak() — not TheoryAnimal.speak().
            System.out.println("  " + a.getClass().getSimpleName() + ".speak() -> " + a.speak());
        }
        System.out.println();
        System.out.println("  All three calls use the same reference type (TheoryAnimal).");
        System.out.println("  The JVM picks the correct speak() based on the ACTUAL object.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 2 - METHOD OVERRIDING (RUNTIME POLYMORPHISM)
    // =========================================================================

    /**
     * Explains method overriding, the {@code @Override} annotation, dynamic
     * dispatch, and the JVM's virtual method table (vtable) mechanism.
     * Demonstrates that the declared type of the reference does NOT determine
     * which method is called — the actual runtime type does.
     */
    private static void explainMethodOverriding() {
        printSection("CONCEPT 2 - METHOD OVERRIDING (RUNTIME POLYMORPHISM)");

        System.out.println("  A subclass OVERRIDES a superclass method by declaring a method");
        System.out.println("  with the same name and same parameter list.");
        System.out.println("  Use @Override always — the compiler verifies the override is real.");
        System.out.println();

        System.out.println("  DYNAMIC DISPATCH — how the JVM picks the method:");
        System.out.println(SUB_SEP);
        System.out.println("  Every class has a vtable (virtual method table):");
        System.out.println("    - A table of pointers to the class's method implementations.");
        System.out.println("    - When a method is overridden, the subclass vtable entry");
        System.out.println("      points to the SUBCLASS method, not the superclass method.");
        System.out.println("    - At runtime, the JVM follows the vtable of the ACTUAL object.");
        System.out.println("    - The declared type of the reference is irrelevant at runtime.");
        System.out.println();

        System.out.println("  CODE EXAMPLE:");
        System.out.println(SUB_SEP);
        System.out.println("    Animal a = new Dog();   // declared: Animal, actual: Dog");
        System.out.println("    a.speak();              // JVM dispatches to Dog.speak()");
        System.out.println();

        // Live demo: declared type is TheoryAnimal, actual types vary.
        System.out.println("  LIVE DEMO - declared type vs actual type:");
        System.out.println(SUB_SEP);

        TheoryAnimal ref1 = new TheoryDog();   // declared Animal, actual Dog
        TheoryAnimal ref2 = new TheoryCat();   // declared Animal, actual Cat
        TheoryAnimal ref3 = new TheoryBird();  // declared Animal, actual Bird

        // WHY print getClass()? To make the actual type visible alongside the output.
        System.out.println("  ref1 declared as TheoryAnimal, actual: " + ref1.getClass().getSimpleName());
        System.out.println("  ref1.speak() -> \"" + ref1.speak() + "\"  (Dog's version called)");
        System.out.println();
        System.out.println("  ref2 declared as TheoryAnimal, actual: " + ref2.getClass().getSimpleName());
        System.out.println("  ref2.speak() -> \"" + ref2.speak() + "\"  (Cat's version called)");
        System.out.println();
        System.out.println("  ref3 declared as TheoryAnimal, actual: " + ref3.getClass().getSimpleName());
        System.out.println("  ref3.speak() -> \"" + ref3.speak() + "\"  (Bird's version called)");
        System.out.println();

        System.out.println("  KEY RULE: the JVM always calls the method of the ACTUAL object,");
        System.out.println("  regardless of what type the reference is declared as.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 3 - METHOD OVERLOADING (COMPILE-TIME POLYMORPHISM)
    // =========================================================================

    /**
     * Explains method overloading, how the compiler selects the correct overload
     * at compile time based on argument types, and the rules for valid overloads.
     * Demonstrates multiple overloads of a {@code describe} method.
     */
    private static void explainMethodOverloading() {
        printSection("CONCEPT 3 - METHOD OVERLOADING (COMPILE-TIME POLYMORPHISM)");

        System.out.println("  Multiple methods with the SAME NAME but DIFFERENT parameter lists.");
        System.out.println("  The compiler selects the correct overload at COMPILE TIME");
        System.out.println("  based on the static types of the arguments.");
        System.out.println();

        System.out.println("  RULES FOR VALID OVERLOADS:");
        System.out.println(SUB_SEP);
        System.out.println("  VALID   - different number of parameters");
        System.out.println("  VALID   - different parameter types");
        System.out.println("  VALID   - different parameter order (if types differ)");
        System.out.println("  INVALID - return type alone does NOT distinguish overloads");
        System.out.println("  INVALID - parameter names alone do NOT distinguish overloads");
        System.out.println();

        System.out.println("  LIVE DEMO - describe() overloads:");
        System.out.println(SUB_SEP);

        // The compiler picks the right overload based on the argument type.
        // This selection happens at compile time — no runtime cost.
        describe(new TheoryDog());          // picks describe(TheoryAnimal)
        describe("a simple string");        // picks describe(String)
        describe(42);                       // picks describe(int)
        describe(new TheoryDog(), "Buddy"); // picks describe(TheoryAnimal, String)
        System.out.println();

        System.out.println("  OVERLOADING vs OVERRIDING:");
        System.out.println(SUB_SEP);
        System.out.printf("  %-20s %-20s %s%n", "Aspect", "Overloading", "Overriding");
        System.out.println("  " + "-".repeat(63));
        System.out.printf("  %-20s %-20s %s%n", "Resolved at",    "Compile time",  "Runtime");
        System.out.printf("  %-20s %-20s %s%n", "Class",          "Same class",    "Subclass");
        System.out.printf("  %-20s %-20s %s%n", "Parameters",     "Must differ",   "Must match");
        System.out.printf("  %-20s %-20s %s%n", "@Override",      "Not used",      "Always use it");
        System.out.printf("  %-20s %-20s %s%n", "Polymorphism",   "Compile-time",  "Runtime");
        System.out.println();
    }

    /**
     * Describes a {@link TheoryAnimal} object.
     * Overload 1 of 4 — selected when the argument is a {@code TheoryAnimal}.
     *
     * @param a the animal to describe
     */
    private static void describe(TheoryAnimal a) {
        // WHY print the overload number? To make it visible which overload the compiler chose.
        System.out.println("  [Overload 1 - TheoryAnimal] " + a.getClass().getSimpleName()
                + " says: " + a.speak());
    }

    /**
     * Describes a {@link String} value.
     * Overload 2 of 4 — selected when the argument is a {@code String}.
     *
     * @param s the string to describe
     */
    private static void describe(String s) {
        System.out.println("  [Overload 2 - String] \"" + s + "\"");
    }

    /**
     * Describes an {@code int} value.
     * Overload 3 of 4 — selected when the argument is an {@code int}.
     *
     * @param n the integer to describe
     */
    private static void describe(int n) {
        System.out.println("  [Overload 3 - int] " + n);
    }

    /**
     * Describes a {@link TheoryAnimal} with a given name.
     * Overload 4 of 4 — selected when two arguments (animal + name) are supplied.
     *
     * @param a    the animal to describe
     * @param name the animal's name
     */
    private static void describe(TheoryAnimal a, String name) {
        System.out.println("  [Overload 4 - TheoryAnimal + String] "
                + name + " the " + a.getClass().getSimpleName()
                + " says: " + a.speak());
    }

    // =========================================================================
    // CONCEPT 4 - UPCASTING
    // =========================================================================

    /**
     * Explains upcasting — assigning a subclass object to a superclass reference.
     * Demonstrates that upcasting is implicit, always safe, and that the object
     * itself does not change; only the visible API narrows to the superclass.
     */
    private static void explainUpcasting() {
        printSection("CONCEPT 4 - UPCASTING");

        System.out.println("  Assigning a SUBCLASS object to a SUPERCLASS reference.");
        System.out.println("  Always implicit (no cast syntax needed) and always safe.");
        System.out.println("  The object does NOT change — only the reference type narrows");
        System.out.println("  the visible API to the superclass interface.");
        System.out.println();

        System.out.println("  WHY is upcasting always safe?");
        System.out.println(SUB_SEP);
        System.out.println("  Because every Dog IS-A Animal (inheritance guarantees this).");
        System.out.println("  The compiler can verify this at compile time from the class hierarchy.");
        System.out.println("  No runtime check is needed — it cannot fail.");
        System.out.println();

        System.out.println("  LIVE DEMO:");
        System.out.println(SUB_SEP);

        TheoryDog dog = new TheoryDog();
        System.out.println("  TheoryDog dog = new TheoryDog();");
        System.out.println("  dog.speak()  -> \"" + dog.speak() + "\"");
        System.out.println("  dog.fetch()  -> \"" + dog.fetch() + "\"  (Dog-specific method)");
        System.out.println();

        // Upcast: implicit, no cast syntax required.
        TheoryAnimal animal = dog;  // WHY no cast? Because Dog IS-A Animal — always valid.
        System.out.println("  TheoryAnimal animal = dog;  // upcast — implicit, no cast syntax");
        System.out.println("  animal.speak() -> \"" + animal.speak() + "\"  (still Dog's version via dispatch)");
        System.out.println("  animal.fetch() -> COMPILE ERROR: fetch() not in Animal API");
        System.out.println("  (The Dog-specific method is hidden behind the Animal reference.)");
        System.out.println();

        System.out.println("  COMMON USE CASES FOR UPCASTING:");
        System.out.println(SUB_SEP);
        System.out.println("  1. Storing mixed subtypes in a single array/collection.");
        System.out.println("  2. Passing any subtype to a method that accepts the supertype.");
        System.out.println("  3. Returning a subtype from a method declared to return the supertype.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 5 - DOWNCASTING
    // =========================================================================

    /**
     * Explains downcasting — casting a superclass reference back to a subclass type.
     * Demonstrates the {@link ClassCastException} risk and the safe guard pattern
     * using {@code instanceof} before casting.
     */
    private static void explainDowncasting() {
        printSection("CONCEPT 5 - DOWNCASTING");

        System.out.println("  Casting a SUPERCLASS reference back to a SUBCLASS type.");
        System.out.println("  Requires an EXPLICIT cast. Can fail at runtime with");
        System.out.println("  ClassCastException if the actual object is not of the target type.");
        System.out.println();

        System.out.println("  SAFE DOWNCAST (actual type matches the cast):");
        System.out.println(SUB_SEP);

        TheoryAnimal a1 = new TheoryDog();   // actual type: Dog
        System.out.println("  TheoryAnimal a1 = new TheoryDog();");

        // Safe: a1 actually holds a Dog, so the cast succeeds.
        TheoryDog d = (TheoryDog) a1;
        System.out.println("  TheoryDog d = (TheoryDog) a1;  // safe — a1 IS a Dog");
        System.out.println("  d.fetch() -> \"" + d.fetch() + "\"");
        System.out.println();

        System.out.println("  UNSAFE DOWNCAST (actual type does NOT match — ClassCastException):");
        System.out.println(SUB_SEP);
        System.out.println("  TheoryAnimal a2 = new TheoryCat();");
        System.out.println("  TheoryDog d2 = (TheoryDog) a2;  // THROWS ClassCastException!");
        System.out.println("  a2 holds a Cat, not a Dog — the JVM detects this at runtime.");
        System.out.println();

        // Demonstrate the exception safely.
        TheoryAnimal a2 = new TheoryCat();
        try {
            TheoryDog d2 = (TheoryDog) a2;  // this will throw
            System.out.println("  d2.fetch() -> " + d2.fetch()); // never reached
        } catch (ClassCastException e) {
            System.out.println("  Caught: " + e.getClass().getSimpleName()
                    + " — cannot cast Cat to Dog");
        }
        System.out.println();

        System.out.println("  SAFE PATTERN — guard with instanceof before casting:");
        System.out.println(SUB_SEP);
        System.out.println("  if (a instanceof TheoryDog) {");
        System.out.println("      TheoryDog d = (TheoryDog) a;  // safe: type verified first");
        System.out.println("      d.fetch();");
        System.out.println("  }");
        System.out.println();

        // Live demo of the safe guard pattern.
        TheoryAnimal[] mixed = { new TheoryDog(), new TheoryCat(), new TheoryDog() };
        System.out.println("  LIVE DEMO - safe downcast with instanceof guard:");
        for (TheoryAnimal a : mixed) {
            if (a instanceof TheoryDog) {
                // WHY cast after instanceof? Because we have verified the type.
                TheoryDog dog = (TheoryDog) a;
                System.out.println("    Found a Dog -> fetch(): \"" + dog.fetch() + "\"");
            } else {
                System.out.println("    Not a Dog  -> skipping fetch()");
            }
        }
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 6 - PATTERN MATCHING INSTANCEOF (JAVA 16+)
    // =========================================================================

    /**
     * Explains pattern matching for {@code instanceof} introduced in Java 16,
     * which combines the type check and the cast into a single expression.
     * Demonstrates the before/after comparison and the scoping rules of the
     * bound variable.
     */
    private static void explainPatternMatchingInstanceof() {
        printSection("CONCEPT 6 - PATTERN MATCHING instanceof (Java 16+)");

        System.out.println("  Java 16 introduced pattern matching for instanceof.");
        System.out.println("  Combines the type CHECK and the CAST into one expression.");
        System.out.println("  Eliminates the redundant explicit cast and the risk of mismatch.");
        System.out.println();

        System.out.println("  BEFORE (Java 15 and earlier):");
        System.out.println(SUB_SEP);
        System.out.println("    if (a instanceof TheoryDog) {");
        System.out.println("        TheoryDog d = (TheoryDog) a;  // redundant cast");
        System.out.println("        d.fetch();");
        System.out.println("    }");
        System.out.println();

        System.out.println("  AFTER (Java 16+):");
        System.out.println(SUB_SEP);
        System.out.println("    if (a instanceof TheoryDog d) {   // check AND bind");
        System.out.println("        d.fetch();                     // d is already typed as Dog");
        System.out.println("    }");
        System.out.println();

        System.out.println("  WHY IS THIS BETTER?");
        System.out.println(SUB_SEP);
        System.out.println("  1. No redundant cast — the compiler handles it.");
        System.out.println("  2. No risk of copy-paste error between instanceof type and cast type.");
        System.out.println("  3. The bound variable is only in scope where the check is true.");
        System.out.println("  4. Works in switch expressions (Java 21 sealed types + patterns).");
        System.out.println();

        System.out.println("  LIVE DEMO - pattern matching instanceof:");
        System.out.println(SUB_SEP);

        TheoryAnimal[] zoo = { new TheoryDog(), new TheoryCat(), new TheoryBird(), new TheoryDog() };

        for (TheoryAnimal a : zoo) {
            // Pattern matching: check and bind in one step.
            // The bound variable (d, c, b) is only accessible inside the if block.
            if (a instanceof TheoryDog d) {
                System.out.println("  Dog  -> speak: \"" + d.speak() + "\", fetch: \"" + d.fetch() + "\"");
            } else if (a instanceof TheoryCat c) {
                System.out.println("  Cat  -> speak: \"" + c.speak() + "\", purr: \"" + c.purr() + "\"");
            } else if (a instanceof TheoryBird b) {
                System.out.println("  Bird -> speak: \"" + b.speak() + "\", fly: \"" + b.fly() + "\"");
            }
        }
        System.out.println();

        System.out.println("  SCOPING RULE:");
        System.out.println("    The bound variable (d, c, b) is in scope ONLY where the");
        System.out.println("    instanceof check is guaranteed to be true.");
        System.out.println("    The compiler enforces this — you cannot use d outside the if block.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 7 - POLYMORPHIC ARRAYS AND COLLECTIONS
    // =========================================================================

    /**
     * Demonstrates polymorphic arrays — arrays declared with a superclass type
     * that hold objects of various subtypes. Shows how dynamic dispatch makes
     * the same loop work correctly for all subtypes, and how adding a new subtype
     * requires no changes to the calling code.
     */
    private static void explainPolymorphicArrays() {
        printSection("CONCEPT 7 - POLYMORPHIC ARRAYS AND COLLECTIONS");

        System.out.println("  An array declared with a SUPERCLASS type can hold any SUBTYPE.");
        System.out.println("  Iterating and calling overridden methods automatically invokes");
        System.out.println("  the correct subtype implementation via dynamic dispatch.");
        System.out.println();

        System.out.println("  WHY IS THIS POWERFUL?");
        System.out.println(SUB_SEP);
        System.out.println("  Adding a new subtype (e.g. Fish) requires only creating the class.");
        System.out.println("  The loop below works UNCHANGED — zero modifications to calling code.");
        System.out.println("  This is the Open/Closed Principle: open for extension,");
        System.out.println("  closed for modification.");
        System.out.println();

        // WHY mix types in one array? To show the power of polymorphic collections.
        TheoryAnimal[] zoo = {
            new TheoryDog(),
            new TheoryCat(),
            new TheoryBird(),
            new TheoryDog(),
            new TheoryCat()
        };

        System.out.println("  LIVE DEMO - TheoryAnimal[] holding Dogs, Cats, and Birds:");
        System.out.println(SUB_SEP);
        System.out.println("  TheoryAnimal[] zoo = { Dog, Cat, Bird, Dog, Cat };");
        System.out.println();

        for (int i = 0; i < zoo.length; i++) {
            // Dynamic dispatch: the JVM calls the actual type's speak() each time.
            System.out.printf("  zoo[%d] (%s): speak() -> \"%s\"%n",
                    i, zoo[i].getClass().getSimpleName(), zoo[i].speak());
        }
        System.out.println();

        // Count subtypes to show we can still inspect the actual types when needed.
        long dogCount  = countType(zoo, TheoryDog.class);
        long catCount  = countType(zoo, TheoryCat.class);
        long birdCount = countType(zoo, TheoryBird.class);

        System.out.println("  Type counts in the array:");
        System.out.println("    Dogs:  " + dogCount);
        System.out.println("    Cats:  " + catCount);
        System.out.println("    Birds: " + birdCount);
        System.out.println();
    }

    /**
     * Counts how many elements in the given array are instances of the specified class.
     *
     * @param animals   the array to inspect
     * @param targetClass the class to count instances of
     * @return the number of elements whose actual type is {@code targetClass}
     */
    private static long countType(TheoryAnimal[] animals, Class<?> targetClass) {
        long count = 0;
        for (TheoryAnimal a : animals) {
            // WHY getClass() instead of instanceof? getClass() checks the exact type,
            // not subtypes. For this counting demo, exact type is what we want.
            if (a.getClass() == targetClass) count++;
        }
        return count;
    }

    // =========================================================================
    // CONCEPT 8 - LISKOV SUBSTITUTION PRINCIPLE
    // =========================================================================

    /**
     * Explains the Liskov Substitution Principle (LSP), its four requirements,
     * a classic violation example (Square/Rectangle), and a correct example
     * using the Animal hierarchy. Demonstrates LSP compliance by passing
     * subtypes to a method that expects the supertype.
     */
    private static void explainLiskovSubstitutionPrinciple() {
        printSection("CONCEPT 8 - LISKOV SUBSTITUTION PRINCIPLE (LSP)");

        System.out.println("  Formulated by Barbara Liskov (1987):");
        System.out.println();
        System.out.println("  \"If S is a subtype of T, then objects of type T may be replaced");
        System.out.println("   with objects of type S without altering any of the desirable");
        System.out.println("   properties of the program.\"");
        System.out.println();
        System.out.println("  Plain English: a SUBCLASS must be usable wherever its SUPERCLASS");
        System.out.println("  is expected, without breaking the program's correctness.");
        System.out.println();

        System.out.println("  FOUR REQUIREMENTS FOR LSP COMPLIANCE:");
        System.out.println(SUB_SEP);
        System.out.println("  1. Preconditions cannot be STRENGTHENED");
        System.out.println("     -> Accept at least what the superclass accepts.");
        System.out.println("  2. Postconditions cannot be WEAKENED");
        System.out.println("     -> Guarantee at least what the superclass guarantees.");
        System.out.println("  3. Invariants must be PRESERVED");
        System.out.println("     -> Maintain the superclass's invariants.");
        System.out.println("  4. No NEW exceptions");
        System.out.println("     -> Do not throw exceptions the superclass does not declare.");
        System.out.println();

        System.out.println("  CLASSIC LSP VIOLATION — Square extends Rectangle:");
        System.out.println(SUB_SEP);
        System.out.println("  class Rectangle { setWidth(w); setHeight(h); }");
        System.out.println("  class Square extends Rectangle {");
        System.out.println("      setWidth(w)  { this.w = w; this.h = w; }  // VIOLATION");
        System.out.println("      setHeight(h) { this.w = h; this.h = h; }  // VIOLATION");
        System.out.println("  }");
        System.out.println("  Code that sets width and height independently on a Rectangle");
        System.out.println("  will produce wrong results when given a Square.");
        System.out.println("  Square is NOT a valid substitute for Rectangle.");
        System.out.println();

        System.out.println("  LSP-COMPLIANT EXAMPLE — Animal hierarchy:");
        System.out.println(SUB_SEP);
        System.out.println("  Any code expecting an Animal works correctly with Dog, Cat, or Bird.");
        System.out.println("  Each subtype fulfils the Animal contract (speak() returns a sound).");
        System.out.println();

        System.out.println("  LIVE DEMO - passing subtypes to a method expecting Animal:");
        System.out.println(SUB_SEP);

        // WHY call makeAnimalSpeak with subtypes? To prove LSP: the method works
        // correctly for every subtype without knowing the actual type.
        makeAnimalSpeak(new TheoryDog());
        makeAnimalSpeak(new TheoryCat());
        makeAnimalSpeak(new TheoryBird());
        System.out.println();

        System.out.println("  makeAnimalSpeak(TheoryAnimal) works for ALL subtypes.");
        System.out.println("  No if/else, no instanceof, no type checking needed.");
        System.out.println("  This is LSP in action: subtypes are true substitutes.");
        System.out.println();
    }

    /**
     * Makes any {@link TheoryAnimal} speak, demonstrating LSP compliance.
     *
     * <p>This method works correctly for every subtype of {@code TheoryAnimal}
     * without knowing or caring about the actual type. This is only possible
     * because every subtype honours the {@code speak()} contract.</p>
     *
     * @param animal any animal; must not be {@code null}
     */
    private static void makeAnimalSpeak(TheoryAnimal animal) {
        // Dynamic dispatch ensures the correct speak() is called for each subtype.
        System.out.println("  " + animal.getClass().getSimpleName()
                + " substituted for Animal -> speak(): \"" + animal.speak() + "\"");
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
        // Centre the title within the separator width for visual balance.
        int padding = (SEPARATOR.length() - title.length() - 2) / 2;
        String pad = " ".repeat(Math.max(0, padding));
        System.out.println(pad + " " + title);
        System.out.println(SEPARATOR);
    }

    // =========================================================================
    // INNER HIERARCHY — used only within Theory.java for live demonstrations
    // WHY inner classes? Keeps the Theory file self-contained and runnable
    // without depending on Examples.java or Challenge.java.
    // =========================================================================

    /**
     * Minimal animal superclass used for Theory demonstrations.
     *
     * <p>Declares the {@code speak()} contract that all subtypes must honour,
     * satisfying the Liskov Substitution Principle.</p>
     */
    private static abstract class TheoryAnimal {

        /**
         * Returns the sound this animal makes.
         *
         * <p>Every subclass must override this method and return a non-null,
         * non-empty string — this is the contract that enables LSP compliance.</p>
         *
         * @return the animal's sound
         */
        public abstract String speak();
    }

    /** Dog subtype for Theory demonstrations. */
    private static class TheoryDog extends TheoryAnimal {

        /**
         * {@inheritDoc}
         *
         * @return {@code "Woof!"}
         */
        @Override
        public String speak() {
            // WHY @Override? The compiler verifies this is a real override, not a new method.
            return "Woof!";
        }

        /**
         * Dog-specific behaviour not present in the superclass.
         * Only accessible through a {@code TheoryDog} reference (or after downcasting).
         *
         * @return a description of the fetch action
         */
        public String fetch() {
            return "Fetching the ball!";
        }
    }

    /** Cat subtype for Theory demonstrations. */
    private static class TheoryCat extends TheoryAnimal {

        /** @return {@code "Meow!"} */
        @Override
        public String speak() {
            return "Meow!";
        }

        /**
         * Cat-specific behaviour not present in the superclass.
         *
         * @return a description of the purring action
         */
        public String purr() {
            return "Purring...";
        }
    }

    /** Bird subtype for Theory demonstrations. */
    private static class TheoryBird extends TheoryAnimal {

        /** @return {@code "Tweet!"} */
        @Override
        public String speak() {
            return "Tweet!";
        }

        /**
         * Bird-specific behaviour not present in the superclass.
         *
         * @return a description of the flying action
         */
        public String fly() {
            return "Soaring through the sky!";
        }
    }
}
