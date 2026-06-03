package module27_best_practices;

import java.util.Optional;

/**
 * Module 27 – Best Practices Challenge
 *
 * <p>Five independent refactoring tasks that demonstrate clean-code principles:
 * <ol>
 *   <li><b>Magic Numbers → Constants</b>  – replace hard-coded literals with named constants.</li>
 *   <li><b>Null → Optional</b>            – replace a nullable return with {@link Optional}.</li>
 *   <li><b>Long Method → Small Methods</b>– decompose a monolithic method into focused helpers.</li>
 *   <li><b>Mutable → Immutable Class</b>  – redesign a mutable class so its state cannot change.</li>
 *   <li><b>Input Validation</b>           – guard public methods with {@link IllegalArgumentException}.</li>
 * </ol>
 *
 * <p><b>Instructions:</b> Each task section contains broken / smelly starter code followed by
 * a {@code TODO} comment.  Refactor the code in-place, then compare your solution with the
 * fully worked-out solution block at the bottom of this file.
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Challenge {

    // =========================================================================
    // TASK 1 – Replace magic numbers with named constants
    // =========================================================================

    /**
     * Calculates the area of a circle and checks whether a score is passing.
     *
     * <p><b>Problem:</b> the literals {@code 3.14159}, {@code 2}, and {@code 60} are magic numbers.
     *
     * <p><b>TODO:</b> declare {@code static final} constants for each literal and replace every
     * occurrence below.
     */
    static double circleArea(double radius) {
        return 3.14159 * radius * radius;   // magic: PI
    }

    static boolean isPassing(int score) {
        return score >= 60;                 // magic: PASSING_SCORE
    }


    // =========================================================================
    // TASK 2 – Replace null return with Optional<String>
    // =========================================================================

    /**
     * Looks up a username by numeric ID.
     *
     * <p><b>Problem:</b> returning {@code null} forces every caller to perform a null-check,
     * making {@link NullPointerException} easy to introduce.
     *
     * <p><b>TODO:</b> change the return type to {@code Optional<String>} and wrap the results
     * with {@link Optional#of} / {@link Optional#empty()}.
     */
    static String findUsername(int id) {
        if (id == 1) return "alice";
        if (id == 2) return "bob";
        return null;                        // smell: returning null
    }


    // =========================================================================
    // TASK 3 – Extract a long method into 3 smaller methods
    // =========================================================================

    /**
     * Generates a simple report string for a student.
     *
     * <p><b>Problem:</b> one method does three unrelated things – formatting the header,
     * computing the grade, and building the footer – making it hard to test or reuse.
     *
     * <p><b>TODO:</b> extract {@code buildHeader}, {@code computeGrade}, and {@code buildFooter}
     * as private helpers and call them from {@code generateReport}.
     */
    static String generateReport(String name, int score) {
        // --- header ---
        String header = "=== Student Report ===\nName: " + name;

        // --- grade ---
        String grade;
        if (score >= 90) grade = "A";
        else if (score >= 80) grade = "B";
        else if (score >= 70) grade = "C";
        else if (score >= 60) grade = "D";
        else grade = "F";

        // --- footer ---
        String footer = "Score: " + score + " | Grade: " + grade + "\n=====================";

        return header + "\n" + footer;
    }


    // =========================================================================
    // TASK 4 – Make a mutable class immutable
    // =========================================================================

    /**
     * Represents a point in 2-D space.
     *
     * <p><b>Problem:</b> {@code x} and {@code y} are public and mutable, so any code can alter
     * the object's state after construction, breaking encapsulation.
     *
     * <p><b>TODO:</b> make the fields {@code private final}, remove the setters, and ensure the
     * class itself is {@code final} so it cannot be sub-classed into a mutable variant.
     */
    static class Point {
        public int x;                       // smell: public mutable field
        public int y;

        Point(int x, int y) { this.x = x; this.y = y; }

        public void setX(int x) { this.x = x; }   // smell: setter breaks immutability
        public void setY(int y) { this.y = y; }

        public int getX() { return x; }
        public int getY() { return y; }
    }


    // =========================================================================
    // TASK 5 – Add input validation
    // =========================================================================

    /**
     * Divides {@code dividend} by {@code divisor} and returns the result.
     *
     * <p><b>Problem:</b> no guard against a zero divisor or a negative dividend, so callers
     * receive cryptic {@link ArithmeticException}s or silently wrong results.
     *
     * <p><b>TODO:</b> throw {@link IllegalArgumentException} with a descriptive message when
     * {@code divisor == 0} or {@code dividend < 0}.
     */
    static double divide(double dividend, double divisor) {
        return dividend / divisor;          // smell: no validation
    }


    // =========================================================================
    // main – smoke-test the starter code
    // =========================================================================

    /**
     * Entry point – runs each task with sample data so you can observe the before-state,
     * then refactor and re-run to verify the after-state.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        System.out.println("--- Task 1: Magic Numbers ---");
        System.out.println("Circle area r=5 : " + circleArea(5));
        System.out.println("Score 75 passing: " + isPassing(75));

        System.out.println("\n--- Task 2: Null vs Optional ---");
        System.out.println("ID 1 : " + findUsername(1));
        System.out.println("ID 99: " + findUsername(99));   // prints null before refactor

        System.out.println("\n--- Task 3: Long Method ---");
        System.out.println(generateReport("Alice", 87));

        System.out.println("\n--- Task 4: Mutable Class ---");
        Point p = new Point(3, 4);
        p.setX(99);                                         // mutation – should be impossible after refactor
        System.out.println("Point: " + p.getX() + ", " + p.getY());

        System.out.println("\n--- Task 5: Input Validation ---");
        System.out.println("10 / 2 = " + divide(10, 2));
        // divide(10, 0);                                   // uncomment to test after adding validation
    }
}

/*
 * =============================================================================
 * SOLUTION  (do not read until you have attempted the tasks above)
 * =============================================================================
 *
 * package module27_best_practices;
 *
 * import java.util.Optional;
 *
 * public class Challenge {
 *
 *     // ----- Task 1 constants -----
 *     private static final double PI            = 3.14159;
 *     private static final int    PASSING_SCORE = 60;
 *
 *     static double circleArea(double radius) {
 *         return PI * radius * radius;
 *     }
 *
 *     static boolean isPassing(int score) {
 *         return score >= PASSING_SCORE;
 *     }
 *
 *
 *     // ----- Task 2 Optional -----
 *     static Optional<String> findUsername(int id) {
 *         if (id == 1) return Optional.of("alice");
 *         if (id == 2) return Optional.of("bob");
 *         return Optional.empty();
 *     }
 *
 *
 *     // ----- Task 3 extracted helpers -----
 *     private static String buildHeader(String name) {
 *         return "=== Student Report ===\nName: " + name;
 *     }
 *
 *     private static String computeGrade(int score) {
 *         if (score >= 90) return "A";
 *         if (score >= 80) return "B";
 *         if (score >= 70) return "C";
 *         if (score >= 60) return "D";
 *         return "F";
 *     }
 *
 *     private static String buildFooter(int score, String grade) {
 *         return "Score: " + score + " | Grade: " + grade + "\n=====================";
 *     }
 *
 *     static String generateReport(String name, int score) {
 *         String grade = computeGrade(score);
 *         return buildHeader(name) + "\n" + buildFooter(score, grade);
 *     }
 *
 *
 *     // ----- Task 4 immutable Point -----
 *     static final class Point {
 *         private final int x;
 *         private final int y;
 *
 *         Point(int x, int y) { this.x = x; this.y = y; }
 *
 *         public int getX() { return x; }
 *         public int getY() { return y; }
 *         // No setters – state is fixed at construction time.
 *     }
 *
 *
 *     // ----- Task 5 validated divide -----
 *     static double divide(double dividend, double divisor) {
 *         if (divisor == 0)    throw new IllegalArgumentException("Divisor must not be zero.");
 *         if (dividend < 0)    throw new IllegalArgumentException("Dividend must not be negative.");
 *         return dividend / divisor;
 *     }
 *
 *
 *     public static void main(String[] args) {
 *         // Task 1
 *         System.out.println("Circle area r=5 : " + circleArea(5));
 *         System.out.println("Score 75 passing: " + isPassing(75));
 *
 *         // Task 2
 *         findUsername(1).ifPresentOrElse(
 *             u -> System.out.println("Found: " + u),
 *             ()  -> System.out.println("User not found")
 *         );
 *         findUsername(99).ifPresentOrElse(
 *             u -> System.out.println("Found: " + u),
 *             ()  -> System.out.println("User not found")
 *         );
 *
 *         // Task 3
 *         System.out.println(generateReport("Alice", 87));
 *
 *         // Task 4
 *         Point p = new Point(3, 4);
 *         // p.setX(99);  // compile error – method no longer exists
 *         System.out.println("Point: " + p.getX() + ", " + p.getY());
 *
 *         // Task 5
 *         System.out.println("10 / 2 = " + divide(10, 2));
 *         try {
 *             divide(10, 0);
 *         } catch (IllegalArgumentException e) {
 *             System.out.println("Caught: " + e.getMessage());
 *         }
 *     }
 * }
 * =============================================================================
 */
