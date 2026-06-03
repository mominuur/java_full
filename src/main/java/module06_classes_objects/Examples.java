/**
 * <h1>Module 06 — Classes and Objects: Examples</h1>
 *
 * <p>This file provides six fully runnable demonstrations that pair directly
 * with the theory covered in {@link Theory}. Every concept explained there is
 * exercised here with concrete, observable output so you can correlate the
 * source code with what appears on the console.</p>
 *
 * <p>Topics covered:
 * <ul>
 *   <li>{@link Examples#showClassCreation()} — two independent {@link BankAccount}
 *       objects; mutating one does not affect the other</li>
 *   <li>{@link Examples#showConstructors()} — default-style vs parameterized
 *       construction; constructor chaining with {@code this()}</li>
 *   <li>{@link Examples#showEncapsulation()} — deposit and withdraw validation
 *       prevents the balance from going negative</li>
 *   <li>{@link Examples#showToString()} — default {@code Object.toString()} output
 *       contrasted with the overridden, human-readable version</li>
 *   <li>{@link Examples#showEqualsHashCode()} — content-based equality; correct
 *       behaviour as a {@link java.util.HashMap} key</li>
 *   <li>{@link Examples#showObjectLifecycle()} — creation, use, nullification,
 *       and eligibility for garbage collection</li>
 * </ul>
 *
 * <p>The {@link BankAccount} class is defined at the bottom of this file,
 * outside {@code Examples}, with package-private visibility so it is accessible
 * within the module but not exposed to the rest of the application.</p>
 *
 * @author  LearningApp — Module 06
 * @version 1.0
 * @since   Java 21
 */
package module06_classes_objects;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

// =============================================================================
// EXAMPLES CLASS
// =============================================================================

/**
 * Runnable examples class for Module 06 — Classes and Objects.
 *
 * <p>Run {@link #main(String[])} directly; the console output walks through
 * each demonstration in order. Every private static method is self-contained
 * and prints its own labeled section header via {@link #printHeader(String)}.</p>
 */
public class Examples {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // -------------------------------------------------------------------------

    /** Wide separator used to visually divide major sections in the console. */
    private static final String SEPARATOR = "=".repeat(65);

    /** Narrower separator used for sub-sections within a demonstration. */
    private static final String SUB_SEP = "-".repeat(65);

    // =========================================================================
    // ENTRY POINT
    // =========================================================================

    /**
     * Program entry point — runs all six demonstrations in sequence.
     *
     * <p>Each demonstration is isolated in its own private static method so
     * the call order here reads like a table of contents.</p>
     *
     * @param args command-line arguments (not used in this lesson)
     */
    public static void main(String[] args) {
        printHeader("MODULE 06 - CLASSES AND OBJECTS: EXAMPLES");
        System.out.println("  Source: src/main/java/module06_classes_objects/Examples.java");
        System.out.println("  Read the source alongside the console output for maximum benefit.");

        showClassCreation();
        showConstructors();
        showEncapsulation();
        showToString();
        showEqualsHashCode();
        showObjectLifecycle();

        printHeader("END OF MODULE 06 - EXAMPLES");
        System.out.println("  Next: module06_classes_objects.Challenge  ->  hands-on tasks");
        System.out.println();
    }

    // =========================================================================
    // EXAMPLE 1 - CLASS CREATION AND OBJECT INDEPENDENCE
    // =========================================================================

