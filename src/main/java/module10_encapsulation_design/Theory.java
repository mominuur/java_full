package module10_encapsulation_design;

import java.util.Objects;

/**
 * Module 10 — Encapsulation and Design Principles.
 *
 * <p>Topics covered:
 * <ol>
 *   <li>Encapsulation — hide state, expose behaviour</li>
 *   <li>Access modifiers — private / package / protected / public</li>
 *   <li>Immutability — final fields, no setters, defensive copy</li>
 *   <li>Records — Java 16+ auto-generated members, compact constructor</li>
 *   <li>Builder pattern — telescoping-constructor problem, fluent Builder</li>
 *   <li>Defensive programming — requireNonNull, IllegalArgumentException</li>
 *   <li>Cohesion and coupling — high cohesion, low coupling, God-class</li>
 *   <li>SOLID — one sentence + example per principle</li>
 * </ol>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Theory {

    /** Visual separator printed between every section. */
    private static final String SEPARATOR = "=".repeat(60);

    /**
     * Runs all eight theory sections in order.
     *
     * @param args command-line arguments (ignored)
     */
    public static void main(String[] args) {
        explainEncapsulation();
        explainAccessModifiers();
        explainImmutability();
        explainRecords();
        explainBuilderPattern();
        explainDefensiveProgramming();
        explainCohesionCoupling();
        explainSOLID();
    }

    /**
     * Prints a titled section header followed by body text.
     *
     * @param title section title
     * @param body  content lines for the section
     */
    private static void printSection(String title, String body) {
        System.out.println(SEPARATOR);
        System.out.println("  " + title);
        System.out.println(SEPARATOR);
        System.out.println(body);
    }

    /**
     * Encapsulation: bundle data with methods; restrict direct field access.
     * Hide state, expose behaviour — callers use a stable public API while
     * the internal representation remains free to change.
     */
    private static void explainEncapsulation() {
        printSection("1. ENCAPSULATION — Hide State, Expose Behaviour",
            "Bundle fields and methods; keep fields private.\n" +
            "BAD : class Counter { public int count; }\n" +
            "GOOD: class Counter {\n" +
            "          private int count;\n" +
            "          public void increment() { count++; }\n" +
            "          public int  getCount()  { return count; }\n" +
            "      }\n" +
            "Benefit: invariants are protected; implementation can change freely.");
    }

    /**
     * Access modifiers: four visibility levels from most to least restrictive.
     * Rule of thumb — start with {@code private} and widen only when necessary.
     */
    private static void explainAccessModifiers() {
        printSection("2. ACCESS MODIFIERS",
            "Modifier     Class  Package  Subclass  World\n" +
            "private        Y       N        N        N\n" +
            "(package)      Y       Y        N        N\n" +
            "protected      Y       Y        Y        N\n" +
            "public         Y       Y        Y        Y\n\n" +
            "private   -> all fields; internal helpers.\n" +
            "package   -> utilities shared within the same package.\n" +
            "protected -> extension points for subclasses (use sparingly).\n" +
            "public    -> stable, documented API surface only.");
    }

    /**
     * Immutability: declare the class {@code final}, make every field
     * {@code private final}, provide no setters, and defensively copy
     * mutable inputs and outputs.
     */
    private static void explainImmutability() {
        printSection("3. IMMUTABILITY — Final Fields, No Setters, Defensive Copy",
            "Recipe:\n" +
            "  1. Declare class final.\n" +
            "  2. Every field: private final.\n" +
            "  3. No setters.\n" +
            "  4. Defensively copy mutable constructor arguments.\n" +
            "  5. Defensively copy mutable return values.\n\n" +
            "public final class DateRange {\n" +
            "    private final LocalDate start;\n" +
            "    private final LocalDate end;\n" +
            "    public DateRange(LocalDate s, LocalDate e) {\n" +
            "        this.start = Objects.requireNonNull(s);\n" +
            "        this.end   = Objects.requireNonNull(e);\n" +
            "    }\n" +
            "}\n" +
            "Benefit: thread-safe by design; safe to share and cache.");
    }

    /**
     * Records (Java 16+): transparent, immutable data carriers with
     * auto-generated constructor, accessors, equals, hashCode, toString.
     * Compact constructors allow validation without repeating assignments.
     */
    private static void explainRecords() {
        printSection("4. RECORDS — Java 16+ Immutable Data Carriers",
            "record Point(double x, double y) {}\n" +
            "// Auto-generated: constructor, x(), y(), equals, hashCode, toString\n\n" +
            "Compact constructor (validation only — assignments are implicit):\n" +
            "  record Percentage(int value) {\n" +
            "      Percentage {\n" +
            "          if (value < 0 || value > 100)\n" +
            "              throw new IllegalArgumentException(\"Must be 0-100\");\n" +
            "      }\n" +
            "  }\n" +
            "Limits: cannot extend a class; all fields are final.");
    }

    /** Builder pattern: fluent nested Builder replaces telescoping constructors. */
    private static void explainBuilderPattern() {
        printSection("5. BUILDER PATTERN — Fluent Construction",
            "Problem: new User(\"Alice\", \"a@x.com\", null, null, true, false, 30);\n\n" +
            "Solution:\n" +
            "  User user = new User.Builder(\"Alice\", \"a@x.com\")\n" +
            "                  .age(30).newsletter(true).build();\n\n" +
            "Structure:\n" +
            "  public final class User {\n" +
            "      private final String name; private final int age;\n" +
            "      private User(Builder b) { name = b.name; age = b.age; }\n" +
            "      public static final class Builder {\n" +
            "          private final String name; private int age;\n" +
            "          public Builder(String name) { this.name = name; }\n" +
            "          public Builder age(int a)   { age = a; return this; }\n" +
            "          public User    build()       { return new User(this); }\n" +
            "      }\n" +
            "  }\n" +
            "Benefit: readable call sites; defaults; single validation point.");
    }

    /** Defensive programming: validate at public boundaries; fail fast. */
    private static void explainDefensiveProgramming() {
        printSection("6. DEFENSIVE PROGRAMMING — Validate Early, Fail Fast",
            "Null check:\n" +
            "  this.name = Objects.requireNonNull(name, \"name must not be null\");\n\n" +
            "Range check:\n" +
            "  if (age < 0 || age > 150)\n" +
            "      throw new IllegalArgumentException(\"Invalid age: \" + age);\n\n" +
            "State check:\n" +
            "  if (!initialised)\n" +
            "      throw new IllegalStateException(\"Call init() first\");\n\n" +
            "Rules:\n" +
            "  - Validate at public API boundaries, not deep inside helpers.\n" +
            "  - Include the bad value in the exception message.\n" +
            "  - Never silently swallow invalid input.");
    }

    /**
     * Cohesion and coupling: a well-designed class has high cohesion
     * (every member serves one clear purpose) and low coupling (minimal
     * dependencies on other classes). The God-class anti-pattern is the
     * opposite: one class that knows and does everything.
     */
    private static void explainCohesionCoupling() {
        printSection("7. COHESION AND COUPLING",
            "High cohesion : every method and field serves one clear purpose.\n" +
            "Low  coupling : classes interact through narrow, stable interfaces.\n\n" +
            "God-class anti-pattern:\n" +
            "  A single class with hundreds of fields from unrelated domains.\n" +
            "  Fix: split by responsibility — each class owns one concern.\n\n" +
            "Practical rules:\n" +
            "  - One reason to change per class (see SRP).\n" +
            "  - Depend on abstractions (interfaces), not concrete classes.\n" +
            "  - Prefer composition over inheritance to reduce coupling.");
    }

    /**
     * SOLID principles: five foundational object-oriented design guidelines.
     * Each principle is summarised in one sentence with a concrete Java example.
     *
     * <ul>
     *   <li><b>S</b> — Single Responsibility Principle</li>
     *   <li><b>O</b> — Open/Closed Principle</li>
     *   <li><b>L</b> — Liskov Substitution Principle</li>
     *   <li><b>I</b> — Interface Segregation Principle</li>
     *   <li><b>D</b> — Dependency Inversion Principle</li>
     * </ul>
     */
    private static void explainSOLID() {
        printSection("8. SOLID PRINCIPLES",
            "S - Single Responsibility: one reason to change per class.\n" +
            "    Ex: InvoiceCalculator and InvoicePrinter are separate classes.\n\n" +
            "O - Open/Closed: open for extension, closed for modification.\n" +
            "    Ex: add PaymentMethod by implementing an interface, not editing a switch.\n\n" +
            "L - Liskov Substitution: subtypes must honour the base-type contract.\n" +
            "    Ex: ReadOnlyList must not throw on add() if it extends List.\n\n" +
            "I - Interface Segregation: no client forced to depend on unused methods.\n" +
            "    Ex: split Machine into Printable, Scannable, Faxable.\n\n" +
            "D - Dependency Inversion: depend on abstractions, not concretions.\n" +
            "    Ex: OrderService uses PaymentGateway interface; Stripe injected at runtime.");
    }
}
