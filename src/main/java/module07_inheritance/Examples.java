package module07_inheritance;

/**
 * Module 07 - Inheritance in Java
 *
 * <p>Demonstrates core inheritance concepts using an Animal hierarchy:
 * <ul>
 *   <li>Abstract base class with constructor and abstract-like behaviour</li>
 *   <li>Single-level and multi-level inheritance chains</li>
 *   <li>The {@code super} keyword in constructors and method overrides</li>
 *   <li>Runtime polymorphism via method overriding</li>
 *   <li>The {@code instanceof} operator across the hierarchy</li>
 *   <li>Constructor invocation order during object creation</li>
 * </ul>
 *
 * <p>Run the {@link #main(String[])} method to see all demonstrations.
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Examples {

    // -----------------------------------------------------------------------
    // Entry point
    // -----------------------------------------------------------------------

    /**
     * Application entry point. Executes every demonstration in sequence.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        showInheritanceChain();
        showSuperKeyword();
        showMethodOverriding();
        showAbstractClass();
        showInstanceofChain();
        showConstructorOrder();
    }

    // -----------------------------------------------------------------------
    // Utility
    // -----------------------------------------------------------------------

    /**
     * Prints a formatted section header to standard output.
     *
     * @param title the section title to display
     */
    static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  " + title);
        System.out.println("=".repeat(55));
    }

    // -----------------------------------------------------------------------
    // Demonstrations
    // -----------------------------------------------------------------------

    /**
     * Demonstrates the three-level inheritance chain: Animal -> Dog -> GuideDog.
     *
     * <p>A single {@link GuideDog} instance exposes methods defined at every
     * level of the hierarchy, proving that subclasses inherit all accessible
     * members from their ancestors.
     */
    static void showInheritanceChain() {
        printHeader("1. Inheritance Chain");

        // GuideDog inherits from Dog which inherits from Animal
        GuideDog buddy = new GuideDog("Buddy", "Labrador", "Alice");

        // --- Level 1: Animal methods ---
        System.out.println("getName()    -> " + buddy.getName());   // inherited from Animal
        buddy.makeSound();                                           // inherited from Animal

        // --- Level 2: Dog methods ---
        System.out.println("getBreed()   -> " + buddy.getBreed());  // inherited from Dog
        buddy.fetch();                                               // inherited from Dog

        // --- Level 3: GuideDog methods ---
        System.out.println("getOwner()   -> " + buddy.getOwner());  // defined in GuideDog
        buddy.guide();                                               // defined in GuideDog

        // toString() chain: GuideDog -> Dog -> Animal
        System.out.println("\ntoString() chain:");
        System.out.println(buddy);
    }

    /**
     * Demonstrates the {@code super} keyword in two contexts:
     * <ol>
     *   <li>{@code super()} — delegating constructor calls up the chain</li>
     *   <li>{@code super.toString()} — invoking an overridden parent method</li>
     * </ol>
     *
     * <p>The constructor delegation is visible in {@link #showConstructorOrder()};
     * here we focus on the {@code toString()} override chain.
     */
    static void showSuperKeyword() {
        printHeader("2. super Keyword");

        Dog rex = new Dog("Rex", "German Shepherd");

        // Dog.toString() calls super.toString() (Animal.toString()) internally,
        // then appends breed information — both layers are visible in the output.
        System.out.println("Dog.toString() (calls super.toString() internally):");
        System.out.println(rex);

        GuideDog luna = new GuideDog("Luna", "Golden Retriever", "Bob");

        // GuideDog.toString() calls super.toString() (Dog.toString()), which in
        // turn calls Animal.toString() — three levels of super delegation.
        System.out.println("\nGuideDog.toString() (two levels of super.toString()):");
        System.out.println(luna);
    }

    /**
     * Demonstrates runtime polymorphism (dynamic dispatch).
     *
     * <p>An {@link Animal} reference is assigned a {@link Dog} instance.
     * When {@code makeSound()} is called, Java dispatches to the actual
     * runtime type ({@code Dog}), not the declared reference type ({@code Animal}).
     * This is the foundation of polymorphic behaviour.
     */
    static void showMethodOverriding() {
        printHeader("3. Method Overriding (Polymorphism)");

        // Declared type: Animal — actual type: Dog
        Animal animal = new Dog("Max", "Beagle");

        System.out.println("Reference type : Animal");
        System.out.println("Actual type    : " + animal.getClass().getSimpleName());

        // makeSound() is dispatched to Dog's inherited Animal implementation
        // at runtime — the JVM looks at the actual object, not the reference type
        System.out.print("animal.makeSound() -> ");
        animal.makeSound();

        // Assigning a GuideDog to an Animal reference — same principle
        Animal animal2 = new GuideDog("Sadie", "Border Collie", "Carol");
        System.out.println("\nReference type : Animal");
        System.out.println("Actual type    : " + animal2.getClass().getSimpleName());
        System.out.print("animal2.makeSound() -> ");
        animal2.makeSound();
    }

    /**
     * Demonstrates that abstract classes cannot be instantiated directly.
     *
     * <p>{@link Animal} is declared {@code abstract}. Attempting to write
     * {@code new Animal(...)} causes a compile-time error. Concrete subclasses
     * such as {@link Dog} can be instantiated normally.
     */
    static void showAbstractClass() {
        printHeader("4. Abstract Class");

        // Compile-time error — Animal is abstract and cannot be instantiated:
        // Animal a = new Animal("Ghost", "Howl");  // <-- would not compile

        System.out.println("Animal is abstract — 'new Animal(...)' does not compile.");
        System.out.println("Concrete subclass Dog CAN be instantiated:");

        // Dog is concrete, so instantiation succeeds
        Dog dog = new Dog("Spot", "Dalmatian");
        System.out.println(dog);
    }

    /**
     * Demonstrates the {@code instanceof} operator across the full hierarchy.
     *
     * <p>A {@link GuideDog} object is an instance of every class and interface
     * in its ancestry: {@code GuideDog}, {@code Dog}, {@code Animal}, and
     * {@code Object}. All four checks evaluate to {@code true}.
     */
    static void showInstanceofChain() {
        printHeader("5. instanceof Chain");

        GuideDog guide = new GuideDog("Hera", "Poodle", "Dave");

        // Every check should print true — GuideDog IS-A Dog IS-A Animal IS-A Object
        System.out.println("guide instanceof GuideDog : " + (guide instanceof GuideDog)); // true
        System.out.println("guide instanceof Dog      : " + (guide instanceof Dog));      // true
        System.out.println("guide instanceof Animal   : " + (guide instanceof Animal));   // true
        System.out.println("guide instanceof Object   : " + (guide instanceof Object));   // true

        // Pattern matching instanceof (Java 16+) — safe cast in one step
        if (guide instanceof Dog d) {
            System.out.println("\nPattern match -> d.getBreed() : " + d.getBreed());
        }
    }

    /**
     * Demonstrates constructor invocation order in a multi-level hierarchy.
     *
     * <p>When {@code new GuideDog(...)} is called, Java executes constructors
     * from the top of the hierarchy downward:
     * <ol>
     *   <li>{@code Animal} constructor runs first</li>
     *   <li>{@code Dog} constructor runs second</li>
     *   <li>{@code GuideDog} constructor runs last</li>
     * </ol>
     * Each constructor prints a confirmation line so the order is visible.
     */
    static void showConstructorOrder() {
        printHeader("6. Constructor Invocation Order");

        System.out.println("Creating: new GuideDog(\"Ace\", \"Husky\", \"Eve\")");
        System.out.println("--- constructor calls begin ---");

        // Instantiating GuideDog triggers the full constructor chain
        GuideDog ace = new GuideDog("Ace", "Husky", "Eve");

        System.out.println("--- constructor calls end ---");
        System.out.println("Object fully constructed: " + ace);
    }
}