    /**
     * Creates two {@link BankAccount} objects from the same class and proves
     * that they are completely independent — mutating one does not affect the other.
     *
     * <p>This directly demonstrates the blueprint-vs-instance concept: the class
     * is the shared blueprint; each object owns its own copy of every instance
     * field.</p>
     */
    private static void showClassCreation() {
        printHeader("EXAMPLE 1 - CLASS CREATION AND OBJECT INDEPENDENCE");

        System.out.println("  We create two BankAccount objects from the same class.");
        System.out.println("  Each object lives at a different memory address on the heap.");
        System.out.println("  Changing one object's state must NOT affect the other.");
        System.out.println();

        // ---- Create two independent accounts --------------------------------
        // Both are constructed from the same BankAccount class (blueprint),
        // but they are entirely separate objects on the heap.
        BankAccount alice = new BankAccount("ACC-001", "Alice", 1_000.00);
        BankAccount bob   = new BankAccount("ACC-002", "Bob",   2_500.00);

        System.out.println("  After construction:");
        System.out.println(SUB_SEP);
        System.out.printf("  alice -> %s%n", alice);
        System.out.printf("  bob   -> %s%n", bob);
        System.out.println();

        // ---- Mutate only alice's account ------------------------------------
        // Depositing into alice must leave bob's balance completely unchanged.
        System.out.println("  Depositing 500.00 into alice's account only...");
        alice.deposit(500.00);
        System.out.println();

        System.out.println("  After deposit:");
        System.out.println(SUB_SEP);
        System.out.printf("  alice -> %s  (balance changed)%n", alice);
        System.out.printf("  bob   -> %s  (unchanged)%n", bob);
        System.out.println();

        // ---- Confirm reference independence ----------------------------------
        // == compares references (memory addresses), not content.
        // Two separately constructed objects are NEVER == to each other.
        System.out.println("  Reference comparison (==):");
        System.out.println(SUB_SEP);
        System.out.printf("  alice == bob  : %b  (different objects on the heap)%n", alice == bob);
        System.out.printf("  alice == alice: %b  (same reference — trivially true)%n", alice == alice);
        System.out.println();

        System.out.println("  KEY POINT: each object owns its own copy of every instance field.");
        System.out.println("  The class definition is shared; the data stored in each object is not.");
        System.out.println();
    }

    // =========================================================================
    // EXAMPLE 2 - CONSTRUCTORS AND CONSTRUCTOR CHAINING
    // =========================================================================

    /**
     * Demonstrates the difference between a default-style (no-argument) constructor
     * and a parameterized constructor, and shows how constructor chaining with
     * {@code this()} avoids duplicating initialisation logic.
     *
     * <p>{@link BankAccount} does not expose a true no-argument constructor because
     * a bank account without an account number is not a valid domain object.
     * Instead, a convenience constructor that supplies a sensible default owner
     * and zero balance is used to illustrate the chaining pattern.</p>
     */
    private static void showConstructors() {
        printHeader("EXAMPLE 2 - CONSTRUCTORS AND CONSTRUCTOR CHAINING");

        System.out.println("  PARAMETERIZED CONSTRUCTOR — caller supplies all values at creation time.");
        System.out.println("  The object is fully initialised the moment 'new' returns.");
        System.out.println("  No risk of a half-built object with null fields.");
        System.out.println();

        // ---- Parameterized constructor (all three fields supplied) ----------
        BankAccount full = new BankAccount("ACC-010", "Carol", 750.00);
        System.out.println("  new BankAccount(\"ACC-010\", \"Carol\", 750.00)");
        System.out.printf("  Result: %s%n", full);
        System.out.println();

        // ---- Convenience constructor (chaining) -----------------------------
        // BankAccount(String accountNumber) delegates to the master constructor
        // via this(accountNumber, "New Customer", 0.00).
        // This means the initialisation logic lives in exactly ONE place.
        System.out.println("  CONVENIENCE CONSTRUCTOR — only the account number is required.");
        System.out.println("  Internally calls: this(accountNumber, \"New Customer\", 0.00)");
        System.out.println("  The master constructor always runs — chaining just supplies defaults.");
        System.out.println();

        BankAccount newCustomer = new BankAccount("ACC-011");
        System.out.println("  new BankAccount(\"ACC-011\")");
        System.out.printf("  Result: %s%n", newCustomer);
        System.out.println();

        // ---- Show the chaining call order in prose --------------------------
        System.out.println("  CONSTRUCTOR CHAINING CALL ORDER:");
        System.out.println(SUB_SEP);
        System.out.println("  new BankAccount(\"ACC-011\")");
        System.out.println("    -> calls this(\"ACC-011\", \"New Customer\", 0.00)");
        System.out.println("       -> master constructor runs: sets accountNumber, owner, balance");
        System.out.println("          -> object is fully initialised");
        System.out.println();
        System.out.println("  WHY chain? Avoids duplicating the field-assignment logic.");
        System.out.println("  If validation is added to the master constructor later,");
        System.out.println("  ALL constructors benefit automatically.");
        System.out.println();
    }

    // =========================================================================
    // EXAMPLE 3 - ENCAPSULATION AND VALIDATION
    // =========================================================================

