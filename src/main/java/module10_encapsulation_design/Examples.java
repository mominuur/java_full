/**
 * Module 10 – Encapsulation and Design.
 *
 * <p>Demonstrates four core encapsulation patterns in modern Java 21:
 * <ul>
 *   <li>Records – compact, immutable data carriers</li>
 *   <li>Immutability – value objects with no mutation</li>
 *   <li>Builder pattern – fluent, step-by-step object construction</li>
 *   <li>Defensive programming – guarding invariants at the boundary</li>
 * </ul>
 */
package module10_encapsulation_design;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// ---------------------------------------------------------------------------
// Package-private supporting types
// ---------------------------------------------------------------------------

/**
 * An immutable 2-D point backed by a Java record.
 *
 * @param x the horizontal coordinate
 * @param y the vertical coordinate
 */
record Point10(int x, int y) {}

/**
 * An immutable person record with a compact constructor that validates age.
 *
 * @param name the person's full name
 * @param age  the person's age in years (must be &ge; 0)
 * @throws IllegalArgumentException if {@code age} is negative
 */
record Person10(String name, int age) {
    /** Compact constructor – enforces the non-negative age invariant. */
    Person10 {
        if (age < 0) {
            throw new IllegalArgumentException("age negative");
        }
    }
}

/**
 * An immutable monetary value object.
 *
 * <p>All fields are {@code final}; there are no setters. Arithmetic operations
 * return a new {@code ImmutableMoney} instance, leaving the original unchanged.
 */
class ImmutableMoney {

    private final String currency;
    private final double amount;

    /**
     * Constructs an {@code ImmutableMoney} with the given currency and amount.
     *
     * @param currency the ISO 4217 currency code (e.g. {@code "USD"})
     * @param amount   the monetary amount
     */
    ImmutableMoney(String currency, double amount) {
        this.currency = currency;
        this.amount   = amount;
    }

    /** @return the ISO 4217 currency code */
    String getCurrency() { return currency; }

    /** @return the monetary amount */
    double getAmount() { return amount; }

    /**
     * Returns a new {@code ImmutableMoney} whose amount is the sum of this
     * instance and {@code other}.
     *
     * @param other the money to add; must share the same currency
     * @return a new {@code ImmutableMoney} representing the combined amount
     * @throws IllegalArgumentException if the currencies differ
     */
    ImmutableMoney add(ImmutableMoney other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException(
                "Currency mismatch: " + this.currency + " vs " + other.currency);
        }
        return new ImmutableMoney(currency, this.amount + other.amount);
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return String.format("%s %.2f", currency, amount);
    }
}

/**
 * A pizza built via the static {@link Builder} inner class.
 *
 * <p>Instances are created exclusively through the builder; the constructor is
 * private to enforce the pattern.
 */
class Pizza10 {

    private final String       size;
    private final List<String> toppings;

    private Pizza10(Builder builder) {
        this.size     = builder.size;
        this.toppings = Collections.unmodifiableList(new ArrayList<>(builder.toppings));
    }

    /** @return the pizza size (e.g. {@code "LARGE"}) */
    String getSize() { return size; }

    /** @return an unmodifiable view of the toppings list */
    List<String> getToppings() { return toppings; }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return "Pizza10{size='" + size + "', toppings=" + toppings + "}";
    }

    /**
     * Fluent builder for {@link Pizza10}.
     *
     * <p>Usage:
     * <pre>{@code
     * Pizza10 pizza = new Pizza10.Builder()
     *         .size("LARGE")
     *         .addTopping("Mozzarella")
     *         .addTopping("Basil")
     *         .build();
     * }</pre>
     */
    static class Builder {

        private String       size     = "MEDIUM";
        private List<String> toppings = new ArrayList<>();

        /**
         * Sets the pizza size.
         *
         * @param size the desired size
         * @return this builder for chaining
         */
        Builder size(String size) {
            this.size = size;
            return this;
        }

        /**
         * Adds a topping to the pizza.
         *
         * @param topping the topping to add
         * @return this builder for chaining
         */
        Builder addTopping(String topping) {
            this.toppings.add(topping);
            return this;
        }

        /**
         * Builds and returns the configured {@link Pizza10}.
         *
         * @return a new {@code Pizza10} instance
         */
        Pizza10 build() {
            return new Pizza10(this);
        }
    }
}

/**
 * A simple bank account that guards its balance invariant at construction time
 * and on every deposit/withdrawal.
 */
class BankAccount10 {

    private double balance;

