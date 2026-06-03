package module06_classes_objects;

import java.util.Objects;

/**
 * Module 06 — Classes and Objects.
 *
 * <p>Covers the eight foundational concepts of Java's object-oriented model:
 * class vs object, fields, constructors, the {@code this} keyword,
 * getters/setters, {@code toString}, {@code equals}/{@code hashCode},
 * and the object lifecycle on the heap.
 *
 * <p>Run {@link #main(String[])} to print an annotated walkthrough of every concept.
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Theory {

    // -------------------------------------------------------------------------
    // Constants
    // -------------------------------------------------------------------------

    /** Visual separator printed between concept sections. */
    private static final String SEPARATOR = "=".repeat(60);

    // =========================================================================
    // Static Nested Class
    // =========================================================================

    /**
     * A simple value type representing an automobile.
     *
     * <p>Demonstrates instance fields, a parameterized constructor,
     * {@code this} disambiguation, encapsulation via getters/setters,
     * and a hand-written {@link #toString()}, {@link #equals(Object)},
     * and {@link #hashCode()}.
     */
    static class Car {

        /** Manufacturer name (e.g. "Toyota"). */
        private String make;

        /** Model name (e.g. "Camry"). */
        private String model;

        /** Four-digit model year (e.g. 2024). */
        private int year;

        /** Total number of {@code Car} instances created in this JVM session. */
        private static int instanceCount = 0;

        /** Maximum allowed model year — cannot be changed after class loading. */
        static final int MAX_YEAR = 2030;

        /**
         * Constructs a {@code Car} with the supplied attributes.
         *
         * @param make  manufacturer name; must not be {@code null}
         * @param model model name; must not be {@code null}
         * @param year  model year; must be &gt; 1885 and &le; {@value #MAX_YEAR}
         */
        Car(String make, String model, int year) {
            this.make  = make;   // 'this' disambiguates field from parameter
            this.model = model;
            this.year  = year;
            instanceCount++;
        }

        /** @return the manufacturer name */
        String getMake()  { return make; }

        /** @return the model name */
        String getModel() { return model; }

        /** @return the model year */
        int getYear()     { return year; }

        /**
         * Updates the model year after validation.
         *
         * @param year new year; silently ignored if outside [1886, {@value #MAX_YEAR}]
         */
        void setYear(int year) {
            if (year > 1885 && year <= MAX_YEAR) {
                this.year = year;   // validation before assignment
            } else {
                System.out.println("  [setter] Invalid year " + year + " — update rejected.");
            }
        }

        /** @return total {@code Car} objects created since class was loaded */
        static int getInstanceCount() { return instanceCount; }

        /**
         * Returns a human-readable representation of this car.
         *
         * @return formatted string, e.g. {@code Car{make='Toyota', model='Camry', year=2024}}
         */
        @Override
        public String toString() {
            return "Car{make='" + make + "', model='" + model + "', year=" + year + "}";
        }

        /**
         * Two {@code Car} objects are equal when all three fields match.
         *
         * @param o the object to compare
         * @return {@code true} if {@code o} is a {@code Car} with identical fields
         */
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Car other)) return false;
            return year == other.year
                    && Objects.equals(make,  other.make)
                    && Objects.equals(model, other.model);
        }

        /**
         * Hash code consistent with {@link #equals(Object)}.
         *
         * @return hash derived from all three fields
         */
        @Override
        public int hashCode() {
            return Objects.hash(make, model, year);
        }
    }

    // =========================================================================
    // Utility
    // =========================================================================

    /**
     * Prints a titled section header followed by the separator line.
     *
     * @param title the concept title to display
     */
    private static void printSection(String title) {
        System.out.println("\n" + SEPARATOR);
        System.out.println("  " + title);
        System.out.println(SEPARATOR);
    }

    // =========================================================================
    // Concept Methods
    // =========================================================================

    /**
     * (1) Explains the difference between a class (blueprint) and an object (instance).
     *
     * <p>A class defines structure and behaviour; {@code new} allocates memory on the
     * heap and returns a reference to the freshly constructed object.
     */
    private static void explainClassVsObject() {
        printSection("1. Class vs Object");
        System.out.println("  Class  -> blueprint / template (no memory allocated yet)");
        System.out.println("  Object -> live instance created with 'new' on the heap");
        System.out.println();

        Car blueprint;                          // declaration — no object yet
        blueprint = new Car("Toyota", "Camry", 2024);   // 'new' allocates + constructs
        System.out.println("  Created: " + blueprint);
        System.out.println("  Reference variable 'blueprint' holds a heap address, not the object itself.");
    }

    /**
     * (2) Explains instance fields, static fields, and final fields.
     *
     * <ul>
     *   <li><b>Instance field</b> — unique copy per object (e.g. {@code make}).</li>
     *   <li><b>Static field</b>  — shared across all instances (e.g. {@code instanceCount}).</li>
     *   <li><b>Final field</b>   — assigned once; value never changes (e.g. {@code MAX_YEAR}).</li>
     * </ul>
     */
    private static void explainFields() {
        printSection("2. Fields — Instance vs Static vs Final");
        Car c1 = new Car("Honda",  "Civic", 2022);
        Car c2 = new Car("Ford",   "Focus", 2023);

        System.out.println("  c1 (instance field make) : " + c1.getMake());
        System.out.println("  c2 (instance field make) : " + c2.getMake());
        System.out.println("  Static instanceCount     : " + Car.getInstanceCount() + "  <- shared by all");
        System.out.println("  Final  MAX_YEAR          : " + Car.MAX_YEAR           + "  <- compile-time constant");
    }

    /**
     * (3) Explains default constructors, parameterized constructors, and constructor chaining
     * via {@code this()}.
     *
     * <p>If no constructor is declared the compiler inserts a no-arg default.
     * {@code this(...)} must be the first statement in a constructor body.
     */
    private static void explainConstructors() {
        printSection("3. Constructors — Default, Parameterized, this() Chaining");
        System.out.println("  Default constructor     -> compiler-generated when none declared");
        System.out.println("  Parameterized           -> Car(make, model, year)");
        System.out.println("  this() chaining example (pseudo-code):");
        System.out.println("    Car(String make) { this(make, \"Unknown\", 2000); }");
        System.out.println("    -> delegates to the full constructor, avoids duplication");

        Car chained = new Car("BMW", "Unknown", 2000);  // simulates chained default
        System.out.println("  Chained result: " + chained);
    }

    /**
     * (4) Explains how the {@code this} keyword disambiguates instance fields from
     * constructor/method parameters that share the same name.
     */
    private static void explainThisKeyword() {
        printSection("4. The 'this' Keyword");
        System.out.println("  Inside Car(String make, ...) the parameter 'make' shadows the field.");
        System.out.println("  'this.make = make' writes the parameter value into the instance field.");
        System.out.println("  Without 'this.make', the assignment would be a no-op (param = param).");

        Car car = new Car("Audi", "A4", 2025);
        System.out.println("  Constructed correctly via this: " + car);
    }

    /**
     * (5) Explains encapsulation through getters and setters, including input validation
     * inside a setter to protect invariants.
     */
    private static void explainGettersSetters() {
        printSection("5. Getters and Setters — Encapsulation + Validation");
        Car car = new Car("Tesla", "Model 3", 2023);
        System.out.println("  Before setYear: " + car.getYear());

        car.setYear(2026);                  // valid — accepted
        System.out.println("  After  setYear(2026): " + car.getYear());

        car.setYear(1800);                  // invalid — rejected by validation
        System.out.println("  After  setYear(1800): " + car.getYear() + "  (unchanged)");

        System.out.println("  Fields are private; external code can only access them via get/set.");
    }

    /**
     * (6) Contrasts the default {@code Object.toString()} output (class name + hash)
     * with the overridden version that returns meaningful field data.
     */
    private static void explainToString() {
        printSection("6. toString() — Default vs Overridden");
        Car car = new Car("Mazda", "CX-5", 2024);

        // Calling Object's toString would print something like: module06_classes_objects.Theory$Car@1b6d3586
        System.out.println("  Default  Object.toString() pattern : ClassName@hexHashCode");
        System.out.println("  Overridden toString()              : " + car);   // uses Car.toString()
        System.out.println("  Always override toString() for meaningful logging and debugging.");
    }

    /**
     * (7) Explains reference equality ({@code ==}) versus logical equality ({@code equals}),
     * and the contract that {@code hashCode} must be consistent with {@code equals}.
     */
    private static void explainEqualsHashCode() {
        printSection("7. equals() and hashCode()");
        Car a = new Car("Kia", "Sportage", 2023);
        Car b = new Car("Kia", "Sportage", 2023);   // same data, different object

        System.out.println("  a == b            : " + (a == b)         + "  (different heap addresses)");
        System.out.println("  a.equals(b)       : " + a.equals(b)      + "  (same field values)");
        System.out.println("  a.hashCode()      : " + a.hashCode());
        System.out.println("  b.hashCode()      : " + b.hashCode()      + "  (must match when equals=true)");
        System.out.println("  Contract: if a.equals(b) then a.hashCode() == b.hashCode().");
        System.out.println("  Violating this breaks HashMap, HashSet, and other hash-based collections.");
    }

    /**
     * (8) Explains the Java object lifecycle: allocation on the heap via {@code new},
     * use through references, and eventual reclamation by the Garbage Collector (GC)
     * once no live references remain.
     */
    private static void explainObjectLifecycle() {
        printSection("8. Object Lifecycle — Heap, References, GC");
        System.out.println("  1. Allocation  : 'new Car(...)' reserves heap memory and runs constructor.");
        System.out.println("  2. Usage       : references (variables) point to the heap object.");
        System.out.println("  3. Unreachable : when all references go out of scope or are set to null,");
        System.out.println("                   the object becomes eligible for garbage collection.");
        System.out.println("  4. GC          : JVM reclaims memory automatically — no manual free().");
        System.out.println();

        Car temp = new Car("Volvo", "XC90", 2025);
        System.out.println("  Object in use : " + temp);
        temp = null;    // reference dropped — object now GC-eligible
        System.out.println("  temp set to null -> Car instance is now GC-eligible.");
        System.out.println("  Note: System.gc() is a hint only; GC timing is JVM-controlled.");
    }

    // =========================================================================
    // Entry Point
    // =========================================================================

    /**
     * Runs all eight concept demonstrations in sequence.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println(SEPARATOR);
        System.out.println("  MODULE 06 — Classes and Objects");
        System.out.println(SEPARATOR);

        explainClassVsObject();
        explainFields();
        explainConstructors();
        explainThisKeyword();
        explainGettersSetters();
        explainToString();
        explainEqualsHashCode();
        explainObjectLifecycle();

        System.out.println("\n" + SEPARATOR);
        System.out.println("  End of Module 06");
        System.out.println(SEPARATOR);
    }
}