    /**
     * Demonstrates how encapsulation protects the {@link BankAccount} balance
     * from invalid state.
     *
     * <p>{@link BankAccount#deposit(double)} rejects non-positive amounts.
     * {@link BankAccount#withdraw(double)} rejects non-positive amounts and
     * amounts that would push the balance below zero. Both methods throw
     * {@link IllegalArgumentException} with a descriptive message so the caller
     * knows exactly what went wrong.</p>
     */
    private static void showEncapsulation() {
        printHeader("EXAMPLE 3 - ENCAPSULATION AND VALIDATION");

        System.out.println("  Fields are private. The only way to change the balance is through");
        System.out.println("  deposit() and withdraw(), which enforce business rules.");
        System.out.println("  Direct access like: account.balance = -9999  is a COMPILE ERROR.");
        System.out.println();

        BankAccount account = new BankAccount("ACC-020", "Dave", 500.00);
        System.out.printf("  Starting state: %s%n", account);
        System.out.println();

        // ---- Valid deposit ---------------------------------------------------
        System.out.println("  VALID DEPOSIT: deposit(200.00)");
        account.deposit(200.00);
        System.out.printf("  After deposit:  %s%n", account);
        System.out.println();

        // ---- Invalid deposit (zero) -----------------------------------------
        System.out.println("  INVALID DEPOSIT: deposit(0.00)  [zero is not a meaningful deposit]");
        try {
            account.deposit(0.00);
            System.out.println("  ERROR: exception should have been thrown!");
        } catch (IllegalArgumentException e) {
            // Expected — the method correctly rejected the invalid amount.
            System.out.println("  Caught: " + e.getMessage());
        }
        System.out.println();

        // ---- Invalid deposit (negative) -------------------------------------
        System.out.println("  INVALID DEPOSIT: deposit(-50.00)  [negative amount makes no sense]");
        try {
            account.deposit(-50.00);
            System.out.println("  ERROR: exception should have been thrown!");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught: " + e.getMessage());
        }
        System.out.println();

        // ---- Valid withdrawal -----------------------------------------------
        System.out.println("  VALID WITHDRAWAL: withdraw(100.00)");
        account.withdraw(100.00);
        System.out.printf("  After withdrawal: %s%n", account);
        System.out.println();

        // ---- Withdrawal that would cause negative balance -------------------
        System.out.println("  INVALID WITHDRAWAL: withdraw(1000.00)  [exceeds current balance of "
                + account.getBalance() + "]");
        try {
            account.withdraw(1_000.00);
            System.out.println("  ERROR: exception should have been thrown!");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught: " + e.getMessage());
        }
        System.out.printf("  Balance unchanged: %s%n", account);
        System.out.println();

        // ---- Withdrawal of zero ---------------------------------------------
        System.out.println("  INVALID WITHDRAWAL: withdraw(0.00)  [zero withdrawal is meaningless]");
        try {
            account.withdraw(0.00);
            System.out.println("  ERROR: exception should have been thrown!");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught: " + e.getMessage());
        }
        System.out.println();

        System.out.println("  KEY POINT: the balance can NEVER go negative because the only");
        System.out.println("  mutation paths (deposit/withdraw) both validate before changing state.");
        System.out.println("  This is the core value of encapsulation.");
        System.out.println();
    }

    // =========================================================================
    // EXAMPLE 4 - toString()
    // =========================================================================

    /**
     * Contrasts the default {@code Object.toString()} output with the overridden,
     * human-readable version provided by {@link BankAccount#toString()}.
     *
     * <p>The default output ({@code ClassName@hexHashCode}) is simulated using
     * {@link System#identityHashCode(Object)} so the comparison is concrete and
     * reproducible without actually removing the override.</p>
     */
    private static void showToString() {
        printHeader("EXAMPLE 4 - toString()");

        BankAccount account = new BankAccount("ACC-030", "Eve", 3_200.00);

        // ---- Simulate what the DEFAULT toString would produce ---------------
        // Object.toString() returns getClass().getName() + '@' + Integer.toHexString(hashCode()).
        // We reconstruct that string using identityHashCode so the demo is honest.
        String defaultOutput = account.getClass().getName()
                + "@"
                + Integer.toHexString(System.identityHashCode(account));

        System.out.println("  BEFORE override (what Object.toString() would return):");
        System.out.println(SUB_SEP);
        System.out.println("  Simulated default: \"" + defaultOutput + "\"");
        System.out.println("  This tells you: the class name and a memory-derived hash.");
        System.out.println("  It tells you NOTHING about the account number, owner, or balance.");
        System.out.println();

        // ---- Actual overridden toString -------------------------------------
        System.out.println("  AFTER override (BankAccount.toString()):");
        System.out.println(SUB_SEP);
        // Java calls toString() automatically when an object is passed to println
        // or concatenated with a String — no explicit .toString() call needed.
        System.out.println("  System.out.println(account)  ->  " + account);
        System.out.println("  \"Account: \" + account        ->  Account: " + account);
        System.out.println();

        System.out.println("  WHERE Java calls toString() AUTOMATICALLY:");
        System.out.println(SUB_SEP);
        System.out.println("  1. System.out.println(account)");
        System.out.println("  2. String concatenation:  \"Info: \" + account");
        System.out.println("  3. String.valueOf(account)");
        System.out.println("  4. Inside formatted strings and log messages");
        System.out.println();

        System.out.println("  BEST PRACTICE: always override toString() in every class you write.");
        System.out.println("  It costs almost nothing and saves enormous debugging time.");
        System.out.println();
    }

