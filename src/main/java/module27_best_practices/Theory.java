package module27_best_practices;

/**
 * Module 27 - Java Best Practices: Theory Overview.
 *
 * <p>Covers six core pillars of professional Java development:
 * clean code, effective Java patterns, error handling, performance,
 * security, and code review discipline.</p>
 *
 * <p>Each section is self-contained and printed to standard output
 * for quick reference during study or team onboarding sessions.</p>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Theory {

    /** Visual separator used between printed sections. */
    private static final String SEPARATOR = "=".repeat(60);

    // ----------------------------------------------------------------
    // Entry point
    // ----------------------------------------------------------------

    /**
     * Runs all best-practice sections in sequence.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        printSection("1. Clean Code");
        explainCleanCode();

        printSection("2. Effective Java Patterns");
        explainEffectiveJava();

        printSection("3. Error Handling");
        explainErrorHandling();

        printSection("4. Performance");
        explainPerformance();

        printSection("5. Security");
        explainSecurity();

        printSection("6. Code Review");
        explainCodeReview();

        System.out.println(SEPARATOR);
        System.out.println("End of Module 27 - Best Practices");
        System.out.println(SEPARATOR);
    }

    // ----------------------------------------------------------------
    // Section printer
    // ----------------------------------------------------------------

    /**
     * Prints a formatted section header surrounded by separators.
     *
     * @param title the section title to display
     */
    private static void printSection(String title) {
        System.out.println("\n" + SEPARATOR);
        System.out.println("  " + title);
        System.out.println(SEPARATOR);
    }

    // ----------------------------------------------------------------
    // Best-practice sections
    // ----------------------------------------------------------------

    /**
     * Explains clean code principles.
     *
     * <ul>
     *   <li><b>Meaningful names</b> - variables, methods, and classes must
     *       reveal intent; avoid abbreviations and single-letter names
     *       outside loop counters.</li>
     *   <li><b>Small methods</b> - each method should do exactly one thing
     *       and fit on a single screen (ideally under 20 lines).</li>
     *   <li><b>No magic numbers</b> - replace raw literals with named
     *       constants so the code is self-documenting.</li>
     * </ul>
     */
    private static void explainCleanCode() {
        System.out.println("Meaningful Names:");
        System.out.println("  BAD : int d;          // elapsed time in days");
        System.out.println("  GOOD: int elapsedDays;");

        System.out.println("\nSmall Methods:");
        System.out.println("  - One method = one responsibility.");
        System.out.println("  - If you need a comment to explain a block, extract it.");

        System.out.println("\nNo Magic Numbers:");
        System.out.println("  BAD : if (status == 3) ...");
        System.out.println("  GOOD: private static final int STATUS_ACTIVE = 3;");
    }

    /**
     * Explains key patterns from <i>Effective Java</i> (Bloch).
     *
     * <ul>
     *   <li><b>Composition over inheritance</b> - prefer wrapping an object
     *       (decorator / delegation) rather than extending it, to avoid
     *       fragile base-class problems.</li>
     *   <li><b>Minimize mutability</b> - make fields {@code final} by default;
     *       return defensive copies of mutable objects; prefer records and
     *       value objects for data carriers.</li>
     * </ul>
     */
    private static void explainEffectiveJava() {
        System.out.println("Composition over Inheritance:");
        System.out.println("  - Inheritance breaks encapsulation (fragile base class).");
        System.out.println("  - Wrap the dependency; expose only what you need.");
        System.out.println("  - Use interfaces to define contracts, not base classes.");

        System.out.println("\nMinimize Mutability:");
        System.out.println("  - Declare fields final unless mutation is required.");
        System.out.println("  - Return Collections.unmodifiableList() from getters.");
        System.out.println("  - Java 16+ records are immutable by design - prefer them.");
    }

    /**
     * Explains robust error-handling strategies.
     *
     * <ul>
     *   <li><b>Fail fast</b> - validate inputs at the earliest possible point
     *       so bugs surface close to their origin.</li>
     *   <li><b>Specific exceptions</b> - throw the most descriptive exception
     *       type available; never throw raw {@link Exception} or
     *       {@link RuntimeException} when a specific subtype exists.</li>
     *   <li><b>Never swallow exceptions</b> - an empty {@code catch} block
     *       silently hides failures; always log or rethrow.</li>
     * </ul>
     */
    private static void explainErrorHandling() {
        System.out.println("Fail Fast:");
        System.out.println("  - Use Objects.requireNonNull() / precondition checks at method entry.");
        System.out.println("  - Crash loudly in dev; surface errors before they corrupt state.");

        System.out.println("\nSpecific Exceptions:");
        System.out.println("  BAD : throw new Exception(\"something went wrong\");");
        System.out.println("  GOOD: throw new IllegalArgumentException(\"userId must be positive\");");

        System.out.println("\nNever Swallow Exceptions:");
        System.out.println("  BAD : catch (IOException e) { }   // silent failure");
        System.out.println("  GOOD: catch (IOException e) { log.error(\"Read failed\", e); throw e; }");
    }

    /**
     * Explains performance best practices.
     *
     * <ul>
     *   <li><b>Measure first</b> - profile before optimising; premature
     *       optimisation wastes time and obscures intent.</li>
     *   <li><b>Common pitfalls</b> - string concatenation in loops
     *       ({@link StringBuilder}), unnecessary object creation, missing
     *       indexes on database queries, and blocking I/O on virtual threads.</li>
     * </ul>
     */
    private static void explainPerformance() {
        System.out.println("Measure First:");
        System.out.println("  - Use JMH for micro-benchmarks; VisualVM / async-profiler for apps.");
        System.out.println("  - Optimise the bottleneck, not the code you find easiest to change.");

        System.out.println("\nCommon Pitfalls:");
        System.out.println("  - String + in loops  -> use StringBuilder.");
        System.out.println("  - new ArrayList<>() inside hot loops -> pre-size or reuse.");
        System.out.println("  - N+1 query problem  -> use JOIN / batch fetch.");
        System.out.println("  - Blocking calls on virtual threads -> prefer non-blocking APIs.");
    }

    /**
     * Explains security best practices for Java applications.
     *
     * <ul>
     *   <li><b>Input validation</b> - validate and sanitise all external input
     *       (HTTP params, files, environment variables) before use.</li>
     *   <li><b>Never log passwords</b> - credentials, tokens, and PII must
     *       never appear in log files; use masking or structured secrets
     *       management (e.g., Vault, AWS Secrets Manager).</li>
     * </ul>
     */
    private static void explainSecurity() {
        System.out.println("Input Validation:");
        System.out.println("  - Reject unexpected characters early (allowlist, not blocklist).");
        System.out.println("  - Use parameterised queries - never concatenate SQL strings.");
        System.out.println("  - Validate file paths to prevent directory traversal attacks.");

        System.out.println("\nNever Log Passwords / Secrets:");
        System.out.println("  BAD : log.info(\"Login attempt user={} pass={}\", user, password);");
        System.out.println("  GOOD: log.info(\"Login attempt user={}\", user);");
        System.out.println("  - Store secrets in environment variables or a secrets manager.");
        System.out.println("  - Use BCrypt / Argon2 for password hashing - never plain MD5/SHA1.");
    }

    /**
     * Explains what to look for during a code review.
     *
     * <p>A good review checks correctness, readability, test coverage,
     * security implications, and adherence to team conventions - in that
     * order of priority.</p>
     */
    private static void explainCodeReview() {
        System.out.println("What to Look For:");
        System.out.println("  1. Correctness    - does the logic match the requirement?");
        System.out.println("  2. Edge cases     - null inputs, empty collections, overflow.");
        System.out.println("  3. Readability    - would a new team member understand this in 5 min?");
        System.out.println("  4. Test coverage  - are happy path AND failure paths tested?");
        System.out.println("  5. Security       - any injection, exposure, or auth bypass risk?");
        System.out.println("  6. Performance    - any obvious O(n^2) loops or missing indexes?");
        System.out.println("  7. Conventions    - naming, formatting, Javadoc on public API.");
        System.out.println("\n  Tone: review the code, not the person. Be specific and constructive.");
    }
}