// =============================================================================
// Package-private supporting classes
// =============================================================================

/**
 * Abstract base class representing a generic animal.
 *
 * <p>Provides a name and sound, and defines the common behaviour shared by
 * all animals in this hierarchy. Cannot be instantiated directly.
 */
abstract class Animal {

    /** The animal's name. */
    private final String name;

    /** The sound the animal makes. */
    private final String sound;

    /**
     * Constructs an {@code Animal} with the given name and sound.
     *
     * @param name  the animal's name; must not be {@code null}
     * @param sound the sound the animal makes; must not be {@code null}
     */
    Animal(String name, String sound) {
        this.name  = name;
        this.sound = sound;
        // Confirm Animal constructor ran (visible in showConstructorOrder)
        System.out.println("[Animal constructor] name=" + name + ", sound=" + sound);
    }

    /**
     * Returns the animal's name.
     *
     * @return the name
     */
    String getName() {
        return name;
    }

    /**
     * Prints the animal's characteristic sound to standard output.
     * Output format: {@code <name> says <sound>}
     */
    void makeSound() {
        System.out.println(name + " says " + sound);
    }

    /**
     * Returns a string representation of this animal.
     *
     * @return formatted string containing the class name and animal name
     */
    @Override
    public String toString() {
        return "Animal{name='" + name + "', sound='" + sound + "'}";
    }
}

