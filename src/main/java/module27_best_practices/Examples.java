package module27_best_practices;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Module 27 — Best Practices: Examples.
 *
 * <p>Demonstrates five essential Java best practices side-by-side:
 * <ol>
 *   <li><b>Naming</b>      — cryptic {@code x} vs self-documenting {@code customerAge}</li>
 *   <li><b>Constants</b>   — magic literal {@code 0.15} vs named {@code TAX_RATE}</li>
 *   <li><b>Optional</b>    — null return vs {@link Optional} to make absence explicit</li>
 *   <li><b>Extract method</b> — one bloated method vs focused, named helpers</li>
 *   <li><b>Defensive copy</b> — aliased constructor arg vs {@link List#copyOf}</li>
 * </ol>
 *
 * <p>Each section prints a BAD snippet, a GOOD snippet, and live output so the
 * difference is immediately observable when the class is run.
 *
 * @author  Learning App
 * @version 1.0
 * @since   Java 21
 */
public class Examples {

    // -----------------------------------------------------------------------
    // EXAMPLE 2 — Magic number vs named constant
    // -----------------------------------------------------------------------

    /** Sales-tax rate applied to every order (15 %). */
    private static final double TAX_RATE = 0.15;

    // -----------------------------------------------------------------------
    // EXAMPLE 4 — Long method vs extracted helpers
    // -----------------------------------------------------------------------

    /** Validates that {@code customerAge} is within an acceptable range. */
    private static void validateAge(int customerAge) {
        if (customerAge < 0 || customerAge > 150)
            throw new IllegalArgumentException("Invalid age: " + customerAge);
    }

    /** Calculates the tax-inclusive price for a given {@code basePrice}. */
    private static double applyTax(double basePrice) {
        return basePrice + basePrice * TAX_RATE;
    }

    /** Formats a receipt line for display. */
    private static String formatReceipt(String product, double total) {
        return String.format("%-20s  $%.2f (incl. %.0f%% tax)", product, total, TAX_RATE * 100);
    }

    /**
     * GOOD — processes a sale by delegating each concern to a focused helper.
     *
     * @param product     product name
     * @param basePrice   pre-tax price in dollars
     * @param customerAge buyer's age for eligibility checks
     * @return formatted receipt line
     */
    static String processSaleGood(String product, double basePrice, int customerAge) {
        validateAge(customerAge);
        double total = applyTax(basePrice);
        return formatReceipt(product, total);
    }

    /**
     * BAD — does validation, calculation, and formatting in one monolithic block.
     *
     * @param p product name
     * @param b base price
     * @param a customer age
     * @return receipt string
     */
    static String processSaleBad(String p, double b, int a) {
        if (a < 0 || a > 150) throw new IllegalArgumentException("bad age");
        double t = b + b * 0.15;                                   // magic number
        return String.format("%-20s  $%.2f (incl. 15%% tax)", p, t);
    }

    // -----------------------------------------------------------------------
    // EXAMPLE 5 — Defensive copy in constructor
    // -----------------------------------------------------------------------

    /**
     * BAD — stores the caller's mutable list directly; external mutation corrupts state.
     */
    static final class CartBad {
        private final List<String> items;
        /** @param items mutable list — aliased, NOT copied */
        CartBad(List<String> items) { this.items = items; }
        /** @return live reference to internal list */
        List<String> getItems() { return items; }
    }

    /**
     * GOOD — takes a defensive copy on the way in and returns an unmodifiable view.
     */
    static final class CartGood {
        private final List<String> items;
        /**
         * Creates a cart with a defensive copy of {@code items}.
         *
         * @param items source list; may be mutable — a copy is taken immediately
         * @throws NullPointerException if {@code items} is null
         */
        CartGood(List<String> items) { this.items = List.copyOf(items); }
        /** @return unmodifiable snapshot of the cart contents */
        List<String> getItems() { return items; }
    }

    // -----------------------------------------------------------------------
    // ENTRY POINT
    // -----------------------------------------------------------------------

    /**
     * Runs all five best-practice demonstrations in sequence.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        printHeader();

        // 1 — Naming
        int x           = 17;          // BAD: what is x?
        int customerAge = 17;          // GOOD: intent is obvious
        System.out.println("[1] Naming        BAD: x=" + x + "   GOOD: customerAge=" + customerAge);

        // 2 — Magic number vs constant
        double priceA = 50.0 + 50.0 * 0.15;   // BAD: 0.15 is a mystery
        double priceB = 50.0 + 50.0 * TAX_RATE; // GOOD: TAX_RATE is self-documenting
        System.out.printf("[2] Constants     BAD: $%.2f (0.15)   GOOD: $%.2f (TAX_RATE)%n", priceA, priceB);

        // 3 — null vs Optional
        String  bad  = findProductBad(99);                          // may be null — NPE risk
        String  good = findProductGood(42).orElse("Not found");     // absence is explicit
        System.out.println("[3] Optional      BAD: " + bad + "   GOOD: " + good);

        // 4 — Long method vs extracted methods
        System.out.println("[4] Extract method");
        System.out.println("    BAD : " + processSaleBad("Widget", 50.0, 30));
        System.out.println("    GOOD: " + processSaleGood("Widget", 50.0, 30));

        // 5 — Defensive copy
        List<String> src = new ArrayList<>(List.of("Apple", "Banana"));
        CartBad  cartBad  = new CartBad(src);
        CartGood cartGood = new CartGood(src);
        src.add("Cherry");   // caller mutates after construction
        System.out.println("[5] Defensive copy");
        System.out.println("    BAD  (corrupted): " + cartBad.getItems());
        System.out.println("    GOOD (protected): " + cartGood.getItems());
    }

    // -----------------------------------------------------------------------
    // EXAMPLE 3 — null return vs Optional (helpers)
    // -----------------------------------------------------------------------

    /** BAD — returns {@code null} when the product is not found; callers may forget to check. */
    static String findProductBad(int id) {
        return id == 42 ? "Laptop" : null;
    }

    /**
     * GOOD — returns {@link Optional#empty()} when absent; the type system enforces handling.
     *
     * @param id product identifier
     * @return an {@link Optional} containing the product name, or empty if not found
     */
    static Optional<String> findProductGood(int id) {
        return id == 42 ? Optional.of("Laptop") : Optional.empty();
    }

    // -----------------------------------------------------------------------
    // UTILITY
    // -----------------------------------------------------------------------

    /**
     * Prints a centred module header to standard output.
     */
    private static void printHeader() {
        String line  = "=".repeat(60);
        String title = "MODULE 27 — BEST PRACTICES";
        int    pad   = Math.max(0, (line.length() - title.length()) / 2);
        System.out.println(line);
        System.out.println(" ".repeat(pad) + title);
        System.out.println(line);
    }
}
