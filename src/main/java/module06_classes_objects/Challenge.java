/**
 * <h1>Module 06 — Classes and Objects: Challenge</h1>
 *
 * <p>This is the hands-on challenge file for Module 06. Your goal is to implement
 * the required classes and methods by replacing each {@code TODO} marker with
 * working code. Run {@code main} after each task to verify your output against
 * the expected results printed alongside each test.</p>
 *
 * <hr>
 *
 * <h2>Challenge Tasks</h2>
 * <ol>
 *   <li><b>Student class</b> — fields {@code name} (String), {@code age} (int),
 *       {@code grade} (double); constructor; getters; {@code toString()}.</li>
 *   <li><b>Static field studentCount</b> — incremented in the constructor;
 *       accessible via {@code Student.getStudentCount()}.</li>
 *   <li><b>equals() on Student</b> — two students are equal if they have the
 *       same {@code name} AND {@code age}; override {@code hashCode()} too.</li>
 *   <li><b>Rectangle class</b> — fields {@code width} and {@code height};
 *       constructor; {@code area()} and {@code perimeter()} methods.</li>
 *   <li><b>Object comparison pitfalls</b> — demonstrate {@code ==} vs
 *       {@code equals()} and explain why {@code ==} is wrong for objects.</li>
 * </ol>
 *
 * <hr>
 *
 * <h2>How to Use This File</h2>
 * <ol>
 *   <li>Read the Javadoc and inline comments for each task.</li>
 *   <li>Implement the {@code Student} and {@code Rectangle} classes at the
 *       bottom of this file (stubs are provided).</li>
 *   <li>Run {@code main} — compare "Your results" against "Expected results".</li>
 *   <li>Once all tasks pass, scroll to the bottom and read the full
 *       {@code ChallengeSolution} to compare approaches.</li>
 * </ol>
 *
 * <hr>
 *
 * @author  LearningApp — Module 06
 * @version 1.0
 * @since   Java 21
 * @see     Theory
 * @see     Examples
 */
package module06_classes_objects;

/**
 * Hands-on challenge class for Module 06 — Classes and Objects.
 *
 * <p>Implement the {@code Student} and {@code Rectangle} stubs at the bottom
 * of this file, then run {@code main} to verify your output.</p>
 *
 * <p>A fully commented-out {@code ChallengeSolution} class appears at the
 * bottom of this file. Read it only after attempting each task yourself.</p>
 */
public class Challenge {

    // -------------------------------------------------------------------------
    // CONSTANTS
    // -------------------------------------------------------------------------

    /** Separator line used to visually divide console sections. */
    private static final String SEPARATOR = "=".repeat(65);

    /** Narrower separator used for sub-sections. */
    private static final String SUB_SEP = "-".repeat(65);

    // -------------------------------------------------------------------------
    // ENTRY POINT
    // -------------------------------------------------------------------------

