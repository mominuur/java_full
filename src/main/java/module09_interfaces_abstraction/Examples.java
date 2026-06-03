package module09_interfaces_abstraction;

/**
 * Module 09 — Interfaces and Abstraction: Examples
 *
 * <p>Demonstrates every interface and abstraction concept from Theory.java using
 * a cohesive set of types built around drawing, resizing, printing, and shapes:
 *
 * <ul>
 *   <li>{@link Drawable}   — pure contract: {@code void draw()}</li>
 *   <li>{@link Resizable}  — contract with default method: {@code resize(double)},
 *       {@code default resizeInfo()}</li>
 *   <li>{@link Printable}  — default method only: {@code default void print()}</li>
 *   <li>{@link MathOp}     — {@code @FunctionalInterface}: {@code int operate(int,int)}</li>
 *   <li>{@link ExShape}    — sealed interface: {@code permits SCircle, SRectangle}</li>
 * </ul>
 *
 * <p>Concrete classes:
 * <ul>
 *   <li>{@link Circle} — implements {@code Drawable}, {@code Resizable}, {@code Printable}</li>
 *   <li>{@link Square} — implements {@code Drawable}, {@code Resizable}</li>
 * </ul>
 *
 * <p>Run this class directly. Every concept prints its own labelled section so
 * the console output can be read alongside the source code.
 *
 * @author  LearningApp — Module 09
 * @version 1.0
 * @since   Java 21
 */
public class Examples {

    /** Wide separator used to visually divide major sections in the console. */
    private static final String SEPARATOR = "=".repeat(65);

    /** Narrower separator used for sub-sections within a concept. */
    private static final String SUB_SEP = "-".repeat(65);

    /**
     * Program entry point. Calls each example method in order.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        printSection("MODULE 09 - INTERFACES AND ABSTRACTION: EXAMPLES");
        System.out.println("  Source: src/main/java/module09_interfaces_abstraction/Examples.java");

        showMultipleInterfaceImplementation();
        showDefaultMethod();
        showStaticInterfaceMethod();
        showFunctionalInterfaceWithLambda();
        showSealedInterfaceWithSwitch();

        printSection("END OF MODULE 09 - EXAMPLES");
        System.out.println("  Next: module09_interfaces_abstraction.Challenge  ->  hands-on practice");
        System.out.println();
    }

    // =========================================================================
    // EXAMPLE 1 — MULTIPLE INTERFACE IMPLEMENTATION
    // =========================================================================

    /**
     * Demonstrates a class implementing multiple interfaces simultaneously.
     *
     * <p>{@link Circle} implements {@link Drawable}, {@link Resizable}, and
     * {@link Printable}. {@link Square} implements {@link Drawable} and
     * {@link Resizable}. Both can be stored in a {@code Drawable[]} and iterated
     * polymorphically.</p>
     */
    private static void showMultipleInterfaceImplementation() {
        printSection("EXAMPLE 1 - MULTIPLE INTERFACE IMPLEMENTATION");

        System.out.println("  Circle implements Drawable, Resizable, Printable.");
        System.out.println("  Square implements Drawable, Resizable.");
        System.out.println("  Both can be stored in a Drawable[] and iterated polymorphically.");
        System.out.println();

        Circle circle = new Circle("Red", 5.0);
        Square square = new Square("Blue", 4.0);

        System.out.println("  Direct calls through concrete references:");
        System.out.println(SUB_SEP);
        System.out.print("  circle.draw()       -> "); circle.draw();
        System.out.print("  circle.resize(2.0)  -> "); circle.resize(2.0);
        System.out.print("  circle.print()      -> "); circle.print();
        System.out.println();
        System.out.print("  square.draw()       -> "); square.draw();
        System.out.print("  square.resize(1.5)  -> "); square.resize(1.5);
        System.out.println();

        System.out.println("  Polymorphic iteration through Drawable[]:");
        System.out.println(SUB_SEP);

        Drawable[] drawables = { new Circle("Green", 3.0), new Square("Yellow", 2.0) };
        for (Drawable d : drawables) {
            System.out.print("  [" + d.getClass().getSimpleName() + "] draw() -> ");
            d.draw();
        }
        System.out.println();

        System.out.println("  Same Circle object through different interface references:");
        System.out.println(SUB_SEP);

        Circle    c           = new Circle("Purple", 7.0);
        Drawable  asDrawable  = c;
        Resizable asResizable = c;
        Printable asPrintable = c;

        System.out.print("  asDrawable.draw()        -> "); asDrawable.draw();
        System.out.println("  asResizable.resizeInfo() -> " + asResizable.resizeInfo());
        System.out.print("  asPrintable.print()      -> "); asPrintable.print();
        System.out.println();

        System.out.println("  KEY POINT: one object, three interface 'lenses'.");
        System.out.println("  Each reference type exposes only the methods of that interface.");
        System.out.println();
    }

