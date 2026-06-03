/**
 * Module 01 - Basics: Mini Challenge
 *
 * <p>This is the hands-on challenge file for Module 01. Your goal is to practise the
 * fundamental Java concepts introduced in this module by completing each TODO task
 * below inside the {@code main} method.</p>
 *
 * <p>Topics covered:</p>
 * <ul>
 *   <li>Primitive data types and variable declaration</li>
 *   <li>Local-variable type inference with {@code var}</li>
 *   <li>Widening and narrowing type casts</li>
 *   <li>Formatted output with {@code System.out.printf} / {@code String.format}</li>
 *   <li>String equality: why {@code .equals()} must be used instead of {@code ==}</li>
 * </ul>
 *
 * <p>Work through each TODO in order. When you are done, compare your solution
 * against the SOLUTION section at the bottom of this file.</p>
 *
 * @author  Learning App
 * @version 1.0
 * @since   2026-04-09
 */
package module01_basics;

public class Challenge {

    public static void main(String[] args) {

        // =====================================================================
        // CHALLENGE TASK 1 — Declare variables of at least 5 primitive types
        // =====================================================================
        /*
         * Declare and initialise one variable for each of the following
         * primitive types. Choose values that make sense for a simple
         * "person profile" (age, height, weight, initial, isStudent, score):
         *
         *   byte    — store an age value (0-127 fits comfortably)
         *   short   — store a year (e.g. birth year)
         *   int     — store a score out of 1,000,000
         *   long    — store a large population number
         *   float   — store a height in metres  (remember the 'f' suffix)
         *   double  — store a precise weight in kilograms
         *   char    — store the first initial of a name
         *   boolean — store whether the person is a student
         *
         * You must use at least 5 of the 8 types listed above.
         */

        // TODO 1a: declare a byte variable called 'age'
        // TODO 1b: declare a short variable called 'birthYear'
        // TODO 1c: declare an int variable called 'score'
        // TODO 1d: declare a long variable called 'worldPopulation'
        // TODO 1e: declare a double variable called 'weightKg'
        // TODO 1f: (bonus) declare a float variable called 'heightM'
        // TODO 1g: (bonus) declare a char variable called 'initial'
        // TODO 1h: (bonus) declare a boolean variable called 'isStudent'


        // =====================================================================
        // CHALLENGE TASK 2 — Use 'var' for at least 2 variables
        // =====================================================================
        /*
         * Java 10+ allows the compiler to infer the type of a local variable
         * when you write 'var' instead of the explicit type name.
         *
         * Declare at least TWO variables using 'var':
         *   - one that holds a String (e.g. a full name)
         *   - one that holds a numeric value (e.g. a GPA as a double)
         *
         * After declaring them, print both values to confirm the compiler
         * inferred the correct types.
         */

        // TODO 2a: use 'var' to declare a variable called 'fullName' and assign a String value
        // TODO 2b: use 'var' to declare a variable called 'gpa' and assign a decimal value
        // TODO 2c: print fullName and gpa to System.out


        // =====================================================================
        // CHALLENGE TASK 3 — Widening and narrowing casts
        // =====================================================================
        /*
         * WIDENING CAST (implicit / automatic):
         *   A smaller type is promoted to a larger type automatically.
         *   Example chain: byte -> short -> int -> long -> float -> double
         *   No explicit cast syntax is needed; the compiler handles it.
         *
         * NARROWING CAST (explicit / manual):
         *   A larger type is forced into a smaller type. Precision or range
         *   may be lost, so you must write the target type in parentheses.
         *   Example: double -> int  loses the fractional part entirely.
         *
         * Tasks:
         *   3a. Widen your 'age' (byte) into an int called 'ageAsInt'
         *       — no cast operator needed, just assign directly.
         *   3b. Narrow a double literal (e.g. 98.76) into an int called
         *       'truncatedScore' using an explicit cast: (int) 98.76
         *   3c. Print both results and note what value was lost in 3b.
         */

        // TODO 3a: widen 'age' (byte) to an int called 'ageAsInt' (no cast operator)
        // TODO 3b: narrow the double 98.76 to an int called 'truncatedScore' using (int)
        // TODO 3c: print ageAsInt and truncatedScore


        // =====================================================================
        // CHALLENGE TASK 4 — Formatted output with printf / String.format
        // =====================================================================
        /*
         * Use System.out.printf OR String.format to print a tidy summary of
         * the person profile you built in Tasks 1 and 2.
         *
         * Your output must include at least:
         *   - A String value  (%s)
         *   - An integer value (%d)
         *   - A floating-point value with 2 decimal places (%.2f)
         *   - A boolean value (%b)
         *   - A newline character (\n or %n)
         *
         * Example output (values will differ):
         *   ---- Person Profile ----
         *   Name    : Alice Smith
         *   Age     : 21
         *   Weight  : 62.50 kg
         *   Student : true
         *   ------------------------
         */

        // TODO 4a: print a header line (e.g. "---- Person Profile ----")
        // TODO 4b: use printf/String.format to print name, age, weight, and isStudent
        // TODO 4c: print a footer line


        // =====================================================================
        // CHALLENGE TASK 5 — String comparison: .equals() vs ==
        // =====================================================================
        /*
         * WHY YOU MUST USE .equals() AND NOT == FOR STRINGS
         * ---------------------------------------------------
         * In Java, String is a reference type, not a primitive.
         * The == operator compares OBJECT REFERENCES (memory addresses),
         * not the actual character content of the strings.
         *
         * Two String objects can contain identical text yet live at different
         * memory addresses, causing == to return false even though the strings
         * look the same. This is especially common when strings are created
         * with 'new String(...)' or arrive from user input / external sources.
         *
         * The .equals() method (defined in java.lang.Object and overridden in
         * String) compares the CHARACTER SEQUENCE of both strings, which is
         * almost always what you actually want.
         *
         * Tasks:
         *   5a. Create two String variables with the same text using 'new String(...)'
         *       so they are guaranteed to be different objects in memory.
         *   5b. Compare them with == and print the result (expect: false).
         *   5c. Compare them with .equals() and print the result (expect: true).
         *   5d. Add a comment explaining what you observed.
         */

        // TODO 5a: String a = new String("Java"); String b = new String("Java");
        // TODO 5b: print the result of (a == b)
        // TODO 5c: print the result of a.equals(b)
        // TODO 5d: add a comment explaining why the results differ


    } // end main


} // end Challenge


