package module16_exceptions;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.OptionalInt;

/**
 * Module 16 — Exceptions: Challenge.
 *
 * <p>Five hands-on tasks that cover the full exception toolkit in Java 21:
 * safe parsing with {@link OptionalInt}, custom unchecked exceptions, checked
 * I/O exceptions with try-with-resources, retry logic, and a three-level
 * exception hierarchy.
 *
 * <h2>Tasks</h2>
 * <ol>
 *   <li>{@link #safeParseInt(String)} — return {@link OptionalInt} instead of throwing.</li>
 *   <li>{@link #validateAge(int)} — throw {@link ValidationException16} for out-of-range ages.</li>
 *   <li>{@link #readFirstLine(String)} — read a file's first line with try-with-resources.</li>
 *   <li>{@link #retryOperation(Runnable, int)} — retry a {@link Runnable} on failure.</li>
 *   <li>{@link #demonstrateHierarchy()} — throw {@link ConnectionException16}, catch as
 *       {@link DatabaseException16} and {@link AppException16}.</li>
 * </ol>
 *
 * <h2>Exception hierarchy</h2>
 * <pre>
 * RuntimeException
 *   AppException16
 *     DatabaseException16
 *       ConnectionException16
 *   ValidationException16
 * </pre>
 *
 * @author  LearningApp — Module 16
 * @version 1.0
 * @since   2026-04-10
 */
public class Challenge {

    private static final String SEP = "=".repeat(60);

    /** Runs all five challenge tasks in sequence. */
    public static void main(String[] args) {
        section("MODULE 16 — EXCEPTIONS: CHALLENGE");

        // ── Task 1: safeParseInt ─────────────────────────────────────────────
        section("TASK 1 — safeParseInt(String): return OptionalInt");
        System.out.println("  safeParseInt(\"42\")  -> " + safeParseInt("42"));
        System.out.println("  safeParseInt(\"abc\") -> " + safeParseInt("abc"));
        System.out.println("  safeParseInt(null)  -> " + safeParseInt(null));

        // ── Task 2: validateAge ──────────────────────────────────────────────
        section("TASK 2 — validateAge(int) throws ValidationException16");
        try {
            validateAge(25);
            System.out.println("  Age 25 is valid");
        } catch (ValidationException16 e) {
            System.out.println("  Caught: " + e.getMessage());
        }
        try {
            validateAge(-1);
        } catch (ValidationException16 e) {
            System.out.println("  Caught: Field '" + e.getFieldName() + "' is invalid: " + e.getReason());
        }
        try {
            validateAge(151);
        } catch (ValidationException16 e) {
            System.out.println("  Caught: Field '" + e.getFieldName() + "' is invalid: " + e.getReason());
        }

        // ── Task 3: readFirstLine ────────────────────────────────────────────
        section("TASK 3 — readFirstLine(String path) throws IOException");
        try {
            String line = readFirstLine("nonexistent_file.txt");
            System.out.println("  First line: " + line);
        } catch (IOException e) {
            System.out.println("  IOException caught: " + e.getClass().getSimpleName());
        }

        // ── Task 4: retryOperation ───────────────────────────────────────────
        section("TASK 4 — retryOperation(Runnable, int maxAttempts)");
        final int[] attempts = {0};
        retryOperation(() -> {
            attempts[0]++;
            System.out.println("  Attempt " + attempts[0]);
            if (attempts[0] < 4) throw new RuntimeException("not ready yet");
        }, 5);
        System.out.println("  Succeeded after " + attempts[0] + " attempt(s)");

        // ── Task 5: demonstrateHierarchy ─────────────────────────────────────
        section("TASK 5 — AppException16 -> DatabaseException16 -> ConnectionException16");
        demonstrateHierarchy();

        section("END OF MODULE 16 — CHALLENGE");
        System.out.println("  Scroll to the bottom to read ChallengeSolution.");
    }

    // -------------------------------------------------------------------------
    // Task 1 — safeParseInt
    // -------------------------------------------------------------------------