    // =========================================================================
    // EXAMPLE 5 - equals() AND hashCode()
    // =========================================================================

    /**
     * Demonstrates content-based equality for {@link BankAccount} objects and
     * shows that the contract between {@code equals()} and {@code hashCode()} is
     * correctly honoured when accounts are used as {@link HashMap} keys.
     *
     * <p>Two accounts with the same account number are considered equal regardless
     * of owner or balance, because the account number is the unique business
     * identifier. Two accounts with different numbers are not equal even if every
     * other field matches.</p>
     */
    private static void showEqualsHashCode() {
        printHeader("EXAMPLE 5 - equals() AND hashCode()");

        // ---- Same account number, different owner/balance -------------------
        // Business rule: the account number uniquely identifies an account.
        // Two objects representing the same account number must be equal.
        BankAccount original = new BankAccount("ACC-040", "Frank",  1_000.00);
        BankAccount duplicate = new BankAccount("ACC-040", "Frank B", 999.00);

        // ---- Different account number ---------------------------------------
        BankAccount different = new BankAccount("ACC-041", "Grace", 1_000.00);

        System.out.println("  Three BankAccount objects:");
        System.out.println(SUB_SEP);
        System.out.printf("  original  -> %s%n", original);
        System.out.printf("  duplicate -> %s  (same account number, different owner/balance)%n", duplicate);
        System.out.printf("  different -> %s%n", different);
        System.out.println();

        // ---- Reference comparison (==) vs content comparison (equals) -------
        System.out.println("  REFERENCE COMPARISON (==):");
        System.out.println(SUB_SEP);
        System.out.printf("  original == duplicate : %b  (different heap objects)%n",
                original == duplicate);
        System.out.printf("  original == different : %b  (different heap objects)%n",
                original == different);
        System.out.println();

        System.out.println("  CONTENT COMPARISON (equals — based on accountNumber only):");
        System.out.println(SUB_SEP);
        System.out.printf("  original.equals(duplicate) : %b  (same account number -> EQUAL)%n",
                original.equals(duplicate));
        System.out.printf("  original.equals(different) : %b  (different account number -> NOT EQUAL)%n",
                original.equals(different));
        System.out.printf("  original.equals(null)      : %b  (null-safe contract)%n",
                original.equals(null));
        System.out.printf("  original.equals(original)  : %b  (reflexive contract)%n",
                original.equals(original));
        System.out.printf("  duplicate.equals(original) : %b  (symmetric contract)%n",
                duplicate.equals(original));
        System.out.println();

        // ---- hashCode consistency -------------------------------------------
        System.out.println("  hashCode() CONSISTENCY (equal objects MUST have equal hash codes):");
        System.out.println(SUB_SEP);
        System.out.printf("  original.hashCode()  = %d%n", original.hashCode());
        System.out.printf("  duplicate.hashCode() = %d  (must match original's)%n", duplicate.hashCode());
        System.out.printf("  different.hashCode() = %d  (may differ — different account number)%n",
                different.hashCode());
        System.out.printf("  original.hashCode() == duplicate.hashCode() : %b%n",
                original.hashCode() == duplicate.hashCode());
        System.out.println();

        // ---- HashMap usage --------------------------------------------------
        // This is the critical real-world test: if equals() and hashCode() are
        // correctly implemented, a HashMap keyed on 'original' can be retrieved
        // using 'duplicate' (same account number, different object).
        System.out.println("  HashMap USAGE — using BankAccount as a key:");
        System.out.println(SUB_SEP);
        System.out.println("  If equals/hashCode are correct, map.get(duplicate) finds the");
        System.out.println("  entry that was put with 'original' as the key.");
        System.out.println();

        Map<BankAccount, String> ledger = new HashMap<>();
        ledger.put(original, "Primary account record");

        // Retrieve using 'duplicate' — a different object with the same account number.
        String retrieved = ledger.get(duplicate);
        System.out.printf("  ledger.put(original, \"Primary account record\")%n");
        System.out.printf("  ledger.get(duplicate) -> \"%s\"%n", retrieved);
        System.out.printf("  ledger.containsKey(duplicate) -> %b%n", ledger.containsKey(duplicate));
        System.out.printf("  ledger.containsKey(different) -> %b%n", ledger.containsKey(different));
        System.out.println();

        System.out.println("  KEY POINT: always override BOTH equals() and hashCode() together.");
        System.out.println("  Overriding only equals() breaks HashMap/HashSet lookup.");
        System.out.println("  Overriding only hashCode() leaves == semantics for equals() — wrong.");
        System.out.println();
    }

