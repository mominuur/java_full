/**
 * <h1>Module 07 — Inheritance: Challenge</h1>
 *
 * <p>This is the hands-on challenge file for Module 07. Five tasks cover the
 * full breadth of inheritance concepts from Theory and Examples. Each task is
 * self-contained and prints expected output alongside your output so you can
 * verify correctness at a glance.</p>
 *
 * <hr>
 *
 * <h2>Challenge Tasks</h2>
 * <ol>
 *   <li><b>Shape hierarchy</b> — Create {@code Shape -> Circle -> ColoredCircle}.
 *       Each class adds its own fields and a concrete {@code describe()} method.</li>
 *   <li><b>toString() chain</b> — Override {@code toString()} at each level,
 *       calling {@code super.toString()} to build progressively richer output.</li>
 *   <li><b>Abstract Vehicle</b> — Create an {@code abstract Vehicle} class with
 *       an {@code abstract fuelType()} method; implement {@code Car} and
 *       {@code Bicycle} as concrete subclasses.</li>
 *   <li><b>final method concept</b> — Demonstrate (via comments and a live call)
 *       that a {@code final} method is inherited but cannot be overridden.</li>
 *   <li><b>Constructor chaining order</b> — Show the exact execution order of
 *       constructors across a three-level hierarchy using print statements.</li>
 * </ol>
 *
 * <hr>
 *
 * <h2>How to Use This File</h2>
 * <ol>
 *   <li>Read the Javadoc and inline comments for each task.</li>
 *   <li>The hierarchy classes are already defined below — study them carefully.</li>
 *   <li>Run {@code main} and compare "Your output" against "Expected output".</li>
 *   <li>Once all tasks pass, scroll to the bottom and read the
 *       {@code ChallengeSolution} comments to compare approaches.</li>
 * </ol>
 *
 * <hr>
 *
 * @author  LearningApp — Module 07
 * @version 1.0
 * @since   Java 21
 * @see     Theory
 * @see     Examples
 */
package module07_inheritance;

/**
 * Hands-on challenge class for Module 07 — Inheritance.
 *
 * <p>All hierarchy classes are defined as {@code static} nested classes so
 * everything compiles and runs from a single file. In a real project each
 * class would live in its own file.</p>
 */
public class Challenge {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // -------------------------------------------------------------------------

    /** Separator line used to visually divide console sections. */
    private static final String SEPARATOR = "=".repeat(65);

    // =========================================================================
    // TASK 1 & 2 — Shape -> Circle -> ColoredCircle HIERARCHY
    // =========================================================================

    /**
     * Base class of the shape hierarchy.
     *
     * <p>Holds a label that identifies the kind of shape. Provides a concrete
     * {@link #describe()} method and overrides {@link Object#toString()}.</p>
     *
     * <p><b>Task 1 role:</b> the root of the three-level hierarchy.<br>
     * <b>Task 2 role:</b> the first level of the {@code toString()} chain.</p>
     */
    static class Shape {

        /** A human-readable label for this shape (e.g., "Shape", "Circle"). */
        protected final String label;

        /**
         * Constructs a Shape with the given label.
         *
         * <p>Prints a trace line so the constructor chain is visible in the output.</p>
         *
         * @param label the shape label; must not be null
         */
        Shape(String label) {
            this.label = label;
            // WHY print here? Makes the constructor execution order observable.
            System.out.println("      [Shape constructor] label=" + label);
        }

        /**
         * Prints a description of this shape.
         *
         * <p>Subclasses call {@code super.describe()} first, then append their
         * own information — extending rather than replacing.</p>
         */
        void describe() {
            System.out.println("      Shape: label=" + label);
        }

        /**
         * Returns a string representation of this shape.
         *
         * <p>Overrides {@link Object#toString()} so the output is readable.
         * Subclasses build on this via {@code super.toString()}.</p>
         *
         * @return a formatted string describing this shape
         */
        @Override
        public String toString() {
            // WHY override? "Shape@hexHash" is useless. "Shape[label=Circle]" is informative.
            return "Shape[label=" + label + "]";
        }
    }

