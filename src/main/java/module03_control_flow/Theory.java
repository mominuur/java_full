package module03_control_flow;

/**
 * Module 03 – Control Flow: Theory and Live Demonstrations
 *
 * <p>This class walks through every major control-flow construct available in Java 21.
 * Each concept lives in its own private static method so the reader can study one idea
 * at a time without noise from unrelated code.  Run {@link #main(String[])} to see all
 * output in sequence.
 *
 * <p>Concepts covered:
 * <ol>
 *   <li>if / else-if / else</li>
 *   <li>Traditional switch statement (with fall-through)</li>
 *   <li>Switch expression – arrow syntax (Java 14+)</li>
 *   <li>while loop</li>
 *   <li>do-while loop</li>
 *   <li>Classic for loop</li>
 *   <li>Enhanced for-each loop</li>
 *   <li>break, continue, and labelled break</li>
 * </ol>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Theory {

    // -----------------------------------------------------------------------
    // Utility constants and helpers
    // -----------------------------------------------------------------------

    /**
     * Visual separator printed between sections so the console output is easy
     * to scan.  A constant is used (rather than a literal) so the width can be
     * changed in exactly one place.
     */
    private static final String SEPARATOR = "=".repeat(60);

    /**
     * Prints a clearly visible section header to {@link System#out}.
     *
     * <p>Using a dedicated helper keeps every section-start consistent and
     * avoids repeating the same three print calls throughout {@code main}.
     *
     * @param title the human-readable name of the section being introduced
     */
    private static void printSection(String title) {
        System.out.println("\n" + SEPARATOR);
        System.out.println("  " + title);
        System.out.println(SEPARATOR);
    }

    // -----------------------------------------------------------------------
    // Entry point
    // -----------------------------------------------------------------------

    /**
     * Application entry point.  Calls each concept method in a logical
     * teaching order – simpler constructs first, more nuanced ones later.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        explainIfElse();
        explainSwitchStatement();
        explainSwitchExpression();
        explainWhileLoop();
        explainDoWhile();
        explainForLoop();
        explainForEach();
        explainBreakContinue();
    }

    // -----------------------------------------------------------------------
    // 1. if / else-if / else
    // -----------------------------------------------------------------------

    /**
     * Demonstrates the anatomy of an {@code if} / {@code else if} / {@code else} chain.
     *
     * <p><b>How it works:</b>
     * <ul>
     *   <li>Java evaluates conditions top-to-bottom and enters the <em>first</em>
     *       branch whose condition is {@code true}.</li>
     *   <li>All remaining branches are skipped – only one branch ever executes.</li>
     *   <li>The trailing {@code else} is a catch-all; it runs when every condition
     *       above it was {@code false}.</li>
     * </ul>
     *
     * <p>Live demo: maps a numeric score to a letter grade.
     */
    private static void explainIfElse() {
        printSection("1. if / else-if / else");

        System.out.println("Anatomy:");
        System.out.println("  if (condition)        <- evaluated first");
        System.out.println("  else if (condition)   <- evaluated only when all above are false");
        System.out.println("  else                  <- runs when NO condition above was true");

        System.out.println("\n--- Live demo: score -> grade ---");

        // Array of representative scores to show every branch in action.
        int[] scores = {95, 82, 71, 60, 45};

        for (int score : scores) {
            String grade;

            if (score >= 90) {
                // Highest band – checked first so lower bands never fire for 90+.
                grade = "A";
            } else if (score >= 80) {
                // Only reached when score < 90, so the range is implicitly 80-89.
                grade = "B";
            } else if (score >= 70) {
                grade = "C";
            } else if (score >= 60) {
                grade = "D";
            } else {
                // Catch-all: anything below 60 is a failing grade.
                grade = "F";
            }

            System.out.printf("  score=%-3d  ->  grade=%s%n", score, grade);
        }

        // WHY use else-if instead of separate ifs?
        // Separate ifs would evaluate every condition even after a match is found,
        // which is both wasteful and can produce multiple outputs for one value.
        System.out.println("\nKey insight: only ONE branch executes per evaluation.");
    }

    // -----------------------------------------------------------------------
    // 2. Traditional switch statement
    // -----------------------------------------------------------------------

    /**
     * Demonstrates the traditional {@code switch} statement, including:
     * <ul>
     *   <li>Basic case matching</li>
     *   <li>Intentional fall-through (multiple cases sharing one body)</li>
     *   <li>The {@code break} keyword that stops fall-through</li>
     *   <li>The {@code default} case as a safety net</li>
     * </ul>
     *
     * <p>Fall-through is a double-edged sword: it enables compact grouping of
     * cases but is a common source of bugs when {@code break} is accidentally
     * omitted.  Java 14+ switch expressions eliminate this risk entirely.
     */
    private static void explainSwitchStatement() {
        printSection("2. Traditional switch statement");

        System.out.println("Anatomy:");
        System.out.println("  switch (expression) {");
        System.out.println("    case VALUE:  <- if expression == VALUE, jump here");
        System.out.println("      ...        <- execution continues downward (fall-through!)");
        System.out.println("      break;     <- stops fall-through; exits the switch");
        System.out.println("    default:     <- runs when no case matched");
        System.out.println("  }");

        // --- Demo 1: day-of-week with intentional fall-through grouping ---
        System.out.println("\n--- Demo 1: day type (fall-through used intentionally) ---");

        // WHY fall-through here? Saturday and Sunday share the same label,
        // so we let Saturday fall into Sunday's case rather than duplicating code.
        String[] days = {"Monday", "Saturday", "Sunday", "Wednesday", "Holiday"};

        for (String day : days) {
            String type;
            switch (day) {
                case "Saturday": // fall-through intentional – no break
                case "Sunday":
                    type = "Weekend";
                    break;
                case "Monday":
                case "Tuesday":
                case "Wednesday":
                case "Thursday":
                case "Friday":
                    type = "Weekday";
                    break;
                default:
                    // Handles any value not listed above – defensive programming.
                    type = "Unknown";
            }
            System.out.printf("  %-10s -> %s%n", day, type);
        }

        // --- Demo 2: accidental fall-through to show the danger ---
        System.out.println("\n--- Demo 2: accidental fall-through (missing break) ---");
        int code = 1;
        System.out.println("  switch on code=" + code + " (break omitted from case 1):");
        switch (code) {
            case 1:
                System.out.println("    case 1 matched");
                // WHY no break? To demonstrate that execution falls into case 2.
                // In real code this would almost certainly be a bug.
            case 2:
                System.out.println("    case 2 also ran  <- fall-through!");
                break;
            case 3:
                System.out.println("    case 3 ran");
                break;
            default:
                System.out.println("    default ran");
        }
    }

    // -----------------------------------------------------------------------
    // 3. Switch expression (Java 14+)
    // -----------------------------------------------------------------------

    /**
     * Demonstrates the modern switch <em>expression</em> introduced as a
     * standard feature in Java 14.
     *
     * <p>Key differences from the traditional switch statement:
     * <ul>
     *   <li><b>Arrow ({@code ->}) syntax</b> – no fall-through, no {@code break} needed.</li>
     *   <li><b>Yields a value</b> – the entire expression can be assigned to a variable.</li>
     *   <li><b>Exhaustiveness</b> – the compiler enforces that all possible values are
     *       covered (either via explicit cases or a {@code default} arm).</li>
     * </ul>
     */
    private static void explainSwitchExpression() {
        printSection("3. Switch expression (Java 14+ arrow syntax)");

        System.out.println("Anatomy:");
        System.out.println("  String result = switch (expression) {");
        System.out.println("    case VALUE1 -> \"result A\";   <- no break, no fall-through");
        System.out.println("    case VALUE2 -> \"result B\";");
        System.out.println("    default     -> \"result C\";   <- compiler requires exhaustiveness");
        System.out.println("  };");

        System.out.println("\n--- Demo: season from month number ---");

        int[] months = {1, 4, 7, 10, 13};

        for (int month : months) {
            // WHY switch expression here?
            // We need a value (season) based on month – the expression form is
            // cleaner than a statement + mutable variable, and the compiler
            // guarantees we handle every case.
            String season = switch (month) {
                case 12, 1, 2  -> "Winter";
                case 3,  4, 5  -> "Spring";
                case 6,  7, 8  -> "Summer";
                case 9, 10, 11 -> "Autumn";
                // default handles invalid months gracefully.
                default        -> "Invalid month (" + month + ")";
            };

            System.out.printf("  month=%-2d  ->  %s%n", month, season);
        }

        System.out.println("\n--- Comparison: traditional vs expression ---");
        System.out.println("  Traditional: mutable variable + break in every case + fall-through risk");
        System.out.println("  Expression : immutable result + no break + no fall-through + compiler-checked");
    }

    // -----------------------------------------------------------------------
    // 4. while loop
    // -----------------------------------------------------------------------

    /**
     * Demonstrates the {@code while} loop.
     *
     * <p><b>Mechanics:</b> the condition is evaluated <em>before</em> the body
     * executes.  If the condition is {@code false} on the very first check, the
     * body never runs at all.
     *
     * <p>Also explains the infinite-loop risk and how to avoid it.
     *
     * <p>Live demo: countdown from 5 to 1.
     */
    private static void explainWhileLoop() {
        printSection("4. while loop");

        System.out.println("Anatomy:");
        System.out.println("  while (condition) {   <- condition checked BEFORE body");
        System.out.println("    body                <- skipped entirely if condition starts false");
        System.out.println("    update variable!    <- MUST progress toward false or loop is infinite");
        System.out.println("  }");

        // --- Demo: countdown ---
        System.out.println("\n--- Demo: countdown from 5 ---");
        int count = 5;

        // WHY while here instead of for?
        // The termination condition (count > 0) is conceptually a "keep going while
        // true" guard, which reads more naturally as a while loop.
        while (count > 0) {
            System.out.println("  count = " + count);
            count--; // progress toward false – without this we loop forever
        }
        System.out.println("  Liftoff!");

        // --- Infinite loop risk ---
        System.out.println("\n--- Infinite loop risk ---");
        System.out.println("  // DANGER – never do this:");
        System.out.println("  // int x = 1;");
        System.out.println("  // while (x > 0) { x++; }  <- x grows, condition never false");
        System.out.println("  Always ensure the loop variable moves toward the exit condition.");

        // --- while with a condition that is false from the start ---
        System.out.println("\n--- Condition false from the start: body never runs ---");
        int n = 0;
        while (n > 10) {
            // This body is unreachable because n=0 fails n>10 immediately.
            System.out.println("  This line never prints.");
        }
        System.out.println("  Loop body was skipped (n=" + n + " is not > 10).");
    }

    // -----------------------------------------------------------------------
    // 5. do-while loop
    // -----------------------------------------------------------------------

    /**
     * Demonstrates the {@code do-while} loop and contrasts it with {@code while}.
     *
     * <p><b>Key distinction:</b> the condition is evaluated <em>after</em> the body,
     * so the body is guaranteed to execute at least once regardless of the condition.
     *
     * <p>Typical use-case: input validation loops where you must prompt the user
     * at least once before you can check whether the input is valid.
     */
    private static void explainDoWhile() {
        printSection("5. do-while loop");

        System.out.println("Anatomy:");
        System.out.println("  do {");
        System.out.println("    body   <- runs FIRST, before condition is ever checked");
        System.out.println("  } while (condition);  <- checked AFTER body; semicolon required");

        // --- Demo 1: body runs at least once even when condition is false ---
        System.out.println("\n--- Demo 1: condition false from the start ---");

        int value = 100; // already fails value < 5

        // WHY do-while? To prove the body executes before the condition is tested.
        do {
            System.out.println("  do-while body ran with value=" + value);
        } while (value < 5); // false immediately, but body already ran once

        System.out.println("  Loop ended (condition was false, but body ran once).");

        // --- Demo 2: contrast – while skips body when condition is false ---
        System.out.println("\n--- Demo 2: equivalent while loop (body is skipped) ---");
        value = 100;
        while (value < 5) {
            // This body never executes because the condition is false from the start.
            System.out.println("  while body ran  <- you will NOT see this line");
        }
        System.out.println("  while loop body was skipped entirely.");

        // --- Demo 3: practical countdown with do-while ---
        System.out.println("\n--- Demo 3: countdown using do-while ---");
        int countdown = 3;
        do {
            System.out.println("  T-minus " + countdown);
            countdown--;
        } while (countdown > 0);
        System.out.println("  Ignition!");
    }

    // -----------------------------------------------------------------------
    // 6. Classic for loop
    // -----------------------------------------------------------------------

    /**
     * Demonstrates the classic {@code for} loop and its three-part header.
     *
     * <p><b>Header anatomy:</b>
     * <pre>
     *   for ( init ; condition ; update )
     *        ^^^^   ^^^^^^^^^   ^^^^^^
     *        runs   checked     runs after
     *        once   before      each iteration
     *               each iter
     * </pre>
     *
     * <p>Live demo: summing integers 1 through 10.
     */
    private static void explainForLoop() {
        printSection("6. Classic for loop");

        System.out.println("Anatomy:");
        System.out.println("  for (init; condition; update) {");
        System.out.println("    //  ^^^^  ^^^^^^^^^  ^^^^^^");
        System.out.println("    //  once  per-iter   after body");
        System.out.println("  }");

        // --- Demo: sum 1 to 10 ---
        System.out.println("\n--- Demo: sum of 1 to 10 ---");

        int sum = 0;

        // WHY for here?
        // We know the exact iteration count (1 to 10) up front.
        // The for loop keeps init, condition, and update in one visible line,
        // making the loop's intent immediately clear.
        for (int i = 1; i <= 10; i++) {
            sum += i; // accumulate running total
            System.out.printf("  i=%-2d  running sum=%-3d%n", i, sum);
        }

        System.out.println("  Final sum = " + sum + "  (expected: 55)");

        // --- Reverse iteration ---
        System.out.println("\n--- Demo: reverse iteration (update uses --) ---");
        for (int i = 5; i >= 1; i--) {
            System.out.print("  " + i);
        }
        System.out.println("  <- reversed");

        // --- Multiple variables in one for header ---
        System.out.println("\n--- Demo: two variables in one for header ---");
        for (int lo = 0, hi = 10; lo < hi; lo++, hi--) {
            // WHY? Shows that init and update can manage multiple variables,
            // useful for two-pointer algorithms.
            System.out.printf("  lo=%-2d  hi=%-2d%n", lo, hi);
        }
    }

    // -----------------------------------------------------------------------
    // 7. Enhanced for-each loop
    // -----------------------------------------------------------------------

    /**
     * Demonstrates the enhanced {@code for-each} loop for iterating over arrays
     * and any {@link Iterable}.
     *
     * <p><b>Advantages over classic for:</b>
     * <ul>
     *   <li>No index variable to manage – eliminates off-by-one errors.</li>
     *   <li>Reads as plain English: "for each element in collection".</li>
     * </ul>
     *
     * <p><b>Limitation:</b> you cannot modify the array through the loop variable,
     * and you do not have access to the current index without a separate counter.
     *
     * <p>Live demo: iterating an {@code int[]} and finding the maximum value.
     */
    private static void explainForEach() {
        printSection("7. Enhanced for-each loop");

        System.out.println("Anatomy:");
        System.out.println("  for (Type element : collection) {");
        System.out.println("    // element is a copy of each item in turn");
        System.out.println("    // no index, no bounds check, no off-by-one risk");
        System.out.println("  }");

        int[] numbers = {34, 7, 23, 89, 12, 56, 3, 78};

        // --- Demo 1: print every element ---
        System.out.println("\n--- Demo 1: print all elements ---");
        System.out.print("  Elements: ");
        for (int num : numbers) {
            // 'num' is a fresh copy of each array slot – modifying it does NOT
            // change the original array, which is why for-each is read-only safe.
            System.out.print(num + " ");
        }
        System.out.println();

        // --- Demo 2: find the maximum ---
        System.out.println("\n--- Demo 2: find maximum value ---");

        // Seed max with the smallest possible int so any real value beats it.
        int max = Integer.MIN_VALUE;

        for (int num : numbers) {
            if (num > max) {
                max = num; // update max whenever we find a larger value
            }
        }

        System.out.println("  Array  : " + java.util.Arrays.toString(numbers));
        System.out.println("  Maximum: " + max);

        // --- Limitation reminder ---
        System.out.println("\n--- Limitation: no index access ---");
        System.out.println("  If you need the index, use a classic for loop instead:");
        System.out.println("  for (int i = 0; i < arr.length; i++) { ... arr[i] ... }");
    }

    // -----------------------------------------------------------------------
    // 8. break, continue, and labelled break
    // -----------------------------------------------------------------------

    /**
     * Demonstrates {@code break}, {@code continue}, and labelled {@code break}.
     *
     * <p><b>continue</b> – skips the rest of the current iteration and jumps
     * straight to the next condition check (or update step in a for loop).
     *
     * <p><b>break</b> – exits the innermost enclosing loop or switch immediately.
     *
     * <p><b>Labelled break</b> – exits a specific outer loop by name, avoiding
     * the need for a boolean flag variable when breaking out of nested loops.
     */
    private static void explainBreakContinue() {
        printSection("8. break, continue, and labelled break");

        // ---- continue ----
        System.out.println("--- continue: skip even numbers ---");
        System.out.print("  Odd numbers 1-10: ");

        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                // WHY continue? We want to skip even numbers without nesting
                // the print inside an else block – continue keeps the code flat.
                continue; // jump to i++ immediately
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // ---- break ----
        System.out.println("\n--- break: stop when first multiple of 7 found ---");

        for (int i = 1; i <= 100; i++) {
            if (i % 7 == 0) {
                System.out.println("  First multiple of 7 in 1-100: " + i);
                // WHY break? Once we have the answer there is no reason to keep
                // iterating through the remaining 93 numbers – break is efficient.
                break; // exit the loop immediately
            }
        }

        // ---- labelled break ----
        System.out.println("\n--- labelled break: exit nested loop directly ---");
        System.out.println("  Searching a 4x4 grid for value 9:");

        int[][] grid = {
            {1,  2,  3,  4},
            {5,  6,  7,  8},
            {9, 10, 11, 12},
            {13,14, 15, 16}
        };

        int target = 9;
        int foundRow = -1, foundCol = -1;

        // The label 'outerLoop' marks the outer for so that the labelled break
        // inside the inner for can exit BOTH loops at once.
        // WHY labelled break instead of a boolean flag?
        // It is more direct – no extra variable, no extra condition check per iteration.
        outerLoop:
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                System.out.printf("    checking grid[%d][%d]=%d%n", row, col, grid[row][col]);
                if (grid[row][col] == target) {
                    foundRow = row;
                    foundCol = col;
                    break outerLoop; // exits BOTH the inner and outer for loops
                }
            }
        }

        if (foundRow != -1) {
            System.out.printf("  Found %d at row=%d, col=%d%n", target, foundRow, foundCol);
        } else {
            System.out.println("  Value " + target + " not found in grid.");
        }

        // ---- summary ----
        System.out.println("\n--- Summary ---");
        System.out.println("  continue      -> skip current iteration, keep looping");
        System.out.println("  break         -> exit the innermost loop/switch");
        System.out.println("  break <label> -> exit a specific outer loop by name");
    }
}
