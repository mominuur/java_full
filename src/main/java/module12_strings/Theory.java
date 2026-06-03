package module12_strings;

/**
 * Module 12 - Strings: Theory
 *
 * <p>Covers the seven core String concepts in Java 21. Each private method
 * explains one concept with inline commentary and live console output so
 * theory and behaviour are always side-by-side.</p>
 *
 * <ol>
 *   <li>{@link #explainImmutability()}   - String pool, why Strings are immutable</li>
 *   <li>{@link #explainStringMethods()}  - length, charAt, substring, indexOf,
 *       contains, replace, trim, toUpperCase</li>
 *   <li>{@link #explainComparison()}     - equals vs ==, equalsIgnoreCase, compareTo</li>
 *   <li>{@link #explainStringBuilder()}  - mutable buffer, append/insert/delete/reverse,
 *       performance in loops</li>
 *   <li>{@link #explainStringFormat()}   - String.format, printf format specifiers</li>
 *   <li>{@link #explainTextBlocks()}     - Java 15+ triple-quote literals</li>
 *   <li>{@link #explainUtilityMethods()} - String.join, split, valueOf</li>
 * </ol>
 *
 * @author  LearningApp - Module 12
 * @version 2.0
 * @since   Java 21
 */
public class Theory {

    /** Visual divider printed between every section. */
    private static final String SEPARATOR = "=".repeat(60);

    /**
     * Entry point — runs all seven concept demonstrations in order.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        printSection("MODULE 12 - STRINGS: THEORY");
        explainImmutability();
        explainStringMethods();
        explainComparison();
        explainStringBuilder();
        explainStringFormat();
        explainTextBlocks();
        explainUtilityMethods();
        printSection("END OF MODULE 12 - THEORY");
    }

    // ------------------------------------------------------------------
    // CONCEPT 1 - IMMUTABILITY
    // ------------------------------------------------------------------

    /**
     * Explains String immutability and the JVM String Pool.
     *
     * <p>Strings are immutable for three reasons:
     * <ul>
     *   <li><b>Security</b> - file paths, class names, and URLs cannot be
     *       swapped after a security check.</li>
     *   <li><b>Thread safety</b> - immutable objects need no synchronisation.</li>
     *   <li><b>Hash caching</b> - {@code hashCode()} is computed once and
     *       cached safely because the content never changes.</li>
     * </ul>
     * The <b>String Pool</b> is a special heap region where the JVM stores
     * one copy of each unique string literal, enabling reference reuse.</p>
     */
    private static void explainImmutability() {
        printSection("CONCEPT 1 - IMMUTABILITY & STRING POOL");
        String a = "Java";
        String b = "Java";                 // same pool object
        String c = new String("Java");     // new heap object, outside pool
        System.out.println("  a == b (pool literals) : " + (a == b));   // true
        System.out.println("  a == c (heap object)   : " + (a == c));   // false
        System.out.println("  a.equals(c)            : " + a.equals(c));// true
        System.out.println("  Every String method returns a NEW String — original unchanged.");
        String upper = a.toUpperCase();
        System.out.println("  a after toUpperCase()  : \"" + a + "\"  upper: \"" + upper + "\"");
        System.out.println();
    }

    // ------------------------------------------------------------------
    // CONCEPT 2 - STRING METHODS
    // ------------------------------------------------------------------

    /**
     * Demonstrates the most-used {@link String} instance methods.
     *
     * <p>Key methods covered:
     * <ul>
     *   <li>{@code length()} - number of UTF-16 code units</li>
     *   <li>{@code charAt(i)} - character at zero-based index</li>
     *   <li>{@code substring(start, end)} - end is <em>exclusive</em></li>
     *   <li>{@code indexOf(str)} - first occurrence, -1 if absent</li>
     *   <li>{@code contains(seq)} - boolean membership test</li>
     *   <li>{@code replace(old, new)} - replaces ALL occurrences</li>
     *   <li>{@code trim()} - strips leading/trailing ASCII whitespace</li>
     *   <li>{@code toUpperCase()} - locale-sensitive case conversion</li>
     * </ul></p>
     */
    private static void explainStringMethods() {
        printSection("CONCEPT 2 - STRING METHODS");
        String s = "  Hello, Java World!  ";
        System.out.println("  Source : \"" + s + "\"");
        String t = s.trim();
        System.out.println("  trim() : \"" + t + "\"");
        System.out.println("  length()          : " + t.length());
        System.out.println("  charAt(7)         : '" + t.charAt(7) + "'");
        System.out.println("  substring(7,11)   : \"" + t.substring(7, 11) + "\"");
        System.out.println("  indexOf(\"Java\")   : " + t.indexOf("Java"));
        System.out.println("  contains(\"World\") : " + t.contains("World"));
        System.out.println("  replace(\"Java\",\"Python\"): \"" + t.replace("Java", "Python") + "\"");
        System.out.println("  toUpperCase()     : \"" + t.toUpperCase() + "\"");
        System.out.println("  Chaining: trim().toLowerCase().replace(' ','_') is idiomatic.");
        System.out.println();
    }