    // -------------------------------------------------------------------------

    /**
     * Second level of the shape hierarchy — a Circle is-a Shape.
     *
     * <p>Adds a radius. Overrides {@link #describe()} and {@link #toString()},
     * calling {@code super} at each to build on the parent's output.</p>
     *
     * <p><b>Task 1 role:</b> middle level of the hierarchy.<br>
     * <b>Task 2 role:</b> second level of the {@code toString()} chain.</p>
     */
    static class Circle extends Shape {

        /** The radius of this circle in abstract units. */
        protected final double radius;

        /**
         * Constructs a Circle with the given radius.
         *
         * <p>{@code super("Circle")} runs first, initialising {@code label}
         * before this constructor body executes.</p>
         *
         * @param radius the circle's radius; must be positive
         */
        Circle(double radius) {
            super("Circle");   // WHY "Circle"? The label identifies the shape type.
            this.radius = radius;
            System.out.println("      [Circle constructor] radius=" + radius);
        }

        /**
         * Returns the area of this circle.
         *
         * @return {@code pi * radius^2}
         */
        double area() {
            return Math.PI * radius * radius;
        }

        /**
         * Overrides {@link Shape#describe()} to include radius and area.
         *
         * <p>Calls {@code super.describe()} first so Shape's output appears
         * before Circle's additional information.</p>
         */
        @Override
        void describe() {
            super.describe();   // WHY super? Reuse Shape's output; don't duplicate it.
            System.out.printf("      Circle: radius=%.2f, area=%.4f%n", radius, area());
        }

        /**
         * Builds on {@link Shape#toString()} by appending radius information.
         *
         * @return a formatted string describing this circle
         */
        @Override
        public String toString() {
            // WHY super.toString()? Reuse Shape's formatted output and append Circle's info.
            return super.toString() + ", Circle[radius=" + radius + "]";
        }
    }

    // -------------------------------------------------------------------------

    /**
     * Third level of the shape hierarchy — a ColoredCircle is-a Circle is-a Shape.
     *
     * <p>Adds a color. Overrides {@link #describe()} and {@link #toString()},
     * calling {@code super} at each to build on the full chain.</p>
     *
     * <p><b>Task 1 role:</b> leaf of the hierarchy.<br>
     * <b>Task 2 role:</b> third level of the {@code toString()} chain.</p>
     */
    static class ColoredCircle extends Circle {

        /** The color of this circle (e.g., "red", "blue"). */
        private final String color;

        /**
         * Constructs a ColoredCircle with the given radius and color.
         *
         * <p>The constructor chain is: ColoredCircle -> Circle -> Shape -> Object.
         * Each level initialises its own fields after the parent has run.</p>
         *
         * @param radius the circle's radius; must be positive
         * @param color  the circle's color; must not be null
         */
        ColoredCircle(double radius, String color) {
            super(radius);   // WHY first? Circle must initialise radius before ColoredCircle uses it.
            this.color = color;
            System.out.println("      [ColoredCircle constructor] color=" + color);
        }

        /**
         * Overrides {@link Circle#describe()} to include color information.
         *
         * <p>Calls {@code super.describe()} first, which calls {@code Shape.describe()}
         * — the full three-level chain runs in order.</p>
         */
        @Override
        void describe() {
            super.describe();   // WHY super? Runs Circle.describe(), which runs Shape.describe().
            System.out.println("      ColoredCircle: color=" + color);
        }

        /**
         * Builds on {@link Circle#toString()} by appending color information.
         *
         * @return a formatted string describing this colored circle
         */
        @Override
        public String toString() {
            // WHY super.toString()? Reuse Circle's (and Shape's) formatted output.
            return super.toString() + ", ColoredCircle[color=" + color + "]";
        }
    }

    // =========================================================================
    // TASK 3 — Abstract Vehicle -> Car / Bicycle
    // =========================================================================