    /**
     * Parses {@code s} as a decimal integer without throwing.
     *
     * <p>Returns {@link OptionalInt#empty()} when:
     * <ul>
     *   <li>{@code s} is {@code null}</li>
     *   <li>{@code s} is blank after trimming</li>
     *   <li>{@code s} is not a valid integer literal</li>
     * </ul>
     *
     * <p>Internally wraps {@link Integer#parseInt(String)} in a try-catch,
     * catching {@link NumberFormatException} and returning empty in the error case.
     *
     * @param s the string to parse; may be {@code null}
     * @return an {@link OptionalInt} containing the parsed value, or empty on failure
     */
    static OptionalInt safeParseInt(String s) {
        if (s == null) return OptionalInt.empty();
        try {
            return OptionalInt.of(Integer.parseInt(s.trim()));
        } catch (NumberFormatException e) {
            return OptionalInt.empty();
        }
    }

    // -------------------------------------------------------------------------
    // Task 2 — validateAge
    // -------------------------------------------------------------------------

    /**
     * Validates that {@code age} falls within the accepted human range [0, 150].
     *
     * <p>Throws a {@link ValidationException16} with field name {@code "age"} when
     * the value is negative or greater than 150. Does nothing for valid values.
     *
     * @param age the age value to validate
     * @throws ValidationException16 if {@code age} is less than 0 or greater than 150
     */
    static void validateAge(int age) throws ValidationException16 {
        if (age < 0) {
            throw new ValidationException16("age", "must be >= 0, got " + age);
        }
        if (age > 150) {
            throw new ValidationException16("age", "must be <= 150, got " + age);
        }
    }

    // -------------------------------------------------------------------------
    // Task 3 — readFirstLine
    // -------------------------------------------------------------------------

