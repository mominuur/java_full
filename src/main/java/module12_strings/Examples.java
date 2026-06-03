package module12_strings;

/**
 * Module 12 – String Fundamentals in Java 21.
 *
 * <p>Covers the most commonly used {@link String} operations, comparison
 * semantics, mutable string building with {@link StringBuilder}, Java 15+
 * text blocks, splitting and trimming, and formatted console output via
 * {@code printf}.
 *
 * <p>Each topic is isolated in its own private static method so the examples
 * remain easy to read and extend independently.
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Examples {

    // -----------------------------------------------------------------------
    // Entry point
    // -----------------------------------------------------------------------

    /**
     * Runs every demonstration in a logical teaching order.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        printHeader("Module 12 – Strings");

        showStringMethods();
        showStringComparison();
        showStringBuilder();
        showTextBlocks();
        showStringSplit();
        showStringFormat();
    }

    // -----------------------------------------------------------------------
    // Utility
    // -----------------------------------------------------------------------

    /**
     * Prints a decorated section header to {@code System.out}.
     *
     * @param title the label to display inside the header banner
     */
    public static void printHeader(String title) {
        String bar = "=".repeat(55);
        System.out.println("\n" + bar);
        System.out.printf("  %s%n", title);
        System.out.println(bar);
    }

    // -----------------------------------------------------------------------
    // 1. Core String methods
    // -----------------------------------------------------------------------

    /**
     * Demonstrates the most frequently used {@link String} instance methods:
     * <ul>
     *   <li>{@code length()} – number of UTF-16 code units</li>
     *   <li>{@code charAt(int)} – character at a given index</li>
     *   <li>{@code substring(int, int)} – extract a slice</li>
     *   <li>{@code indexOf(String)} – first occurrence of a sub-string</li>
     *   <li>{@code contains(CharSequence)} – membership test</li>
     *   <li>{@code replace(CharSequence, CharSequence)} – substitution</li>
     *   <li>{@code trim()} – strip leading/trailing ASCII whitespace</li>
     *   <li>{@code toUpperCase()} – locale-insensitive upper-casing</li>
     * </ul>
     */
    private static void showStringMethods() {
        printHeader("1. String Methods");

        String sample = "  Hello, Java World!  ";

        System.out.println("Original  : \"" + sample + "\"");
        System.out.println("length()  : " + sample.length());
        System.out.println("charAt(8) : " + sample.charAt(8));

        String trimmed = sample.trim();
        System.out.println("trim()    : \"" + trimmed + "\"");
        System.out.println("substring(7, 11) : " + trimmed.substring(7, 11));
        System.out.println("indexOf(\"World\") : " + trimmed.indexOf("World"));
        System.out.println("contains(\"Java\") : " + trimmed.contains("Java"));
        System.out.println("replace(\"World\", \"Universe\") : "
                + trimmed.replace("World", "Universe"));
        System.out.println("toUpperCase() : " + trimmed.toUpperCase());
    }

    // -----------------------------------------------------------------------
    // 2. String comparison
    // -----------------------------------------------------------------------

    /**
     * Illustrates the critical difference between reference equality ({@code ==})
     * and value equality ({@code equals}), plus case-insensitive comparison and
     * lexicographic ordering via {@code compareTo}.
     *
     * <p><strong>Key rule:</strong> always use {@code equals} (or
     * {@code equalsIgnoreCase}) to compare string <em>content</em>; reserve
     * {@code ==} for identity checks.
     */
    private static void showStringComparison() {
        printHeader("2. String Comparison");

        String a = new String("java");   // forces a new heap object
        String b = new String("java");   // another distinct heap object
        String c = "Java";

        System.out.println("a = \"" + a + "\"  b = \"" + b + "\"  c = \"" + c + "\"");
        System.out.println();
        System.out.println("a == b              : " + (a == b)
                + "  (different references)");
        System.out.println("a.equals(b)         : " + a.equals(b)
                + "  (same content)");
        System.out.println("a.equalsIgnoreCase(c): " + a.equalsIgnoreCase(c));

        int cmp = a.compareTo(b);
        System.out.println("a.compareTo(b)      : " + cmp
                + (cmp == 0 ? "  (equal)" : (cmp < 0 ? "  (a < b)" : "  (a > b)")));

        int cmp2 = "apple".compareTo("banana");
        System.out.println("\"apple\".compareTo(\"banana\") : " + cmp2
                + "  (negative → apple comes first)");
    }

    // -----------------------------------------------------------------------
    // 3. StringBuilder
    // -----------------------------------------------------------------------

    /**
     * Shows how {@link StringBuilder} enables efficient, mutable string
     * construction without creating intermediate {@link String} objects.
     *
     * <p>Builds a CSV row by appending fields one at a time, then demonstrates
     * {@code reverse()} as a bonus utility method.
     */
    private static void showStringBuilder() {
        printHeader("3. StringBuilder");

        StringBuilder sb = new StringBuilder();
        String[] fields = {"Alice", "30", "Engineer", "Berlin"};

        for (int i = 0; i < fields.length; i++) {
            sb.append(fields[i]);
            if (i < fields.length - 1) sb.append(",");
        }

        System.out.println("CSV row   : " + sb);
        System.out.println("length()  : " + sb.length());
        System.out.println("charAt(0) : " + sb.charAt(0));

        sb.insert(0, "ROW|");
        System.out.println("insert()  : " + sb);

        sb.delete(0, 4);
        System.out.println("delete()  : " + sb);

        String word = "racecar";
        String reversed = new StringBuilder(word).reverse().toString();
        System.out.println("reverse(\"" + word + "\") : " + reversed);
    }

    // -----------------------------------------------------------------------
    // 4. Text blocks (Java 15+)
    // -----------------------------------------------------------------------

    /**
     * Demonstrates <em>text blocks</em> (JEP 378, finalised in Java 15) for
     * embedding multi-line string literals without manual concatenation or
     * escape sequences.
     *
     * <p>The example constructs a JSON-like payload and shows that the
     * resulting {@link String} is a normal object with all standard methods
     * available.
     */
    private static void showTextBlocks() {
        printHeader("4. Text Blocks (Java 15+)");

        String json = """
                {
                    "module": "Strings",
                    "lesson": 12,
                    "topics": ["methods", "comparison", "StringBuilder"],
                    "active": true
                }
                """;

        System.out.println("Text block content:");
        System.out.println(json);
        System.out.println("contains(\"lesson\") : " + json.contains("lesson"));
        System.out.println("lines count        : " + json.lines().count());
    }

    // -----------------------------------------------------------------------
    // 5. Splitting and trimming
    // -----------------------------------------------------------------------

    /**
     * Parses a raw CSV line using {@link String#split(String)} and trims each
     * token with {@link String#strip()} (Unicode-aware, preferred over
     * {@code trim()} in Java 11+).
     *
     * <p>Demonstrates a common real-world pattern: reading delimited data and
     * normalising whitespace before further processing.
     */
    private static void showStringSplit() {
        printHeader("5. String Split & Trim");

        String csvLine = " Alice ,  30 , Engineer ,  Berlin ";
        System.out.println("Raw line : \"" + csvLine + "\"");

        String[] parts = csvLine.split(",");
        System.out.println("Tokens after split (raw):");
        for (String part : parts) {
            System.out.println("  |" + part + "|");
        }

        System.out.println("Tokens after strip():");
        for (String part : parts) {
            System.out.println("  |" + part.strip() + "|");
        }
    }

    // -----------------------------------------------------------------------
    // 6. Formatted output
    // -----------------------------------------------------------------------

    /**
     * Uses {@link System#out#printf} (and {@link String#format}) to render a
     * neatly aligned table of programming languages and their release years.
     *
     * <p>Format specifiers used:
     * <ul>
     *   <li>{@code %-15s} – left-aligned string in a 15-character field</li>
     *   <li>{@code %6d}   – right-aligned integer in a 6-character field</li>
     *   <li>{@code %8.1f} – floating-point with one decimal place</li>
     * </ul>
     */
    private static void showStringFormat() {
        printHeader("6. String Formatting (printf)");

        String header = String.format("%-15s %6s %8s", "Language", "Year", "Version");
        String separator = "-".repeat(header.length());

        System.out.println(header);
        System.out.println(separator);

        Object[][] data = {
            {"Java",       1995, 21.0},
            {"Python",     1991, 3.12},
            {"Kotlin",     2011, 2.0},
            {"JavaScript", 1995, 2023.0},
        };

        for (Object[] row : data) {
            System.out.printf("%-15s %6d %8.1f%n",
                    row[0], row[1], row[2]);
        }
    }
}