    // ------------------------------------------------------------------
    // CONCEPT 3 - COMPARISON
    // ------------------------------------------------------------------

    /**
     * Clarifies the three ways to compare Strings and when to use each.
     *
     * <ul>
     *   <li>{@code equals()} - content equality, case-sensitive. <b>Always prefer this.</b></li>
     *   <li>{@code equalsIgnoreCase()} - content equality, case-insensitive.</li>
     *   <li>{@code compareTo()} - lexicographic order; negative/zero/positive result
     *       used for sorting.</li>
     *   <li>{@code ==} - compares <em>references</em>, not content. Never use for Strings.</li>
     * </ul>
     */
    private static void explainComparison() {
        printSection("CONCEPT 3 - STRING COMPARISON");
        System.out.println("  equals()           : \"Java\".equals(\"Java\")  -> " + "Java".equals("Java"));
        System.out.println("  equals()           : \"Java\".equals(\"java\")  -> " + "Java".equals("java"));
        System.out.println("  equalsIgnoreCase() : \"Java\".equalsIgnoreCase(\"JAVA\") -> " + "Java".equalsIgnoreCase("JAVA"));
        System.out.println("  compareTo()  \"apple\" vs \"banana\" -> " + "apple".compareTo("banana") + " (negative = less)");
        System.out.println("  compareTo()  \"banana\" vs \"apple\" -> " + "banana".compareTo("apple") + " (positive = greater)");
        System.out.println("  compareTo()  \"apple\" vs \"apple\"  -> " + "apple".compareTo("apple") + " (zero = equal)");
        String x = new String("test"), y = new String("test");
        System.out.println("  == on heap objects : " + (x == y) + "  — use equals() instead.");
        System.out.println();
    }

    // ------------------------------------------------------------------
    // CONCEPT 4 - STRINGBUILDER
    // ------------------------------------------------------------------

    /**
     * Explains {@link StringBuilder} — a mutable character buffer.
     *
     * <p>Concatenating Strings with {@code +} inside a loop creates a new
     * object on every iteration (O(N²) allocations). {@code StringBuilder}
     * maintains a resizable internal array, making loop-based construction
     * O(N). Key methods: {@code append}, {@code insert}, {@code delete},
     * {@code reverse}, {@code toString}.</p>
     *
     * <p>{@code StringBuilder} is <b>not</b> thread-safe. Use
     * {@code StringBuffer} when multiple threads share the same buffer.</p>
     */
    private static void explainStringBuilder() {
        printSection("CONCEPT 4 - STRINGBUILDER");
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("  Initial                  : \"" + sb + "\"");
        sb.append(", World");
        System.out.println("  append(\", World\")         : \"" + sb + "\"");
        sb.insert(5, " Beautiful");
        System.out.println("  insert(5,\" Beautiful\")    : \"" + sb + "\"");
        sb.delete(5, 15);
        System.out.println("  delete(5,15)             : \"" + sb + "\"");
        sb.reverse();
        System.out.println("  reverse()                : \"" + sb + "\"");
        sb.reverse();
        System.out.println("  reverse() restored       : \"" + sb + "\"");
        System.out.println("  Loop tip: prefer sb.append(i) over result += i inside loops.");
        System.out.println();
    }

    // ------------------------------------------------------------------
    // CONCEPT 5 - STRING.FORMAT / PRINTF
    // ------------------------------------------------------------------