    // =========================================================================
    // EXAMPLE 6 - OBJECT LIFECYCLE
    // =========================================================================

    /**
     * Walks through the full lifecycle of a {@link BankAccount} object:
     * allocation on the heap, initialisation by the constructor, use through
     * a reference, nullification of the reference, and eligibility for garbage
     * collection.
     *
     * <p>Java's Garbage Collector (GC) reclaims heap memory automatically.
     * Setting a reference to {@code null} makes the object <em>eligible</em>
     * for collection but does not immediately free it — the GC decides when
     * to actually reclaim the memory.</p>
     */
    private static void showObjectLifecycle() {
        printHeader("EXAMPLE 6 - OBJECT LIFECYCLE AND GARBAGE COLLECTION");

        System.out.println("  Java objects live on the HEAP. References live on the STACK.");
        System.out.println("  The GC reclaims heap memory when no live reference points to an object.");
        System.out.println();

        // ---- STEP 1: Allocation and initialisation --------------------------
        // 'new BankAccount(...)' asks the JVM to allocate heap memory and run
        // the constructor. The local variable 'account' on the stack holds a
        // reference (pointer) to the newly created heap object.
        System.out.println("  STEP 1 — ALLOCATION AND INITIALISATION:");
        System.out.println(SUB_SEP);
        System.out.println("  BankAccount account = new BankAccount(\"ACC-050\", \"Heidi\", 800.00);");
        System.out.println("  Stack: [account -> heap address]");
        System.out.println("  Heap:  [BankAccount object: ACC-050, Heidi, 800.00]");
        System.out.println();

        BankAccount account = new BankAccount("ACC-050", "Heidi", 800.00);
        System.out.printf("  Object created: %s%n", account);
        System.out.printf("  Identity hash (proxy for heap address): %d%n",
                System.identityHashCode(account));
        System.out.println();

        // ---- STEP 2: Use ----------------------------------------------------
        // The object is reachable via 'account'. We can call methods and read
        // state through this reference.
        System.out.println("  STEP 2 — USE (object is reachable, methods can be called):");
        System.out.println(SUB_SEP);
        account.deposit(200.00);
        System.out.printf("  After deposit(200.00): %s%n", account);
        account.withdraw(50.00);
        System.out.printf("  After withdraw(50.00): %s%n", account);
        System.out.println();

        // ---- STEP 3: Multiple references to the same object -----------------
        // 'alias' and 'account' both point to the SAME heap object.
        // Mutating through 'alias' is visible through 'account' and vice versa.
        System.out.println("  STEP 3 — MULTIPLE REFERENCES TO THE SAME OBJECT:");
        System.out.println(SUB_SEP);
        System.out.println("  BankAccount alias = account;  // alias points to the SAME heap object");
        BankAccount alias = account;
        System.out.printf("  account == alias : %b  (same heap object)%n", account == alias);
        alias.deposit(100.00); // mutate through alias
        System.out.printf("  After alias.deposit(100.00), account shows: %s%n", account);
        System.out.println("  Both references see the change because they point to the same object.");
        System.out.println();

        // ---- STEP 4: Nullify one reference ----------------------------------
        // Setting 'alias' to null removes one reference. The object is still
        // reachable via 'account', so it is NOT yet eligible for GC.
        System.out.println("  STEP 4 — NULLIFY ONE REFERENCE (object still reachable via 'account'):");
        System.out.println(SUB_SEP);
        alias = null;
        System.out.println("  alias = null;");
        System.out.printf("  account is still usable: %s%n", account);
        System.out.println("  The object has 1 remaining reference -> NOT eligible for GC yet.");
        System.out.println();

        // ---- STEP 5: Nullify the last reference -----------------------------
        // Now no live reference points to the heap object. The GC may reclaim
        // its memory at any future point — we cannot predict exactly when.
        System.out.println("  STEP 5 — NULLIFY LAST REFERENCE (object becomes GC-eligible):");
        System.out.println(SUB_SEP);
        System.out.println("  account = null;");
        account = null;
        System.out.println("  The object now has 0 live references.");
        System.out.println("  It is UNREACHABLE and ELIGIBLE for garbage collection.");
        System.out.println("  The GC will reclaim its heap memory at an unspecified future time.");
        System.out.println();

        // ---- STEP 6: Explain GC behaviour -----------------------------------
        System.out.println("  STEP 6 — GARBAGE COLLECTION BEHAVIOUR:");
        System.out.println(SUB_SEP);
        System.out.println("  You do NOT call free() or delete in Java — the GC handles it.");
        System.out.println("  System.gc() is a HINT, not a command — the JVM may ignore it.");
        System.out.println("  You CANNOT predict WHEN the GC will run, only that it will.");
        System.out.println("  Setting a reference to null does NOT immediately free the object.");
        System.out.println("  It only removes one path of reachability.");
        System.out.println();

        System.out.println("  STACK vs HEAP SUMMARY:");
        System.out.println(SUB_SEP);
        System.out.printf("  %-10s %-35s %-20s%n", "Location", "Stores", "Lifetime");
        System.out.println("  " + "-".repeat(65));
        System.out.printf("  %-10s %-35s %-20s%n",
                "Stack", "Local vars, params, reference variables", "Until method returns");
        System.out.printf("  %-10s %-35s %-20s%n",
                "Heap", "All objects created with 'new'", "Until GC collects them");
        System.out.println();
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
     *
     * <p>Centralising the formatting logic here means changing the visual style
     * requires editing only this one method — the DRY principle (Don't Repeat
     * Yourself). Every demonstration method calls this instead of duplicating
     * the separator and padding logic inline.</p>
     *
     * @param title the section title to display inside the header; must not be null
     */
    private static void printHeader(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        // Centre the title within the separator width for visual balance.
        int padding = (SEPARATOR.length() - title.length() - 2) / 2;
        String pad = " ".repeat(Math.max(0, padding));
        System.out.println(pad + " " + title);
        System.out.println(SEPARATOR);
    }
}

// =============================================================================
// BANK ACCOUNT — PACKAGE-PRIVATE DOMAIN CLASS
// =============================================================================

/**
 * A simple bank account that demonstrates core OOP principles.
 *
 * <p>This class is intentionally package-private (no {@code public} modifier)
 * so it is accessible within {@code module06_classes_objects} but not visible
 * to the rest of the application. It is defined in the same source file as
 * {@link Examples} for convenience in a learning context.</p>
 *
 * <h2>Design decisions</h2>
 * <ul>
 *   <li>{@code accountNumber} is {@code final} — it is the immutable unique
 *       identifier of an account and must never change after creation.</li>
 *   <li>{@code owner} and {@code balance} are mutable — an account can be
 *       transferred and its balance changes with every transaction.</li>
 *   <li>{@code equals()} and {@code hashCode()} are based solely on
 *       {@code accountNumber} because that is the business key: two objects
 *       representing the same account number are logically the same account
 *       regardless of the current balance or owner name.</li>
 * </ul>
 *
 * @author  LearningApp — Module 06
 * @version 1.0
 * @since   Java 21
 */
class BankAccount {