    /**
     * Abstract base class for all vehicles.
     *
     * <p>Cannot be instantiated directly — it exists to be extended.
     * Declares the abstract method {@link #fuelType()} that every concrete
     * subclass must implement, and provides a concrete {@link #describe()}
     * method shared by all vehicles.</p>
     *
     * <p><b>Task 3 role:</b> abstract root of the vehicle hierarchy.</p>
     */
    static abstract class Vehicle {

        /** The vehicle's make/model name. */
        protected final String name;

        /** The maximum speed of this vehicle in km/h. */
        protected final int maxSpeedKmh;

        /**
         * Constructs a Vehicle with the given name and maximum speed.
         *
         * <p>Called by subclass constructors via {@code super(name, maxSpeedKmh)}.</p>
         *
         * @param name        the vehicle's name; must not be null
         * @param maxSpeedKmh the vehicle's maximum speed in km/h; must be positive
         */
        Vehicle(String name, int maxSpeedKmh) {
            this.name        = name;
            this.maxSpeedKmh = maxSpeedKmh;
        }

        /**
         * Returns the fuel type used by this vehicle.
         *
         * <p>This is an <b>abstract method</b> — it has no body here. Every
         * concrete subclass MUST provide its own implementation, or it must
         * also be declared abstract.</p>
         *
         * <p>WHY abstract? Different vehicles use fundamentally different energy
         * sources. There is no sensible default — forcing subclasses to declare
         * their fuel type makes the contract explicit and compile-time enforced.</p>
         *
         * @return a string describing the fuel type (e.g., "Petrol", "Human power")
         */
        abstract String fuelType();

        /**
         * Prints a description of this vehicle using the abstract {@link #fuelType()}.
         *
         * <p>This is a concrete method — it is shared by all subclasses.
         * It calls {@code fuelType()}, which dispatches to the subclass's
         * implementation at runtime (polymorphism).</p>
         */
        void describe() {
            // WHY call fuelType() here? Runtime polymorphism — the correct subclass
            // implementation is called even though this method is defined in Vehicle.
            System.out.printf("      %-12s | fuel=%-14s | maxSpeed=%d km/h%n",
                    name, fuelType(), maxSpeedKmh);
        }

        /**
         * Returns a string representation of this vehicle.
         *
         * @return a formatted string describing this vehicle
         */
        @Override
        public String toString() {
            return "Vehicle[name=" + name + ", fuel=" + fuelType() + ", maxSpeed=" + maxSpeedKmh + "km/h]";
        }
    }

    // -------------------------------------------------------------------------

    /**
     * Concrete vehicle — a Car is-a Vehicle.
     *
     * <p>Implements the abstract {@link Vehicle#fuelType()} method and adds
     * a number-of-doors field.</p>
     */
    static class Car extends Vehicle {

        /** The number of doors on this car. */
        private final int doors;

        /**
         * Constructs a Car with the given name, maximum speed, and number of doors.
         *
         * @param name        the car's name
         * @param maxSpeedKmh the car's maximum speed in km/h
         * @param doors       the number of doors
         */
        Car(String name, int maxSpeedKmh, int doors) {
            super(name, maxSpeedKmh);   // WHY first? Vehicle must initialise name/maxSpeedKmh.
            this.doors = doors;
        }

        /**
         * Returns the fuel type for a car.
         *
         * <p>Implements the abstract method declared in {@link Vehicle}.
         * Without this implementation, Car would also need to be abstract.</p>
         *
         * @return {@code "Petrol"}
         */
        @Override
        String fuelType() {
            // WHY "Petrol"? A standard car runs on petrol — this is the Car-specific answer.
            return "Petrol";
        }

        /**
         * Overrides {@link Vehicle#describe()} to include door count.
         */
        @Override
        void describe() {
            super.describe();   // WHY super? Reuse Vehicle's formatted output.
            System.out.println("             | doors=" + doors);
        }
    }

    // -------------------------------------------------------------------------

    /**
     * Concrete vehicle — a Bicycle is-a Vehicle.
     *
     * <p>Implements the abstract {@link Vehicle#fuelType()} method and adds
     * a gear count field.</p>
     */
    static class Bicycle extends Vehicle {

        /** The number of gears on this bicycle. */
        private final int gears;