    // =========================================================================
    // EXAMPLE 2 — DEFAULT METHOD
    // =========================================================================

    /**
     * Demonstrates default methods on the {@link Resizable} interface.
     *
     * <p>{@link Circle} overrides {@code resizeInfo()} to return a circle-specific
     * message. {@link Square} does not override it and inherits the default.</p>
     */
    private static void showDefaultMethod() {
        printSection("EXAMPLE 2 - DEFAULT METHOD");

        System.out.println("  Resizable declares: default String resizeInfo() { return \"Resizable\"; }");
        System.out.println("  Circle OVERRIDES resizeInfo() with a circle-specific message.");
        System.out.println("  Square does NOT override resizeInfo() — inherits the default.");
        System.out.println();

        Circle circle = new Circle("Orange", 4.0);
        Square square = new Square("Teal", 3.0);

        System.out.println("  circle.resizeInfo() -> \"" + circle.resizeInfo() + "\"  (overridden)");
        System.out.println("  square.resizeInfo() -> \"" + square.resizeInfo() + "\"  (default)");
        System.out.println();

        System.out.println("  Calling resize() on both:");
        System.out.println(SUB_SEP);
        System.out.print("  circle.resize(3.0) -> "); circle.resize(3.0);
        System.out.print("  square.resize(0.5) -> "); square.resize(0.5);
        System.out.println();

        System.out.println("  WHY DEFAULT METHODS?");
        System.out.println("  Backward compatibility: existing classes gain new interface methods");
        System.out.println("  without being forced to implement them. The default is the fallback.");
        System.out.println();
    }

    // =========================================================================
    // EXAMPLE 3 — STATIC INTERFACE METHOD
    // =========================================================================

    /**
     * Demonstrates static methods on the {@link Drawable} interface.
     *
     * <p>Static interface methods are called on the interface name, not on an
     * instance. They cannot be overridden by implementing classes.</p>
     */
    private static void showStaticInterfaceMethod() {
        printSection("EXAMPLE 3 - STATIC INTERFACE METHOD");

        System.out.println("  Drawable declares static utility methods.");
        System.out.println("  Called as: Drawable.methodName() — NOT on an instance.");
        System.out.println("  Cannot be overridden by implementing classes.");
        System.out.println();

        System.out.println("  LIVE DEMO:");
        System.out.println(SUB_SEP);

        System.out.println("  Drawable.defaultColor()       -> \"" + Drawable.defaultColor() + "\"");
        System.out.println("  Drawable.describeCanvas(3)    -> \"" + Drawable.describeCanvas(3) + "\"");
        System.out.println("  Drawable.isValidColor(\"Red\")  -> " + Drawable.isValidColor("Red"));
        System.out.println("  Drawable.isValidColor(\"\")     -> " + Drawable.isValidColor(""));
        System.out.println("  Drawable.isValidColor(null)   -> " + Drawable.isValidColor(null));
        System.out.println();

        System.out.println("  Static methods are NOT accessible through an instance reference:");
        System.out.println("  Drawable d = new Circle(...);");
        System.out.println("  d.defaultColor() -> COMPILE ERROR (must use Drawable.defaultColor())");
        System.out.println();
    }

    // =========================================================================
    // EXAMPLE 4 — FUNCTIONAL INTERFACE WITH LAMBDA
    // =========================================================================

