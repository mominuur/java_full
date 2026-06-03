package module16_exceptions;

/**
 * Module 16 – Exception Handling in Java 21.
 *
 * <p>Demonstrates the full exception-handling toolkit:
 * <ul>
 *   <li>Basic {@code try-catch}</li>
 *   <li>Multiple {@code catch} blocks (multi-catch included)</li>
 *   <li>{@code finally} block guarantees</li>
 *   <li>{@code try-with-resources} and {@link AutoCloseable}</li>
 *   <li>Throwing a custom unchecked exception ({@link InsufficientFundsException16})</li>
 *   <li>Exception chaining (wrapping a cause)</li>
 *   <li>Re-throwing an exception after partial handling</li>
 * </ul>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Examples {

    // -------------------------------------------------------------------------
    // Entry point
    // -------------------------------------------------------------------------

    /**
     * Runs every demonstration in sequence.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {

        printHeader("1. Basic try-catch");
        basicTryCatch();

        printHeader("2. Multiple catch blocks");
        multipleCatch();

        printHeader("3. finally block");
        withFinally();

        printHeader("4. try-with-resources");
        tryWithResources();

        printHeader("5. Throwing a custom exception");
        throwCustomException();

        printHeader("6. Exception chaining");
        exceptionChaining();

        printHeader("7. Re-throwing");
        rethrowing();
    }

    // -------------------------------------------------------------------------
    // Utility
    // -------------------------------------------------------------------------

    /**
     * Prints a formatted section header to {@code stdout}.
     *
     * @param title the section title to display
     */
    public static void printHeader(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    // -------------------------------------------------------------------------
    // Demonstrations
    // -------------------------------------------------------------------------

    /**
     * Shows the simplest form of exception handling: a single {@code catch}
     * block that intercepts an {@link ArithmeticException} caused by
     * integer division by zero.
     */
    private static void basicTryCatch() {
        try {
            int result = 10 / 0;
            System.out.println("Result: " + result); // never reached
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }
    }

    /**
     * Demonstrates multiple {@code catch} blocks and a multi-catch clause.
     * Each branch handles a distinct exception type; the multi-catch
     * ({@code NumberFormatException | ArrayIndexOutOfBoundsException})
     * shows how to consolidate handlers with identical logic.
     */
    private static void multipleCatch() {
        String[] data = {"42", "hello", null};

        for (String item : data) {
            try {
                int value = Integer.parseInt(item);   // may throw NFE or NPE
                int[] arr = new int[value];
                System.out.println("Parsed: " + arr.length + " slots allocated");
            } catch (NullPointerException e) {
                System.out.println("Caught NullPointerException: item was null");
            } catch (NumberFormatException | NegativeArraySizeException e) {
                System.out.println("Caught " + e.getClass().getSimpleName()
                        + ": " + e.getMessage());
            }
        }
    }

    /**
     * Shows that a {@code finally} block always executes, whether or not an
     * exception is thrown, making it ideal for cleanup that must not be skipped.
     */
    private static void withFinally() {
        try {
            System.out.println("Inside try – about to throw");
            if (true) throw new IllegalStateException("deliberate error");
            System.out.println("This line is unreachable");
        } catch (IllegalStateException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("finally always runs – cleanup done");
        }
    }

    /**
     * Demonstrates {@code try-with-resources}: {@link Resource16} is opened
     * automatically and its {@link Resource16#close()} method is guaranteed
     * to be called when the block exits, even if an exception occurs.
     */
    private static void tryWithResources() {
        try (Resource16 r = new Resource16("FileHandle")) {
            System.out.println("Using resource: " + r.name);
            // close() is called automatically here
        }
    }

    /**
     * Throws a domain-specific unchecked exception ({@link InsufficientFundsException16})
     * and catches it to display a user-friendly message alongside the
     * structured data carried by the exception.
     */
    private static void throwCustomException() {
        try {
            withdraw(100.00, 30.00);
        } catch (InsufficientFundsException16 e) {
            System.out.println("Caught custom exception: " + e.getMessage());
            System.out.println("Shortfall: $" + e.amount);
        }
    }

    /**
     * Simulates a bank withdrawal, throwing {@link InsufficientFundsException16}
     * when the requested amount exceeds the available balance.
     *
     * @param balance   current account balance
     * @param requested amount the caller wants to withdraw
     * @throws InsufficientFundsException16 if {@code requested > balance}
     */
    private static void withdraw(double balance, double requested) {
        if (requested > balance) {
            throw new InsufficientFundsException16(requested - balance);
        }
        System.out.println("Withdrawal successful");
    }

    /**
     * Illustrates exception chaining: a low-level {@link NumberFormatException}
     * is caught and wrapped inside a higher-level {@link RuntimeException},
     * preserving the original cause for diagnostics.
     */
    private static void exceptionChaining() {
        try {
            try {
                int n = Integer.parseInt("not-a-number");
                System.out.println(n);
            } catch (NumberFormatException cause) {
                throw new RuntimeException("Failed to load configuration value", cause);
            }
        } catch (RuntimeException e) {
            System.out.println("High-level exception: " + e.getMessage());
            System.out.println("Root cause: " + e.getCause().getClass().getSimpleName()
                    + " – " + e.getCause().getMessage());
        }
    }

    /**
     * Shows re-throwing: the exception is caught for logging purposes and then
     * re-thrown so the caller can apply its own handling strategy.
     */
    private static void rethrowing() {
        try {
            processData(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Outer handler caught re-thrown exception: " + e.getMessage());
        }
    }

    /**
     * Processes a value, re-throwing any {@link IllegalArgumentException}
     * after logging it locally.
     *
     * @param value the value to process
     * @throws IllegalArgumentException if {@code value} is negative
     */
    private static void processData(int value) {
        try {
            if (value < 0) throw new IllegalArgumentException("Negative value: " + value);
            System.out.println("Processing: " + value);
        } catch (IllegalArgumentException e) {
            System.out.println("Inner handler – logging before re-throw: " + e.getMessage());
            throw e; // re-throw to outer caller
        }
    }
}

// =============================================================================
// Supporting classes
// =============================================================================

/**
 * A simple named resource that implements {@link AutoCloseable}, enabling its
 * use inside a {@code try-with-resources} statement.
 *
 * <p>Construction prints an "opened" message; {@link #close()} prints "closed".
 */
class Resource16 implements AutoCloseable {

    /** Human-readable identifier for this resource. */
    final String name;

    /**
     * Creates a new {@code Resource16} and announces that it has been opened.
     *
     * @param name a descriptive name for this resource
     */
    Resource16(String name) {
        this.name = name;
        System.out.println("Resource opened: " + name);
    }

    /**
     * Releases this resource and announces that it has been closed.
     * Called automatically at the end of a {@code try-with-resources} block.
     */
    @Override
    public void close() {
        System.out.println("Resource closed: " + name);
    }
}

/**
 * Unchecked exception thrown when a withdrawal cannot be fulfilled due to
 * insufficient account funds.
 *
 * <p>Extends {@link RuntimeException} so callers are not forced to declare or
 * catch it, keeping domain code uncluttered.
 */
class InsufficientFundsException16 extends RuntimeException {

    /** The shortfall – how much more money was needed than was available. */
    final double amount;

    /**
     * Constructs the exception with a descriptive message and the shortfall.
     *
     * @param amount the amount by which the balance was insufficient
     */
    InsufficientFundsException16(double amount) {
        super(String.format("Insufficient funds – shortfall: $%.2f", amount));
        this.amount = amount;
    }
}