// =============================================================================
// SOLUTION — Read only after attempting the challenge yourself!
// =============================================================================
//
// package module01_basics;
//
// /**
//  * Module 01 Challenge — SOLUTION
//  */
// public class ChallengeSolution {
//
//     public static void main(String[] args) {
//
//         // -----------------------------------------------------------------
//         // TASK 1 — Five (plus bonus) primitive type declarations
//         // -----------------------------------------------------------------
//         byte    age            = 21;          // 8-bit signed: -128 to 127
//         short   birthYear      = 2005;        // 16-bit signed: -32,768 to 32,767
//         int     score          = 850_000;     // 32-bit signed (underscores aid readability)
//         long    worldPopulation = 8_100_000_000L; // 64-bit; 'L' suffix required
//         double  weightKg       = 62.5;        // 64-bit IEEE 754 double precision
//         float   heightM        = 1.75f;       // 32-bit; 'f' suffix required
//         char    initial        = 'A';         // single Unicode character
//         boolean isStudent      = true;        // true or false only
//
//         // -----------------------------------------------------------------
//         // TASK 2 — var (local-variable type inference)
//         // -----------------------------------------------------------------
//         // The compiler infers 'fullName' as String and 'gpa' as double.
//         var fullName = "Alice Smith";   // inferred type: String
//         var gpa      = 3.85;           // inferred type: double
//
//         System.out.println("Full name : " + fullName);
//         System.out.println("GPA       : " + gpa);
//
//         // -----------------------------------------------------------------
//         // TASK 3 — Widening and narrowing casts
//         // -----------------------------------------------------------------
//
//         // WIDENING: byte -> int (implicit, no cast operator needed)
//         int ageAsInt = age;   // 21 stored safely in a 32-bit int
//
//         // NARROWING: double -> int (explicit cast required)
//         // The fractional part (.76) is TRUNCATED — not rounded.
//         int truncatedScore = (int) 98.76;   // result: 98  (0.76 is lost)
//
//         System.out.println("Age as int      : " + ageAsInt);
//         System.out.println("Truncated score : " + truncatedScore + "  (was 98.76 — .76 lost)");
//
//         // -----------------------------------------------------------------
//         // TASK 4 — Formatted output
//         // -----------------------------------------------------------------
//         // %s  = String,  %d = integer,  %.2f = float/double (2 decimal places)
//         // %b  = boolean, %n = platform-independent newline
//         System.out.printf("------- Person Profile -------%n");
//         System.out.printf("Name    : %s%n",   fullName);
//         System.out.printf("Age     : %d%n",   age);
//         System.out.printf("Weight  : %.2f kg%n", weightKg);
//         System.out.printf("Student : %b%n",   isStudent);
//         System.out.printf("Score   : %,d%n",  score);   // ',' adds thousands separator
//         System.out.printf("------------------------------%n");
//
//         // Alternatively, build the string first then print:
//         String summary = String.format("GPA: %.2f | Height: %.2f m", gpa, heightM);
//         System.out.println(summary);
//
//         // -----------------------------------------------------------------
//         // TASK 5 — String comparison: .equals() vs ==
//         // -----------------------------------------------------------------
//         String a = new String("Java");   // explicitly creates a NEW object on the heap
//         String b = new String("Java");   // another NEW object — different memory address
//
//         // == compares REFERENCES (memory addresses), not content.
//         // 'a' and 'b' point to different objects, so == returns false
//         // even though both contain the text "Java".
//         System.out.println("a == b        : " + (a == b));        // false
//
//         // .equals() compares the CHARACTER SEQUENCE of both strings.
//         // Both contain "Java", so .equals() correctly returns true.
//         System.out.println("a.equals(b)   : " + a.equals(b));     // true
//
//         // KEY RULE: Always use .equals() (or Objects.equals() for null-safety)
//         // when comparing String content. Reserve == only for checking whether
//         // two variables point to the EXACT SAME object in memory.
//     }
// }
