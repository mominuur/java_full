package module16_exceptions;

/**
 * Module 16 — Exceptions: core theory reference.
 *
 * <p>Topics covered:
 * <ol>
 *   <li>{@link #explainHierarchy()}          — Throwable / Error / Exception / RuntimeException tree</li>
 *   <li>{@link #explainCheckedVsUnchecked()}  — compile-time enforcement rules</li>
 *   <li>{@link #explainTryCatchFinally()}     — execution order; finally always runs</li>
 *   <li>{@link #explainTryWithResources()}    — AutoCloseable, suppressed exceptions</li>
 *   <li>{@link #explainThrowThrows()}         — signalling vs. declaring exceptions</li>
 *   <li>{@link #explainCustomExceptions()}    — extend Exception or RuntimeException</li>
 *   <li>{@link #explainMultiCatchChaining()}  — pipe syntax {@code |}, getCause()</li>
 * </ol>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Theory {

    /** Horizontal rule printed between every section. */
    private static final String SEPARATOR = "=".repeat(60);

    /**
     * Entry point — runs all seven theory sections in order.
     *
     * @param args command-line arguments (ignored)
     */
    public static void main(String[] args) {
        explainHierarchy();
        explainCheckedVsUnchecked();
        explainTryCatchFinally();
        explainTryWithResources();
        explainThrowThrows();
        explainCustomExceptions();
        explainMultiCatchChaining();
    }

    /**
     * Prints a titled section header followed by body text.
     *
     * @param title section title displayed between separators
     * @param body  multi-line content for the section
     */
    private static void printSection(String title, String body) {
        System.out.println(SEPARATOR);
        System.out.println("  " + title);
        System.out.println(SEPARATOR);
        System.out.println(body);
    }

    /**
     * Explains the Java exception hierarchy rooted at {@link Throwable}.
     *
     * <pre>
     * Throwable
     * ├── Error              (JVM-level — do NOT catch)
     * │   ├── OutOfMemoryError
     * │   └── StackOverflowError
     * └── Exception          (application-level)
     *     ├── IOException    (checked)
     *     └── RuntimeException (unchecked)
     *         ├── NullPointerException
     *         └── IllegalArgumentException
     * </pre>
     *
     * <p>Rule: catch the most specific type first; never catch {@link Throwable}
     * or {@link Error} in normal application code.
     */
    private static void explainHierarchy() {
        printSection("1. EXCEPTION HIERARCHY — Throwable / Error / Exception / RuntimeException",
            "Throwable  — root; fields: message, cause, stack trace\n" +
            "  Error      — serious JVM failures; do NOT catch\n" +
            "               e.g. OutOfMemoryError, StackOverflowError\n" +
            "  Exception  — recoverable application problems\n" +
            "    Checked subclasses : IOException, SQLException\n" +
            "    RuntimeException   — programming bugs; unchecked\n" +
            "      e.g. NullPointerException, IllegalArgumentException\n\n" +
            "Key methods: getMessage(), getCause(), printStackTrace(), getStackTrace()");
    }

    /**
     * Contrasts checked and unchecked exceptions.
     *
     * <ul>
     *   <li><b>Checked</b> — subclasses of {@link Exception} that are <em>not</em>
     *       {@link RuntimeException}; the compiler requires a {@code catch} or
     *       {@code throws} declaration.</li>
     *   <li><b>Unchecked</b> — subclasses of {@link RuntimeException} (and
     *       {@link Error}); no declaration required; represent bugs or
     *       unrecoverable states.</li>
     * </ul>
     */
    private static void explainCheckedVsUnchecked() {
        printSection("2. CHECKED VS. UNCHECKED EXCEPTIONS",
            "CHECKED  — compiler enforces catch-or-declare\n" +
            "  Subclass of Exception but NOT RuntimeException\n" +
            "  Use when the caller can reasonably recover\n" +
            "  e.g. IOException, SQLException, ParseException\n\n" +
            "UNCHECKED — no compile-time enforcement\n" +
            "  Subclass of RuntimeException (or Error)\n" +
            "  Use for invalid arguments, broken invariants, bugs\n" +
            "  e.g. NullPointerException, ArrayIndexOutOfBoundsException\n\n" +
            "Note: avoid checked exceptions in lambdas — they cannot propagate checked types.");
    }

    /**
     * Demonstrates try-catch-finally execution order.
     *
     * <p>The {@code finally} block <em>always</em> executes — whether an exception
     * is thrown, caught, or a {@code return} statement is reached inside
     * {@code try} or {@code catch}. Only {@code System.exit()} or a JVM crash
     * can prevent {@code finally} from running.
     *
     * <p>A {@code return} inside {@code finally} overrides any {@code return}
     * inside {@code try} or {@code catch}.
     */
    private static void explainTryCatchFinally() {
        printSection("3. TRY-CATCH-FINALLY — execution order; finally always runs",
            "Order: try -> (matching catch) -> finally\n\n" +
            "  try {\n" +
            "      riskyOperation();\n" +
            "  } catch (IOException e) {\n" +
            "      System.err.println(e.getMessage());\n" +
            "  } catch (Exception e) {\n" +
            "      System.err.println(\"Unexpected: \" + e.getMessage());\n" +
            "  } finally {\n" +
            "      cleanup();  // ALWAYS runs\n" +
            "  }\n\n" +
            "Edge cases:\n" +
            "  - finally runs even when catch re-throws.\n" +
            "  - return inside finally overrides return in try/catch.\n" +
            "  - Catch blocks are checked top-to-bottom: specific before general.");
    }

    /**
     * Explains try-with-resources (Java 7+) and the {@link AutoCloseable} contract.
     *
     * <p>Resources declared in the {@code try} header have {@link AutoCloseable#close()}
     * called automatically when the block exits — normally or via exception.
     * Multiple resources are closed in <em>reverse</em> declaration order.
     * If both the body and {@code close()} throw, the {@code close()} exception
     * is suppressed and retrievable via {@link Throwable#getSuppressed()}.
     */
    private static void explainTryWithResources() {
        printSection("4. TRY-WITH-RESOURCES — AutoCloseable; Java 7+",
            "  try (Connection c = getConn(); Statement s = c.createStatement()) {\n" +
            "      s.execute(sql);\n" +
            "  }  // s.close() first, then c.close() — reverse order\n\n" +
            "Requirements: resource type must implement java.lang.AutoCloseable\n" +
            "Suppressed exceptions: if body AND close() throw, close()'s exception\n" +
            "  is suppressed -> retrieve with e.getSuppressed()\n\n" +
            "Java 9+: effectively-final variable allowed in header:\n" +
            "  Connection c = getConn();\n" +
            "  try (c) { ... }");
    }

    /**
     * Distinguishes {@code throw} from {@code throws}.
     *
     * <ul>
     *   <li>{@code throw}  — statement inside a method body that signals an exception.</li>
     *   <li>{@code throws} — clause in a method signature that declares checked exceptions
     *       the caller must handle or propagate.</li>
     * </ul>
     *
     * <p>Exception chaining (wrapping) preserves the original cause so that
     * {@link Throwable#getCause()} can retrieve it.
     */
    private static void explainThrowThrows() {
        printSection("5. THROW AND THROWS — signalling and declaring exceptions",
            "throw  — signals an exception at runtime:\n" +
            "  throw new IllegalArgumentException(\"value must be positive\");\n\n" +
            "throws — declares checked exceptions in a method signature:\n" +
            "  public void readFile(String path) throws IOException { ... }\n\n" +
            "Re-throw:  catch (IOException e) { log(e); throw e; }\n\n" +
            "Wrap (chaining — preserves cause):\n" +
            "  catch (SQLException e) {\n" +
            "      throw new DataAccessException(\"query failed\", e);\n" +
            "  }");
    }

    /**
     * Shows how to create custom exception classes.
     *
     * <ul>
     *   <li>Extend {@link Exception} for <em>checked</em> custom exceptions.</li>
     *   <li>Extend {@link RuntimeException} for <em>unchecked</em> custom exceptions.</li>
     * </ul>
     *
     * <p>Always provide at minimum a {@code (String message)} constructor and a
     * {@code (String message, Throwable cause)} constructor to support chaining.
     * Add domain-specific fields (e.g., {@code errorCode}, {@code fieldName}) as needed.
     */
    private static void explainCustomExceptions() {
        printSection("6. CUSTOM EXCEPTIONS — extend Exception or RuntimeException",
            "Checked:\n" +
            "  public class InsufficientFundsException extends Exception {\n" +
            "      private final double amount;\n" +
            "      public InsufficientFundsException(double amount) {\n" +
            "          super(\"Insufficient funds: need \" + amount);\n" +
            "          this.amount = amount;\n" +
            "      }\n" +
            "      public double getAmount() { return amount; }\n" +
            "  }\n\n" +
            "Unchecked:\n" +
            "  public class ValidationException extends RuntimeException {\n" +
            "      public ValidationException(String msg) { super(msg); }\n" +
            "      public ValidationException(String msg, Throwable cause) { super(msg, cause); }\n" +
            "  }\n\n" +
            "Best practices: call super(msg, cause); add domain fields; end name with 'Exception'.");
    }

    /**
     * Covers multi-catch syntax and exception chaining.
     *
     * <p><b>Multi-catch</b> (Java 7+): the pipe ({@code |}) operator lets a single
     * {@code catch} block handle multiple unrelated exception types. The caught
     * variable is implicitly {@code final} inside the block.
     *
     * <p><b>Chaining</b>: pass the original exception as the {@code cause} argument
     * to the wrapping constructor. Walk the chain with {@link Throwable#getCause()}.
     * Catch blocks must be ordered from most specific to most general.
     */
    private static void explainMultiCatchChaining() {
        printSection("7. MULTI-CATCH AND CHAINING — pipe syntax |, getCause()",
            "Multi-catch (Java 7+):\n" +
            "  catch (IOException | SQLException e) { log(e); }  // e is effectively final\n" +
            "  Rule: types must be unrelated (no subtype of another in the same list)\n\n" +
            "Exception chaining:\n" +
            "  throw new ServiceException(\"failed\", originalException);  // via constructor\n" +
            "  wrapper.initCause(original);                               // via initCause\n\n" +
            "Walk the chain:\n" +
            "  Throwable root = e;\n" +
            "  while (root.getCause() != null) root = root.getCause();\n\n" +
            "Ordered catch blocks (specific -> general):\n" +
            "  catch (FileNotFoundException e) { ... }  // most specific\n" +
            "  catch (IOException e)           { ... }\n" +
            "  catch (Exception e)             { ... }  // most general — last");
    }
}
