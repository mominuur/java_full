package module01_basics;

/**
 * Module 01 - Java Basics: Practical Examples
 *
 * <p>This class demonstrates the foundational building blocks of the Java type system.
 * Each section is self-contained and prints labeled output so you can correlate the
 * source code with what you see on the console.
 *
 * <p>Topics covered:
 * <ul>
 *   <li>Primitive data types: byte, short, int, long, float, double, boolean, char</li>
 *   <li>Runtime size and range inspection via wrapper classes (e.g. {@link Byte#MIN_VALUE})</li>
 *   <li>{@link String} as a special reference type (not a primitive)</li>
 *   <li>Literal formats: hexadecimal (0x), binary (0b), and underscore separators</li>
 *   <li>Local type inference with the {@code var} keyword (Java 10+)</li>
 *   <li>Type casting: implicit widening and explicit narrowing conversions</li>
 *   <li>Reference equality ({@code ==}) vs structural equality ({@code .equals()}) for Strings</li>
 * </ul>
 *
 * <p>Java version: 21 (LTS)
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-09
 */

public class Examples {

    // -------------------------------------------------------------------------
    // Entry point
    // -------------------------------------------------------------------------

    /**
     * Runs every demonstration section in order and separates each with a
     * visual divider so the console output is easy to navigate.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        showPrimitiveTypesAndRanges();
        showStringAsSpecialType();
        showLiteralFormats();
        showVarKeyword();
        showTypeCasting();
        showEqualityComparison();
    }

    // =========================================================================
    // Section 1 – Primitive Data Types and Their Ranges
    // =========================================================================

    /**
     * Demonstrates all eight Java primitive types.
     *
     * <p>WHY wrapper classes for ranges?
     * Java primitives have no methods of their own. Each primitive has a
     * corresponding wrapper class (e.g. {@code int} → {@link Integer}) that
     * exposes constants like {@code MIN_VALUE} and {@code MAX_VALUE}, as well
     * as the storage size in bits via {@code SIZE}.
     */
    private static void showPrimitiveTypesAndRanges() {
        printHeader("1. PRIMITIVE DATA TYPES AND THEIR RANGES");

        // --- byte ---
        // 8-bit signed integer. Useful for raw binary data or memory-tight arrays.
        byte byteVal = 100;
        System.out.println("byte");
        System.out.printf("  Size    : %d bits%n", Byte.SIZE);
        System.out.printf("  Range   : %d to %d%n", Byte.MIN_VALUE, Byte.MAX_VALUE);
        System.out.printf("  Example : %d%n%n", byteVal);

        // --- short ---
        // 16-bit signed integer. Rarely used in modern code; mainly for legacy
        // protocols or large arrays where memory savings matter.
        short shortVal = 32_000;
        System.out.println("short");
        System.out.printf("  Size    : %d bits%n", Short.SIZE);
        System.out.printf("  Range   : %d to %d%n", Short.MIN_VALUE, Short.MAX_VALUE);
        System.out.printf("  Example : %d%n%n", shortVal);

        // --- int ---
        // 32-bit signed integer. The default choice for whole numbers in Java.
        int intVal = 2_147_483_000;
        System.out.println("int");
        System.out.printf("  Size    : %d bits%n", Integer.SIZE);
        System.out.printf("  Range   : %d to %d%n", Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.printf("  Example : %d%n%n", intVal);

        // --- long ---
        // 64-bit signed integer. Required when values exceed int's ~2.1 billion limit.
        // The 'L' suffix tells the compiler this literal is a long, not an int.
        long longVal = 9_000_000_000L;
        System.out.println("long");
        System.out.printf("  Size    : %d bits%n", Long.SIZE);
        System.out.printf("  Range   : %d to %d%n", Long.MIN_VALUE, Long.MAX_VALUE);
        System.out.printf("  Example : %d%n%n", longVal);

        // --- float ---
        // 32-bit IEEE 754 floating-point. Prefer double unless memory is critical.
        // The 'f' suffix is mandatory; without it the literal is treated as a double.
        float floatVal = 3.14f;
        System.out.println("float");
        System.out.printf("  Size    : %d bits%n", Float.SIZE);
        System.out.printf("  Range   : %e to %e%n", Float.MIN_VALUE, Float.MAX_VALUE);
        System.out.printf("  Example : %.2f%n%n", floatVal);

        // --- double ---
        // 64-bit IEEE 754 floating-point. The default for decimal literals in Java.
        // Provides roughly twice the precision of float.
        double doubleVal = 3.141592653589793;
        System.out.println("double");
        System.out.printf("  Size    : %d bits%n", Double.SIZE);
        System.out.printf("  Range   : %e to %e%n", Double.MIN_VALUE, Double.MAX_VALUE);
        System.out.printf("  Example : %.15f%n%n", doubleVal);

        // --- boolean ---
        // Represents a logical true/false value. Its JVM storage size is
        // implementation-dependent (often 1 byte in practice, not 1 bit).
        boolean boolVal = true;
        System.out.println("boolean");
        System.out.println("  Size    : JVM-dependent (logical 1-bit concept)");
        System.out.println("  Values  : true | false");
        System.out.printf("  Example : %b%n%n", boolVal);

        // --- char ---
        // 16-bit unsigned Unicode code unit (UTF-16). Holds a single character.
        // Range 0–65535 maps to Unicode Basic Multilingual Plane code points.
        char charVal = 'J';
        System.out.println("char");
        System.out.printf("  Size    : %d bits%n", Character.SIZE);
        System.out.printf("  Range   : %d to %d (Unicode code points)%n",
                (int) Character.MIN_VALUE, (int) Character.MAX_VALUE);
        System.out.printf("  Example : '%c' (numeric value: %d)%n%n", charVal, (int) charVal);
    }

    // =========================================================================
    // Section 2 – String as a Special Type
    // =========================================================================

    /**
     * Explains why {@link String} is treated differently from primitives.
     *
     * <p>WHY is String special?
     * {@code String} is a class (reference type), not a primitive. However, Java
     * gives it primitive-like syntax (double-quoted literals, {@code +} for
     * concatenation) and backs it with a <em>String Pool</em> for interning,
     * which makes it behave almost like a value type in everyday use.
     */
    private static void showStringAsSpecialType() {
        printHeader("2. STRING AS A SPECIAL TYPE");

        // String literals are stored in the String Pool (heap metaspace).
        // The JVM reuses the same object for identical literals — this is called interning.
        String greeting = "Hello, Java 21!";

        System.out.println("Type    : " + greeting.getClass().getName());
        System.out.println("Value   : " + greeting);
        System.out.println("Length  : " + greeting.length() + " characters");

        // Strings are immutable — every "modification" creates a new object.
        // WHY immutable? Thread safety, caching of hash codes, and security
        // (e.g. class names passed to ClassLoader cannot be mutated mid-flight).
        String upper = greeting.toUpperCase();
        System.out.println("Upper   : " + upper);
        System.out.println("Original unchanged: " + greeting);

        // Text blocks (Java 15+) allow multi-line strings without escape sequences.
        String json = """
                {
                    "language": "Java",
                    "version": 21
                }
                """;
        System.out.println("Text block (JSON):");
        System.out.print(json);
    }

    // =========================================================================
    // Section 3 – Literal Formats
    // =========================================================================

    /**
     * Shows alternative ways to write numeric literals in Java source code.
     *
     * <p>WHY alternative literal formats?
     * <ul>
     *   <li><b>Hexadecimal (0x)</b> – natural for bit masks, color codes, memory addresses.</li>
     *   <li><b>Binary (0b)</b> – self-documenting when working with individual bits or flags.</li>
     *   <li><b>Octal (0)</b> – legacy format; avoid in new code to prevent confusion.</li>
     *   <li><b>Underscore separators</b> – purely cosmetic; the compiler strips them.
     *       They dramatically improve readability of large numbers.</li>
     * </ul>
     */
    private static void showLiteralFormats() {
        printHeader("3. LITERAL FORMATS");

        // Hexadecimal — base 16, prefix 0x or 0X.
        // Common use: RGB colors, bitmasks, memory offsets.
        int hexColor = 0xFF5733;
        System.out.printf("Hex literal   : 0xFF5733  -> decimal %d%n", hexColor);

        // Binary — base 2, prefix 0b or 0B (Java 7+).
        // Common use: permission flags, protocol fields, bitwise operations.
        int binaryFlags = 0b1010_1100;
        System.out.printf("Binary literal: 0b1010_1100 -> decimal %d%n", binaryFlags);

        // Underscore separators (Java 7+) — valid inside any numeric literal.
        // Rules: cannot appear at the start, end, or adjacent to a decimal point.
        int million      = 1_000_000;
        long creditCard  = 1234_5678_9012_3456L;
        double pi        = 3.141_592_653_589_793;

        System.out.printf("Underscore int   : 1_000_000          -> %,d%n", million);
        System.out.printf("Underscore long  : 1234_5678_9012_3456 -> %d%n", creditCard);
        System.out.printf("Underscore double: 3.141_592_653...   -> %.15f%n", pi);

        // Long suffix 'L' — distinguishes long literals from int literals.
        // WHY uppercase L? Lowercase 'l' looks identical to the digit '1' in many fonts.
        long bigNumber = 10_000_000_000L;
        System.out.printf("Long literal  : 10_000_000_000L -> %d%n", bigNumber);

        // Float suffix 'f' — without it, 3.14 is a double and the assignment would
        // require an explicit cast.
        float approxPi = 3.14f;
        System.out.printf("Float literal : 3.14f           -> %.2f%n", approxPi);
    }

    // =========================================================================
    // Section 4 – The 'var' Keyword (Local Type Inference)
    // =========================================================================

    /**
     * Demonstrates local variable type inference introduced in Java 10.
     *
     * <p>WHY {@code var}?
     * It reduces boilerplate when the type is already obvious from the right-hand
     * side of the assignment. The type is still <em>statically determined</em> at
     * compile time — {@code var} is not dynamic typing. It cannot be used for
     * fields, method parameters, or return types.
     */
    private static void showVarKeyword() {
        printHeader("4. VAR KEYWORD (LOCAL TYPE INFERENCE - JAVA 10+)");

        // The compiler infers 'message' as String.
        var message = "Type inferred as String";
        System.out.println("var message = \"...\"");
        System.out.println("  Inferred type : " + ((Object) message).getClass().getSimpleName());
        System.out.println("  Value         : " + message);

        // The compiler infers 'count' as int.
        var count = 42;
        System.out.println("\nvar count = 42");
        System.out.println("  Inferred type : " + ((Object) count).getClass().getSimpleName());
        System.out.println("  Value         : " + count);

        // The compiler infers 'ratio' as double.
        var ratio = 0.618;
        System.out.println("\nvar ratio = 0.618");
        System.out.println("  Inferred type : " + ((Object) ratio).getClass().getSimpleName());
        System.out.println("  Value         : " + ratio);

        // WHY NOT always use var?
        // Clarity suffers when the right-hand side does not make the type obvious.
        // Example of POOR readability (avoid this style):
        //   var x = compute();   // What type does compute() return? Reader must look it up.
        // Example of GOOD readability:
        //   var list = new ArrayList<String>();  // Type is immediately visible.
        System.out.println("\nNote: var is a compile-time feature — the bytecode is identical");
        System.out.println("      to explicitly typed declarations. It is NOT dynamic typing.");
    }

    // =========================================================================
    // Section 5 – Type Casting
    // =========================================================================

    /**
     * Illustrates both directions of numeric type conversion.
     *
     * <p>WHY two kinds of casting?
     * <ul>
     *   <li><b>Widening (implicit)</b> – moving to a larger type is always safe;
     *       no data can be lost, so the compiler does it automatically.</li>
     *   <li><b>Narrowing (explicit)</b> – moving to a smaller type may truncate
     *       bits or lose precision. The developer must acknowledge the risk with
     *       an explicit cast operator {@code (type)}.</li>
     * </ul>
     */
    private static void showTypeCasting() {
        printHeader("5. TYPE CASTING");

        // --- Widening (implicit) ---
        // int -> long -> float -> double: each step fits in the larger container.
        int    intSource  = 150;
        long   toLong     = intSource;   // compiler inserts widening automatically
        float  toFloat    = intSource;   // int 150 becomes float 150.0
        double toDouble   = intSource;   // int 150 becomes double 150.0

        System.out.println("Widening (implicit) — no data loss:");
        System.out.printf("  int    %d  ->  long   %d%n",  intSource, toLong);
        System.out.printf("  int    %d  ->  float  %.1f%n", intSource, toFloat);
        System.out.printf("  int    %d  ->  double %.1f%n", intSource, toDouble);

        // char -> int widening: char is an unsigned 16-bit value; int can hold it.
        char letter    = 'A';
        int  charAsInt = letter;   // 'A' == 65 in Unicode
        System.out.printf("  char   '%c' ->  int    %d  (Unicode code point)%n%n", letter, charAsInt);

        // --- Narrowing (explicit) ---
        // double -> int: the fractional part is truncated (NOT rounded).
        // WHY truncation? The JVM simply discards the bits beyond the decimal point.
        double doubleSource = 9.99;
        int    truncated    = (int) doubleSource;   // explicit cast required
        System.out.println("Narrowing (explicit) — potential data loss:");
        System.out.printf("  double %.2f  ->  int  %d  (fraction truncated, not rounded)%n",
                doubleSource, truncated);

        // long -> int: if the long value exceeds Integer.MAX_VALUE, the high-order
        // bits are silently discarded — this is called overflow.
        long   bigLong    = 10_000_000_000L;
        int    overflowed = (int) bigLong;   // loses upper 32 bits
        System.out.printf("  long   %d  ->  int  %d  (overflow: upper bits discarded)%n",
                bigLong, overflowed);

        // int -> byte: only the lowest 8 bits survive.
        int  intToByte = 300;                // binary: 1_0010_1100
        byte narrowed  = (byte) intToByte;  // keeps lower 8 bits: 0010_1100 = 44
        System.out.printf("  int    %d  ->  byte %d  (only lowest 8 bits kept)%n%n",
                intToByte, narrowed);

        // Safe narrowing: when the value is within the target type's range,
        // narrowing produces the expected result.
        int  safeInt  = 42;
        byte safeByte = (byte) safeInt;
        System.out.printf("  int    %d  ->  byte %d  (safe: value within byte range)%n",
                safeInt, safeByte);
    }

    // =========================================================================
    // Section 6 – == vs .equals() for Strings
    // =========================================================================

    /**
     * Clarifies one of the most common sources of bugs for Java beginners.
     *
     * <p>WHY does this distinction matter?
     * <ul>
     *   <li>{@code ==} compares <em>object references</em> (memory addresses).
     *       Two variables are {@code ==} only if they point to the exact same object.</li>
     *   <li>{@code .equals()} compares <em>content</em> (character by character).
     *       This is almost always what you want when comparing Strings.</li>
     * </ul>
     *
     * <p>The String Pool complicates things: identical string <em>literals</em>
     * are interned (reused), so {@code ==} may accidentally return {@code true}
     * for literals — but this is an implementation detail you must never rely on.
     */
    private static void showEqualityComparison() {
        printHeader("6. == vs .equals() FOR STRINGS");

        // Both literals are interned into the String Pool.
        // The JVM reuses the same object, so == happens to be true here.
        String literalA = "Java";
        String literalB = "Java";

        System.out.println("String Pool (interned literals):");
        System.out.printf("  literalA = \"Java\",  literalB = \"Java\"%n");
        System.out.printf("  literalA == literalB       : %b  (same pooled object — do NOT rely on this)%n",
                literalA == literalB);
        System.out.printf("  literalA.equals(literalB)  : %b  (content comparison — always correct)%n%n",
                literalA.equals(literalB));

        // 'new String(...)' explicitly creates a new heap object outside the pool.
        // Now == is false even though the content is identical.
        String heapA = new String("Java");
        String heapB = new String("Java");

        System.out.println("Heap objects (new String(...)):");
        System.out.printf("  heapA = new String(\"Java\"),  heapB = new String(\"Java\")%n");
        System.out.printf("  heapA == heapB             : %b  (different objects on the heap)%n",
                heapA == heapB);
        System.out.printf("  heapA.equals(heapB)        : %b  (same content)%n%n",
                heapA.equals(heapB));

        // String.intern() forces a heap string back into the pool.
        // After interning, == works again — but this is an advanced optimisation,
        // not a substitute for .equals().
        String interned = heapA.intern();
        System.out.println("After heapA.intern():");
        System.out.printf("  interned == literalA       : %b  (both now reference the pool object)%n",
                interned == literalA);

        // Null-safe comparison: if the variable might be null, call equals()
        // on the known-non-null side (or use Objects.equals()).
        String maybeNull = null;
        System.out.println("\nNull-safe comparison:");
        System.out.printf("  \"Java\".equals(maybeNull)   : %b  (safe — no NullPointerException)%n",
                "Java".equals(maybeNull));
        // maybeNull.equals("Java") would throw NullPointerException — never do this.

        // Case-insensitive comparison.
        String mixed = "JAVA";
        System.out.printf("  \"Java\".equalsIgnoreCase(\"%s\") : %b%n",
                mixed, "Java".equalsIgnoreCase(mixed));

        System.out.println("\nGolden rule: ALWAYS use .equals() (or Objects.equals()) to compare Strings.");
    }

    // =========================================================================
    // Utility
    // =========================================================================

    /**
     * Prints a formatted section header to visually separate console output.
     *
     * @param title the section title to display
     */
    private static void printHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(65));
        System.out.println("  " + title);
        System.out.println("=".repeat(65));
    }
}