    /**
     * Demonstrates the {@link MathOp} functional interface with lambda expressions.
     *
     * <p>Shows the verbose anonymous class syntax versus the concise lambda syntax,
     * then demonstrates passing lambdas as method arguments.</p>
     */
    private static void showFunctionalInterfaceWithLambda() {
        printSection("EXAMPLE 4 - FUNCTIONAL INTERFACE WITH LAMBDA");

        System.out.println("  @FunctionalInterface MathOp { int operate(int a, int b); }");
        System.out.println("  Exactly one abstract method — enables lambda expressions.");
        System.out.println();

        System.out.println("  VERBOSE (anonymous class) vs CONCISE (lambda):");
        System.out.println(SUB_SEP);

        MathOp addVerbose = new MathOp() {
            @Override
            public int operate(int a, int b) { return a + b; }
        };

        MathOp addLambda = (a, b) -> a + b;

        System.out.println("  addVerbose.operate(6, 4) -> " + addVerbose.operate(6, 4) + "  (anonymous class)");
        System.out.println("  addLambda.operate(6, 4)  -> " + addLambda.operate(6, 4)  + "  (lambda)");
        System.out.println("  Both produce the same result — lambda is just syntactic sugar.");
        System.out.println();

        System.out.println("  LAMBDAS AS STRATEGIES:");
        System.out.println(SUB_SEP);

        MathOp add      = (a, b) -> a + b;
        MathOp subtract = (a, b) -> a - b;
        MathOp multiply = (a, b) -> a * b;
        MathOp divide   = (a, b) -> b != 0 ? a / b : 0;
        MathOp power    = (a, b) -> (int) Math.pow(a, b);

        System.out.println("  add.operate(10, 3)      -> " + add.operate(10, 3));
        System.out.println("  subtract.operate(10, 3) -> " + subtract.operate(10, 3));
        System.out.println("  multiply.operate(10, 3) -> " + multiply.operate(10, 3));
        System.out.println("  divide.operate(10, 3)   -> " + divide.operate(10, 3));
        System.out.println("  power.operate(2, 8)     -> " + power.operate(2, 8));
        System.out.println();

        System.out.println("  PASSING LAMBDAS AS ARGUMENTS (Strategy pattern):");
        System.out.println(SUB_SEP);
        compute("add",      add,      20, 5);
        compute("subtract", subtract, 20, 5);
        compute("multiply", multiply, 20, 5);
        compute("divide",   divide,   20, 5);
        compute("power",    power,    2,  10);
        System.out.println();

        System.out.println("  MathOp.describe() — static method on the functional interface:");
        System.out.println(SUB_SEP);
        System.out.println("  MathOp.describe() -> \"" + MathOp.describe() + "\"");
        System.out.println();
    }

    /**
     * Applies a {@link MathOp} to two operands and prints the result.
     *
     * @param label the display name of the operation
     * @param op    the operation to apply; must not be {@code null}
     * @param a     the first operand
     * @param b     the second operand
     */
    private static void compute(String label, MathOp op, int a, int b) {
        System.out.printf("  compute(%-10s, %2d, %2d) -> %d%n", "\"" + label + "\"", a, b, op.operate(a, b));
    }

    // =========================================================================
    // EXAMPLE 5 — SEALED INTERFACE WITH SWITCH
    // =========================================================================

    /**
     * Demonstrates the sealed {@link ExShape} interface with an exhaustive
     * {@code switch} expression using Java 21 pattern matching.
     *
     * <p>The compiler knows all permitted subtypes ({@link SCircle} and
     * {@link SRectangle}), so no {@code default} branch is needed.</p>
     */
    private static void showSealedInterfaceWithSwitch() {
        printSection("EXAMPLE 5 - SEALED INTERFACE WITH SWITCH");

        System.out.println("  sealed interface ExShape permits SCircle, SRectangle { }");
        System.out.println("  The compiler knows ALL permitted subtypes.");
        System.out.println("  A switch expression can cover all cases — NO default needed.");
        System.out.println("  If a new subtype is added and the switch is not updated,");
        System.out.println("  the COMPILER reports an error (exhaustiveness check).");
        System.out.println();

        ExShape[] shapes = {
            new SCircle(5.0),
            new SRectangle(4.0, 6.0),
            new SCircle(1.0),
            new SRectangle(10.0, 3.0),
            new SCircle(7.5)
        };

        System.out.println("  Processing ExShape[] with exhaustive switch:");
        System.out.println(SUB_SEP);

        for (ExShape shape : shapes) {
            String description = switch (shape) {
                case SCircle c ->
                        String.format("SCircle   | radius=%.1f | area=%.2f | perimeter=%.2f",
                                c.radius(), c.area(), c.perimeter());
                case SRectangle r ->
                        String.format("SRectangle| width=%.1f height=%.1f | area=%.2f | perimeter=%.2f",
                                r.width(), r.height(), r.area(), r.perimeter());
            };
            System.out.println("  -> " + description);
        }
        System.out.println();

        System.out.println("  COMPUTING TOTAL AREA using sealed switch:");
        System.out.println(SUB_SEP);

        double totalArea = 0;
        for (ExShape shape : shapes) {
            double area = switch (shape) {
                case SCircle c    -> c.area();
                case SRectangle r -> r.area();
            };
            totalArea += area;
        }
        System.out.printf("  Total area of all shapes: %.2f%n", totalArea);
        System.out.println();

        System.out.println("  INTERFACE REFERENCE TYPE — ExShape reference holds any permitted subtype:");
        System.out.println(SUB_SEP);

        ExShape s1 = new SCircle(3.0);
        ExShape s2 = new SRectangle(5.0, 2.0);

        System.out.println("  ExShape s1 = new SCircle(3.0);");
        System.out.println("  ExShape s2 = new SRectangle(5.0, 2.0);");
        System.out.println("  s1.getClass().getSimpleName() -> " + s1.getClass().getSimpleName());
        System.out.println("  s2.getClass().getSimpleName() -> " + s2.getClass().getSimpleName());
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
    static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int padding = (SEPARATOR.length() - title.length() - 2) / 2;
        String pad = " ".repeat(Math.max(0, padding));
        System.out.println(pad + " " + title);
        System.out.println(SEPARATOR);
    }
}