    /**
     * Program entry point — runs all five challenge tasks in order.
     *
     * <p>Each task prints its expected results followed by your results so you
     * can compare them side by side. A mismatch means the implementation needs
     * to be revisited.</p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        printSection("MODULE 06 - CLASSES AND OBJECTS: CHALLENGE");
        System.out.println("  Implement the Student and Rectangle classes below, then run this class.");
        System.out.println();

        runTask1();
        runTask2();
        runTask3();
        runTask4();
        runTask5();

        printSection("END OF MODULE 06 - CHALLENGE");
        System.out.println("  Compare your output with the SOLUTION at the bottom of this file.");
        System.out.println();
    }

    // =========================================================================
    // TASK 1 - Student CLASS WITH FIELDS, CONSTRUCTOR, GETTERS, toString()
    // =========================================================================

    /**
     * Runs the test harness for Task 1 — the {@code Student} class.
     *
     * <p>Expected output:
     * <pre>
     *   Student{name='Alice', age=20, grade=88.5}
     *   Student{name='Bob', age=22, grade=74.0}
     *   getName()  -> Alice
     *   getAge()   -> 20
     *   getGrade() -> 88.5
     * </pre>
     */
    private static void runTask1() {
        printSection("TASK 1 - Student class (fields, constructor, getters, toString)");

        System.out.println("  Create a Student class with:");
        System.out.println("    - private fields: String name, int age, double grade");
        System.out.println("    - a constructor: Student(String name, int age, double grade)");
        System.out.println("    - getters: getName(), getAge(), getGrade()");
        System.out.println("    - toString() returning: Student{name='...', age=..., grade=...}");
        System.out.println();

        System.out.println("  Expected results:");
        System.out.println("    Student{name='Alice', age=20, grade=88.5}");
        System.out.println("    Student{name='Bob', age=22, grade=74.0}");
        System.out.println("    getName()  -> Alice");
        System.out.println("    getAge()   -> 20");
        System.out.println("    getGrade() -> 88.5");
        System.out.println();

        System.out.println("  Your results:");
        // TODO 1: Implement the Student class below, then these lines will work.
        Student alice = new Student("Alice", 20, 88.5);
        Student bob   = new Student("Bob",   22, 74.0);
        System.out.println("    " + alice);
        System.out.println("    " + bob);
        System.out.println("    getName()  -> " + alice.getName());
        System.out.println("    getAge()   -> " + alice.getAge());
        System.out.println("    getGrade() -> " + alice.getGrade());
        System.out.println();
    }

    // =========================================================================
    // TASK 2 - STATIC FIELD studentCount
    // =========================================================================

    /**
     * Runs the test harness for Task 2 — the static {@code studentCount} field.
     *
     * <p>Expected output:
     * <pre>
     *   After creating 2 students in Task 1, count = 2
     *   After creating 2 more students, count = 4
     *   studentCount is shared — it reflects ALL Student objects ever created.
     * </pre>
     */
    private static void runTask2() {
        printSection("TASK 2 - static field studentCount");

        System.out.println("  Add a private static int studentCount to Student.");
        System.out.println("  Increment it in the constructor.");
        System.out.println("  Provide a static getter: Student.getStudentCount()");
        System.out.println();

        System.out.println("  Expected results:");
        System.out.println("    After creating 2 students in Task 1, count = 2");
        System.out.println("    After creating 2 more students,       count = 4");
        System.out.println();

        System.out.println("  Your results:");
        // Task 1 already created 2 students (alice and bob).
        System.out.printf("    After Task 1 (2 students created), count = %d%n",
                Student.getStudentCount());

        // Create 2 more to show the counter keeps incrementing.
        new Student("Carol", 21, 91.0);
        new Student("Dave",  23, 65.5);
        System.out.printf("    After creating 2 more students,    count = %d%n",
                Student.getStudentCount());
        System.out.println("    studentCount is shared — it reflects ALL Student objects ever created.");
        System.out.println();
    }

    // =========================================================================
    // TASK 3 - equals() BASED ON name + age, AND hashCode()
    // =========================================================================

    /**
     * Runs the test harness for Task 3 — {@code equals()} and {@code hashCode()}
     * on the {@code Student} class.
     *
     * <p>Expected output:
     * <pre>
     *   s1 == s2                  : false  (different objects)
     *   s1.equals(s2)             : true   (same name + age)
     *   s1.equals(s3)             : false  (different age)
     *   s1.equals(null)           : false  (null-safe)
     *   s1.hashCode() == s2.hashCode() : true  (contract: equal objects -> equal hashes)
     * </pre>
     */
    private static void runTask3() {
        printSection("TASK 3 - equals() based on name + age, and hashCode()");

        System.out.println("  Override equals() so two Students are equal if name AND age match.");
        System.out.println("  Override hashCode() using the same fields (name + age).");
        System.out.println("  grade is intentionally excluded — two students with the same");
        System.out.println("  name and age but different grades are still the 'same person'.");
        System.out.println();

        System.out.println("  Expected results:");
        System.out.println("    s1 == s2                       : false  (different objects)");
        System.out.println("    s1.equals(s2)                  : true   (same name + age)");
        System.out.println("    s1.equals(s3)                  : false  (different age)");
        System.out.println("    s1.equals(null)                : false  (null-safe)");
        System.out.println("    s1.hashCode() == s2.hashCode() : true   (contract: equal -> same hash)");
        System.out.println();

        System.out.println("  Your results:");
        Student s1 = new Student("Eve", 19, 95.0);
        Student s2 = new Student("Eve", 19, 80.0); // same name + age, different grade
        Student s3 = new Student("Eve", 25, 95.0); // same name, different age

        System.out.printf("    s1 == s2                       : %b%n", s1 == s2);
        System.out.printf("    s1.equals(s2)                  : %b%n", s1.equals(s2));
        System.out.printf("    s1.equals(s3)                  : %b%n", s1.equals(s3));
        System.out.printf("    s1.equals(null)                : %b%n", s1.equals(null));
        System.out.printf("    s1.hashCode() == s2.hashCode() : %b%n",
                s1.hashCode() == s2.hashCode());
        System.out.println();
    }

