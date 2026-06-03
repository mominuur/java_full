/**
 * <h1>Module 10 — Encapsulation and Design: Challenge</h1>
 *
 * <p>Five hands-on tasks. Replace every {@code TODO} with working code,
 * then run {@code main} to verify your output against the expected results.</p>
 *
 * <h2>Tasks</h2>
 * <ol>
 *   <li>{@link Money10} — implement {@code add()} and {@code multiply()}.</li>
 *   <li>{@link Employee10} — complete the compact constructor validation.</li>
 *   <li>{@link HttpRequest10.Builder} — implement {@code url()}, {@code method()},
 *       {@code body()}, and {@code build()}.</li>
 *   <li>{@link DefensiveStack} — implement {@code push()} and {@code pop()}.</li>
 *   <li>SOLID review — identify the violation in {@code GodService}.</li>
 * </ol>
 *
 * @author  LearningApp — Module 10
 * @version 1.0
 * @since   Java 21
 */
package module10_encapsulation_design;

import java.util.Objects;

/** Hands-on challenge for Module 10 — Encapsulation and Design. */
public class Challenge {

    private static final String SEP = "=".repeat(60);

    /** Runs all five challenge tasks in sequence. */
    public static void main(String[] args) {
        section("MODULE 10 — ENCAPSULATION AND DESIGN: CHALLENGE");

        // ── Task 1: Money10 ──────────────────────────────────────────────────
        section("TASK 1 — Money10: implement add() and multiply()");
        // Expected: price=USD 10.00  tax=USD 0.80  total=USD 10.80  tripled=USD 30.00
        //           currency mismatch -> IllegalArgumentException
        Money10 price = new Money10("USD", 10.00);
        Money10 tax   = new Money10("USD",  0.80);
        System.out.println("  price  = " + price);
        System.out.println("  tax    = " + tax);
        // TODO 1a — print price.add(tax) as "total"
        // TODO 1b — print price.multiply(3) as "tripled"
        // TODO 1c — try price.add(new Money10("EUR",1.0)) and print the caught message

        // ── Task 2: Employee10 ───────────────────────────────────────────────
        section("TASK 2 — Employee10 record: complete compact constructor");
        // Expected: alice=Employee10[name=Alice, dept=Engineering, salary=85000.0]
        //           blank name/dept -> IllegalArgumentException; salary<=0 -> IllegalArgumentException
        Employee10 alice = new Employee10("  Alice  ", "Engineering", 85000.0);
        System.out.println("  alice  = " + alice);
        // TODO 2a — try new Employee10("","Eng",1) and print the caught message
        // TODO 2b — try new Employee10("Bob","  ",1) and print the caught message
        // TODO 2c — try new Employee10("Bob","Eng",-1) and print the caught message

        // ── Task 3: HttpRequest10.Builder ────────────────────────────────────
        section("TASK 3 — HttpRequest10.Builder: implement url/method/body/build");
        // Expected: GET  -> HttpRequest10[method=GET, url=https://api.example.com/users, body=]
        //           POST -> HttpRequest10[method=POST, url=https://api.example.com/users, body={"name":"Alice"}]
        //           no url -> IllegalStateException: url must be set before build()
        // TODO 3a — build a GET request and print it
        // TODO 3b — build a POST request with body and print it
        // TODO 3c — try new HttpRequest10.Builder("","GET").build() and print the caught message

        // ── Task 4: DefensiveStack ───────────────────────────────────────────
        section("TASK 4 — DefensiveStack: implement push() and pop()");
        // Expected: size=3  pop=C  pop=B  size=1
        //           push(null)->IllegalArgumentException  pop empty->IllegalStateException
        DefensiveStack<String> stack = new DefensiveStack<>(5);
        // TODO 4a — push "A","B","C" and print size()
        // TODO 4b — pop twice, print each value, then print size()
        // TODO 4c — try stack.push(null) and print the caught message
        // TODO 4d — drain stack, then try stack.pop() and print the caught message

        // ── Task 5: SOLID Design Review ──────────────────────────────────────
        section("TASK 5 — SOLID Design Review: GodService");
        System.out.println("  Read GodService below. It violates at least TWO SOLID principles.");
        // TODO 5 — fill in your analysis here:
        //   Violation 1 — S (Single Responsibility): YOUR ANSWER
        //   Violation 2 — D (Dependency Inversion):  YOUR ANSWER

        section("END OF MODULE 10 — CHALLENGE");
        System.out.println("  Scroll to the bottom to read ChallengeSolution.");
    }