// =============================================================================
// INTERFACES
// =============================================================================

// -----------------------------------------------------------------------------
// Drawable — pure contract
// -----------------------------------------------------------------------------

/**
 * Contract for any object that can be drawn to a canvas.
 *
 * <p>All methods declared without a body are implicitly {@code public abstract}.
 * Static methods are utility helpers that belong to the interface type itself.</p>
 */
interface Drawable {

    /**
     * Draws this object to the output canvas.
     * Every implementing class must provide its own rendering logic.
     */
    void draw();

    /**
     * Returns the default drawing color used when no color is specified.
     *
     * @return the default color string
     */
    static String defaultColor() {
        return "Black";
    }

    /**
     * Returns a human-readable description of a canvas holding the given number
     * of drawable objects.
     *
     * @param count the number of objects on the canvas
     * @return a canvas description string
     */
    static String describeCanvas(int count) {
        return "Canvas with " + count + " drawable object" + (count == 1 ? "" : "s");
    }

    /**
     * Returns {@code true} if the given color name is a valid (non-null, non-empty) string.
     *
     * @param color the color name to validate
     * @return {@code true} if valid, {@code false} otherwise
     */
    static boolean isValidColor(String color) {
        return color != null && !color.isBlank();
    }
}

// -----------------------------------------------------------------------------
// Resizable — contract with default method
// -----------------------------------------------------------------------------

/**
 * Contract for any object that can be scaled by a factor.
 *
 * <p>Provides a default implementation of {@code resizeInfo()} that implementing
 * classes may optionally override.</p>
 */
interface Resizable {

    /**
     * Scales this object by the given factor.
     *
     * @param factor the scaling factor
     */
    void resize(double factor);

    /**
     * Returns a human-readable description of this object's resize capability.
     *
     * <p>Default method — implementing classes inherit this and may override it.</p>
     *
     * @return a resize description string
     */
    default String resizeInfo() {
        return "Resizable";
    }
}

// -----------------------------------------------------------------------------
// Printable — default method only
// -----------------------------------------------------------------------------

/**
 * Contract for any object that can print itself to standard output.
 *
 * <p>Provides a complete default implementation of {@code print()} using
 * {@code toString()}.</p>
 */
interface Printable {

    /**
     * Prints a string representation of this object to standard output.
     *
     * <p>The default implementation calls {@code toString()} on {@code this}.</p>
     */
    default void print() {
        System.out.println(this.toString());
    }
}

// -----------------------------------------------------------------------------
// MathOp — @FunctionalInterface
// -----------------------------------------------------------------------------

/**
 * Functional interface representing a binary integer operation.
 *
 * <p>The {@code @FunctionalInterface} annotation instructs the compiler to
 * enforce the Single Abstract Method (SAM) constraint. This interface can be
 * implemented with a lambda expression, a method reference, or an anonymous
 * class.</p>
 *
 * <p>Example usage with a lambda:</p>
 * <pre>
 *   MathOp add = (a, b) -> a + b;
 *   int result = add.operate(3, 4);  // 7
 * </pre>
 */
@FunctionalInterface
interface MathOp {

    /**
     * Performs an integer operation on two operands.
     *
     * @param a the first operand
     * @param b the second operand
     * @return the result of the operation
     */
    int operate(int a, int b);

    /**
     * Returns a description of what this interface represents.
     *
     * <p>Static method — does not count toward the SAM constraint.</p>
     *
     * @return a description string
     */
    static String describe() {
        return "MathOp: a @FunctionalInterface for binary integer operations";
    }
}

// -----------------------------------------------------------------------------
// ExShape — sealed interface
// -----------------------------------------------------------------------------

/**
 * Sealed shape interface — only {@link SCircle} and {@link SRectangle} may
 * implement it.
 *
 * <p>The {@code permits} clause makes the set of subtypes exhaustive and
 * compiler-known, enabling pattern matching {@code switch} expressions without
 * a {@code default} branch.</p>
 */
sealed interface ExShape permits SCircle, SRectangle {
}