    // =========================================================================
    // TASK 4 - Rectangle CLASS WITH area() AND perimeter()
    // =========================================================================

    /**
     * Runs the test harness for Task 4 — the {@code Rectangle} class.
     *
     * <p>Expected output:
     * <pre>
     *   Rectangle{width=5.0, height=3.0}
     *   area()      -> 15.0
     *   perimeter() -> 16.0
     *   Rectangle{width=10.0, height=4.0}
     *   area()      -> 40.0
     *   perimeter() -> 28.0
     *   Rectangle{width=7.0, height=7.0}
     *   area()      -> 49.0
     *   perimeter() -> 28.0
     * </pre>
     */
    private static void runTask4() {
        printSection("TASK 4 - Rectangle class (area and perimeter)");

        System.out.println("  Create a Rectangle class with:");
        System.out.println("    - private fields: double width, double height");
        System.out.println("    - constructor: Rectangle(double width, double height)");
        System.out.println("    - getters: getWidth(), getHeight()");
        System.out.println("    - area()      -> width * height");
        System.out.println("    - perimeter() -> 2 * (width + height)");
        System.out.println("    - toString()  -> Rectangle{width=..., height=...}");
        System.out.println();

        System.out.println("  Expected results:");
        System.out.println("    Rectangle{width=5.0, height=3.0}  area=15.0  perimeter=16.0");
        System.out.println("    Rectangle{width=10.0, height=4.0} area=40.0  perimeter=28.0");
        System.out.println("    Rectangle{width=7.0, height=7.0}  area=49.0  perimeter=28.0");
        System.out.println();

        System.out.println("  Your results:");
        // TODO 4: Implement the Rectangle class below, then these lines will work.
        Rectangle r1 = new Rectangle(5.0,  3.0);
        Rectangle r2 = new Rectangle(10.0, 4.0);
        Rectangle r3 = new Rectangle(7.0,  7.0); // square — area and perimeter still work

        Rectangle[] rects = {r1, r2, r3};
        for (Rectangle r : rects) {
            System.out.printf("    %s  area=%.1f  perimeter=%.1f%n",
                    r, r.area(), r.perimeter());
        }
        System.out.println();
    }

    // =========================================================================
    // TASK 5 - OBJECT COMPARISON PITFALLS (== vs equals())
    // =========================================================================