        /**
         * Constructs a Bicycle with the given name, maximum speed, and gear count.
         *
         * @param name        the bicycle's name
         * @param maxSpeedKmh the bicycle's maximum speed in km/h
         * @param gears       the number of gears
         */
        Bicycle(String name, int maxSpeedKmh, int gears) {
            super(name, maxSpeedKmh);   // WHY first? Vehicle must initialise name/maxSpeedKmh.
            this.gears = gears;
        }

        /**
         * Returns the fuel type for a bicycle.
         *
         * <p>Implements the abstract method declared in {@link Vehicle}.
         * A bicycle is human-powered — no combustion or electricity.</p>
         *
         * @return {@code "Human power"}
         */
        @Override
        String fuelType() {
            // WHY "Human power"? A bicycle is propelled by the rider — no fuel required.
            return "Human power";
        }

        /**
         * Overrides {@link Vehicle#describe()} to include gear count.
         */
        @Override
        void describe() {
            super.describe();   // WHY super? Reuse Vehicle's formatted output.
            System.out.println("             | gears=" + gears);
        }
    }

    // =========================================================================
    // TASK 4 — final METHOD CONCEPT
    // =========================================================================

    /**
     * Base class used to demonstrate the {@code final} method concept.
     *
     * <p>The method {@link #serialNumber()} is declared {@code final} — it can
     * be called by any subclass but cannot be overridden by any subclass.</p>
     */
    static class Device {

        /** A fixed serial number assigned at construction. */
        private final String serial;

        /**
         * Constructs a Device with the given serial number.
         *
         * @param serial the device's serial number
         */
        Device(String serial) {
            this.serial = serial;
        }

        /**
         * Returns the device's serial number.
         *
         * <p>Declared {@code final} — no subclass can override this method.
         * WHY final? The serial number is a fixed identity; allowing subclasses
         * to override it could break identity checks and audit trails.</p>
         *
         * @return the serial number string
         */
        final String serialNumber() {
            // WHY final? This method must never be altered by subclasses.
            // A subclass that overrides serialNumber() could return a fake serial,
            // breaking security or audit logic that relies on it.
            return serial;
        }

        /**
         * Returns a description of this device.
         *
         * <p>Not final — subclasses may override this to add their own details.</p>
         *
         * @return a formatted description string
         */
        String describe() {
            return "Device[serial=" + serial + "]";
        }
    }

    // -------------------------------------------------------------------------

    /**
     * Subclass of {@link Device} used to show that a {@code final} method is
     * inherited and callable, but cannot be overridden.
     *
     * <p>The commented-out {@code @Override serialNumber()} block below shows
     * exactly what the compiler would reject.</p>
     */
    static class Laptop extends Device {

        /** The laptop's brand name. */
        private final String brand;

        /**
         * Constructs a Laptop with the given serial number and brand.
         *
         * @param serial the laptop's serial number
         * @param brand  the laptop's brand
         */
        Laptop(String serial, String brand) {
            super(serial);   // WHY first? Device must initialise serial before Laptop uses it.
            this.brand = brand;
        }

        // -----------------------------------------------------------------------
        // TASK 4 — FINAL METHOD CANNOT BE OVERRIDDEN
        //
        // The following block is intentionally commented out to show what the
        // compiler would reject. Uncommenting it produces:
        //   error: serialNumber() in Laptop cannot override serialNumber() in Device
        //   overridden method is final
        //
        // @Override
        // final String serialNumber() {
        //     return "FAKE-" + super.serialNumber();   // COMPILE ERROR
        // }
        //
        // WHY does the compiler reject this?
        // Device.serialNumber() is declared 'final'. The 'final' modifier tells
        // the compiler (and the JVM) that this method's implementation is locked.
        // No subclass — at any depth — may provide a different implementation.
        // -----------------------------------------------------------------------

