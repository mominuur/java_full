/**
 * <h1>Module 09 — Interfaces and Abstraction: Challenge</h1>
 *
 * <p>This is the hands-on challenge file for Module 09. It exercises every
 * interface and abstraction concept covered in Theory and Examples through
 * five focused tasks.</p>
 *
 * <hr>
 *
 * <h2>Challenge Tasks</h2>
 * <ol>
 *   <li><b>Flyable and Swimmable</b> — define {@code Flyable} with {@code fly()},
 *       {@code Swimmable} with {@code swim()}, and {@code Duck} implementing both.</li>
 *   <li><b>Functional Calculator</b> — {@code @FunctionalInterface Calculator}
 *       with {@code calculate(int, int)}; implement add, subtract, and multiply
 *       with lambdas.</li>
 *   <li><b>Sealed Notification</b> — sealed interface {@code Notification} with
 *       {@code permits Email, SMS, Push}; each with {@code send(String msg)}.</li>
 *   <li><b>Default Method Override</b> — interface with a default method; two
 *       classes override it differently to show the flexibility of defaults.</li>
 *   <li><b>Interface Reference Type</b> — store a {@code Duck} in a
 *       {@code Flyable} reference and demonstrate what is and is not accessible.</li>
 * </ol>
 *
 * <p>TODO markers indicate where you should write your own code before reading
 * the solution. The fully commented {@code ChallengeSolution} class at the
 * bottom of this file shows one correct approach.</p>
 *
 * <hr>
 *
 * @author  LearningApp — Module 09
 * @version 1.0
 * @since   Java 21
 * @see     Theory
 * @see     Examples
 */
package module09_interfaces_abstraction;

/**
 * Hands-on challenge class for Module 09 — Interfaces and Abstraction.
 */
public class Challenge {

    private static final String SEPARATOR = "=".repeat(65);
    private static final String SUB_SEP = "-".repeat(65);

    public static void main(String[] args) {
        printSection("MODULE 09 - INTERFACES AND ABSTRACTION: CHALLENGE");
        System.out.println("  Work through each TODO before reading the solution at the bottom.");
        System.out.println("  Source: src/main/java/module09_interfaces_abstraction/Challenge.java");
        System.out.println();

        runTask1_FlyableAndSwimmable();
        runTask2_FunctionalCalculator();
        runTask3_SealedNotification();
        runTask4_DefaultMethodOverride();
        runTask5_InterfaceReferenceType();

        printSection("END OF MODULE 09 - CHALLENGE");
        System.out.println("  Review ChallengeSolution at the bottom of this file.");
        System.out.println();
    }

    private static void runTask1_FlyableAndSwimmable() {
        printSection("TASK 1 - Flyable, Swimmable, Duck");

        System.out.println("  GOAL: one class (Duck) satisfies two interface contracts.");
        System.out.println("  Flyable declares: String fly()");
        System.out.println("  Swimmable declares: String swim()");
        System.out.println("  Duck implements both — it can fly AND swim.");
        System.out.println();

        Duck duck = new Duck("Donald");

        System.out.println("  Duck created: " + duck.getName());
        System.out.println(SUB_SEP);
        System.out.println("  duck.fly()  -> \"" + duck.fly() + "\"");
        System.out.println("  duck.swim() -> \"" + duck.swim() + "\"");
        System.out.println();

        System.out.println("  Duck satisfies both interface contracts:");
        System.out.println(SUB_SEP);

        Flyable flyingDuck    = duck;
        Swimmable swimmingDuck = duck;

        System.out.println("  As Flyable:   flyingDuck.fly()    -> \"" + flyingDuck.fly() + "\"");
        System.out.println("  As Swimmable: swimmingDuck.swim() -> \"" + swimmingDuck.swim() + "\"");
        System.out.println();

        System.out.println("  Flyable[] can hold any Flyable — Duck qualifies:");
        System.out.println(SUB_SEP);

        Flyable[] flyers = { new Duck("Daffy"), new Eagle(), new Duck("Huey") };
        for (Flyable f : flyers) {
            System.out.println("  [" + f.getClass().getSimpleName() + "] fly() -> \"" + f.fly() + "\"");
        }
        System.out.println();

        System.out.println("  KEY INSIGHT: Duck IS-A Flyable AND IS-A Swimmable.");
        System.out.println("  Multiple interface implementation gives a class multiple roles.");
        System.out.println();
    }