    /**
     * Runs the test harness for Task 5 — demonstrating the {@code ==} vs
     * {@code equals()} pitfall with both {@code String} and {@code Student} objects.
     *
     * <p>Expected output:
     * <pre>
     *   --- String pitfall ---
     *   str1 == str2          : false  (different heap objects)
     *   str1.equals(str2)     : true   (same content)
     *   str3 == str4          : true   (string pool — same interned object)
     *   str3.equals(str4)     : true   (same content)
     *
     *   --- Student pitfall ---
     *   p1 == p2              : false  (different heap objects)
     *   p1.equals(p2)         : true   (same name + age)
     *   p1 == p3              : true   (alias — same reference)
     *   p1.equals(p3)         : true   (same reference -> trivially equal)
     *
     *   --- WHY == is wrong for objects ---
     *   == compares memory addresses, not content.
     *   Two objects with identical data are at different addresses -> == is false.
     *   Always use equals() to compare object content.
     * </pre>
     */
    private static void runTask5() {
        printSection("TASK 5 - Object comparison pitfalls (== vs equals())");

        System.out.println("  Demonstrate why == is wrong for object comparison.");
        System.out.println("  == compares REFERENCES (memory addresses).");
        System.out.println("  equals() compares CONTENT (field values).");
        System.out.println();

        // --- String pitfall ---
        System.out.println("  --- String pitfall ---");
        System.out.println(SUB_SEP);

        // Force two separate heap objects with the same content.
        // WHY new String(...)? Without it, the compiler may intern both literals
        // to the same object, making == accidentally true and hiding the pitfall.
        String str1 = new String("hello");
        String str2 = new String("hello");

        // String literals ARE interned — the JVM reuses the same object.
        String str3 = "world";
        String str4 = "world";

        System.out.printf("  str1 = new String(\"hello\")  str2 = new String(\"hello\")%n");
        System.out.printf("  str1 == str2          : %-6b  (different heap objects -> false)%n", str1 == str2);
        System.out.printf("  str1.equals(str2)     : %-6b  (same content -> true)%n", str1.equals(str2));
        System.out.println();
        System.out.printf("  str3 = \"world\"  str4 = \"world\"  (string pool literals)%n");
        System.out.printf("  str3 == str4          : %-6b  (string pool -> same interned object)%n", str3 == str4);
        System.out.printf("  str3.equals(str4)     : %-6b  (same content -> true)%n", str3.equals(str4));
        System.out.println();
        System.out.println("  LESSON: str3 == str4 being true is an IMPLEMENTATION DETAIL of");
        System.out.println("  string interning — do NOT rely on it. Always use equals() for Strings.");
        System.out.println();

        // --- Student pitfall ---
        System.out.println("  --- Student pitfall ---");
        System.out.println(SUB_SEP);

        Student p1 = new Student("Frank", 21, 77.0);
        Student p2 = new Student("Frank", 21, 90.0); // same name + age, different grade
        Student p3 = p1;                              // alias — same heap object

        System.out.printf("  p1 = new Student(\"Frank\", 21, 77.0)%n");
        System.out.printf("  p2 = new Student(\"Frank\", 21, 90.0)  (same name+age, different grade)%n");
        System.out.printf("  p3 = p1  (alias)%n");
        System.out.println();
        System.out.printf("  p1 == p2              : %-6b  (different heap objects -> false)%n", p1 == p2);
        System.out.printf("  p1.equals(p2)         : %-6b  (same name + age -> true)%n",         p1.equals(p2));
        System.out.printf("  p1 == p3              : %-6b  (alias -> same reference -> true)%n",  p1 == p3);
        System.out.printf("  p1.equals(p3)         : %-6b  (same reference -> trivially true)%n", p1.equals(p3));
        System.out.println();

        // --- Summary ---
        System.out.println("  --- WHY == is wrong for objects ---");
        System.out.println(SUB_SEP);
        System.out.println("  == compares MEMORY ADDRESSES, not content.");
        System.out.println("  Two objects with identical data are at different addresses -> == is false.");
        System.out.println("  Always use equals() to compare object content.");
        System.out.println();
        System.out.println("  EXCEPTION: == is correct for:");
        System.out.println("    - Primitive types (int, double, boolean, etc.)");
        System.out.println("    - Checking if a reference is null: if (obj == null)");
        System.out.println("    - Enum constants (each enum value is a singleton)");
        System.out.println();
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to standard output.
     *
     * <p>Centralising formatting logic here means changing the visual style
     * requires editing only this one method — the DRY principle
     * (Don't Repeat Yourself).</p>
     *
     * @param title the section title to display inside the header
     */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int padding = (SEPARATOR.length() - title.length() - 2) / 2;
        String pad = " ".repeat(Math.max(0, padding));
        System.out.println(pad + " " + title);
        System.out.println(SEPARATOR);
    }
}


// =============================================================================
// TASK 1, 2, 3 — Student class stub
// Implement this class to complete Tasks 1, 2, and 3.
// =============================================================================

/**
 * Represents a student with a name, age, and grade.
 *
 * <p><b>Tasks to implement:</b>
 * <ol>
 *   <li>Add private instance fields: {@code name} (String), {@code age} (int),
 *       {@code grade} (double).</li>
 *   <li>Add a private static field {@code studentCount} (int) and a static
 *       getter {@code getStudentCount()}. Increment {@code studentCount} in
 *       the constructor.</li>
 *   <li>Add a constructor {@code Student(String name, int age, double grade)}
 *       that assigns all fields.</li>
 *   <li>Add getters: {@code getName()}, {@code getAge()}, {@code getGrade()}.</li>
 *   <li>Override {@code toString()} to return:
 *       {@code Student{name='Alice', age=20, grade=88.5}}</li>
 *   <li>Override {@code equals()} so two students are equal if they have the
 *       same {@code name} AND {@code age} (grade is excluded).</li>
 *   <li>Override {@code hashCode()} using the same fields as {@code equals()}.</li>
 * </ol>
 *
 * <p><b>Hints:</b>
 * <ul>
 *   <li>Use {@code java.util.Objects.equals()} and {@code Objects.hash()} for
 *       safe, concise implementations of {@code equals()} and {@code hashCode()}.</li>
 *   <li>The standard {@code equals()} pattern: check {@code this == o},
 *       then {@code o == null}, then {@code getClass() != o.getClass()},
 *       then cast and compare fields.</li>
 *   <li>Remember: {@code this.} disambiguates a field from a constructor parameter
 *       when they share the same name.</li>
 * </ul>
 */
class Student {