        /**
         * Overrides {@link Device#describe()} — this is NOT final, so it is allowed.
         *
         * @return a formatted description including brand and serial
         */
        @Override
        String describe() {
            // WHY override? Laptop wants to include brand in its description.
            // describe() is not final, so this is perfectly valid.
            return "Laptop[brand=" + brand + ", serial=" + serialNumber() + "]";
            //                                              ^^^^^^^^^^^^^^
            //                                              Calling the INHERITED final method.
            //                                              This is allowed — calling is fine.
            //                                              Only OVERRIDING is forbidden.
        }
    }

    // =========================================================================
    // TASK 5 — CONSTRUCTOR CHAINING ORDER
    // =========================================================================

    /**
     * Level 1 of the constructor chaining demonstration.
     *
     * <p>Prints at the start and end of its constructor body so the execution
     * order is directly visible in the console output.</p>
     */
    static class Foundation {

        /**
         * Constructs a Foundation, printing entry and exit traces.
         */
        Foundation() {
            // WHY print here? To show that Foundation runs BEFORE Structure and Building.
            System.out.println("      [Foundation] START — deepest ancestor, runs first");
            System.out.println("      [Foundation] END");
        }
    }

    // -------------------------------------------------------------------------

    /**
     * Level 2 of the constructor chaining demonstration.
     *
     * <p>Extends {@link Foundation}. The compiler inserts {@code super()}
     * automatically since no explicit call is written.</p>
     */
    static class Structure extends Foundation {

        /**
         * Constructs a Structure, printing entry and exit traces.
         *
         * <p>The compiler inserts {@code super()} as the first statement,
         * so {@link Foundation#Foundation()} runs before this body.</p>
         */
        Structure() {
            // super() is inserted here automatically by the compiler.
            // WHY? Every constructor must call a parent constructor as its first action.
            // Since we did not write super(...) or this(...), the compiler adds super().
            System.out.println("      [Structure] START — Foundation already initialised");
            System.out.println("      [Structure] END");
        }
    }

    // -------------------------------------------------------------------------

    /**
     * Level 3 of the constructor chaining demonstration.
     *
     * <p>Extends {@link Structure}. When {@code new Building()} is called,
     * the chain is: Building -> Structure -> Foundation -> Object.</p>
     */
    static class Building extends Structure {

        /**
         * Constructs a Building, printing entry and exit traces.
         *
         * <p>The compiler inserts {@code super()} as the first statement,
         * so {@link Structure#Structure()} (and transitively
         * {@link Foundation#Foundation()}) runs before this body.</p>
         */
        Building() {
            // super() is inserted here automatically by the compiler.
            System.out.println("      [Building] START — Foundation and Structure already initialised");
            System.out.println("      [Building] END");
        }
    }

    // =========================================================================
    // ENTRY POINT
    // =========================================================================

    /**
     * Program entry point — runs all five challenge tasks in order.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        printSection("MODULE 07 - INHERITANCE: CHALLENGE");
        System.out.println("  Five tasks covering the full breadth of inheritance concepts.");
        System.out.println("  Source: src/main/java/module07_inheritance/Challenge.java");

        runTask1();
        runTask2();
        runTask3();
        runTask4();
        runTask5();

        printSection("END OF MODULE 07 - CHALLENGE");
        System.out.println("  Review the ChallengeSolution comments at the bottom of this file.");
        System.out.println();
    }

    // =========================================================================
    // TASK 1 — Shape -> Circle -> ColoredCircle HIERARCHY
    // =========================================================================

    /**
     * Demonstrates the three-level Shape hierarchy: construction, field access,
     * and the {@code describe()} chain at each level.
     *
     * <p>Expected output (constructor traces + describe() output at each level):</p>
     * <pre>
     *   [Shape constructor] label=Shape
     *   [Shape constructor] label=Circle
     *   [Circle constructor] radius=5.0
     *   [Shape constructor] label=Circle
     *   [Circle constructor] radius=3.0
     *   [ColoredCircle constructor] color=red
     *
     *   shape.describe():
     *     Shape: label=Shape
     *
     *   circle.describe():
     *     Shape: label=Circle
     *     Circle: radius=5.00, area=78.5398
     *
     *   coloredCircle.describe():
     *     Shape: label=Circle
     *     Circle: radius=3.00, area=28.2743
     *     ColoredCircle: color=red
     * </pre>
     */
    private static void runTask1() {
        printSection("TASK 1 - Shape -> Circle -> ColoredCircle HIERARCHY");

        System.out.println("  Creating instances (watch constructor chain order):");
        System.out.println();

        Shape         shape         = new Shape("Shape");
        Circle        circle        = new Circle(5.0);
        ColoredCircle coloredCircle = new ColoredCircle(3.0, "red");

        System.out.println();
        System.out.println("  shape.describe():");
        shape.describe();
        System.out.println();

        System.out.println("  circle.describe() — calls super.describe() first:");
        circle.describe();
        System.out.println();

        System.out.println("  coloredCircle.describe() — full three-level chain:");
        coloredCircle.describe();
        System.out.println();

        System.out.println("  instanceof checks:");
        System.out.println("    coloredCircle instanceof Shape         = " + (coloredCircle instanceof Shape));
        System.out.println("    coloredCircle instanceof Circle        = " + (coloredCircle instanceof Circle));
        System.out.println("    coloredCircle instanceof ColoredCircle = " + (coloredCircle instanceof ColoredCircle));
        System.out.println();
    }