    private static void section(String title) {
        System.out.println("\n" + SEP + "\n  " + title + "\n" + SEP);
    }
}

// =============================================================================
// SKELETON TYPES — complete the TODOs inside each class / record
// =============================================================================

/**
 * Immutable monetary value pairing a currency code with an amount.
 *
 * <p>Both {@link #add} and {@link #multiply} must return a <em>new</em>
 * {@code Money10} instance; the receiver must remain unchanged.</p>
 */
final class Money10 {

    private final String currency;
    private final double amount;

    /** @throws IllegalArgumentException if {@code amount} is negative */
    Money10(String currency, double amount) {
        this.currency = Objects.requireNonNull(currency, "currency must not be null");
        if (amount < 0) throw new IllegalArgumentException("amount must be >= 0, got: " + amount);
        this.amount = amount;
    }

    /**
     * Returns a new {@code Money10} = this + other (same currency).
     * @throws IllegalArgumentException if {@code other} is null or currencies differ
     * TODO 1a: requireNonNull, check currency match, return new Money10(currency, amount+other.amount)
     */
    Money10 add(Money10 other) {
        throw new UnsupportedOperationException("TODO 1a: implement add()");
    }

    /**
     * Returns a new {@code Money10} = this * factor.
     * @throws IllegalArgumentException if {@code factor} is not positive
     * TODO 1b: validate factor > 0, return new Money10(currency, amount * factor)
     */
    Money10 multiply(double factor) {
        throw new UnsupportedOperationException("TODO 1b: implement multiply()");
    }

    @Override public String toString() { return currency + " " + String.format("%.2f", amount); }
}

/**
 * Immutable employee snapshot validated at construction time.
 *
 * <p>The compact constructor must strip whitespace from {@code name} and
 * {@code dept}, reject blank values, and reject non-positive {@code salary}.</p>
 *
 * TODO 2: complete the compact constructor body.
 */
record Employee10(String name, String dept, double salary) {
    Employee10 {
        // TODO 2: name = name.strip(); dept = dept.strip();
        //         validate name not blank, dept not blank, salary > 0
        throw new UnsupportedOperationException("TODO 2: implement compact constructor");
    }
}

/**
 * Immutable HTTP request constructed via {@link Builder}.
 *
 * <p>Example: {@code new HttpRequest10.Builder(url, "POST").body(json).build()}</p>
 */
final class HttpRequest10 {

    private final String url;
    private final String method;
    private final String body;

    private HttpRequest10(Builder b) { url = b.url; method = b.method; body = b.body; }

    @Override public String toString() {
        return "HttpRequest10[method=" + method + ", url=" + url + ", body=" + body + "]";
    }

    /**
     * Fluent builder for {@link HttpRequest10}.
     * {@code url} is required; {@code method} defaults to {@code "GET"};
     * {@code body} defaults to an empty string.
     */
    static final class Builder {

        private String url;
        private String method = "GET";
        private String body   = "";

        /** @param url    request URL (required before {@link #build()})
         *  @param method HTTP method (e.g. {@code "GET"}, {@code "POST"}) */
        Builder(String url, String method) { this.url = url; this.method = method; }

        /** Sets the URL. TODO 3a: this.url = url; return this; */
        Builder url(String url)       { throw new UnsupportedOperationException("TODO 3a"); }

        /** Sets the HTTP method. TODO 3b: this.method = method; return this; */
        Builder method(String method) { throw new UnsupportedOperationException("TODO 3b"); }

        /** Sets the optional body. TODO 3c: this.body = body; return this; */
        Builder body(String body)     { throw new UnsupportedOperationException("TODO 3c"); }

        /**
         * Validates state and returns a new {@link HttpRequest10}.
         * @throws IllegalStateException if url is null or blank
         * TODO 3d: if (url==null||url.isBlank()) throw new IllegalStateException("url must be set before build()");
         *          return new HttpRequest10(this);
         */
        HttpRequest10 build()         { throw new UnsupportedOperationException("TODO 3d"); }
    }
}

/**
 * Fixed-capacity LIFO stack with defensive argument and state checks.
 * @param <T> the element type
 */
final class DefensiveStack<T> {

    private final Object[] data;
    private final int      capacity;
    private       int      top;

    /** @throws IllegalArgumentException if {@code capacity} is not positive */
    DefensiveStack(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be positive");
        this.capacity = capacity;
        this.data     = new Object[capacity];
    }

