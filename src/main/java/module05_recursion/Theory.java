/**
 * <h1>Module 05 - Recursion: Theory</h1>
 *
 * <p>This file is a living, runnable document. Every concept explained in the
 * comments is also demonstrated in the {@code main} method so you can read the
 * theory and immediately see its effect in the console output.</p>
 *
 * <hr>
 *
 * <h2>1. What Is Recursion?</h2>
 *
 * <p>A method is <b>recursive</b> when it calls itself as part of its own body.
 * Each call works on a <em>smaller</em> version of the original problem until
 * a trivially simple case — the <b>base case</b> — is reached and answered
 * directly without another call.</p>
 *
 * <p><b>Analogy — Russian nesting dolls (Matryoshka):</b><br>
 * To find the smallest doll, you open the current doll and ask: "Is there
 * another doll inside?" If yes, repeat the question on the inner doll.
 * If no, you have found the smallest one — that is the base case.</p>
 *
 * <pre>
 *  TWO LAWS OF EVERY CORRECT RECURSIVE METHOD
 *  -------------------------------------------
 *  1. BASE CASE      — at least one input value for which the method returns
 *                      a result directly, without calling itself again.
 *                      Without this, recursion never stops.
 *
 *  2. RECURSIVE CASE — the method calls itself with an argument that is
 *                      strictly "closer" to the base case (smaller number,
 *                      shorter string, smaller array, etc.).
 *                      Without this progress, the base case is never reached.
 * </pre>
 *
 * <hr>
 *
 * <h2>2. The Call Stack</h2>
 *
 * <p>Every method call in Java creates a <b>stack frame</b> on the call stack.
 * The frame holds the method's local variables, parameters, and the return
 * address (where execution resumes after the method returns).</p>
 *
 * <p>With recursion, each call pushes a new frame <em>before</em> the previous
 * one has returned. The frames accumulate (build up) until the base case is
 * hit, then they are popped one by one as each call returns (unwind).</p>
 *
 * <pre>
 *  CALL STACK for countdown(3):
 *
 *  BUILDING UP                    UNWINDING
 *  -----------                    ---------
 *  | countdown(0) | <- top        | countdown(0) returns
 *  | countdown(1) |               | countdown(1) returns
 *  | countdown(2) |               | countdown(2) returns
 *  | countdown(3) | <- bottom     | countdown(3) returns
 *  ----------------               ----------------
 * </pre>
 *
 * <hr>
 *
 * <h2>3. Stack Overflow</h2>
 *
 * <p>The call stack has a fixed maximum size (typically a few thousand frames,
 * depending on the JVM and frame size). If a recursive method never reaches its
 * base case — either because the base case is missing or the argument never
 * converges toward it — the stack fills up and the JVM throws a
 * {@link StackOverflowError}.</p>
 *
 * <p>{@code StackOverflowError} is an {@link Error}, not an {@link Exception}.
 * It signals a serious JVM-level problem. It <em>can</em> be caught with a
 * {@code catch (StackOverflowError e)} block, but in production code you should
 * fix the logic rather than catch the error.</p>
 *
 * <hr>
 *
 * <h2>4. Tail Recursion</h2>
 *
 * <p>A recursive call is a <b>tail call</b> when it is the very last operation
 * in the method — the caller does nothing with the return value except return
 * it immediately. A method where every recursive call is a tail call is called
 * <b>tail-recursive</b>.</p>
 *
 * <p>Some languages (Scheme, Scala, Kotlin with {@code tailrec}, etc.) perform
 * <b>Tail-Call Optimisation (TCO)</b>: the compiler reuses the current stack
 * frame instead of pushing a new one, making tail recursion as memory-efficient
 * as a loop.</p>
 *
 * <p><b>Java does NOT perform TCO.</b> Every recursive call in Java — tail call
 * or not — pushes a new frame. A tail-recursive method in Java still risks
 * {@code StackOverflowError} for large inputs, just like any other recursive
 * method. The JVM specification does not mandate TCO, and the HotSpot JIT
 * compiler does not implement it.</p>
 *
 * <pre>
 *  TAIL-RECURSIVE (last op is the recursive call):
 *    long factTail(int n, long acc) {
 *        if (n == 0) return acc;
 *        return factTail(n - 1, acc * n);  // <- tail call, nothing done after
 *    }
 *
 *  NOT TAIL-RECURSIVE (multiplication happens AFTER the call returns):
 *    long fact(int n) {
 *        if (n == 0) return 1;
 *        return n * fact(n - 1);           // <- n * (...) is done after return
 *    }
 * </pre>
 *
 * <hr>
 *
 * <h2>5. Recursion vs Iteration</h2>
 *
 * <pre>
 *  DIMENSION          RECURSION                        ITERATION
 *  ---------          ---------                        ---------
 *  Readability        Often cleaner for naturally       Clearer for simple loops
 *                     recursive problems (trees,        and sequential processing.
 *                     divide-and-conquer, backtracking)
 *
 *  Performance        Each call has overhead:           No call overhead.
 *                     frame allocation, parameter       Runs in constant stack space.
 *                     copying, return address storage.
 *
 *  Stack depth        Limited by JVM stack size.        Unlimited (heap-based state).
 *                     Deep recursion -> StackOverflow.
 *
 *  State management   State lives in parameters         State lives in loop variables
 *                     and return values (implicit).     (explicit).
 *
 *  When to use        Problem is naturally recursive:   Problem is sequential or
 *                     trees, graphs, divide-and-        performance-critical with
 *                     conquer, mathematical induction.  large input sizes.
 * </pre>
 *
 * <hr>
 *
 * <h2>6. Memoization</h2>
 *
 * <p><b>Memoization</b> is an optimisation technique where the result of each
 * unique function call is stored (cached) the first time it is computed. On
 * subsequent calls with the same argument, the cached result is returned
 * immediately — no recomputation, no further recursion.</p>
 *
 * <p>Naive recursive Fibonacci is the canonical example of why memoization
 * matters. {@code fib(n)} calls {@code fib(n-1)} and {@code fib(n-2)}, each of
 * which calls two more, producing an exponential call tree where the same
 * sub-problems are solved repeatedly:</p>
 *
 * <pre>
 *  NAIVE fib(5) call tree (each node is a call):
 *
 *                    fib(5)
 *                  /        \
 *              fib(4)       fib(3)
 *             /     \       /    \
 *          fib(3) fib(2) fib(2) fib(1)
 *          / \     / \    / \
 *       fib(2) fib(1) ...  ...
 *
 *  fib(3) is computed TWICE, fib(2) THREE times, fib(1) FIVE times.
 *  Total calls for fib(n): O(2^n)
 *
 *  WITH MEMOIZATION:
 *  Each unique fib(k) is computed exactly once and cached.
 *  Total calls for fib(n): O(n)
 * </pre>
 *
 * <hr>
 *
 * @author  LearningApp - Module 05
 * @version 1.0
 * @since   Java 21
 */