    // =========================================================================
    // TASK 2 — toString() CHAIN
    // =========================================================================

    /**
     * Demonstrates how {@code toString()} builds progressively at each level
     * by calling {@code super.toString()} and appending its own information.
     *
     * <p>Expected output:</p>
     * <pre>
     *   shape.toString():
     *     Shape[label=Shape]
     *
     *   circle.toString():
     *     Shape[label=Circle], Circle[radius=5.0]
     *
     *   coloredCircle.toString():
     *     Shape[label=Circle], Circle[radius=3.0], ColoredCircle[color=red]
     * </pre>
     */
    private static void runTask2() {
        printSection("TASK 2 - toString() CHAIN (each level builds on super.toString())");

        Shape         shape         = new Shape("Shape");
        Circle        circle        = new Circle(5.0);
        ColoredCircle coloredCircle = new ColoredCircle(3.0, "red");
        System.out.println();

        System.out.println("  shape.toString():");
        System.out.println("    " + shape);
        System.out.println();

        System.out.println("  circle.toString() — prepends Shape's toString():");
        System.out.println("    " + circle);
        System.out.println();

        System.out.println("  coloredCircle.toString() — full three-level chain:");
        System.out.println("    " + coloredCircle);
        System.out.println();

        System.out.println("  Each level appends its own info to the parent's toString() output.");
        System.out.println("  This is the same 'extend, don't replace' pattern as super.describe().");
        System.out.println();
    }

    // =========================================================================
    // TASK 3 — Abstract Vehicle -> Car / Bicycle
    // =========================================================================

    /**
     * Demonstrates the abstract Vehicle hierarchy: shows that Vehicle cannot be
     * instantiated, that Car and Bicycle each implement {@code fuelType()}, and
     * that polymorphism dispatches to the correct implementation at runtime.
     *
     * <p>Expected output:</p>
     * <pre>
     *   Vehicle[] polymorphism — describe() dispatches to runtime type:
     *     Toyota Camry  | fuel=Petrol         | maxSpeed=200 km/h
     *                   | doors=4
     *     Trek FX3      | fuel=Human power    | maxSpeed=40 km/h
     *                   | gears=21
     *
     *   fuelType() via Vehicle reference (runtime polymorphism):
     *     car.fuelType()     = Petrol
     *     bicycle.fuelType() = Human power
     * </pre>
     */
    private static void runTask3() {
        printSection("TASK 3 - Abstract Vehicle -> Car / Bicycle");

        // new Vehicle("X", 100);  // would be a COMPILE ERROR — abstract class
        System.out.println("  // new Vehicle(\"X\", 100);  <- COMPILE ERROR: Vehicle is abstract");
        System.out.println("  // Abstract classes cannot be instantiated directly.");
        System.out.println();

        Car     car     = new Car("Toyota Camry", 200, 4);
        Bicycle bicycle = new Bicycle("Trek FX3", 40, 21);

        System.out.println();
        System.out.println("  Vehicle[] polymorphism — describe() dispatches to runtime type:");
        // WHY Vehicle[]? To show that the declared type is Vehicle, but the runtime
        // type determines which fuelType() is called inside describe().
        Vehicle[] fleet = { car, bicycle };
        for (Vehicle v : fleet) {
            v.describe();
        }
        System.out.println();

        System.out.println("  fuelType() via Vehicle reference (runtime polymorphism):");
        System.out.println("    car.fuelType()     = " + car.fuelType());
        System.out.println("    bicycle.fuelType() = " + bicycle.fuelType());
        System.out.println();

        System.out.println("  toString() output:");
        System.out.println("    " + car);
        System.out.println("    " + bicycle);
        System.out.println();
    }