    private static void runTask2_FunctionalCalculator() {
        printSection("TASK 2 - @FunctionalInterface Calculator with Lambdas");

        System.out.println("  @FunctionalInterface Calculator { int calculate(int a, int b); }");
        System.out.println("  Exactly one abstract method — enables lambda expressions.");
        System.out.println();

        Calculator add      = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> a * b;

        System.out.println("  Lambda implementations:");
        System.out.println(SUB_SEP);
        System.out.println("  Calculator add      = (a, b) -> a + b;");
        System.out.println("  Calculator subtract = (a, b) -> a - b;");
        System.out.println("  Calculator multiply = (a, b) -> a * b;");
        System.out.println();

        System.out.println("  Results:");
        System.out.println(SUB_SEP);
        System.out.println("  add.calculate(10, 4)      -> " + add.calculate(10, 4));
        System.out.println("  subtract.calculate(10, 4) -> " + subtract.calculate(10, 4));
        System.out.println("  multiply.calculate(10, 4) -> " + multiply.calculate(10, 4));
        System.out.println();

        System.out.println("  Passing lambdas as method arguments (Strategy pattern):");
        System.out.println(SUB_SEP);
        runCalculation("add",      add,      15, 5);
        runCalculation("subtract", subtract, 15, 5);
        runCalculation("multiply", multiply, 15, 5);
        System.out.println();

        System.out.println("  Inline lambda — modulo operation:");
        System.out.println(SUB_SEP);
        runCalculation("modulo", (a, b) -> a % b, 17, 5);
        System.out.println();

        System.out.println("  KEY INSIGHT: the Calculator interface is the contract.");
        System.out.println("  Any lambda (a, b) -> <expression> satisfies it.");
        System.out.println("  Behaviour is passed as data — the Strategy pattern.");
        System.out.println();
    }

    private static void runCalculation(String label, Calculator calc, int a, int b) {
        System.out.printf("  runCalculation(%-10s, %2d, %2d) -> %d%n",
                "\"" + label + "\"", a, b, calc.calculate(a, b));
    }

    private static void runTask3_SealedNotification() {
        printSection("TASK 3 - Sealed Notification Interface");

        System.out.println("  sealed interface Notification permits Email, SMS, Push { }");
        System.out.println("  Each permitted subtype implements: void send(String msg)");
        System.out.println("  The compiler knows ALL permitted subtypes — exhaustive switch.");
        System.out.println();

        Notification[] notifications = {
            new Email("alice@example.com"),
            new SMS("+1-555-0100"),
            new Push("device-token-abc"),
            new Email("bob@example.com"),
            new SMS("+44-7700-900123"),
            new Push("device-token-xyz")
        };

        System.out.println("  Sending " + notifications.length + " notifications:");
        System.out.println(SUB_SEP);

        for (Notification n : notifications) {
            String channel = switch (n) {
                case Email e  -> "EMAIL  [to: " + e.getAddress() + "]";
                case SMS s    -> "SMS    [to: " + s.getPhoneNumber() + "]";
                case Push p   -> "PUSH   [device: " + p.getDeviceToken() + "]";
            };
            System.out.println("  " + channel);
            n.send("Hello from Module 09!");
            System.out.println();
        }

        System.out.println("  EXHAUSTIVE SWITCH ADVANTAGE:");
        System.out.println("  If a new permitted subtype (e.g. InApp) is added to the");
        System.out.println("  \'permits\' clause but not handled in the switch, the COMPILER");
        System.out.println("  reports an error — impossible with a regular interface.");
        System.out.println();
    }