    // -------------------------------------------------------------------------
    // FIELDS
    // -------------------------------------------------------------------------

    /**
     * The unique identifier for this account.
     *
     * <p>Declared {@code final} because an account number must never change
     * after the account is opened. The compiler enforces this: any attempt to
     * reassign {@code accountNumber} after construction is a compile error.</p>
     */
    private final String accountNumber;

    /**
     * The name of the account holder.
     *
     * <p>Not {@code final} because ownership can be transferred (e.g., joint
     * accounts, estate administration). Exposed only through {@link #getOwner()}
     * — there is no setter, making it effectively read-only from outside the class
     * in this simplified model.</p>
     */
    private String owner;

    /**
     * The current balance of the account in the account's currency.
     *
     * <p>Always non-negative. The only mutation paths are {@link #deposit(double)}
     * and {@link #withdraw(double)}, both of which validate their arguments before
     * changing this field.</p>
     */
    private double balance;

    // -------------------------------------------------------------------------
    // CONSTRUCTORS
    // -------------------------------------------------------------------------

    /**
     * Master (parameterized) constructor — fully initialises all fields.
     *
     * <p>This is the single source of truth for object initialisation. All other
     * constructors delegate to this one via {@code this(...)} so that any future
     * validation added here automatically applies to every construction path.</p>
     *
     * @param accountNumber the unique account identifier; must not be null or blank
     * @param owner         the name of the account holder; must not be null or blank
     * @param balance       the opening balance; must be non-negative
     * @throws IllegalArgumentException if {@code accountNumber} or {@code owner}
     *                                  is null/blank, or if {@code balance} is negative
     */
    BankAccount(String accountNumber, String owner, double balance) {
        // Validate every argument before touching any field so the object is
        // either fully valid or not created at all — no half-initialised state.
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number must not be null or blank.");
        }
        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("Owner name must not be null or blank.");
        }
        if (balance < 0) {
            throw new IllegalArgumentException(
                    "Opening balance must be non-negative. Received: " + balance);
        }