    /**
     * Shows formatted output using {@link String#format} and
     * {@link java.io.PrintStream#printf}.
     *
     * <p>Common format specifiers:
     * <ul>
     *   <li>{@code %s} - String</li>
     *   <li>{@code %d} - decimal integer</li>
     *   <li>{@code %.2f} - floating-point with 2 decimal places</li>
     *   <li>{@code %10d} - right-padded integer in field of width 10</li>
     *   <li>{@code %-10s} - left-aligned string</li>
     *   <li>{@code %,d} - integer with grouping separators</li>
     *   <li>{@code %n} - platform-safe newline</li>
     * </ul></p>
     */
    private static void explainStringFormat() {
        printSection("CONCEPT 5 - String.format AND printf");
        System.out.printf("  %%s  -> '%s'%n", "hello");
        System.out.printf("  %%d  -> '%d'%n", 42);
        System.out.printf("  %%.2f-> '%.2f'%n", 3.14159);
        System.out.printf("  %%10d-> '%10d'%n", 42);
        System.out.printf("  %%-10s-> '%-10s|'%n", "left");
        System.out.printf("  %%,d -> '%,d'%n", 1_000_000);
        String row = String.format("| %-12s | %5d | %8.2f |", "Alice", 99, 4750.5);
        System.out.println("  Table row: " + row);
        System.out.println();
    }

    // ------------------------------------------------------------------
    // CONCEPT 6 - TEXT BLOCKS
    // ------------------------------------------------------------------

    /**
     * Demonstrates text blocks, a standard feature since Java 15.
     *
     * <p>Rules:
     * <ul>
     *   <li>Opening {@code """} must be followed immediately by a newline.</li>
     *   <li>The JVM strips the common leading whitespace determined by the
     *       position of the closing {@code """}.</li>
     *   <li>Inner double-quotes need no escaping.</li>
     *   <li>Use {@code \s} at line-end to preserve trailing spaces;
     *       use {@code \} at line-end to suppress the newline.</li>
     * </ul>
     * Text blocks are ordinary {@code String} objects — all methods apply.</p>
     */
    private static void explainTextBlocks() {
        printSection("CONCEPT 6 - TEXT BLOCKS (Java 15+)");
        String json = """
                {
                    "module": "Strings",
                    "version": 12
                }
                """;
        System.out.println("  JSON text block (no escape needed for inner quotes):");
        System.out.print(json);
        System.out.println("  Text blocks are still String objects — .trim(), .contains() etc. work.");
        System.out.println();
    }

    // ------------------------------------------------------------------
    // CONCEPT 7 - UTILITY METHODS
    // ------------------------------------------------------------------

    /**
     * Covers three essential static utility methods on {@link String}.
     *
     * <ul>
     *   <li>{@code String.join(delim, elements)} - joins elements with a delimiter;
     *       accepts varargs or any {@link Iterable}.</li>
     *   <li>{@code String.split(regex)} - splits around regex matches, returns
     *       {@code String[]}. Optional second argument limits the result count.</li>
     *   <li>{@code String.valueOf(value)} - converts any primitive or object to
     *       its String representation; safely returns {@code "null"} for null
     *       references (unlike calling {@code .toString()} on null).</li>
     * </ul>
     */
    private static void explainUtilityMethods() {
        printSection("CONCEPT 7 - String.join / split / valueOf");
        System.out.println("  join : " + String.join(", ", "Alice", "Bob", "Carol"));
        String[] parts = "one,two,three".split(",");
        System.out.println("  split(\",\") length : " + parts.length + "  first: \"" + parts[0] + "\"");
        String[] limited = "one,two,three".split(",", 2);
        System.out.println("  split(\",\",2)      : [\"" + limited[0] + "\", \"" + limited[1] + "\"]");
        System.out.println("  valueOf(42)       : \"" + String.valueOf(42) + "\"");
        System.out.println("  valueOf(true)     : \"" + String.valueOf(true) + "\"");
        System.out.println("  valueOf(null)     : \"" + String.valueOf((Object) null) + "\"  (safe — no NPE)");
        System.out.println();
    }

    // ------------------------------------------------------------------
    // UTILITY
    // ------------------------------------------------------------------

    /**
     * Prints a visually distinct section header to standard output.
     *
     * @param title the section title to display; centred within the separator
     */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int pad = Math.max(0, (SEPARATOR.length() - title.length()) / 2);
        System.out.println(" ".repeat(pad) + title);
        System.out.println(SEPARATOR);
    }
}