// -----------------------------------------------------------------------------
// SCircle — permitted subtype of ExShape
// -----------------------------------------------------------------------------

/**
 * A circle — a permitted subtype of the sealed {@link ExShape} interface.
 *
 * <p>Declared {@code final} so no further subclassing is possible.</p>
 */
final class SCircle implements ExShape {

    private final double radius;

    /**
     * Constructs a circle with the given radius.
     *
     * @param radius the radius; must be positive
     */
    SCircle(double radius) {
        this.radius = radius;
    }

    /** Returns the radius of this circle. */
    double radius() { return radius; }

    /** Returns the area of this circle: {@code PI * r^2}. */
    double area() { return Math.PI * radius * radius; }

    /** Returns the perimeter (circumference) of this circle: {@code 2 * PI * r}. */
    double perimeter() { return 2 * Math.PI * radius; }
}

// -----------------------------------------------------------------------------
// SRectangle — permitted subtype of ExShape
// -----------------------------------------------------------------------------

/**
 * A rectangle — a permitted subtype of the sealed {@link ExShape} interface.
 *
 * <p>Declared {@code final} so no further subclassing is possible.</p>
 */
final class SRectangle implements ExShape {

    private final double width;
    private final double height;

    /**
     * Constructs a rectangle with the given dimensions.
     *
     * @param width  the width; must be positive
     * @param height the height; must be positive
     */
    SRectangle(double width, double height) {
        this.width  = width;
        this.height = height;
    }

    /** Returns the width of this rectangle. */
    double width() { return width; }

    /** Returns the height of this rectangle. */
    double height() { return height; }

    /** Returns the area of this rectangle: {@code width * height}. */
    double area() { return width * height; }

    /** Returns the perimeter of this rectangle: {@code 2 * (width + height)}. */
    double perimeter() { return 2 * (width + height); }
}

// =============================================================================
// CONCRETE CLASSES
// =============================================================================

// -----------------------------------------------------------------------------
// Circle — implements Drawable, Resizable, Printable
// -----------------------------------------------------------------------------

/**
 * A circle that implements {@link Drawable}, {@link Resizable}, and
 * {@link Printable}.
 *
 * <p>Overrides {@code resizeInfo()} to provide a circle-specific message, and
 * overrides {@code toString()} so that the inherited {@code Printable.print()}
 * default method produces meaningful output.</p>
 */
class Circle implements Drawable, Resizable, Printable {

    private final String color;
    private double radius;

    /**
     * Constructs a circle with the given color and radius.
     *
     * @param color  the fill color; must not be {@code null}
     * @param radius the initial radius; must be positive
     */
    Circle(String color, double radius) {
        this.color  = color;
        this.radius = radius;
    }

    /** {@inheritDoc} */
    @Override
    public void draw() {
        System.out.println("    Drawing " + color + " circle with radius " + radius);
    }

    /** {@inheritDoc} */
    @Override
    public void resize(double factor) {
        radius *= factor;
        System.out.println("    Circle resized: radius is now " + radius);
    }

    /**
     * Overrides the default {@code resizeInfo()} to return a circle-specific message.
     *
     * @return a circle-specific resize description
     */
    @Override
    public String resizeInfo() {
        return "Circle (radius=" + radius + ") — fully resizable";
    }

    /**
     * Returns a string representation of this circle.
     *
     * <p>Used by the inherited {@link Printable#print()} default method.</p>
     *
     * @return a descriptive string
     */
    @Override
    public String toString() {
        return "Circle[color=" + color + ", radius=" + radius + "]";
    }
}

// -----------------------------------------------------------------------------
// Square — implements Drawable, Resizable
// -----------------------------------------------------------------------------

/**
 * A square that implements {@link Drawable} and {@link Resizable}.
 *
 * <p>Does NOT override {@code resizeInfo()} — inherits the default from
 * {@link Resizable}. Does NOT implement {@link Printable}.</p>
 */
class Square implements Drawable, Resizable {

    private final String color;
    private double side;

    /**
     * Constructs a square with the given color and side length.
     *
     * @param color the fill color; must not be {@code null}
     * @param side  the initial side length; must be positive
     */
    Square(String color, double side) {
        this.color = color;
        this.side  = side;
    }

    /** {@inheritDoc} */
    @Override
    public void draw() {
        System.out.println("    Drawing " + color + " square with side " + side);
    }

    /** {@inheritDoc} */
    @Override
    public void resize(double factor) {
        side *= factor;
        System.out.println("    Square resized: side is now " + side);
    }

    /** @return a descriptive string */
    @Override
    public String toString() {
        return "Square[color=" + color + ", side=" + side + "]";
    }
}