        this.accountNumber = accountNumber;
        this.owner         = owner;
        this.balance       = balance;
    }

    /**
     * Convenience constructor — creates a new account with a zero opening balance
     * and a default owner name.
     *
     * <p>Demonstrates <em>constructor chaining</em>: {@code this(...)} must be
     * the very first statement in the constructor body. The call delegates to
     * {@link #BankAccount(String, String, double)}, which performs all validation
     * and field assignment. No logic is duplicated.</p>
     *
     * <pre>
     *  new BankAccount("ACC-011")
     *    -> this("ACC-011", "New Customer", 0.00)
     *       -> master constructor runs
     * </pre>
     *
     * @param accountNumber the unique account identifier; must not be null or blank
     * @throws IllegalArgumentException if {@code accountNumber} is null or blank
     */
    BankAccount(String accountNumber) {
        // Constructor chaining: delegate to the master constructor.
        // 'this(...)' MUST be the first statement — the compiler enforces this.
        this(accountNumber, "New Customer", 0.00);
    }

    // -------------------------------------------------------------------------
    // GETTERS
    // -------------------------------------------------------------------------

    /**
     * Returns the unique account number.
     *
     * <p>There is no corresponding setter because {@code accountNumber} is
     * {@code final} — it cannot change after construction.</p>
     *
     * @return the account number; never null or blank
     */
    String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Returns the name of the account holder.
     *
     * @return the owner name; never null or blank
     */
    String getOwner() {
        return owner;
    }

    /**
     * Returns the current balance.
     *
     * <p>The balance is always non-negative because {@link #deposit(double)} and
     * {@link #withdraw(double)} both validate before mutating the field.</p>
     *
     * @return the current balance; always {@code >= 0}
     */
    double getBalance() {
        return balance;
    }

    // -------------------------------------------------------------------------
    // BUSINESS METHODS
    // -------------------------------------------------------------------------

    /**
     * Deposits the specified amount into this account.
     *
     * <p>The amount must be strictly positive. Depositing zero or a negative
     * value is rejected with an {@link IllegalArgumentException} because such
     * operations have no meaningful business interpretation and could mask bugs
     * in calling code.</p>
     *
     * @param amount the amount to deposit; must be strictly positive
     * @throws IllegalArgumentException if {@code amount} is zero or negative
     */
    void deposit(double amount) {
        // Guard clause: reject invalid input before touching the balance.
        // Throwing here means the balance is NEVER modified by an invalid call.
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be positive. Received: " + amount);
        }
        // Only reached if the amount is valid — safe to update the balance.
        balance += amount;
    }

    /**
     * Withdraws the specified amount from this account.
     *
     * <p>Two validation rules are enforced:
     * <ol>
     *   <li>The amount must be strictly positive.</li>
     *   <li>The amount must not exceed the current balance — overdrafts are
     *       not permitted in this model.</li>
     * </ol>
     * Both checks throw {@link IllegalArgumentException} with a descriptive
     * message so the caller knows exactly which rule was violated.</p>
     *
     * @param amount the amount to withdraw; must be strictly positive and
     *               must not exceed the current balance
     * @throws IllegalArgumentException if {@code amount} is zero or negative,
     *                                  or if {@code amount} exceeds the balance
     */
    void withdraw(double amount) {
        // Rule 1: the withdrawal amount must be positive.
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive. Received: " + amount);
        }
        // Rule 2: the account must have sufficient funds.
        // Checking BEFORE subtracting ensures the balance is never corrupted
        // by a partial operation.
        if (amount > balance) {
            throw new IllegalArgumentException(
                    String.format("Insufficient funds. Requested: %.2f, Available: %.2f",
                            amount, balance));
        }
        // Both rules passed — safe to deduct the amount.
        balance -= amount;
    }

    // -------------------------------------------------------------------------
    // OBJECT METHODS
    // -------------------------------------------------------------------------

    /**
     * Returns a human-readable representation of this account.
     *
     * <p>Java calls {@code toString()} automatically whenever an object is
     * concatenated with a {@code String} or passed to {@code System.out.println}.
     * Without this override, the output would be something like
     * {@code "module06_classes_objects.BankAccount@1b6d3586"} — the class name
     * and a memory-derived hash code that reveals nothing about the account's
     * state.</p>
     *
     * @return a string of the form
     *         {@code BankAccount{accountNumber='ACC-001', owner='Alice', balance=1000.00}}
     */
    @Override
    public String toString() {
        // Format balance to two decimal places for consistent, readable output.
        return String.format(
                "BankAccount{accountNumber='%s', owner='%s', balance=%.2f}",
                accountNumber, owner, balance);
    }

    /**
     * Compares this account to another object for equality based on account number.
     *
     * <p>Two {@code BankAccount} objects are considered equal if and only if
     * their {@code accountNumber} fields are equal. Owner and balance are
     * intentionally excluded because the account number is the unique business
     * key — the same account can have different balances at different points in
     * time and can be transferred to a different owner.</p>
     *
     * <p>This implementation satisfies the full {@code equals()} contract:</p>
     * <ul>
     *   <li><b>Reflexive:</b> {@code x.equals(x)} is always {@code true}.</li>
     *   <li><b>Symmetric:</b> {@code x.equals(y) == y.equals(x)}.</li>
     *   <li><b>Transitive:</b> if {@code x.equals(y)} and {@code y.equals(z)},
     *       then {@code x.equals(z)}.</li>
     *   <li><b>Consistent:</b> repeated calls return the same result while
     *       {@code accountNumber} is unchanged (it is {@code final}).</li>
     *   <li><b>Null-safe:</b> {@code x.equals(null)} returns {@code false}
     *       without throwing {@link NullPointerException}.</li>
     * </ul>
     *
     * @param o the object to compare with; may be null
     * @return {@code true} if {@code o} is a {@code BankAccount} with the same
     *         account number as this account; {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        // Optimisation: if both references point to the same heap object,
        // they are trivially equal — no field comparison needed.
        if (this == o) return true;

        // Null check: the contract requires equals(null) to return false, never throw.
        if (o == null) return false;

        // Type check: an account can only be equal to another BankAccount.
        // Using getClass() (rather than instanceof) ensures symmetry is preserved
        // even if BankAccount is subclassed.
        if (getClass() != o.getClass()) return false;

        // Safe cast: we have confirmed o is a BankAccount.
        BankAccount other = (BankAccount) o;

        // Delegate to Objects.equals for null-safe String comparison.
        // accountNumber is final, so this comparison is always consistent.
        return Objects.equals(this.accountNumber, other.accountNumber);
    }

    /**
     * Returns a hash code derived solely from the account number.
     *
     * <p>The {@code hashCode()} contract requires that objects which are equal
     * according to {@link #equals(Object)} must return the same hash code.
     * Because {@link #equals(Object)} is based only on {@code accountNumber},
     * {@code hashCode()} must also be based only on {@code accountNumber}.</p>
     *
     * <p>Using the same field(s) in both methods is the only way to guarantee
     * that {@link java.util.HashMap} and {@link java.util.HashSet} work correctly
     * with this class as a key or element.</p>
     *
     * @return a hash code consistent with {@link #equals(Object)}
     */
    @Override
    public int hashCode() {
        // Objects.hash() delegates to accountNumber.hashCode() with null safety.
        // Using the same field as equals() satisfies the hashCode contract.
        return Objects.hash(accountNumber);
    }
}