    // TODO 1a: declare private instance fields
    //   private String name;
    //   private int    age;
    //   private double grade;

    // TODO 2a: declare private static field and increment it in the constructor
    //   private static int studentCount = 0;

    // TODO 1b: implement the constructor
    //   public Student(String name, int age, double grade) { ... }

    // TODO 2b: implement the static getter
    //   public static int getStudentCount() { return studentCount; }

    // TODO 1c: implement getters
    //   public String getName()  { return name;  }
    //   public int    getAge()   { return age;   }
    //   public double getGrade() { return grade; }

    // TODO 1d: override toString()
    //   @Override public String toString() { ... }

    // TODO 3: override equals() and hashCode() using name + age

    // -------------------------------------------------------------------------
    // TEMPORARY STUB — remove these once you implement the class above.
    // These stubs exist only so the file compiles before you implement anything.
    // -------------------------------------------------------------------------

    /** Temporary stub field — replace with your implementation. */
    private String name  = "TODO";
    /** Temporary stub field — replace with your implementation. */
    private int    age   = 0;
    /** Temporary stub field — replace with your implementation. */
    private double grade = 0.0;

    /** Temporary stub counter — replace with your implementation. */
    private static int studentCount = 0;

    /**
     * Temporary stub constructor — replace with your implementation.
     *
     * @param name  the student's name
     * @param age   the student's age
     * @param grade the student's grade
     */
    public Student(String name, int age, double grade) {
        // TODO: assign fields and increment studentCount
        this.name  = name;
        this.age   = age;
        this.grade = grade;
        studentCount++;
    }

    /**
     * Returns the total number of {@code Student} objects created.
     *
     * @return the student count
     */
    public static int getStudentCount() {
        // TODO: return studentCount
        return studentCount;
    }

    /**
     * Returns the student's name.
     *
     * @return the name
     */
    public String getName() {
        // TODO: return name
        return name;
    }

    /**
     * Returns the student's age.
     *
     * @return the age
     */
    public int getAge() {
        // TODO: return age
        return age;
    }

    /**
     * Returns the student's grade.
     *
     * @return the grade
     */
    public double getGrade() {
        // TODO: return grade
        return grade;
    }

    /**
     * Returns a human-readable representation of this student.
     *
     * @return a string in the form {@code Student{name='Alice', age=20, grade=88.5}}
     */
    @Override
    public String toString() {
        // TODO: return a formatted string
        return "Student{name='" + name + "', age=" + age + ", grade=" + grade + "}";
    }