    // =========================================================================
    // TASK 4 — final METHOD CONCEPT
    // =========================================================================

    /**
     * Demonstrates that a {@code final} method is inherited and callable by
     * subclasses, but cannot be overridden. The compile error that would result
     * from attempting to override is shown in a commented-out block inside
     * {@link Laptop}.
     *
     * <p>Expected output:</p>
     * <pre>
     *   laptop.serialNumber() = SN-2024-001   (inherited final method — cannot be overridden)
     *   laptop.describe()     = Laptop[brand=Dell, serial=SN-2024-001]
     *
     *   Attempting to override a final method causes a COMPILE ERROR:
     *     error: serialNumber() in Laptop cannot override serialNumber() in Device
     *     overridden method is final
     *   See the commented-out block inside the Laptop class for the exact code.
     * </pre>
     */
    private static void runTask4() {
        printSection("TASK 4 - final METHOD CONCEPT");

        System.out.println("  Device.serialNumber() is declared 'final'.");
        System.out.println("  Laptop INHERITS it (can call it) but CANNOT override it.");
        System.out.println();

        Laptop laptop = new Laptop("SN-2024-001", "Dell");

        System.out.println("  laptop.serialNumber() = " + laptop.serialNumber());
        System.out.println("    -> Inherited final method — Laptop cannot change this.");
        System.out.println();

        System.out.println("  laptop.describe()     = " + laptop.describe());
        System.out.println("    -> describe() is NOT final, so Laptop overrides it successfully.");
        System.out.println();

        System.out.println("  Attempting to override a final method causes a COMPILE ERROR:");
        System.out.println("    error: serialNumber() in Laptop cannot override serialNumber() in Device");
        System.out.println("    overridden method is final");
        System.out.println("  See the commented-out block inside the Laptop class for the exact code.");
        System.out.println();

        System.out.println("  WHY use final methods?");
        System.out.println("    - Locks a critical algorithm that must never be altered by subclasses.");
        System.out.println("    - Common in the Template Method pattern.");
        System.out.println("    - JDK examples: Object.getClass() is final.");
        System.out.println();
    }

    // =========================================================================
    // TASK 5 — CONSTRUCTOR CHAINING ORDER
    // =========================================================================