    private static void runTask4_DefaultMethodOverride() {
        printSection("TASK 4 - Default Method Override");

        System.out.println("  interface Greeter { String greet(String name); }");
        System.out.println("  FormalGreeter overrides greet() with a formal message.");
        System.out.println("  CasualGreeter overrides greet() with a casual message.");
        System.out.println("  Both override the default — the class always has the final say.");
        System.out.println();

        Greeter defaultGreeter = name -> "Hello, " + name + "!";
        FormalGreeter formal   = new FormalGreeter();
        CasualGreeter casual   = new CasualGreeter();

        System.out.println("  Default (lambda) greet:");
        System.out.println(SUB_SEP);
        System.out.println("  defaultGreeter.greet(\"Alice\") -> \"" + defaultGreeter.greet("Alice") + "\"");
        System.out.println();

        System.out.println("  FormalGreeter.greet() — overrides default:");
        System.out.println(SUB_SEP);
        System.out.println("  formal.greet(\"Alice\")  -> \"" + formal.greet("Alice") + "\"");
        System.out.println("  formal.greet(\"Bob\")    -> \"" + formal.greet("Bob") + "\"");
        System.out.println();

        System.out.println("  CasualGreeter.greet() — overrides default differently:");
        System.out.println(SUB_SEP);
        System.out.println("  casual.greet(\"Alice\")  -> \"" + casual.greet("Alice") + "\"");
        System.out.println("  casual.greet(\"Bob\")    -> \"" + casual.greet("Bob") + "\"");
        System.out.println();

        System.out.println("  Polymorphic Greeter[] — same interface, different behaviours:");
        System.out.println(SUB_SEP);

        Greeter[] greeters = { defaultGreeter, formal, casual };
        String[] names = { "Charlie", "Diana", "Eve" };

        for (int i = 0; i < greeters.length; i++) {
            System.out.println("  [" + greeters[i].getClass().getSimpleName()
                    + "] greet(\"" + names[i] + "\") -> \""
                    + greeters[i].greet(names[i]) + "\"");
        }
        System.out.println();

        System.out.println("  KEY INSIGHT: the default method is a fallback, not a mandate.");
        System.out.println("  Each implementing class can override it to suit its own context.");
        System.out.println();
    }

    private static void runTask5_InterfaceReferenceType() {
        printSection("TASK 5 - Interface Reference Type");

        System.out.println("  Flyable f = new Duck(\"Scrooge\");");
        System.out.println("  The declared type is Flyable — only Flyable methods are visible.");
        System.out.println("  The actual runtime type is Duck — dynamic dispatch still applies.");
        System.out.println();

        Flyable f = new Duck("Scrooge");

        System.out.println("  Through the Flyable reference:");
        System.out.println(SUB_SEP);
        System.out.println("  f.fly()  -> \"" + f.fly() + "\"  (in Flyable contract — works)");
        System.out.println("  f.swim() -> COMPILE ERROR: swim() is not in the Flyable interface");
        System.out.println("  f.getClass().getSimpleName() -> " + f.getClass().getSimpleName()
                + "  (actual runtime type is still Duck)");
        System.out.println();

        System.out.println("  Recovering the full Duck API with pattern matching instanceof:");
        System.out.println(SUB_SEP);

        if (f instanceof Duck duck) {
            System.out.println("  f instanceof Duck duck -> true");
            System.out.println("  duck.fly()  -> \"" + duck.fly() + "\"");
            System.out.println("  duck.swim() -> \"" + duck.swim() + "\"  (now accessible)");
            System.out.println("  duck.getName() -> \"" + duck.getName() + "\"");
        }
        System.out.println();

        System.out.println("  Mixed Flyable[] — only fly() accessible through the reference:");
        System.out.println(SUB_SEP);

        Flyable[] flyers = {
            new Duck("Huey"),
            new Eagle(),
            new Duck("Dewey"),
            new Eagle()
        };

        for (Flyable flyer : flyers) {
            System.out.print("  [" + flyer.getClass().getSimpleName() + "] fly() -> \""
                    + flyer.fly() + "\"");
            if (flyer instanceof Duck d) {
                System.out.print("  | swim() -> \"" + d.swim() + "\"");
            }
            System.out.println();
        }
        System.out.println();

        System.out.println("  KEY RULES:");
        System.out.println("  1. Interface reference type limits the VISIBLE API to that interface.");
        System.out.println("  2. The ACTUAL runtime type is unchanged — dynamic dispatch applies.");
        System.out.println("  3. Use pattern matching instanceof to safely recover the full API.");
        System.out.println("  4. Prefer designing the interface to include what callers need,");
        System.out.println("     minimising the need for downcasting.");
        System.out.println();
    }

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
// INTERFACES AND CLASSES FOR THE CHALLENGE
// =============================================================================

interface Flyable {
    String fly();
}

interface Swimmable {
    String swim();
}

class Duck implements Flyable, Swimmable {