// -----------------------------------------------------------------------------

/**
 * Represents a domestic dog, extending {@link Animal}.
 *
 * <p>Adds breed information and a fetch behaviour on top of the base
 * animal capabilities.
 */
class Dog extends Animal {

    /** The dog's breed. */
    private final String breed;

    /**
     * Constructs a {@code Dog} by delegating name and a fixed sound to
     * the {@link Animal} superclass constructor via {@code super()}.
     *
     * @param name  the dog's name
     * @param breed the dog's breed
     */
    Dog(String name, String breed) {
        super(name, "Woof"); // delegate to Animal(String, String)
        this.breed = breed;
        // Confirm Dog constructor ran (visible in showConstructorOrder)
        System.out.println("[Dog constructor] breed=" + breed);
    }

    /**
     * Returns the dog's breed.
     *
     * @return the breed
     */
    String getBreed() {
        return breed;
    }

    /**
     * Simulates the dog fetching a ball.
     * Output format: {@code <name> fetches the ball}
     */
    void fetch() {
        System.out.println(getName() + " fetches the ball");
    }

    /**
     * Returns a string representation of this dog.
     *
     * <p>Calls {@code super.toString()} to include the {@link Animal} portion,
     * then appends breed information.
     *
     * @return formatted string containing animal info and breed
     */
    @Override
    public String toString() {
        // super.toString() returns Animal's representation
        return super.toString() + " -> Dog{breed='" + breed + "'}";
    }
}

// -----------------------------------------------------------------------------

/**
 * Represents a trained guide dog, extending {@link Dog}.
 *
 * <p>Adds an owner and a guiding behaviour, forming the third level of the
 * Animal -> Dog -> GuideDog inheritance chain.
 */
class GuideDog extends Dog {

    /** The name of the person this guide dog assists. */
    private final String owner;

    /**
     * Constructs a {@code GuideDog} by delegating name and breed to the
     * {@link Dog} superclass constructor via {@code super()}.
     *
     * @param name  the guide dog's name
     * @param breed the guide dog's breed
     * @param owner the name of the person the dog guides
     */
    GuideDog(String name, String breed, String owner) {
        super(name, breed); // delegate to Dog(String, String)
        this.owner = owner;
        // Confirm GuideDog constructor ran (visible in showConstructorOrder)
        System.out.println("[GuideDog constructor] owner=" + owner);
    }

    /**
     * Returns the name of the owner this guide dog assists.
     *
     * @return the owner's name
     */
    String getOwner() {
        return owner;
    }

    /**
     * Simulates the guide dog leading its owner.
     * Output format: {@code <name> guides <owner> safely}
     */
    void guide() {
        System.out.println(getName() + " guides " + owner + " safely");
    }

    /**
     * Returns a string representation of this guide dog.
     *
     * <p>Calls {@code super.toString()} (which itself calls {@code Animal.toString()})
     * to build the full three-level chain representation.
     *
     * @return formatted string containing the full inheritance chain info
     */
    @Override
    public String toString() {
        // super.toString() returns Dog's representation (which includes Animal's)
        return super.toString() + " -> GuideDog{owner='" + owner + "'}";
    }
}