    /**
     * Demonstrates the exact execution order of constructors across a three-level
     * hierarchy using print statements at each level.
     *
     * <p>Expected output:</p>
     * <pre>
     *   Executing: new Building()
     *
     *   [Foundation] START — deepest ancestor, runs first
     *   [Foundation] END
     *   [Structure] START — Foundation already initialised
     *   [Structure] END
     *   [Building] START — Foundation and Structure already initialised
     *   [Building] END
     *
     *   Observation: Foundation ran first, Structure second, Building last.
     *   The deepest ancestor always initialises first — guaranteed by the JVM.
     * </pre>
     */
    private static void runTask5() {
        printSection("TASK 5 - CONSTRUCTOR CHAINING ORDER");

        System.out.println("  Hierarchy: Foundation -> Structure -> Building");
        System.out.println("  Each constructor prints START and END so the order is visible.");
        System.out.println();
        System.out.println("  Executing: new Building()");
        System.out.println();

        // Creating a Building triggers the full chain:
        // Building() -> Structure() -> Foundation() -> Object()
        // Then Object runs, Foundation runs, Structure runs, Building runs.
        new Building();

        System.out.println();
        System.out.println("  Observation: Foundation ran first, Structure second, Building last.");
        System.out.println("  The deepest ancestor always initialises first — guaranteed by the JVM.");
        System.out.println();
        System.out.println("  WHY does the parent run first?");
        System.out.println("  The parent's constructor initialises the inherited fields.");
        System.out.println("  If the child ran first and tried to use those fields, they would");
        System.out.println("  be uninitialised. Running the parent first guarantees a fully");
        System.out.println("  initialised base before the child adds its own state.");
        System.out.println();
        System.out.println("  HOW does this happen?");
        System.out.println("  The compiler inserts 'super()' as the first statement of every");
        System.out.println("  constructor that does not already start with super(...) or this(...).");
        System.out.println("  This propagates all the way up to Object() automatically.");
        System.out.println();
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
     *
     * <p>Centralising formatting logic here means changing the visual style
     * requires editing only this one method — the DRY principle
     * (Don't Repeat Yourself).</p>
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
}


// =============================================================================
// SOLUTION — Read only after attempting the challenge yourself!
// =============================================================================
//
// All five tasks are fully implemented above — the hierarchy classes (Shape,
// Circle, ColoredCircle, Vehicle, Car, Bicycle, Device, Laptop, Foundation,
// Structure, Building) ARE the solution. Study them to understand:
//
// TASK 1 — Shape -> Circle -> ColoredCircle:
//   KEY INSIGHT: each level calls super(args) first, then initialises its own
//   fields. The constructor chain guarantees the parent is always ready before
//   the child adds its state.
//
//   Shape(label)                          // root: stores label
//   Circle(radius) { super("Circle"); }   // calls Shape, then stores radius
//   ColoredCircle(r, c) { super(r); }     // calls Circle (which calls Shape), then stores color
//
// TASK 2 — toString() chain:
//   KEY INSIGHT: each override calls super.toString() and appends its own info.
//   This produces a progressively richer string at each level without duplicating
//   the parent's formatting logic.
//
//   Shape.toString()        -> "Shape[label=Circle]"
//   Circle.toString()       -> super.toString() + ", Circle[radius=5.0]"
//   ColoredCircle.toString()-> super.toString() + ", ColoredCircle[color=red]"
//
// TASK 3 — Abstract Vehicle -> Car / Bicycle:
//   KEY INSIGHT: the abstract method fuelType() forces every concrete subclass
//   to declare its energy source. The concrete describe() method calls fuelType()
//   — runtime polymorphism dispatches to the correct subclass implementation.
//
//   abstract class Vehicle { abstract String fuelType(); void describe() { ... fuelType() ... } }
//   class Car     extends Vehicle { @Override String fuelType() { return "Petrol"; } }
//   class Bicycle extends Vehicle { @Override String fuelType() { return "Human power"; } }
//
// TASK 4 — final method concept:
//   KEY INSIGHT: 'final' on a method means it is inherited (callable) but not
//   overridable. The Laptop class can call serialNumber() freely, but any attempt
//   to @Override it produces a compile error. The commented-out block inside
//   Laptop shows the exact code that would fail.
//
//   class Device  { final String serialNumber() { return serial; } }
//   class Laptop extends Device {
//       // @Override String serialNumber() { ... }  <- COMPILE ERROR
//       @Override String describe() { return "..." + serialNumber(); }  // calling is fine
//   }
//
// TASK 5 — Constructor chaining order:
//   KEY INSIGHT: the compiler inserts super() as the first statement of every
//   constructor that does not already start with super(...) or this(...).
//   This propagates all the way up to Object(), guaranteeing that the deepest
//   ancestor always initialises first.
//
//   new Building()
//     -> Building() calls super() -> Structure() calls super() -> Foundation() calls super() -> Object()
//     -> Object() body runs
//     -> Foundation() body runs  (prints "[Foundation] START ... END")
//     -> Structure() body runs   (prints "[Structure] START ... END")
//     -> Building() body runs    (prints "[Building] START ... END")