    private final String name;

    Duck(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    @Override
    public String fly() {
        return name + " flaps wings and takes off!";
    }

    @Override
    public String swim() {
        return name + " paddles across the pond!";
    }
}

class Eagle implements Flyable {

    @Override
    public String fly() {
        return "Eagle soars majestically on thermal currents!";
    }
}

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

sealed interface Notification permits Email, SMS, Push {
    void send(String msg);
}

final class Email implements Notification {

    private final String address;

    Email(String address) {
        this.address = address;
    }

    String getAddress() {
        return address;
    }

    @Override
    public void send(String msg) {
        System.out.println("    [EMAIL -> " + address + "] " + msg);
    }
}

final class SMS implements Notification {

    private final String phoneNumber;

    SMS(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public void send(String msg) {
        System.out.println("    [SMS -> " + phoneNumber + "] " + msg);
    }
}

final class Push implements Notification {

    private final String deviceToken;

    Push(String deviceToken) {
        this.deviceToken = deviceToken;
    }

    String getDeviceToken() {
        return deviceToken;
    }

    @Override
    public void send(String msg) {
        System.out.println("    [PUSH -> " + deviceToken + "] " + msg);
    }
}

@FunctionalInterface
interface Greeter {
    String greet(String name);
}

class FormalGreeter implements Greeter {

    @Override
    public String greet(String name) {
        return "Good day, Mr./Ms. " + name + ". How do you do?";
    }
}

class CasualGreeter implements Greeter {

    @Override
    public String greet(String name) {
        return "Hey " + name + "! What\'s up?";
    }
}

// =============================================================================
// CHALLENGE SOLUTION
// =============================================================================

class ChallengeSolution {

    private static final String SEPARATOR = "=".repeat(65);
    private static final String SUB_SEP   = "-".repeat(65);

    static void runAll() {
        printSection("CHALLENGE SOLUTION — ALL TASKS");
        solveTask1();
        solveTask2();
        solveTask3();
        solveTask4();
        solveTask5();
        printSection("END OF CHALLENGE SOLUTION");
    }

    private static void solveTask1() {
        printSection("SOLUTION: TASK 1 - Flyable, Swimmable, Duck");

        System.out.println("  interface Flyable  { String fly(); }");
        System.out.println("  interface Swimmable { String swim(); }");
        System.out.println("  class Duck implements Flyable, Swimmable { ... }");
        System.out.println();

        Duck duck = new Duck("Solution Duck");

        System.out.println("  duck.fly()  -> \"" + duck.fly() + "\"");
        System.out.println("  duck.swim() -> \"" + duck.swim() + "\"");
        System.out.println();

        Flyable   f = duck;
        Swimmable s = duck;

        System.out.println("  Flyable   f = duck;  // upcast — implicit, always safe");
        System.out.println("  Swimmable s = duck;  // upcast — implicit, always safe");
        System.out.println("  f.fly()  -> \"" + f.fly() + "\"");
        System.out.println("  s.swim() -> \"" + s.swim() + "\"");
        System.out.println();
    }