    /**
     * Two students are equal if they have the same name AND age.
     * Grade is intentionally excluded — the same person can have different grades.
     *
     * @param o the object to compare with
     * @return {@code true} if {@code o} is a {@code Student} with the same name and age
     */
    @Override
    public boolean equals(Object o) {
        // TODO: implement equals() using name + age
        // Step 1: if (this == o) return true;
        // Step 2: if (o == null || getClass() != o.getClass()) return false;
        // Step 3: cast and compare name + age
        return false; // replace with your implementation
    }

    /**
     * Returns a hash code consistent with {@link #equals(Object)}.
     * Uses the same fields: name and age.
     *
     * @return a hash code derived from name and age
     */
    @Override
    public int hashCode() {
        // TODO: return Objects.hash(name, age);
        return 0; // replace with your implementation
    }
}


// =============================================================================
// TASK 4 — Rectangle class stub
// Implement this class to complete Task 4.
// =============================================================================

/**
 * Represents a rectangle with a width and height.
 *
 * <p><b>Tasks to implement:</b>
 * <ol>
 *   <li>Add private fields: {@code width} (double), {@code height} (double).</li>
 *   <li>Add a constructor {@code Rectangle(double width, double height)}.</li>
 *   <li>Add getters: {@code getWidth()}, {@code getHeight()}.</li>
 *   <li>Implement {@code area()} returning {@code width * height}.</li>
 *   <li>Implement {@code perimeter()} returning {@code 2 * (width + height)}.</li>
 *   <li>Override {@code toString()} to return:
 *       {@code Rectangle{width=5.0, height=3.0}}</li>
 * </ol>
 *
 * <p><b>Hints:</b>
 * <ul>
 *   <li>Both {@code width} and {@code height} should be validated as positive
 *       in the constructor.</li>
 *   <li>A square is just a Rectangle where width == height — no special case needed.</li>
 * </ul>
 */
class Rectangle {

    // TODO 4a: declare private fields
    //   private double width;
    //   private double height;

    // TODO 4b: implement the constructor
    //   public Rectangle(double width, double height) { ... }

    // TODO 4c: implement getters
    //   public double getWidth()  { return width;  }
    //   public double getHeight() { return height; }

    // TODO 4d: implement area() and perimeter()
    //   public double area()      { return width * height; }
    //   public double perimeter() { return 2 * (width + height); }

    // TODO 4e: override toString()

    // -------------------------------------------------------------------------
    // TEMPORARY STUB — remove these once you implement the class above.
    // -------------------------------------------------------------------------

    /** Temporary stub field — replace with your implementation. */
    private double width  = 0.0;
    /** Temporary stub field — replace with your implementation. */
    private double height = 0.0;

    /**
     * Temporary stub constructor — replace with your implementation.
     *
     * @param width  the rectangle's width; must be positive
     * @param height the rectangle's height; must be positive
     */
    public Rectangle(double width, double height) {
        // TODO: validate and assign fields
        this.width  = width;
        this.height = height;
    }

    /**
     * Returns the rectangle's width.
     *
     * @return the width
     */
    public double getWidth() {
        // TODO: return width
        return width;
    }

    /**
     * Returns the rectangle's height.
     *
     * @return the height
     */
    public double getHeight() {
        // TODO: return height
        return height;
    }

    /**
     * Returns the area of this rectangle.
     *
     * @return {@code width * height}
     */
    public double area() {
        // TODO: return width * height
        return 0.0; // replace with your implementation
    }

    /**
     * Returns the perimeter of this rectangle.
     *
     * @return {@code 2 * (width + height)}
     */
    public double perimeter() {
        // TODO: return 2 * (width + height)
        return 0.0; // replace with your implementation
    }