    /**
     * Opens the file at {@code path} and returns its first line.
     *
     * <p>Uses try-with-resources to guarantee the {@link BufferedReader} is closed
     * regardless of whether an exception occurs. Returns {@code null} if the file
     * exists but is empty.
     *
     * @param path the file-system path to read
     * @return the first line of the file, or {@code null} if the file is empty
     * @throws IOException if the file cannot be opened or read (e.g. not found,
     *                     permission denied)
     */
    static String readFirstLine(String path) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            return br.readLine();
        }
    }

    // -------------------------------------------------------------------------
    // Task 4 — retryOperation
    // -------------------------------------------------------------------------

    /**
     * Executes {@code op} up to {@code maxAttempts} times, retrying on every
     * {@link RuntimeException}. Returns normally on the first successful run.
     * If every attempt fails, the last caught exception is re-thrown unchanged.
     *
     * <p>Algorithm:
     * <ol>
     *   <li>Loop {@code maxAttempts} times.</li>
     *   <li>Call {@code op.run()}; if it returns normally, exit immediately.</li>
     *   <li>On {@link RuntimeException}, save it and continue to the next iteration.</li>
     *   <li>After the loop, re-throw the last saved exception.</li>
     * </ol>
     *
     * @param op          the operation to execute; must not be {@code null}
     * @param maxAttempts maximum number of attempts; must be &ge; 1
     * @throws RuntimeException     if every attempt fails (the last exception is propagated)
     * @throws IllegalArgumentException if {@code maxAttempts} is less than 1
     */
    static void retryOperation(Runnable op, int maxAttempts) {
        if (maxAttempts < 1) throw new IllegalArgumentException("maxAttempts must be >= 1");
        RuntimeException last = null;
        for (int i = 0; i < maxAttempts; i++) {
            try {
                op.run();
                return; // success — stop retrying
            } catch (RuntimeException e) {
                last = e;
            }
        }
        throw last;
    }

    // -------------------------------------------------------------------------
    // Task 5 — demonstrateHierarchy
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the three-level exception hierarchy by throwing a
     * {@link ConnectionException16} and catching it at two different levels.
     *
     * <p>Inner block: throws {@link ConnectionException16}, caught as
     * {@link DatabaseException16} — prints {@code instanceof} results for all
     * three hierarchy types.
     *
     * <p>Outer block: the same exception is re-thrown and caught as
     * {@link AppException16} — confirms the root-level catch also works.
     *
     * <p>Expected output:
     * <pre>
     *   Caught as DatabaseException16 : connection refused
     *   Is AppException16             : true
     *   Is DatabaseException16        : true
     *   Is ConnectionException16      : true
     *   Caught as AppException16      : connection refused
     * </pre>
     */
    static void demonstrateHierarchy() {
        try {
            try {
                throw new ConnectionException16("connection refused");
            } catch (DatabaseException16 e) {
                System.out.println("  Caught as DatabaseException16 : " + e.getMessage());
                System.out.println("  Is AppException16             : " + (e instanceof AppException16));
                System.out.println("  Is DatabaseException16        : " + (e instanceof DatabaseException16));
                System.out.println("  Is ConnectionException16      : " + (e instanceof ConnectionException16));
                throw e; // re-throw to outer catch
            }
        } catch (AppException16 e) {
            System.out.println("  Caught as AppException16      : " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // Utility
    // -------------------------------------------------------------------------

    private static void section(String title) {
        System.out.println("\n" + SEP + "\n  " + title + "\n" + SEP);
    }
}

// =============================================================================
// CUSTOM EXCEPTION TYPES
// =============================================================================

/**
 * Unchecked exception thrown when a named field fails a validation rule.
 *
 * <p>Carries two pieces of structured information beyond the standard message:
 * <ul>
 *   <li>{@link #getFieldName()} — the name of the field that failed</li>
 *   <li>{@link #getReason()} — a human-readable description of the failure</li>
 * </ul>
 *
 * <p>The {@link #getMessage()} inherited from {@link RuntimeException} returns
 * {@code "<fieldName>: <reason>"} so it is useful in logs without extra formatting.
 *
 * @see Challenge#validateAge(int)
 */
class ValidationException16 extends RuntimeException {

    /** The name of the field that failed validation. */
    private final String fieldName;

    /** Human-readable description of why the field is invalid. */
    private final String reason;

    /**
     * Constructs a new {@code ValidationException16}.
     *
     * <p>The detail message is set to {@code fieldName + ": " + reason} so that
     * {@link #getMessage()} is immediately useful without calling the accessors.
     *
     * @param fieldName the name of the field that failed validation; must not be {@code null}
     * @param reason    a human-readable description of the validation failure; must not be {@code null}
     */
    ValidationException16(String fieldName, String reason) {
        super(fieldName + ": " + reason);
        this.fieldName = fieldName;
        this.reason    = reason;
    }

    /**
     * Returns the name of the field that failed validation.
     *
     * @return the field name; never {@code null}
     */
    String getFieldName() { return fieldName; }

    /**
     * Returns the reason the field failed validation.
     *
     * @return the validation failure reason; never {@code null}
     */
    String getReason() { return reason; }
}

/**
 * Root of the application-specific exception hierarchy.
 *
 * <p>All application-level runtime failures should extend this class so that
 * callers can catch the entire family with a single {@code catch (AppException16 e)}
 * clause when fine-grained handling is not required.
 *
 * @see DatabaseException16
 * @see ConnectionException16
 */
class AppException16 extends RuntimeException {

    /**
     * Constructs an {@code AppException16} with the given detail message.
     *
     * @param message a human-readable description of the error
     */
    AppException16(String message) { super(message); }

    /**
     * Constructs an {@code AppException16} with a detail message and a cause.
     *
     * @param message a human-readable description of the error
     * @param cause   the underlying exception that triggered this one; may be {@code null}
     */
    AppException16(String message, Throwable cause) { super(message, cause); }
}

/**
 * Represents a failure at the database layer; extends {@link AppException16}.
 *
 * <p>Use this (or a subclass) for any error that originates inside the data
 * access tier — query failures, constraint violations, connection problems, etc.
 *
 * @see ConnectionException16
 */
class DatabaseException16 extends AppException16 {

    /**
     * Constructs a {@code DatabaseException16} with the given detail message.
     *
     * @param message a human-readable description of the database error
     */
    DatabaseException16(String message) { super(message); }

    /**
     * Constructs a {@code DatabaseException16} with a detail message and a cause.
     *
     * @param message a human-readable description of the database error
     * @param cause   the underlying exception; may be {@code null}
     */
    DatabaseException16(String message, Throwable cause) { super(message, cause); }
}

/**
 * Represents a network-level connection failure when reaching the database;
 * extends {@link DatabaseException16}.
 *
 * <p>Thrown when the application cannot establish or maintain a socket connection
 * to the database server (e.g. host unreachable, connection refused, timeout).
 */
class ConnectionException16 extends DatabaseException16 {

    /**
     * Constructs a {@code ConnectionException16} with the given detail message.
     *
     * @param message a human-readable description of the connection error
     */
    ConnectionException16(String message) { super(message); }

    /**
     * Constructs a {@code ConnectionException16} with a detail message and a cause.
     *
     * @param message a human-readable description of the connection error
     * @param cause   the underlying low-level exception (e.g. {@link java.net.ConnectException});
     *                may be {@code null}
     */
    ConnectionException16(String message, Throwable cause) { super(message, cause); }
}

/*
 * =============================================================================
 * ChallengeSolution — read ONLY after attempting all tasks yourself
 * =============================================================================
 *
 * // ── Task 1 — safeParseInt ────────────────────────────────────────────────
 * static OptionalInt safeParseInt(String s) {
 *     if (s == null) return OptionalInt.empty();
 *     try {
 *         return OptionalInt.of(Integer.parseInt(s.trim()));
 *     } catch (NumberFormatException e) {
 *         return OptionalInt.empty();
 *     }
 * }
 *
 * // ── Task 2 — validateAge ─────────────────────────────────────────────────
 * static void validateAge(int age) throws ValidationException16 {
 *     if (age < 0)   throw new ValidationException16("age", "must be >= 0, got " + age);
 *     if (age > 150) throw new ValidationException16("age", "must be <= 150, got " + age);
 * }
 *
 * // ── Task 3 — readFirstLine ───────────────────────────────────────────────
 * static String readFirstLine(String path) throws IOException {
 *     try (BufferedReader br = new BufferedReader(new FileReader(path))) {
 *         return br.readLine();
 *     }
 * }
 *
 * // ── Task 4 — retryOperation ──────────────────────────────────────────────
 * static void retryOperation(Runnable op, int maxAttempts) {
 *     RuntimeException last = null;
 *     for (int i = 0; i < maxAttempts; i++) {
 *         try {
 *             op.run();
 *             return;  // success — stop retrying
 *         } catch (RuntimeException e) {
 *             last = e;
 *         }
 *     }
 *     throw last;
 * }
 *
 * // ── Task 5 — demonstrateHierarchy ────────────────────────────────────────
 * static void demonstrateHierarchy() {
 *     try {
 *         try {
 *             throw new ConnectionException16("connection refused");
 *         } catch (DatabaseException16 e) {
 *             System.out.println("  Caught as DatabaseException16 : " + e.getMessage());
 *             System.out.println("  Is AppException16             : " + (e instanceof AppException16));
 *             System.out.println("  Is DatabaseException16        : " + (e instanceof DatabaseException16));
 *             System.out.println("  Is ConnectionException16      : " + (e instanceof ConnectionException16));
 *             throw e;
 *         }
 *     } catch (AppException16 e) {
 *         System.out.println("  Caught as AppException16      : " + e.getMessage());
 *     }
 * }
 *
 * // ── Exception types ───────────────────────────────────────────────────────
 * class ValidationException16 extends RuntimeException {
 *     private final String fieldName;
 *     private final String reason;
 *     ValidationException16(String fieldName, String reason) {
 *         super(fieldName + ": " + reason);
 *         this.fieldName = fieldName;
 *         this.reason    = reason;
 *     }
 *     String getFieldName() { return fieldName; }
 *     String getReason()    { return reason; }
 * }
 *
 * class AppException16 extends RuntimeException {
 *     AppException16(String message)                  { super(message); }
 *     AppException16(String message, Throwable cause) { super(message, cause); }
 * }
 *
 * class DatabaseException16 extends AppException16 {
 *     DatabaseException16(String message)                  { super(message); }
 *     DatabaseException16(String message, Throwable cause) { super(message, cause); }
 * }
 *
 * class ConnectionException16 extends DatabaseException16 {
 *     ConnectionException16(String message)                  { super(message); }
 *     ConnectionException16(String message, Throwable cause) { super(message, cause); }
 * }
 * =============================================================================
 */