    private static void solveTask2() {
        printSection("SOLUTION: TASK 2 - @FunctionalInterface Calculator");

        System.out.println("  @FunctionalInterface");
        System.out.println("  interface Calculator { int calculate(int a, int b); }");
        System.out.println();

        Calculator add      = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> a * b;

        System.out.println("  Calculator add      = (a, b) -> a + b;");
        System.out.println("  Calculator subtract = (a, b) -> a - b;");
        System.out.println("  Calculator multiply = (a, b) -> a * b;");
        System.out.println();

        System.out.println("  add.calculate(8, 3)      -> " + add.calculate(8, 3));
        System.out.println("  subtract.calculate(8, 3) -> " + subtract.calculate(8, 3));
        System.out.println("  multiply.calculate(8, 3) -> " + multiply.calculate(8, 3));
        System.out.println();
    }

    private static void solveTask3() {
        printSection("SOLUTION: TASK 3 - Sealed Notification");

        System.out.println("  sealed interface Notification permits Email, SMS, Push { }");
        System.out.println("  final class Email implements Notification { ... }");
        System.out.println("  final class SMS   implements Notification { ... }");
        System.out.println("  final class Push  implements Notification { ... }");
        System.out.println();

        Notification[] notifications = {
            new Email("solution@example.com"),
            new SMS("+1-555-9999"),
            new Push("solution-device-token")
        };

        for (Notification n : notifications) {
            String channel = switch (n) {
                case Email e -> "EMAIL  to " + e.getAddress();
                case SMS s   -> "SMS    to " + s.getPhoneNumber();
                case Push p  -> "PUSH   to " + p.getDeviceToken();
            };
            System.out.println("  " + channel);
            n.send("Solution message");
            System.out.println();
        }
    }

    private static void solveTask4() {
        printSection("SOLUTION: TASK 4 - Default Method Override");

        System.out.println("  interface Greeter { String greet(String name); }");
        System.out.println("  FormalGreeter overrides greet() -> formal salutation");
        System.out.println("  CasualGreeter overrides greet() -> casual greeting");
        System.out.println();

        FormalGreeter formal = new FormalGreeter();
        CasualGreeter casual = new CasualGreeter();

        System.out.println("  formal.greet(\"Alice\") -> \"" + formal.greet("Alice") + "\"");
        System.out.println("  casual.greet(\"Alice\") -> \"" + casual.greet("Alice") + "\"");
        System.out.println();

        Greeter[] greeters = { formal, casual };
        for (Greeter g : greeters) {
            System.out.println("  [" + g.getClass().getSimpleName()
                    + "] greet(\"Bob\") -> \"" + g.greet("Bob") + "\"");
        }
        System.out.println();
    }

    private static void solveTask5() {
        printSection("SOLUTION: TASK 5 - Interface Reference Type");

        System.out.println("  Flyable f = new Duck(\"Scrooge\");  // upcast — implicit");
        System.out.println("  f.fly()  -> works (fly() is in the Flyable contract)");
        System.out.println("  f.swim() -> COMPILE ERROR (swim() is not in Flyable)");
        System.out.println();

        Flyable f = new Duck("Scrooge");

        System.out.println("  f.fly() -> \"" + f.fly() + "\"");
        System.out.println("  f.getClass().getSimpleName() -> " + f.getClass().getSimpleName()
                + "  (actual type is Duck)");
        System.out.println();

        System.out.println("  Recovering full Duck API with pattern matching instanceof:");
        System.out.println(SUB_SEP);

        if (f instanceof Duck duck) {
            System.out.println("  f instanceof Duck duck -> true");
            System.out.println("  duck.fly()  -> \"" + duck.fly() + "\"");
            System.out.println("  duck.swim() -> \"" + duck.swim() + "\"  (now accessible)");
        }
        System.out.println();

        System.out.println("  SUMMARY:");
        System.out.println("  - Interface reference type: limits visible API to the interface.");
        System.out.println("  - Runtime type: unchanged — dynamic dispatch still applies.");
        System.out.println("  - Pattern matching instanceof: safe, concise way to recover full API.");
        System.out.println();
    }

    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int padding = (SEPARATOR.length() - title.length() - 2) / 2;
        String pad = " ".repeat(Math.max(0, padding));
        System.out.println(pad + " " + title);
        System.out.println(SEPARATOR);
    }
}
