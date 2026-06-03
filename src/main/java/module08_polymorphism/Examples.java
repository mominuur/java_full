package module08_polymorphism;

/**
 * Module 08 - Polymorphism: Examples
 *
 * Demonstrates five core polymorphism concepts using a PolyAnimal hierarchy:
 *   1. Dynamic dispatch  - JVM selects the correct makeSound() at runtime
 *   2. Upcasting         - storing a subclass reference in a superclass variable
 *   3. Downcasting       - recovering the subclass type, safely and unsafely
 *   4. Pattern matching  - instanceof (Java 16+) for concise type-safe branching
 *   5. Polymorphic method - one method that accepts any PolyAnimal subtype
 */
public class Examples {

    public static void main(String[] args) {
        printHeader("MODULE 08 - POLYMORPHISM: EXAMPLES");
        showDynamicDispatch();
        showUpcasting();
        showDowncasting();
        showPatternMatching();
        showPolymorphicMethod();
        printHeader("END OF MODULE 08 - EXAMPLES");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 1 - DYNAMIC DISPATCH
    // -------------------------------------------------------------------------

    private static void showDynamicDispatch() {
        printHeader("CONCEPT 1 - DYNAMIC DISPATCH");
        System.out.println("  The declared type of every element is PolyAnimal.");
        System.out.println("  The JVM calls makeSound() of the RUNTIME type — this is dynamic dispatch.");
        System.out.println();

        // Array declared as PolyAnimal[] — each element is a different subtype.
        // The loop never changes; only the runtime type does.
        PolyAnimal[] animals = {
            new PolyDog("Rex",    "Labrador"),
            new PolyCat("Misty"),
            new PolyBird("Tweety"),
            new PolyDog("Bruno",  "Bulldog"),
            new PolyCat("Shadow")
        };

        for (PolyAnimal a : animals) {
            System.out.printf("  %-8s -> %s%n", a.getName(), a.makeSound());
        }
        System.out.println();
        System.out.println("  KEY POINT: adding a new PolyAnimal subclass requires zero changes here.");
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // CONCEPT 2 - UPCASTING
    // -------------------------------------------------------------------------

    private static void showUpcasting() {
        printHeader("CONCEPT 2 - UPCASTING");
        System.out.println("  Upcasting is IMPLICIT and always SAFE — no cast syntax required.");
        System.out.println("  Trade-off: the supertype reference loses visibility of subclass members.");
        System.out.println();

        PolyDog dog = new PolyDog("Rex", "Labrador");

        // Implicit upcast — PolyDog IS-A PolyAnimal
        PolyAnimal animalRef = dog;

        System.out.println("  dog.getName()    = " + dog.getName());
        System.out.println("  dog.getBreed()   = " + dog.getBreed());
        System.out.println("  dog.fetch()      = " + dog.fetch());
        System.out.println("  dog.makeSound()  = " + dog.makeSound());
        System.out.println();
        System.out.println("  After upcast (animalRef = dog):");
        System.out.println("  animalRef.getName()    = " + animalRef.getName());
        System.out.println("  animalRef.makeSound()  = " + animalRef.makeSound());
        System.out.println("  animalRef.getBreed()   -> COMPILE ERROR if attempted");
        System.out.println("  animalRef.fetch()      -> COMPILE ERROR if attempted");
        System.out.println();
        System.out.println("  WHY? The runtime type is still PolyDog; upcasting changes the");
        System.out.println("  reference type, not the object in memory.");
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // CONCEPT 3 - DOWNCASTING
    // -------------------------------------------------------------------------

    private static void showDowncasting() {
        printHeader("CONCEPT 3 - DOWNCASTING");
        System.out.println("  Downcasting is EXPLICIT and can FAIL at runtime.");
        System.out.println("  Always guard with instanceof before casting.");
        System.out.println();

        PolyAnimal a1 = new PolyDog("Rex",   "Labrador");
        PolyAnimal a2 = new PolyCat("Misty");

        // Safe downcast — guarded with instanceof
        System.out.println("  SAFE DOWNCAST:");
        if (a1 instanceof PolyDog) {
            PolyDog d = (PolyDog) a1;
            System.out.println("  a1 is PolyDog -> fetch()  = " + d.fetch());
            System.out.println("  a1 is PolyDog -> breed    = " + d.getBreed());
        }
        if (a2 instanceof PolyCat) {
            PolyCat c = (PolyCat) a2;
            System.out.println("  a2 is PolyCat -> purr()   = " + c.purr());
        }
        if (!(a2 instanceof PolyDog)) {
            System.out.println("  a2 instanceof PolyDog = false -> cast skipped safely.");
        }
        System.out.println();

        // Unsafe downcast — no guard, throws ClassCastException
        System.out.println("  UNSAFE DOWNCAST (educational demo):");
        try {
            PolyDog wrong = (PolyDog) a2;   // a2 is PolyCat at runtime
            wrong.fetch();
        } catch (ClassCastException e) {
            System.out.println("  ClassCastException: " + e.getMessage());
            System.out.println("  LESSON: always use instanceof before downcasting.");
        }
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // CONCEPT 4 - PATTERN MATCHING instanceof (Java 16+)
    // -------------------------------------------------------------------------

    private static void showPatternMatching() {
        printHeader("CONCEPT 4 - PATTERN MATCHING instanceof (Java 16+)");
        System.out.println("  Combines the instanceof check AND the cast into one expression.");
        System.out.println("  OLD: if (a instanceof PolyDog) { PolyDog d = (PolyDog) a; ... }");
        System.out.println("  NEW: if (a instanceof PolyDog d) { ... }");
        System.out.println();

        PolyAnimal[] animals = {
            new PolyDog("Rex",    "Labrador"),
            new PolyCat("Misty"),
            new PolyBird("Tweety"),
            new PolyBird("Kiwi"),
            new PolyCat("Shadow")
        };

        for (PolyAnimal a : animals) {
            if (a instanceof PolyDog d) {
                System.out.printf("  DOG  | name=%-8s breed=%-12s fetch=%s%n",
                        d.getName(), d.getBreed(), d.fetch());
            } else if (a instanceof PolyCat c) {
                System.out.printf("  CAT  | name=%-8s purr=%s%n",
                        c.getName(), c.purr());
            } else if (a instanceof PolyBird b) {
                System.out.printf("  BIRD | name=%-8s fly=%s%n",
                        b.getName(), b.fly());
            }
        }
        System.out.println();
        System.out.println("  KEY POINT: bound variable (d, c, b) is scoped to its own if-block.");
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // CONCEPT 5 - POLYMORPHIC METHOD
    // -------------------------------------------------------------------------

    private static void showPolymorphicMethod() {
        printHeader("CONCEPT 5 - POLYMORPHIC METHOD");
        System.out.println("  One method accepts any PolyAnimal subtype — no modification needed");
        System.out.println("  when new subtypes are added. Open for extension, closed for modification.");
        System.out.println();

        describeAnimal(new PolyDog("Rex",    "Labrador"));
        describeAnimal(new PolyCat("Misty"));
        describeAnimal(new PolyBird("Tweety"));
        describeAnimal(new PolyDog("Bruno",  "Bulldog"));
        describeAnimal(new PolyCat("Shadow"));
        describeAnimal(new PolyBird("Kiwi"));
        System.out.println();
    }

    /** Polymorphic helper — works for any PolyAnimal subtype. */
    private static void describeAnimal(PolyAnimal a) {
        String base  = String.format("  %-8s | sound: %-14s", a.getName(), a.makeSound());
        String extra;
        if      (a instanceof PolyDog  d) extra = "| breed: " + d.getBreed() + " | " + d.fetch();
        else if (a instanceof PolyCat  c) extra = "| " + c.purr();
        else if (a instanceof PolyBird b) extra = "| " + b.fly();
        else                              extra = "| (unknown type)";
        System.out.println(base + extra);
    }

    // -------------------------------------------------------------------------
    // UTILITY
    // -------------------------------------------------------------------------

    static void printHeader(String title) {
        String sep = "=".repeat(65);
        System.out.println();
        System.out.println(sep);
        int pad = Math.max(0, (sep.length() - title.length() - 2) / 2);
        System.out.println(" ".repeat(pad) + " " + title);
        System.out.println(sep);
    }
}

// =============================================================================
// SUPPORTING CLASSES  (package-private — implementation details of this module)
// =============================================================================

abstract class PolyAnimal {
    private final String name;

    PolyAnimal(String name) { this.name = name; }

    String getName() { return name; }

    abstract String makeSound();

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[name=" + name + "]";
    }
}

// -----------------------------------------------------------------------------

class PolyDog extends PolyAnimal {
    private final String breed;

    PolyDog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    String getBreed() { return breed; }

    String fetch() { return getName() + " fetches the ball!"; }

    @Override
    String makeSound() { return "Woof!"; }
}

// -----------------------------------------------------------------------------

class PolyCat extends PolyAnimal {

    PolyCat(String name) { super(name); }

    String purr() { return getName() + " purrs contentedly..."; }

    @Override
    String makeSound() { return "Meow!"; }
}

// -----------------------------------------------------------------------------

class PolyBird extends PolyAnimal {

    PolyBird(String name) { super(name); }

    String fly() { return getName() + " soars through the sky!"; }

    @Override
    String makeSound() { return "Tweet!"; }
}
