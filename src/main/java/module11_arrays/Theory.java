package module11_arrays;

import java.util.Arrays;

/**
 * Module 11 – Arrays Theory
 *
 * <p>Covers the seven core concepts of Java arrays through printed explanations
 * paired with live, runnable demonstrations:
 * <ol>
 *   <li>Declaration &amp; initialisation</li>
 *   <li>Element access &amp; mutation</li>
 *   <li>The {@code length} field</li>
 *   <li>Multi-dimensional arrays</li>
 *   <li>{@link java.util.Arrays} utility class</li>
 *   <li>Enhanced for-each iteration</li>
 *   <li>Reference semantics</li>
 * </ol>
 *
 * <p>Run {@link #main(String[])} to see all sections printed to standard output.
 *
 * @author  LearningApp
 * @version 1.0
 * @since   2026-04-10
 */
public class Theory {

    /** Visual separator printed between sections. */
    private static final String SEPARATOR = "=".repeat(55);

    // ---------------------------------------------------------------
    // Entry point
    // ---------------------------------------------------------------

    /**
     * Application entry point. Invokes every concept method in order,
     * wrapping each in a labelled section for readability.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        explainDeclaration();
        explainAccess();
        explainLength();
        explainMultiDimensional();
        explainArraysClass();
        explainForEach();
        explainReferenceSemantics();
    }

    // ---------------------------------------------------------------
    // Section printer
    // ---------------------------------------------------------------

    /**
     * Prints a formatted section header surrounded by {@link #SEPARATOR} lines.
     *
     * @param title the section title to display
     */
    private static void printSection(String title) {
        System.out.println(SEPARATOR);
        System.out.println("  " + title);
        System.out.println(SEPARATOR);
    }

    // ---------------------------------------------------------------
    // Concept methods
    // ---------------------------------------------------------------

    /**
     * Explains the three ways to declare and initialise a Java array:
     * default-value allocation, array initialiser literal, and
     * anonymous array expression.
     *
     * <p>Demo: creates one array of each kind and prints its contents.
     */
    private static void explainDeclaration() {
        printSection("1. Declaration & Initialisation");
        System.out.println("Arrays are fixed-size, ordered containers of a single type.");
        System.out.println("Three common forms:");
        System.out.println("  a) int[] a = new int[3];          // default zeros");
        System.out.println("  b) int[] b = {10, 20, 30};        // initialiser literal");
        System.out.println("  c) int[] c = new int[]{10,20,30}; // anonymous array");

        int[] a = new int[3];
        int[] b = {10, 20, 30};
        int[] c = new int[]{10, 20, 30};

        System.out.println("\nDemo:");
        System.out.println("  a (default) : " + Arrays.toString(a));
        System.out.println("  b (literal) : " + Arrays.toString(b));
        System.out.println("  c (anon)    : " + Arrays.toString(c));
        System.out.println();
    }

    /**
     * Explains zero-based index access for reading and writing array elements,
     * and demonstrates what happens when an out-of-bounds index is used.
     *
     * <p>Demo: reads, mutates, and attempts an illegal access (caught safely).
     */
    private static void explainAccess() {
        printSection("2. Element Access & Mutation");
        System.out.println("Elements are accessed with a zero-based index: array[0]..");
        System.out.println("Writing: array[i] = value;  Reading: int x = array[i];");
        System.out.println("Index out of range throws ArrayIndexOutOfBoundsException.");

        int[] scores = {85, 92, 78};
        System.out.println("\nDemo: scores = " + Arrays.toString(scores));
        System.out.println("  Read  scores[1]  -> " + scores[1]);
        scores[1] = 99;
        System.out.println("  Write scores[1]=99 -> " + Arrays.toString(scores));

        try {
            int bad = scores[10];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("  scores[10] -> " + e.getClass().getSimpleName() + " caught");
        }
        System.out.println();
    }

    /**
     * Explains the built-in {@code length} field that every array exposes,
     * and shows how it drives a standard indexed for-loop.
     *
     * <p>Demo: iterates an array using {@code length} and prints each element.
     */
    private static void explainLength() {
        printSection("3. The length Field");
        System.out.println("Every array has a final field 'length' (not a method).");
        System.out.println("It is set at creation time and never changes.");
        System.out.println("Use it to drive loops: for (int i = 0; i < arr.length; i++)");

        String[] fruits = {"apple", "banana", "cherry", "date"};
        System.out.println("\nDemo: fruits.length = " + fruits.length);
        for (int i = 0; i < fruits.length; i++) {
            System.out.println("  [" + i + "] " + fruits[i]);
        }
        System.out.println();
    }