    /**
     * Pushes {@code element} onto the stack.
     * @throws IllegalArgumentException if {@code element} is null
     * @throws IllegalStateException    if the stack is full
     * TODO 4a: requireNonNull; if full throw IllegalStateException; data[top++] = element;
     */
    void push(T element) { throw new UnsupportedOperationException("TODO 4a: implement push()"); }

    /**
     * Removes and returns the top element.
     * @throws IllegalStateException if the stack is empty
     * TODO 4b: if empty throw IllegalStateException; T v=(T)data[--top]; data[top]=null; return v;
     */
    @SuppressWarnings("unchecked")
    T pop() { throw new UnsupportedOperationException("TODO 4b: implement pop()"); }

    /** Returns the number of elements currently on the stack. */
    int size() { return top; }
}

/**
 * Intentionally flawed service for the SOLID design-review task (Task 5).
 * Identify which principles are violated and describe the fix in the TODO 5 block.
 */
final class GodService {
    // Concrete dependencies created internally — no interfaces, no injection
    private final SqlUserRepository  userRepo    = new SqlUserRepository();
    private final SmtpEmailSender    emailSender = new SmtpEmailSender();
    private final PdfReportGenerator pdfGen      = new PdfReportGenerator();

    void processUser(String userId) {
        String user = userRepo.findById(userId);
        emailSender.sendWelcome(user);
        pdfGen.generateReport(user);
    }
}

final class SqlUserRepository  { String findById(String id) { return "User:" + id; } }
final class SmtpEmailSender    { void sendWelcome(String u) { /* send */ } }
final class PdfReportGenerator { void generateReport(String u) { /* generate */ } }

/*
 * =============================================================================
 * ChallengeSolution — read ONLY after attempting all tasks yourself
 * =============================================================================
 *
 * // Task 1 — Money10
 * Money10 add(Money10 other) {
 *     Objects.requireNonNull(other, "other must not be null");
 *     if (!this.currency.equals(other.currency))
 *         throw new IllegalArgumentException("currency mismatch: " + currency + " vs " + other.currency);
 *     return new Money10(currency, this.amount + other.amount);
 * }
 * Money10 multiply(double factor) {
 *     if (factor <= 0) throw new IllegalArgumentException("factor must be > 0, got: " + factor);
 *     return new Money10(currency, this.amount * factor);
 * }
 * // main calls:
 * System.out.println("  total   = " + price.add(tax));       // USD 10.80
 * System.out.println("  price   = " + price);                // USD 10.00 (unchanged)
 * System.out.println("  tripled = " + price.multiply(3));    // USD 30.00
 * try { price.add(new Money10("EUR", 1.0)); }
 * catch (IllegalArgumentException e) { System.out.println("  mismatch -> " + e.getMessage()); }
 *
 * // Task 2 — Employee10 compact constructor
 * Employee10 {
 *     name = name.strip(); dept = dept.strip();
 *     if (name.isBlank()) throw new IllegalArgumentException("name must not be blank");
 *     if (dept.isBlank()) throw new IllegalArgumentException("dept must not be blank");
 *     if (salary <= 0)    throw new IllegalArgumentException("salary must be > 0");
 * }
 *
 * // Task 3 — Builder methods
 * Builder url(String url)       { this.url    = url;    return this; }
 * Builder method(String method) { this.method = method; return this; }
 * Builder body(String body)     { this.body   = body;   return this; }
 * HttpRequest10 build() {
 *     if (url == null || url.isBlank())
 *         throw new IllegalStateException("url must be set before build()");
 *     return new HttpRequest10(this);
 * }
 *
 * // Task 4 — DefensiveStack
 * void push(T element) {
 *     Objects.requireNonNull(element, "element must not be null");
 *     if (top == capacity) throw new IllegalStateException("stack is full");
 *     data[top++] = element;
 * }
 * T pop() {
 *     if (top == 0) throw new IllegalStateException("stack is empty");
 *     T value = (T) data[--top]; data[top] = null; return value;
 * }
 *
 * // Task 5 — SOLID violations in GodService
 * // Violation 1 — S (Single Responsibility):
 * //   GodService handles user lookup, e-mail delivery, AND PDF generation —
 * //   three separate reasons to change. Split into UserService, EmailService,
 * //   and ReportService, each with one focused responsibility.
 * //
 * // Violation 2 — D (Dependency Inversion):
 * //   GodService instantiates SqlUserRepository, SmtpEmailSender, and
 * //   PdfReportGenerator with 'new'. High-level policy must depend on
 * //   abstractions (UserRepository, EmailPort, ReportPort interfaces) injected
 * //   via the constructor — not on concrete low-level implementations.
 * =============================================================================
 */
