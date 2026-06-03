package module03_control_flow;

/**
 * Module 03 — Control Flow Examples
 *
 * <p>Demonstrates every major control-flow construct available in Java 21:
 * <ul>
 *   <li>if / else-if / else chains</li>
 *   <li>Traditional {@code switch} statement with fall-through</li>
 *   <li>Switch expression with arrow-case syntax (Java 14+)</li>
 *   <li>{@code while} loop</li>
 *   <li>{@code do-while} loop</li>
 *   <li>Classic {@code for} loop</li>
 *   <li>Enhanced {@code for-each} loop</li>
 *   <li>{@code break}, {@code continue}, and labelled {@code break}</li>
 * </ul>
 *
 * <p>Run the {@link #main(String[])} method directly — no framework required.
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
     * Runs all control-flow demonstrations in sequence.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        showIfElse();
        showSwitchStatement();
        showSwitchExpression();
        showWhileLoop();
        showDoWhile();
        showForLoop();
        showForEach();
        showBreakContinue();
    }

    // -------------------------------------------------------------------------
    // Utility
    // -------------------------------------------------------------------------

    /**
     * Prints a formatted section header to {@link System#out} so that each
     * demonstration is visually separated in the console output.
     *
     * @param title the section title to display
     */
    private static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  " + title);
        System.out.println("=".repeat(55));
    }

    // -------------------------------------------------------------------------
    // 1. if / else-if / else — grade classifier
    // -------------------------------------------------------------------------

    /**
     * Demonstrates an {@code if-else-if} chain by classifying several integer
     * scores into letter grades.
     *
     * <p>Grading scale:
     * <pre>
     *   90 – 100  →  A
     *   80 –  89  →  B
     *   70 –  79  →  C
     *   60 –  69  →  D
     *    0 –  59  →  F
     * </pre>
     */
    private static void showIfElse() {
        printHeader("1. if / else-if / else — Grade Classifier");

        int[] scores = {95, 83, 74, 61, 45, 100, 59};

        for (int score : scores) {
            String grade;

            if (score >= 90) {
                grade = "A";                        // Excellent
            } else if (score >= 80) {
                grade = "B";                        // Above average
            } else if (score >= 70) {
                grade = "C";                        // Average
            } else if (score >= 60) {
                grade = "D";                        // Below average
            } else {
                grade = "F";                        // Failing
            }

            System.out.printf("  Score: %3d  ->  Grade: %s%n", score, grade);
        }
    }

    // -------------------------------------------------------------------------
    // 2. Traditional switch statement — day-of-week with fall-through
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the traditional {@code switch} statement, including
     * intentional fall-through to group Saturday and Sunday under a single
     * "Weekend" label.
     *
     * <p>Days are represented as integers 1 (Monday) through 7 (Sunday).
     */
    private static void showSwitchStatement() {
        printHeader("2. Traditional switch Statement — Day of Week");

        for (int day = 1; day <= 7; day++) {
            String dayName;
            String type;

            // Resolve the full day name — no fall-through needed here
            switch (day) {
                case 1:  dayName = "Monday";    break;
                case 2:  dayName = "Tuesday";   break;
                case 3:  dayName = "Wednesday"; break;
                case 4:  dayName = "Thursday";  break;
                case 5:  dayName = "Friday";    break;
                case 6:  dayName = "Saturday";  break;
                case 7:  dayName = "Sunday";    break;
                default: dayName = "Unknown";   break;
            }

            // Fall-through demo: cases 6 and 7 share the same body
            switch (day) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    type = "Weekday";   // Mon–Fri all fall through to here
                    break;
                case 6:                 // Saturday — intentional fall-through
                case 7:
                    type = "Weekend";   // Saturday and Sunday share this label
                    break;
                default:
                    type = "Unknown";
                    break;
            }

            System.out.printf("  Day %d: %-12s [%s]%n", day, dayName, type);
        }
    }

    // -------------------------------------------------------------------------
    // 3. Switch expression — arrow syntax (Java 14+)
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the modern switch <em>expression</em> introduced in Java 14
     * and made permanent in Java 16.  Arrow-case syntax eliminates fall-through
     * and the result is assigned directly to a variable.
     *
     * <p>The same day-of-week mapping is used so the output can be compared
     * directly with {@link #showSwitchStatement()}.
     */
    private static void showSwitchExpression() {
        printHeader("3. Switch Expression — Arrow Syntax");

        for (int day = 1; day <= 7; day++) {

            // The entire switch is an expression; its value is assigned to dayName
            String dayName = switch (day) {
                case 1 -> "Monday";
                case 2 -> "Tuesday";
                case 3 -> "Wednesday";
                case 4 -> "Thursday";
                case 5 -> "Friday";
                case 6 -> "Saturday";
                case 7 -> "Sunday";
                default -> "Unknown";   // exhaustive default required
            };

            // Multiple labels in a single arrow-case group Sat + Sun
            String type = switch (day) {
                case 1, 2, 3, 4, 5 -> "Weekday";   // comma-separated labels
                case 6, 7           -> "Weekend";
                default             -> "Unknown";
            };

            System.out.printf("  Day %d: %-12s [%s]%n", day, dayName, type);
        }
    }

    // -------------------------------------------------------------------------
    // 4. while loop — countdown + number-guessing simulation
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the {@code while} loop with two scenarios:
     * <ol>
     *   <li>A simple countdown from 10 to 1.</li>
     *   <li>A simulated number-guessing game where the "guess" increments each
     *       round until it matches the secret number — showing how a
     *       {@code while} loop continues as long as a condition is true.</li>
     * </ol>
     */
    private static void showWhileLoop() {
        printHeader("4. while Loop — Countdown & Number-Guessing Simulation");

        // --- Countdown 10 → 1 ---
        System.out.println("  Countdown:");
        int count = 10;
        while (count >= 1) {
            System.out.print("  " + count);
            count--;                    // decrement to avoid infinite loop
            if (count >= 1) System.out.print(" -> ");
        }
        System.out.println("\n  Liftoff!");

        // --- Number-guessing simulation ---
        System.out.println("\n  Number-Guessing Simulation:");
        final int secret = 7;           // the number to be guessed
        int guess = 1;                  // start guessing from 1
        int attempts = 0;

        while (guess != secret) {
            System.out.printf("  Attempt %d: guessing %d — too %s%n",
                    ++attempts, guess, guess < secret ? "low" : "high");
            guess++;                    // naive linear search upward
        }
        System.out.printf("  Attempt %d: guessing %d — correct! Found in %d attempt(s).%n",
                ++attempts, guess, attempts);
    }

    // -------------------------------------------------------------------------
    // 5. do-while loop — menu simulation
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the {@code do-while} loop by simulating a text-based menu.
     *
     * <p>The key characteristic of {@code do-while} is that the body executes
     * <em>at least once</em> before the condition is evaluated — ideal for
     * menus that must be displayed before the user can make a choice.
     *
     * <p>The simulation cycles through a predefined sequence of choices
     * (1, 2, 3, then 0 to quit) to mimic user input without requiring
     * interactive {@link java.util.Scanner} input.
     */
    private static void showDoWhile() {
        printHeader("5. do-while Loop — Menu Simulation");

        // Simulated user choices: 1, 2, 3, then 0 (quit)
        int[] simulatedChoices = {1, 2, 3, 0};
        int choiceIndex = 0;
        int choice;

        do {
            // Menu is always printed at least once — the do-while guarantee
            System.out.println("  +---------------------------+");
            System.out.println("  |  1. New Game              |");
            System.out.println("  |  2. Load Game             |");
            System.out.println("  |  3. Settings              |");
            System.out.println("  |  0. Quit                  |");
            System.out.println("  +---------------------------+");

            choice = simulatedChoices[choiceIndex++];   // simulate user input
            System.out.println("  > Simulated choice: " + choice);

            switch (choice) {
                case 1 -> System.out.println("  Starting new game...");
                case 2 -> System.out.println("  Loading saved game...");
                case 3 -> System.out.println("  Opening settings...");
                case 0 -> System.out.println("  Exiting menu.");
                default -> System.out.println("  Invalid option, try again.");
            }
            System.out.println();

        } while (choice != 0);  // loop continues until the user chooses to quit
    }

    // -------------------------------------------------------------------------
    // 6. Classic for loop — multiplication table
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the classic {@code for} loop by printing a formatted
     * multiplication table for the numbers 1 through 5.
     *
     * <p>Two nested {@code for} loops are used: the outer loop iterates over
     * each multiplier (row), and the inner loop iterates over each
     * multiplicand (column).
     */
    private static void showForLoop() {
        printHeader("6. for Loop — Multiplication Table (1 – 5)");

        final int SIZE = 5;

        // Print column headers
        System.out.print("      ");
        for (int col = 1; col <= SIZE; col++) {
            System.out.printf("  x%-3d", col);  // column label
        }
        System.out.println();
        System.out.println("  " + "-".repeat(30));

        // Print each row of the table
        for (int row = 1; row <= SIZE; row++) {
            System.out.printf("  %-3d |", row);            // row label
            for (int col = 1; col <= SIZE; col++) {
                System.out.printf("  %-4d", row * col);    // product
            }
            System.out.println();
        }
    }

    // -------------------------------------------------------------------------
    // 7. Enhanced for-each loop — array statistics
    // -------------------------------------------------------------------------

    /**
     * Demonstrates the enhanced {@code for-each} loop by iterating over an
     * integer array and computing three aggregate statistics in a single pass:
     * <ul>
     *   <li>Maximum value</li>
     *   <li>Minimum value</li>
     *   <li>Sum (from which the average is derived)</li>
     * </ul>
     */
    private static void showForEach() {
        printHeader("7. for-each Loop — Array Statistics");

        int[] numbers = {34, 7, 23, 32, 5, 62, 18, 45, 11, 29};

        // Initialise accumulators with the first element to avoid Integer.MAX/MIN bias
        int max = numbers[0];
        int min = numbers[0];
        long sum = 0;

        // Single-pass computation using for-each — no index variable needed
        for (int n : numbers) {
            if (n > max) max = n;       // track running maximum
            if (n < min) min = n;       // track running minimum
            sum += n;                   // accumulate total
        }

        double average = (double) sum / numbers.length;

        System.out.print("  Array  : [");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) System.out.print(", ");
        }
        System.out.println("]");
        System.out.println("  Max    : " + max);
        System.out.println("  Min    : " + min);
        System.out.println("  Sum    : " + sum);
        System.out.printf("  Average: %.2f%n", average);
    }

    // -------------------------------------------------------------------------
    // 8. break, continue, labelled break
    // -------------------------------------------------------------------------

    /**
     * Demonstrates three advanced loop-control mechanisms:
     * <ol>
     *   <li><strong>continue</strong> — skips even numbers so only odd numbers
     *       in the range 1–15 are printed.</li>
     *   <li><strong>break</strong> — scans numbers 1–50 and stops as soon as
     *       the first value divisible by 7 is found.</li>
     *   <li><strong>Labelled break</strong> — exits both an inner and an outer
     *       loop simultaneously when a target cell is located in a 2-D grid,
     *       something a plain {@code break} cannot achieve.</li>
     * </ol>
     */
    private static void showBreakContinue() {
        printHeader("8. break, continue & Labelled break");

        // --- continue: print only odd numbers 1–15 ---
        System.out.println("  Odd numbers from 1 to 15 (continue skips evens):");
        System.out.print("  ");
        for (int i = 1; i <= 15; i++) {
            if (i % 2 == 0) continue;   // skip even numbers, jump to next iteration
            System.out.print(i + " ");
        }
        System.out.println();

        // --- break: find first multiple of 7 in 1–50 ---
        System.out.println("\n  First number divisible by 7 in range 1–50 (break on find):");
        for (int i = 1; i <= 50; i++) {
            if (i % 7 == 0) {
                System.out.println("  Found: " + i + " (checked " + i + " value(s))");
                break;                  // stop searching once the target is found
            }
        }

        // --- labelled break: exit nested loop when target cell is found ---
        System.out.println("\n  Labelled break — searching 2-D grid for value 42:");
        int[][] grid = {
            {10, 20, 30},
            {40, 42, 50},   // target 42 is at row 1, col 1
            {60, 70, 80}
        };
        int targetValue = 42;
        boolean found = false;

        outerLoop:                              // label applied to the outer for loop
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                System.out.printf("  Checking grid[%d][%d] = %d%n", row, col, grid[row][col]);
                if (grid[row][col] == targetValue) {
                    found = true;
                    break outerLoop;            // exits BOTH loops immediately
                }
            }
        }

        if (found) {
            System.out.println("  Target " + targetValue + " found — both loops exited via labelled break.");
        } else {
            System.out.println("  Target " + targetValue + " not found in grid.");
        }
    }
}
