package module08_polymorphism;

/**
 * Module 08 - Polymorphism: Challenge
 *
 * Build a Payment processing system that exercises every polymorphism concept.
 *
 * TASKS:
 *   Task 1 - Create a Payment[] with all three subtypes and call processPayment()
 *   Task 2 - Write processAll(Payment[]) using pure polymorphism (no instanceof)
 *   Task 3 - Demonstrate upcasting and safe downcasting with instanceof guard
 *   Task 4 - Use pattern matching instanceof (Java 16+) for type-specific details
 *   Task 5 - Trigger a ClassCastException, then prevent it two ways
 *
 * Complete each TODO, then compare with ChallengeSolution at the bottom.
 */
public class Challenge {

    public static void main(String[] args) {
        printSection("MODULE 08 - POLYMORPHISM: CHALLENGE");

        runTask1();
        runTask2();
        runTask3();
        runTask4();
        runTask5();

        printSection("END OF MODULE 08 - CHALLENGE");
        System.out.println("  Compare your solution with ChallengeSolution at the bottom of this file.");
    }

    // -------------------------------------------------------------------------
    // TASK 1 - Dynamic dispatch through a Payment[]
    // -------------------------------------------------------------------------
    private static void runTask1() {
        printSection("TASK 1 - DYNAMIC DISPATCH");
        System.out.println("  Create a Payment[] holding one of each subtype.");
        System.out.println("  Call processPayment(amount) on each — observe dynamic dispatch.");
        System.out.println();

        // TODO 1a: Create a Payment[] with one CreditCard, one PayPal, one Bitcoin payment.
        //          Use any card number / email / walletId and amounts of your choice.
        Payment[] payments = null; // TODO: replace null with your array

        // TODO 1b: Loop over the array and call processPayment(amount) on each element.
        //          Use a fixed amount such as 100.00 for every payment.

        System.out.println("  (implement TODO 1a and 1b above)");
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // TASK 2 - processAll(Payment[]) — pure polymorphism, no instanceof
    // -------------------------------------------------------------------------
    private static void runTask2() {
        printSection("TASK 2 - processAll(Payment[])");
        System.out.println("  Implement processAll() below so it processes every payment");
        System.out.println("  without any instanceof or type-checking logic.");
        System.out.println();

        Payment[] payments = {
            new CreditCard(99.00,  "4111-1111-1111-1111"),
            new PayPal(45.50,      "alice@example.com"),
            new Bitcoin(0.003,     "1A2B3C4D5E6F7G8H9I0J"),
            new CreditCard(200.00, "5500-0000-0000-0004"),
            new PayPal(12.99,      "bob@example.com")
        };

        // TODO 2: Call processAll(payments) — implement the method below.
        // processAll(payments);

        System.out.println("  (uncomment the call above and implement processAll() below)");
        System.out.println();
    }

    /**
     * TODO: Implement this method.
     * Process every payment in the array using pure polymorphism.
     * No instanceof, no type-checking — just call processPayment() on each element.
     */
    private static void processAll(Payment[] payments) {
        // TODO: loop over payments and call processPayment() on each
    }

    // -------------------------------------------------------------------------
    // TASK 3 - Upcasting and safe downcasting
    // -------------------------------------------------------------------------
    private static void runTask3() {
        printSection("TASK 3 - UPCASTING AND SAFE DOWNCASTING");
        System.out.println("  Demonstrate implicit upcasting, then safe downcasting.");
        System.out.println();

        // TODO 3a: Create a CreditCard, then upcast it to a Payment reference.
        //          Print getAmount() through the Payment reference.

        // TODO 3b: Create a Payment[] with mixed types.
        //          Loop over it; for each element use instanceof to check the type,
        //          then downcast and call a subtype-specific method.

        System.out.println("  (implement TODO 3a and 3b above)");
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // TASK 4 - Pattern matching instanceof (Java 16+)
    // -------------------------------------------------------------------------
    private static void runTask4() {
        printSection("TASK 4 - PATTERN MATCHING instanceof");
        System.out.println("  Rewrite the instanceof checks from Task 3 using pattern matching.");
        System.out.println("  Syntax: if (p instanceof CreditCard c) { ... }");
        System.out.println();

        Payment[] payments = {
            new CreditCard(150.00, "4111-1111-1111-1111"),
            new PayPal(75.00,      "user@example.com"),
            new Bitcoin(0.01,      "1BvBMSEYstWetqTFn5Au4m4GFg7xJaNVN2")
        };

        // TODO 4: Loop over payments using pattern matching instanceof.
        //         For CreditCard: print the card number.
        //         For PayPal:     print the email.
        //         For Bitcoin:    print the walletId.

        System.out.println("  (implement TODO 4 above)");
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // TASK 5 - ClassCastException: cause and prevention
    // -------------------------------------------------------------------------
    private static void runTask5() {
        printSection("TASK 5 - ClassCastException: CAUSE AND PREVENTION");

        // TODO 5a: Create a PayPal payment stored as a Payment reference.
        //          Inside a try/catch, cast it to CreditCard — observe the exception.

        // TODO 5b: Prevent the exception using an instanceof guard.

        // TODO 5c: Prevent the exception using pattern matching instanceof.

        System.out.println("  (implement TODO 5a, 5b, and 5c above)");
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // UTILITY
    // -------------------------------------------------------------------------
    private static void printSection(String title) {
        String sep = "=".repeat(60);
        System.out.println();
        System.out.println(sep);
        int pad = Math.max(0, (sep.length() - title.length() - 2) / 2);
        System.out.println(" ".repeat(pad) + " " + title);
        System.out.println(sep);
    }
}

// =============================================================================
// PAYMENT HIERARCHY  (package-private)
// =============================================================================

abstract class Payment {
    private final double amount;

    Payment(double amount) { this.amount = amount; }

    public abstract void processPayment();

    public double getAmount() { return amount; }
}

// -----------------------------------------------------------------------------

class CreditCard extends Payment {
    private final String cardNumber;

    CreditCard(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    public String getCardNumber() { return cardNumber; }

    @Override
    public void processPayment() {
        // TODO: implement credit card processing logic
        System.out.printf("    [CreditCard] TODO — amount=%.2f card=%s%n", getAmount(), cardNumber);
    }
}

// -----------------------------------------------------------------------------

class PayPal extends Payment {
    private final String email;

    PayPal(double amount, String email) {
        super(amount);
        this.email = email;
    }

    public String getEmail() { return email; }

    @Override
    public void processPayment() {
        // TODO: implement PayPal processing logic
        System.out.printf("    [PayPal] TODO — amount=%.2f email=%s%n", getAmount(), email);
    }
}

// -----------------------------------------------------------------------------

class Bitcoin extends Payment {
    private final String walletId;

    Bitcoin(double amount, String walletId) {
        super(amount);
        this.walletId = walletId;
    }

    public String getWalletId() { return walletId; }

    @Override
    public void processPayment() {
        // TODO: implement Bitcoin processing logic
        System.out.printf("    [Bitcoin] TODO — amount=%.6f wallet=%s%n", getAmount(), walletId);
    }
}

/*
=============================================================================
CHALLENGE SOLUTION  (read only after attempting the tasks yourself)
=============================================================================

// TASK 1 -----------------------------------------------------------------------
private static void runTask1() {
    Payment[] payments = {
        new CreditCard(150.00, "4111-1111-1111-1111"),
        new PayPal(75.50,      "user@example.com"),
        new Bitcoin(0.005,     "1A2B3C4D5E6F7G8H9I0J")
    };
    for (Payment p : payments) {
        p.processPayment();   // dynamic dispatch — JVM picks the right override
    }
}

// TASK 2 -----------------------------------------------------------------------
private static void processAll(Payment[] payments) {
    for (Payment p : payments) {
        System.out.printf("  Processing %s — $%.3f%n",
                p.getClass().getSimpleName(), p.getAmount());
        p.processPayment();   // pure polymorphism — no instanceof needed
    }
}

// TASK 3 -----------------------------------------------------------------------
private static void runTask3() {
    // Upcasting — implicit, always safe
    CreditCard cc = new CreditCard(200.00, "4111-1111-1111-1111");
    Payment p = cc;                          // upcast: no cast syntax required
    System.out.println("amount via Payment ref: " + p.getAmount());

    // Safe downcasting — instanceof guard prevents ClassCastException
    Payment[] mixed = {
        new CreditCard(100.00, "4111-1111-1111-1111"),
        new PayPal(50.00,      "alice@example.com"),
        new Bitcoin(0.01,      "1A2B3C4D5E6F7G8H9I0J")
    };
    for (Payment pay : mixed) {
        if (pay instanceof CreditCard) {
            CreditCard c = (CreditCard) pay;
            System.out.println("CreditCard -> " + c.getCardNumber());
        } else if (pay instanceof PayPal) {
            PayPal pp = (PayPal) pay;
            System.out.println("PayPal     -> " + pp.getEmail());
        } else if (pay instanceof Bitcoin) {
            Bitcoin btc = (Bitcoin) pay;
            System.out.println("Bitcoin    -> " + btc.getWalletId());
        }
    }
}

// TASK 4 -----------------------------------------------------------------------
for (Payment p : payments) {
    if (p instanceof CreditCard c) {
        System.out.println("CreditCard -> " + c.getCardNumber());
    } else if (p instanceof PayPal pp) {
        System.out.println("PayPal     -> " + pp.getEmail());
    } else if (p instanceof Bitcoin btc) {
        System.out.println("Bitcoin    -> " + btc.getWalletId());
    }
}

// TASK 5 -----------------------------------------------------------------------
// 5a — cause
Payment p = new PayPal(50.00, "user@example.com");
try {
    CreditCard wrong = (CreditCard) p;   // PayPal cannot be cast to CreditCard
    wrong.processPayment();
} catch (ClassCastException e) {
    System.out.println("ClassCastException: " + e.getMessage());
}

// 5b — prevention via instanceof guard
if (p instanceof CreditCard) {
    CreditCard c = (CreditCard) p;
    c.processPayment();
} else {
    System.out.println("Not a CreditCard — cast skipped safely.");
}

// 5c — prevention via pattern matching
if (p instanceof CreditCard c) {
    c.processPayment();
} else {
    System.out.println("Pattern match failed — p is " + p.getClass().getSimpleName());
}

// processPayment() implementations (replace the TODO stubs above):

// CreditCard:
@Override
public void processPayment() {
    double fee   = getAmount() * 0.029 + 0.30;
    double total = getAmount() + fee;
    System.out.printf("    [CreditCard] Charging card %s%n", cardNumber);
    System.out.printf("    Amount: $%.2f | Fee: $%.2f | Total: $%.2f | APPROVED%n",
            getAmount(), fee, total);
}

// PayPal:
@Override
public void processPayment() {
    double fee   = getAmount() * 0.0349;
    double total = getAmount() + fee;
    System.out.printf("    [PayPal] Sending to %s%n", email);
    System.out.printf("    Amount: $%.2f | Fee: $%.2f | Total: $%.2f | COMPLETED%n",
            getAmount(), fee, total);
}

// Bitcoin:
@Override
public void processPayment() {
    double fee   = getAmount() * 0.005;
    double total = getAmount() + fee;
    System.out.printf("    [Bitcoin] Broadcasting to wallet %s%n", walletId);
    System.out.printf("    Amount: %.6f BTC | Miner fee: %.6f BTC | Total: %.6f BTC%n",
            getAmount(), fee, total);
    System.out.println("    Awaiting 6 confirmations...");
}

=============================================================================
END OF CHALLENGE SOLUTION
=============================================================================
*/