    /**
     * Returns a human-readable representation of this rectangle.
     *
     * @return a string in the form {@code Rectangle{width=5.0, height=3.0}}
     */
    @Override
    public String toString() {
        // TODO: return a formatted string
        return "Rectangle{width=" + width + ", height=" + height + "}";
    }
}


// =============================================================================
// SOLUTION — Read only after attempting the challenge yourself!
// =============================================================================
//
// /**
//  * Module 06 — Classes and Objects: Challenge SOLUTION (fully commented out).
//  *
//  * <p>Each solution class is annotated with:
//  * <ul>
//  *   <li>KEY INSIGHT — the core OOP idea being demonstrated</li>
//  *   <li>WHY comments — explaining design decisions</li>
//  * </ul>
//  */
//
// // ==========================================================================
// // SOLUTION — Student
// // ==========================================================================
// //
// // KEY INSIGHT: combine instance fields (per-object state), a static field
// // (class-level counter), encapsulation (private + getters), toString(),
// // and a content-based equals()/hashCode() pair.
// //
// // class StudentSolution {
// //
// //     // INSTANCE FIELDS — each Student object has its own copy.
// //     private final String name;
// //     private final int    age;
// //     private final double grade;
// //
// //     // STATIC FIELD — ONE copy shared by ALL Student objects.
// //     // WHY static? The count belongs to the class, not to any individual student.
// //     private static int studentCount = 0;
// //
// //     // CONSTRUCTOR — assigns all fields and increments the class-level counter.
// //     public StudentSolution(String name, int age, double grade) {
// //         // 'this.' disambiguates the field from the parameter when names match.
// //         this.name  = name;
// //         this.age   = age;
// //         this.grade = grade;
// //         // Increment AFTER assigning fields so the count reflects completed objects.
// //         studentCount++;
// //     }
// //
// //     // STATIC GETTER — accessed via the class name, not an instance.
// //     public static int getStudentCount() { return studentCount; }
// //
// //     // GETTERS — provide read-only access to private fields.
// //     public String getName()  { return name;  }
// //     public int    getAge()   { return age;   }
// //     public double getGrade() { return grade; }
// //
// //     // toString() — human-readable state for debugging and logging.
// //     @Override
// //     public String toString() {
// //         return "Student{name='" + name + "', age=" + age + ", grade=" + grade + "}";
// //     }
// //
// //     // equals() — two students are equal if name AND age match.
// //     // WHY exclude grade? The same person can have different grades over time.
// //     @Override
// //     public boolean equals(Object o) {
// //         if (this == o) return true;                          // reflexive shortcut
// //         if (o == null || getClass() != o.getClass()) return false; // null-safe + type check
// //         StudentSolution other = (StudentSolution) o;
// //         return this.age == other.age
// //             && java.util.Objects.equals(this.name, other.name);
// //     }
// //
// //     // hashCode() — MUST use the same fields as equals() to satisfy the contract.
// //     // WHY Objects.hash()? It combines multiple field hashes safely and concisely.
// //     @Override
// //     public int hashCode() {
// //         return java.util.Objects.hash(name, age);
// //     }
// // }
//
// // ==========================================================================
// // SOLUTION — Rectangle
// // ==========================================================================
// //
// // KEY INSIGHT: a class can expose computed properties (area, perimeter) as
// // methods rather than storing them as fields. They are derived from width and
// // height, so storing them separately would risk inconsistency.
// //
// // class RectangleSolution {
// //
// //     private final double width;
// //     private final double height;
// //
// //     public RectangleSolution(double width, double height) {
// //         // Validate: a rectangle with non-positive dimensions is meaningless.
// //         if (width <= 0 || height <= 0) {
// //             throw new IllegalArgumentException("Width and height must be positive.");
// //         }
// //         this.width  = width;
// //         this.height = height;
// //     }
// //
// //     public double getWidth()  { return width;  }
// //     public double getHeight() { return height; }
// //
// //     // area() — computed from fields, not stored. Always consistent.
// //     public double area()      { return width * height; }
// //
// //     // perimeter() — computed from fields. No risk of stale data.
// //     public double perimeter() { return 2 * (width + height); }
// //
// //     @Override
// //     public String toString() {
// //         return "Rectangle{width=" + width + ", height=" + height + "}";
// //     }
// // }