    /**
     * Opens a bank account with the given initial balance.
     *
     * @param initialBalance the starting balance (must be &ge; 0)
     * @throws IllegalArgumentException if {@code initialBalance} is negative
     */
    BankAccount10(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException(
                "Initial balance cannot be negative: " + initialBalance);
        }
        this.balance = initialBalance;
    }

    /**
     * Deposits the specified amount into the account.
     *
     * @param amount the amount to deposit (must be &gt; 0)
     * @throws IllegalArgumentException if {@code amount} is not positive
     */
    void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive");
        balance += amount;
    }

    /**
     * Withdraws the specified amount from the account.
     *
     * @param amount the amount to withdraw (must be &gt; 0 and &le; balance)
     * @throws IllegalArgumentException if {@code amount} is not positive or exceeds balance
     */
    void withdraw(double amount) {
        if (amount <= 0)       throw new IllegalArgumentException("Withdrawal must be positive");
        if (amount > balance)  throw new IllegalArgumentException("Insufficient funds");
        balance -= amount;
    }

    /** @return the current account balance */
    double getBalance() { return balance; }
}

// ---------------------------------------------------------------------------
// Main demonstration class
// ---------------------------------------------------------------------------

/**
 * Entry point for Module 10 – Encapsulation and Design demonstrations.
 *
 * <p>Run {@link #main(String[])} to see all four patterns in action.
 */
public class Examples {

    /** Prevents instantiation; all behaviour is invoked from {@link #main}. */
    private Examples() {}

    /**
     * Application entry point.
     *
     * @param args command-line arguments (ignored)
     */
    public static void main(String[] args) {
        showRecords();
        showImmutability();
        showBuilder();
        showDefensiveProgramming();
    }

    /**
     * Prints a formatted section header to standard output.
     *
     * @param title the section title to display
     */
    public static void printHeader(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    // -----------------------------------------------------------------------
    // Demonstration methods
    // -----------------------------------------------------------------------

    /** Demonstrates Java records: auto-generated accessors, equals, and toString. */
    public static void showRecords() {
        printHeader("Records");

        Point10 p1 = new Point10(3, 7);
        Point10 p2 = new Point10(3, 7);
        Point10 p3 = new Point10(1, 2);

        System.out.println("p1            : " + p1);
        System.out.println("p2            : " + p2);
        System.out.println("p1.equals(p2) : " + p1.equals(p2));
        System.out.println("p1.equals(p3) : " + p1.equals(p3));
        System.out.println("p1.x()        : " + p1.x() + ", p1.y(): " + p1.y());

        Person10 alice = new Person10("Alice", 30);
        System.out.println("Person        : " + alice);

        try {
            new Person10("Bob", -1);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught (Person10 age<0): " + e.getMessage());
        }
    }

    /** Demonstrates immutable value objects: no mutation, new instances on change. */
    public static void showImmutability() {
        printHeader("Immutability");

        ImmutableMoney price    = new ImmutableMoney("USD", 9.99);
        ImmutableMoney tax      = new ImmutableMoney("USD", 0.80);
        ImmutableMoney total    = price.add(tax);

        System.out.println("price  : " + price);
        System.out.println("tax    : " + tax);
        System.out.println("total  : " + total);
        System.out.println("price unchanged: " + price);

        try {
            price.add(new ImmutableMoney("EUR", 1.00));
        } catch (IllegalArgumentException e) {
            System.out.println("Caught (currency mismatch): " + e.getMessage());
        }
    }

    /** Demonstrates the Builder pattern for constructing complex objects fluently. */
    public static void showBuilder() {
        printHeader("Builder Pattern");

        Pizza10 margherita = new Pizza10.Builder()
                .size("LARGE")
                .addTopping("Mozzarella")
                .addTopping("Basil")
                .addTopping("Tomato Sauce")
                .build();

        Pizza10 plain = new Pizza10.Builder()
                .size("SMALL")
                .build();

        System.out.println("margherita : " + margherita);
        System.out.println("plain      : " + plain);
    }

    /** Demonstrates defensive programming: guarding invariants with exceptions. */
    public static void showDefensiveProgramming() {
        printHeader("Defensive Programming");

        BankAccount10 account = new BankAccount10(100.00);
        System.out.println("Initial balance : " + account.getBalance());

        account.deposit(50.00);
        System.out.println("After deposit   : " + account.getBalance());

        account.withdraw(30.00);
        System.out.println("After withdraw  : " + account.getBalance());

        try {
            new BankAccount10(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught (negative init): " + e.getMessage());
        }

        try {
            account.withdraw(9999);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught (overdraft): " + e.getMessage());
        }

        try {
            account.deposit(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught (bad deposit): " + e.getMessage());
        }
    }
}