package module05_recursion;

import java.util.HashMap;
import java.util.Map;

/**
 * Runnable theory class for Module 05 — Recursion.
 *
 * <p>Run this class directly and the console output will walk you through each
 * recursion concept in order, pairing every explanation with live printed output
 * so the behaviour is immediately observable.</p>
 */
public class Theory {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // 'static final' = compile-time constant shared by all methods in this class.
    // UPPER_SNAKE_CASE is the Java convention for constants.
    // -------------------------------------------------------------------------

    /** Wide separator used to visually divide major sections in the console. */
    private static final String SEPARATOR = "=".repeat(65);

    /** Narrower separator used for sub-sections within a concept. */
    private static final String SUB_SEP = "-".repeat(65);

    // =========================================================================
    // ENTRY POINT
    // =========================================================================

    /**
     * Program entry point.
     *
     * <p>Calls each concept method in order. Every method prints its own section
     * header via {@link #printSection(String)} and then demonstrates the concept
     * with live output.</p>
     *
     * @param args command-line arguments (not used in this lesson)
     */
    public static void main(String[] args) {

        printSection("MODULE 05 - RECURSION: THEORY");
        System.out.println("  This program IS the lesson. Read the source and the output together.");
        System.out.println("  Source: src/main/java/module05_recursion/Theory.java");

        explainWhatIsRecursion();
        explainCallStack();
        explainStackOverflow();
        explainTailRecursion();
        explainRecursionVsIteration();
        explainMemoization();

        printSection("END OF MODULE 05 - THEORY");
        System.out.println("  Next: module05_recursion.Examples  ->  hands-on examples");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 1 - WHAT IS RECURSION?
    // =========================================================================

    /**
     * Explains what recursion is, introduces the Matryoshka doll analogy, and
     * demonstrates the two mandatory laws — base case and recursive case — with
     * a live countdown example that prints each step.
     *
     * <p>The countdown is intentionally simple so the student can focus on the
     * structure of the recursion rather than the algorithm itself.</p>
     */
    private static void explainWhatIsRecursion() {
        printSection("CONCEPT 1 - WHAT IS RECURSION?");

        System.out.println("  A method is RECURSIVE when it calls itself as part of its own body.");
        System.out.println("  Each call works on a SMALLER version of the problem.");
        System.out.println("  Recursion stops when a BASE CASE is reached and answered directly.");
        System.out.println();

        System.out.println("  ANALOGY - Russian nesting dolls (Matryoshka):");
        System.out.println(SUB_SEP);
        System.out.println("  To find the smallest doll:");
        System.out.println("    Open the current doll.");
        System.out.println("    Is there another doll inside?");
        System.out.println("      YES -> repeat the question on the inner doll  (recursive case)");
        System.out.println("      NO  -> this IS the smallest doll              (base case)");
        System.out.println();

        System.out.println("  TWO LAWS OF EVERY CORRECT RECURSIVE METHOD:");
        System.out.println(SUB_SEP);
        System.out.println("  LAW 1 - BASE CASE:");
        System.out.println("    At least one input for which the method returns DIRECTLY.");
        System.out.println("    Without a base case, the method calls itself forever.");
        System.out.println();
        System.out.println("  LAW 2 - RECURSIVE CASE:");
        System.out.println("    The method calls itself with an argument STRICTLY CLOSER to the base case.");
        System.out.println("    Without progress toward the base case, it is never reached.");
        System.out.println();

        // Live demo: countdown(3) -> countdown(2) -> countdown(1) -> countdown(0) [base]
        System.out.println("  LIVE DEMO - countdown(3):");
        System.out.println(SUB_SEP);
        System.out.println("  Code:");
        System.out.println("    void countdown(int n) {");
        System.out.println("        if (n == 0) { print(\"Go!\"); return; }  // base case");
        System.out.println("        print(n);");
        System.out.println("        countdown(n - 1);                       // recursive case: n-1 < n");
        System.out.println("    }");
        System.out.println();
        System.out.println("  Output:");
        countdown(3); // each call prints its n, then calls with n-1
        System.out.println();

        // Show the structure explicitly so the student sees both laws in action
        System.out.println("  WHY does this terminate?");
        System.out.println("    Each call passes n-1 (smaller), so n reaches 0 (base case) after 3 steps.");
        System.out.println();
    }

    /**
     * Counts down from {@code n} to zero, printing each value, then prints "Go!".
     *
     * <p>Demonstrates the two laws of recursion:</p>
     * <ul>
     *   <li><b>Base case</b>: {@code n == 0} — prints "Go!" and returns without
     *       making another recursive call.</li>
     *   <li><b>Recursive case</b>: calls {@code countdown(n - 1)}, which is strictly
     *       closer to the base case because {@code n - 1 < n}.</li>
     * </ul>
     *
     * @param n the starting count; must be non-negative
     */
    private static void countdown(int n) {
        // BASE CASE: n has reached zero — print the launch signal and stop.
        if (n == 0) {
            System.out.println("    Go!");
            return;
        }

        // Print the current value before descending.
        System.out.println("    " + n + "...");

        // RECURSIVE CASE: n - 1 is strictly smaller, so we move toward the base case.
        countdown(n - 1);
    }

    // =========================================================================
    // CONCEPT 2 - THE CALL STACK
    // =========================================================================

    /**
     * Explains how the JVM call stack works during recursion by running a method
     * that prints its own depth parameter, making the frame build-up and
     * unwind phases directly visible in the console output.
     *
     * <p>The indentation grows with depth (build-up) and shrinks as each frame
     * returns (unwind), mirroring the actual stack structure.</p>
     */
    private static void explainCallStack() {
        printSection("CONCEPT 2 - THE CALL STACK");

        System.out.println("  Every method call pushes a STACK FRAME onto the call stack.");
        System.out.println("  The frame holds: local variables, parameters, return address.");
        System.out.println();
        System.out.println("  With recursion:");
        System.out.println("    BUILD-UP  : each call pushes a new frame BEFORE the previous returns.");
        System.out.println("    UNWIND    : once the base case returns, frames are popped one by one.");
        System.out.println();

        System.out.println("  CALL STACK diagram for showDepth(3):");
        System.out.println(SUB_SEP);
        System.out.println("  BUILDING UP                    UNWINDING");
        System.out.println("  -----------                    ---------");
        System.out.println("  | showDepth(0) | <- top        showDepth(0) returns");
        System.out.println("  | showDepth(1) |               showDepth(1) returns");
        System.out.println("  | showDepth(2) |               showDepth(2) returns");
        System.out.println("  | showDepth(3) | <- bottom     showDepth(3) returns");
        System.out.println("  ----------------");
        System.out.println();

        System.out.println("  LIVE DEMO - showDepth(4):");
        System.out.println("  (indentation = stack depth; --> = entering, <-- = returning)");
        System.out.println(SUB_SEP);

        // showDepth prints on the way DOWN (build-up) and on the way UP (unwind).
        // This makes both phases of the call stack visible simultaneously.
        showDepth(4, 0);
        System.out.println();

        System.out.println("  KEY OBSERVATIONS:");
        System.out.println("    - The ENTER lines appear in order 4, 3, 2, 1, 0 (build-up).");
        System.out.println("    - The RETURN lines appear in order 0, 1, 2, 3, 4 (unwind).");
        System.out.println("    - The deepest frame (depth=0, base case) is the first to return.");
        System.out.println("    - Each frame's return value is available to the frame below it.");
        System.out.println();
    }

    /**
     * Prints its own depth on entry and on return, making the call stack's
     * build-up and unwind phases visible through indentation.
     *
     * <p>The {@code depth} parameter serves two purposes: it is the value being
     * counted down toward the base case, and it controls the indentation level
     * so the output mirrors the actual stack structure.</p>
     *
     * @param depth    the current recursion depth; counts down to 0 (base case)
     * @param frameNum the frame number from the top (0 = outermost call), used for labelling
     */
    private static void showDepth(int depth, int frameNum) {
        // Build an indent string proportional to how deep we are in the stack.
        // Deeper calls are indented further, mirroring the stack growing upward.
        String indent = "  " + "    ".repeat(4 - depth); // outermost = least indented

        System.out.println(indent + "--> ENTER showDepth(depth=" + depth + ")  [frame " + (4 - depth) + " on stack]");

        // BASE CASE: depth 0 — we are at the deepest point; no further calls.
        if (depth == 0) {
            System.out.println(indent + "    BASE CASE reached. Stack is now at maximum depth.");
            System.out.println(indent + "<-- RETURN showDepth(depth=0)");
            return;
        }

        // RECURSIVE CASE: go one level deeper before returning.
        // The frame for showDepth(depth-1) is pushed ON TOP of this frame.
        showDepth(depth - 1, frameNum + 1);

        // This line executes AFTER the recursive call returns — during the unwind phase.
        System.out.println(indent + "<-- RETURN showDepth(depth=" + depth + ")  [frame " + (4 - depth) + " popped]");
    }

    // =========================================================================
    // CONCEPT 3 - STACK OVERFLOW
    // =========================================================================

    /**
     * Explains what happens when a recursive method has no base case (or the
     * argument never converges toward it), and safely demonstrates the resulting
     * {@link StackOverflowError} by catching it.
     *
     * <p>The demonstration uses a deliberately broken recursive method that
     * calls itself with the same argument forever. The JVM fills the stack and
     * throws {@code StackOverflowError}. We catch it to keep the program alive
     * and report the approximate depth reached.</p>
     */
    private static void explainStackOverflow() {
        printSection("CONCEPT 3 - STACK OVERFLOW");

        System.out.println("  The call stack has a FIXED maximum size.");
        System.out.println("  If recursion never reaches a base case, frames accumulate until");
        System.out.println("  the stack is full. The JVM then throws StackOverflowError.");
        System.out.println();

        System.out.println("  COMMON CAUSES:");
        System.out.println(SUB_SEP);
        System.out.println("  1. Missing base case entirely:");
        System.out.println("       void infinite(int n) {");
        System.out.println("           infinite(n);   // calls itself with the SAME argument forever");
        System.out.println("       }");
        System.out.println();
        System.out.println("  2. Base case exists but is never reached:");
        System.out.println("       void broken(int n) {");
        System.out.println("           if (n == 0) return;   // base case");
        System.out.println("           broken(n + 1);        // BUG: n grows away from 0, not toward it");
        System.out.println("       }");
        System.out.println();

        System.out.println("  StackOverflowError vs StackOverflowException:");
        System.out.println(SUB_SEP);
        System.out.println("  StackOverflowError is an ERROR, not an Exception.");
        System.out.println("  Errors signal serious JVM-level problems.");
        System.out.println("  It CAN be caught, but the correct fix is to repair the logic.");
        System.out.println();

        // Safe demonstration: catch the error, report depth, continue normally.
        System.out.println("  LIVE DEMO - calling infiniteRecursion() safely:");
        System.out.println(SUB_SEP);

        // We use a single-element array so the recursive method can mutate the counter.
        int[] depthReached = {0};
        try {
            infiniteRecursion(depthReached);
        } catch (StackOverflowError e) {
            // The JVM threw StackOverflowError after filling the stack.
            // We catch it here to prevent the program from crashing.
            System.out.println("  StackOverflowError caught after approximately "
                    + depthReached[0] + " recursive calls.");
            System.out.println("  The JVM stack was exhausted. No base case was ever reached.");
        }

        System.out.println();
        System.out.println("  PREVENTION:");
        System.out.println("    1. Always define a base case.");
        System.out.println("    2. Ensure every recursive call moves TOWARD the base case.");
        System.out.println("    3. For very deep recursion, convert to iteration or use a manual stack.");
        System.out.println();
    }

    /**
     * A deliberately broken recursive method with no base case, used to trigger
     * a {@link StackOverflowError} in a controlled demonstration.
     *
     * <p>This method should <em>never</em> be called outside of a
     * {@code try/catch (StackOverflowError)} block. It exists solely to make
     * the error observable and measurable.</p>
     *
     * @param depthReached a single-element array whose element [0] is incremented
     *                     on every call, recording how deep the stack grew before overflow
     */
    private static void infiniteRecursion(int[] depthReached) {
        // Count every call so we can report the approximate stack depth at overflow.
        depthReached[0]++;

        // NO BASE CASE — this call repeats with the same argument indefinitely.
        // The JVM will throw StackOverflowError when the stack is full.
        infiniteRecursion(depthReached);
    }

    // =========================================================================
    // CONCEPT 4 - TAIL RECURSION
    // =========================================================================

    /**
     * Explains tail recursion, demonstrates the difference between a tail-recursive
     * and a non-tail-recursive factorial, and explains why Java does NOT optimise
     * tail calls (no TCO), contrasting with languages that do.
     *
     * <p>Both factorial implementations produce identical results. The difference
     * is purely structural — where the multiplication happens relative to the
     * recursive call — and has significant implications for stack usage in
     * languages that support TCO.</p>
     */
    private static void explainTailRecursion() {
        printSection("CONCEPT 4 - TAIL RECURSION");

        System.out.println("  A recursive call is a TAIL CALL when it is the LAST operation");
        System.out.println("  in the method — nothing is done with the return value except return it.");
        System.out.println();

        System.out.println("  COMPARISON - factorial two ways:");
        System.out.println(SUB_SEP);

        System.out.println("  NOT tail-recursive (multiplication happens AFTER the call returns):");
        System.out.println("    long fact(int n) {");
        System.out.println("        if (n == 0) return 1;");
        System.out.println("        return n * fact(n - 1);   // <- n * (...) is pending after return");
        System.out.println("    }");
        System.out.println("    Each frame must STAY on the stack to perform the pending multiplication.");
        System.out.println("    Stack depth = n frames.");
        System.out.println();

        System.out.println("  TAIL-recursive (accumulator carries the work; last op IS the call):");
        System.out.println("    long factTail(int n, long acc) {");
        System.out.println("        if (n == 0) return acc;");
        System.out.println("        return factTail(n - 1, acc * n);  // <- nothing pending after return");
        System.out.println("    }");
        System.out.println("    In a TCO language, the compiler REUSES the current frame.");
        System.out.println("    Stack depth = 1 frame (constant), equivalent to a loop.");
        System.out.println();

        System.out.println("  WHY JAVA DOES NOT OPTIMISE TAIL CALLS:");
        System.out.println(SUB_SEP);
        System.out.println("  1. The JVM specification does NOT mandate TCO.");
        System.out.println("  2. The HotSpot JIT compiler does NOT implement TCO.");
        System.out.println("  3. Java's security model relies on accurate stack traces;");
        System.out.println("     TCO would eliminate frames, breaking stack inspection.");
        System.out.println("  4. Result: tail-recursive Java code still pushes a new frame");
        System.out.println("     per call and still risks StackOverflowError for large n.");
        System.out.println();

        System.out.println("  LANGUAGES THAT DO SUPPORT TCO:");
        System.out.println(SUB_SEP);
        System.out.printf("  %-12s %s%n", "Scheme",   "Mandated by the language standard. All tail calls optimised.");
        System.out.printf("  %-12s %s%n", "Haskell",  "Lazy evaluation + TCO; deep recursion is idiomatic.");
        System.out.printf("  %-12s %s%n", "Scala",    "@tailrec annotation; compiler verifies and optimises.");
        System.out.printf("  %-12s %s%n", "Kotlin",   "tailrec modifier; compiler converts to a loop.");
        System.out.printf("  %-12s %s%n", "Erlang",   "TCO is fundamental; processes use tail recursion as loops.");
        System.out.printf("  %-12s %s%n", "JavaScript","ES6 mandates TCO in strict mode (implementation varies).");
        System.out.println();

        // Live demo: both produce the same result in Java; the difference is structural.
        System.out.println("  LIVE DEMO - both produce the same result in Java:");
        System.out.println(SUB_SEP);
        for (int n = 0; n <= 10; n++) {
            long standard = factStandard(n);
            long tail     = factTail(n, 1L);
            // Verify they agree — they must, since the algorithm is the same.
            String match = (standard == tail) ? "OK" : "MISMATCH";
            System.out.printf("  n=%-2d  factStandard=%d  factTail=%d  [%s]%n",
                    n, standard, tail, match);
        }
        System.out.println();
        System.out.println("  In Java, factTail still pushes n frames — TCO is NOT applied.");
        System.out.println("  The structural difference only matters in TCO-capable languages.");
        System.out.println();
    }

    /**
     * Computes {@code n!} using standard (non-tail) recursion.
     *
     * <p>The multiplication {@code n * factStandard(n - 1)} is a <em>pending
     * operation</em>: the current frame must remain on the stack until the
     * recursive call returns so the multiplication can be performed. This means
     * the stack depth equals {@code n}.</p>
     *
     * @param n the value to compute factorial for; must be non-negative
     * @return {@code n!}
     */
    private static long factStandard(int n) {
        // Base case: 0! is defined as 1.
        if (n == 0) return 1L;

        // NOT a tail call: the frame must stay alive to multiply n by the result.
        return n * factStandard(n - 1);
    }

    /**
     * Computes {@code n!} using tail recursion with an accumulator.
     *
     * <p>The accumulator {@code acc} carries the running product, so the recursive
     * call is the very last operation — a true tail call. In a TCO-capable language
     * this would run in O(1) stack space. In Java it still uses O(n) stack space
     * because the JVM does not perform TCO.</p>
     *
     * <p>Call with {@code factTail(n, 1)} — the initial accumulator value is 1
     * (the identity element for multiplication).</p>
     *
     * @param n   the remaining count; counts down to 0 (base case)
     * @param acc the running product accumulated so far
     * @return {@code n! * acc} — when {@code n == 0}, returns {@code acc} which equals {@code n!}
     */
    private static long factTail(int n, long acc) {
        // Base case: nothing left to multiply — the accumulator holds the final answer.
        if (n == 0) return acc;

        // TAIL CALL: acc * n is computed BEFORE the call, passed as the new accumulator.
        // Nothing is pending after this call returns — it IS the last operation.
        return factTail(n - 1, acc * n);
    }

    // =========================================================================
    // CONCEPT 5 - RECURSION VS ITERATION
    // =========================================================================

    /**
     * Compares recursion and iteration across three dimensions — readability,
     * performance, and stack depth — and demonstrates both approaches computing
     * the same result (sum of 1..n) so the trade-offs are concrete.
     *
     * <p>Neither approach is universally superior. The choice depends on the
     * problem structure, input size, and readability requirements.</p>
     */
    private static void explainRecursionVsIteration() {
        printSection("CONCEPT 5 - RECURSION vs ITERATION");

        System.out.println("  Both recursion and iteration can solve the same problems.");
        System.out.println("  The choice involves trade-offs across three dimensions:");
        System.out.println();

        System.out.println("  1. READABILITY");
        System.out.println(SUB_SEP);
        System.out.println("  Recursion is often cleaner for NATURALLY RECURSIVE problems:");
        System.out.println("    - Tree traversal, graph search, divide-and-conquer, backtracking.");
        System.out.println("    - The recursive structure mirrors the problem's own structure.");
        System.out.println("  Iteration is clearer for SEQUENTIAL processing:");
        System.out.println("    - Summing a list, scanning an array, simple counting loops.");
        System.out.println("    - The loop variable makes progress explicit and easy to follow.");
        System.out.println();

        System.out.println("  2. PERFORMANCE");
        System.out.println(SUB_SEP);
        System.out.println("  Each recursive call has overhead:");
        System.out.println("    - Allocating a new stack frame.");
        System.out.println("    - Copying parameters into the frame.");
        System.out.println("    - Storing the return address.");
        System.out.println("    - Popping the frame on return.");
        System.out.println("  Iteration has NONE of this overhead — it runs in constant stack space.");
        System.out.println("  For tight loops over large data, iteration is typically faster.");
        System.out.println();

        System.out.println("  3. STACK DEPTH");
        System.out.println(SUB_SEP);
        System.out.println("  Recursion depth is limited by the JVM stack size.");
        System.out.println("  Default stack: ~500-1000 frames for typical frame sizes.");
        System.out.println("  Iteration uses the heap for state (collections, explicit stacks)");
        System.out.println("  and is not subject to this limit.");
        System.out.println();

        System.out.println("  WHEN TO USE EACH:");
        System.out.println(SUB_SEP);
        System.out.printf("  %-14s %s%n", "USE RECURSION", "Problem is naturally recursive (trees, graphs,");
        System.out.printf("  %-14s %s%n", "",              "divide-and-conquer, mathematical induction).");
        System.out.printf("  %-14s %s%n", "",              "Input size is bounded and stack depth is safe.");
        System.out.println();
        System.out.printf("  %-14s %s%n", "USE ITERATION", "Problem is sequential or array-based.");
        System.out.printf("  %-14s %s%n", "",              "Input size is large or unbounded.");
        System.out.printf("  %-14s %s%n", "",              "Performance is critical (tight inner loops).");
        System.out.println();

        // Live demo: compute sum(1..n) both ways and compare results and timing.
        System.out.println("  LIVE DEMO - sum(1..n) computed both ways:");
        System.out.println(SUB_SEP);
        System.out.printf("  %-6s %-16s %-16s %-14s %-14s%n",
                "n", "recursive result", "iterative result", "recursive ns", "iterative ns");
        System.out.println("  " + "-".repeat(66));

        int[] testValues = {10, 100, 1000, 5000};
        for (int n : testValues) {
            // Time the recursive version
            long t0 = System.nanoTime();
            long recResult = sumRecursive(n);
            long recNs = System.nanoTime() - t0;

            // Time the iterative version
            long t1 = System.nanoTime();
            long iterResult = sumIterative(n);
            long iterNs = System.nanoTime() - t1;

            // Verify both produce the same answer — they must.
            String match = (recResult == iterResult) ? "" : " MISMATCH!";
            System.out.printf("  %-6d %-16d %-16d %-14d %-14d%s%n",
                    n, recResult, iterResult, recNs, iterNs, match);
        }
        System.out.println();
        System.out.println("  Both produce identical results. Timing varies by JVM warmup.");
        System.out.println("  For n=5000, recursion uses ~5000 stack frames; iteration uses 1.");
        System.out.println();
    }

    /**
     * Computes the sum of integers from 1 to {@code n} using recursion.
     *
     * <p>This is a clean, readable recursive formulation: the sum of 1..n is
     * {@code n} plus the sum of 1..(n-1). The base case is {@code n == 0},
     * which contributes nothing to the sum.</p>
     *
     * @param n the upper bound of the sum; must be non-negative
     * @return the sum {@code 1 + 2 + ... + n}
     */
    private static long sumRecursive(int n) {
        // Base case: sum of an empty range is 0.
        if (n == 0) return 0L;

        // Recursive case: n contributes itself, plus the sum of everything below it.
        return n + sumRecursive(n - 1);
    }

    /**
     * Computes the sum of integers from 1 to {@code n} using iteration.
     *
     * <p>A simple loop accumulates the total. No stack frames are allocated
     * beyond the single frame for this method itself. This is the preferred
     * approach for large {@code n} where recursion would risk stack overflow.</p>
     *
     * @param n the upper bound of the sum; must be non-negative
     * @return the sum {@code 1 + 2 + ... + n}
     */
    private static long sumIterative(int n) {
        long total = 0L;
        // Each iteration adds the current value of i to the running total.
        // The loop variable i makes progress explicit: it increments by 1 each step.
        for (int i = 1; i <= n; i++) {
            total += i;
        }
        return total;
    }

    // =========================================================================
    // CONCEPT 6 - MEMOIZATION
    // =========================================================================

    /**
     * Demonstrates memoization by comparing naive Fibonacci (exponential call
     * count) against memoized Fibonacci (linear call count), printing a side-by-side
     * table that makes the performance difference concrete and measurable.
     *
     * <p>The call counter technique — a single-element {@code int[]} array passed
     * by reference — allows the recursive methods to increment a shared counter
     * without needing a field or a wrapper class.</p>
     */
    private static void explainMemoization() {
        printSection("CONCEPT 6 - MEMOIZATION");

        System.out.println("  MEMOIZATION: cache the result of each unique call the first time.");
        System.out.println("  On subsequent calls with the same argument, return the cached result.");
        System.out.println("  No recomputation. No further recursion. O(1) cache lookup.");
        System.out.println();

        System.out.println("  WHY naive Fibonacci is slow:");
        System.out.println(SUB_SEP);
        System.out.println("  fib(5) call tree (each node = one call):");
        System.out.println();
        System.out.println("                    fib(5)");
        System.out.println("                  /        \\");
        System.out.println("              fib(4)       fib(3)");
        System.out.println("             /     \\       /    \\");
        System.out.println("          fib(3) fib(2) fib(2) fib(1)");
        System.out.println("          / \\     / \\    / \\");
        System.out.println("       fib(2) fib(1) ...  ...");
        System.out.println();
        System.out.println("  fib(3) computed TWICE, fib(2) THREE times, fib(1) FIVE times.");
        System.out.println("  Total calls: O(2^n) — exponential.");
        System.out.println();

        System.out.println("  HOW memoization fixes it:");
        System.out.println(SUB_SEP);
        System.out.println("  First call to fib(k): compute normally, store result in cache.");
        System.out.println("  Any later call to fib(k): return cache.get(k) immediately.");
        System.out.println("  Each unique sub-problem is solved EXACTLY ONCE.");
        System.out.println("  Total calls: O(n) — linear.");
        System.out.println();

        System.out.println("  CALL COUNT COMPARISON:");
        System.out.println(SUB_SEP);
        System.out.printf("  %-6s %-12s %-14s %-14s %-10s%n",
                "n", "fib(n)", "naive calls", "memo calls", "ratio");
        System.out.println("  " + "-".repeat(56));

        for (int n = 0; n <= 20; n++) {
            // Naive: fresh call counter per n
            int[] naiveCount = {0};
            long naiveResult = naiveFib(n, naiveCount);

            // Memoized: fresh cache and counter per n so counts are directly comparable
            int[] memoCount = {0};
            Map<Integer, Long> cache = new HashMap<>();
            long memoResult = memoFib(n, cache, memoCount);

            // Sanity check: both algorithms must agree on the answer
            if (naiveResult != memoResult) {
                System.out.println("  ERROR: result mismatch at n=" + n);
                continue;
            }

            // Ratio shows how many times more work the naive version does
            double ratio = memoCount[0] == 0 ? 1.0 : (double) naiveCount[0] / memoCount[0];

            System.out.printf("  %-6d %-12d %-14d %-14d %.1fx%n",
                    n, naiveResult, naiveCount[0], memoCount[0], ratio);
        }

        System.out.println();
        System.out.println("  OBSERVATIONS:");
        System.out.println("    - Naive call count roughly DOUBLES with each increment of n -> O(2^n).");
        System.out.println("    - Memo call count grows by ~2 per increment of n -> O(n).");
        System.out.println("    - At n=20, naive makes ~2 million calls; memo makes ~39.");
        System.out.println();
        System.out.println("  TRADE-OFF:");
        System.out.println("    Memoization trades MEMORY for TIME.");
        System.out.println("    Space: O(n) to store n cached values in the HashMap.");
        System.out.println("    Time:  O(n) — each unique sub-problem solved exactly once.");
        System.out.println();
        System.out.println("  MEMOIZATION vs DYNAMIC PROGRAMMING:");
        System.out.println("    Memoization   = top-down: start from fib(n), recurse, cache on the way.");
        System.out.println("    Dynamic prog. = bottom-up: start from fib(0), build up to fib(n) in a loop.");
        System.out.println("    Both achieve O(n) time. Bottom-up avoids recursion overhead entirely.");
        System.out.println();
    }

    /**
     * Computes the nth Fibonacci number using naive recursion, counting every call.
     *
     * <p>The single-element array trick allows the recursive method to mutate
     * the counter without needing a mutable field or a wrapper object. This
     * reveals the exponential call count that makes naive Fibonacci impractical
     * for large {@code n}.</p>
     *
     * <p>Time complexity: O(2^n). Space complexity: O(n) stack depth.</p>
     *
     * @param n         the Fibonacci index; must be non-negative
     * @param callCount a single-element array; element [0] is incremented on each call
     * @return the nth Fibonacci number: 0, 1, 1, 2, 3, 5, 8, 13, ...
     */
    private static long naiveFib(int n, int[] callCount) {
        // Count every invocation — this is what reveals the exponential explosion.
        callCount[0]++;

        // Base cases: the Fibonacci sequence is anchored at these two values.
        if (n <= 1) return n;

        // Recursive case: each call spawns TWO sub-calls, doubling the work at each level.
        // fib(n-1) and fib(n-2) overlap heavily — they recompute the same sub-problems.
        return naiveFib(n - 1, callCount) + naiveFib(n - 2, callCount);
    }

    /**
     * Computes the nth Fibonacci number using memoization (top-down dynamic programming).
     *
     * <p>Before computing, the cache is checked. If the result is already stored,
     * it is returned immediately without any further recursion. Otherwise the
     * result is computed, stored in the cache, and then returned. Each unique
     * sub-problem is solved exactly once.</p>
     *
     * <p>Time complexity: O(n). Space complexity: O(n) for the cache.</p>
     *
     * @param n         the Fibonacci index; must be non-negative
     * @param cache     a map from Fibonacci index to previously computed values;
     *                  pass a fresh {@link HashMap} for each top-level call
     * @param callCount a single-element array; element [0] is incremented on each call
     *                  (including cache hits) to make the call count measurable
     * @return the nth Fibonacci number
     */
    private static long memoFib(int n, Map<Integer, Long> cache, int[] callCount) {
        // Count every invocation — even cache hits count as one call.
        callCount[0]++;

        // Base cases: anchors of the Fibonacci sequence.
        if (n <= 1) return n;

        // CACHE CHECK: if fib(n) was already computed, return it immediately.
        // This is the key step that eliminates redundant sub-tree recomputation.
        if (cache.containsKey(n)) {
            return cache.get(n); // O(1) lookup — no further recursion
        }

        // COMPUTE: first time we encounter this n, recurse normally.
        long result = memoFib(n - 1, cache, callCount) + memoFib(n - 2, cache, callCount);

        // STORE: save the result so any future call for the same n is a cache hit.
        cache.put(n, result);

        return result;
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
     *
     * <p>Centralising formatting logic here means changing the visual style
     * requires editing only this one method — the DRY principle (Don't Repeat
     * Yourself). Every concept method calls this instead of duplicating the
     * separator logic.</p>
     *
     * @param title the section title to display inside the header
     */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        // Centre the title within the separator width for visual balance.
        int padding = (SEPARATOR.length() - title.length() - 2) / 2;
        String pad = " ".repeat(Math.max(0, padding));
        System.out.println(pad + " " + title);
        System.out.println(SEPARATOR);
    }
}