    /**
     * Explains two-dimensional (and jagged) arrays in Java.
     * A 2-D array is an array of array references, so rows can differ in length.
     *
     * <p>Demo: creates a 3x3 matrix, fills it with row*col values, and prints it.
     */
    private static void explainMultiDimensional() {
        printSection("4. Multi-Dimensional Arrays");
        System.out.println("A 2-D array is declared as: int[][] grid = new int[rows][cols];");
        System.out.println("Java stores it as an array of row-arrays (row-major).");
        System.out.println("Rows can have different lengths (jagged arrays).");

        int[][] grid = new int[3][3];
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                grid[r][c] = r * 3 + c + 1;
            }
        }

        System.out.println("\nDemo: 3x3 matrix filled 1-9:");
        for (int[] row : grid) {
            System.out.println("  " + Arrays.toString(row));
        }
        System.out.println();
    }

    /**
     * Introduces the {@link java.util.Arrays} utility class and its most
     * commonly used methods: {@code sort}, {@code binarySearch}, {@code fill},
     * {@code copyOf}, and {@code toString}.
     *
     * <p>Demo: sorts a random array, searches for a value, fills, and copies.
     */
    private static void explainArraysClass() {
        printSection("5. java.util.Arrays Utility Class");
        System.out.println("java.util.Arrays provides static helpers for common operations:");
        System.out.println("  Arrays.sort(arr)            – sorts in place (natural order)");
        System.out.println("  Arrays.binarySearch(arr, v) – O(log n) search (array must be sorted)");
        System.out.println("  Arrays.fill(arr, v)         – sets every element to v");
        System.out.println("  Arrays.copyOf(arr, len)     – returns a new array of given length");
        System.out.println("  Arrays.toString(arr)        – human-readable string");

        int[] nums = {42, 7, 19, 3, 55};
        System.out.println("\nDemo: original = " + Arrays.toString(nums));
        Arrays.sort(nums);
        System.out.println("  after sort    = " + Arrays.toString(nums));
        int idx = Arrays.binarySearch(nums, 19);
        System.out.println("  binarySearch(19) -> index " + idx);
        int[] filled = new int[4];
        Arrays.fill(filled, 9);
        System.out.println("  fill(4, 9)    = " + Arrays.toString(filled));
        int[] copy = Arrays.copyOf(nums, 3);
        System.out.println("  copyOf(3)     = " + Arrays.toString(copy));
        System.out.println();
    }

    /**
     * Explains the enhanced for-each loop as a clean, index-free way to
     * iterate over all elements of an array (read-only with respect to the array).
     *
     * <p>Demo: sums an array of doubles using for-each.
     */
    private static void explainForEach() {
        printSection("6. Enhanced For-Each Iteration");
        System.out.println("Syntax: for (Type element : array) { ... }");
        System.out.println("Cleaner than indexed loops when the index is not needed.");
        System.out.println("Limitation: cannot modify the array reference itself via element.");

        double[] prices = {9.99, 14.50, 3.75, 22.00};
        double total = 0;
        for (double price : prices) {
            total += price;
        }
        System.out.println("\nDemo: prices = " + Arrays.toString(prices));
        System.out.printf("  sum via for-each = %.2f%n%n", total);
    }

    /**
     * Explains that arrays are objects in Java and variables hold references,
     * not copies. Assigning one array variable to another makes both point to
     * the same underlying data. Use {@link java.util.Arrays#copyOf} or
     * {@link System#arraycopy} for a true independent copy.
     *
     * <p>Demo: shows aliasing side-effect and then a proper defensive copy.
     */
    private static void explainReferenceSemantics() {
        printSection("7. Reference Semantics");
        System.out.println("Array variables store a reference (memory address), not data.");
        System.out.println("Assignment copies the reference -> both variables share one array.");
        System.out.println("Use Arrays.copyOf() or System.arraycopy() for a true clone.");

        int[] original = {1, 2, 3};
        int[] alias    = original;
        alias[0] = 999;
        System.out.println("\nDemo – aliasing:");
        System.out.println("  original after alias[0]=999 : " + Arrays.toString(original));

        int[] trueClone = Arrays.copyOf(original, original.length);
        trueClone[0] = 0;
        System.out.println("\nDemo – true copy:");
        System.out.println("  original after clone[0]=0   : " + Arrays.toString(original));
        System.out.println("  trueClone                   : " + Arrays.toString(trueClone));
        System.out.println();
    }
}
