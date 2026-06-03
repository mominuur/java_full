package module11_arrays;

import java.util.Arrays;

/**
 * Module 11 – Arrays in Java.
 *
 * <p>Demonstrates the core array concepts available in Java 21:
 * <ul>
 *   <li>Declaration and initialisation of single-dimensional arrays</li>
 *   <li>Multi-dimensional (2-D) arrays and nested-loop traversal</li>
 *   <li>Utility methods from {@link java.util.Arrays}</li>
 *   <li>Linear search algorithm</li>
 *   <li>Bubble sort algorithm</li>
 *   <li>Shallow copy vs {@link java.util.Arrays#copyOf} deep copy</li>
 * </ul>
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
     * Application entry point – runs every demonstration in sequence.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        showDeclaration();
        showMultiDimensional();
        showArraysClass();
        showLinearSearch();
        showBubbleSort();
        showArrayCopy();
    }

    // -----------------------------------------------------------------------
    // Helper
    // -----------------------------------------------------------------------

    /**
     * Prints a formatted section header to {@code System.out}.
     *
     * @param title the section title to display
     */
    private static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  " + title);
        System.out.println("=".repeat(55));
    }

    // -----------------------------------------------------------------------
    // 1. Declaration & Initialisation
    // -----------------------------------------------------------------------

    /**
     * Demonstrates how to declare and initialise single-dimensional arrays.
     *
     * <p>Shows two common styles:
     * <ol>
     *   <li>Declare with {@code new} and assign elements by index.</li>
     *   <li>Use an array initialiser literal {@code { ... }}.</li>
     * </ol>
     */
    private static void showDeclaration() {
        printHeader("1. Array Declaration & Initialisation");

        // Style 1 – allocate then assign
        int[] scores = new int[5];
        scores[0] = 95;
        scores[1] = 82;
        scores[2] = 76;
        scores[3] = 88;
        scores[4] = 91;

        System.out.println("int[] scores (assigned by index): " + Arrays.toString(scores));
        System.out.println("Length: " + scores.length);

        // Style 2 – initialiser literal
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
        System.out.println("String[] days (literal):          " + Arrays.toString(days));

        // Accessing individual elements
        System.out.println("First day : " + days[0]);
        System.out.println("Last score: " + scores[scores.length - 1]);
    }

    // -----------------------------------------------------------------------
    // 2. Multi-Dimensional Arrays
    // -----------------------------------------------------------------------

    /**
     * Demonstrates a 3x3 two-dimensional integer matrix.
     *
     * <p>The matrix is populated with sequential values and printed using
     * nested {@code for} loops, illustrating row-major traversal.
     */
    private static void showMultiDimensional() {
        printHeader("2. Multi-Dimensional Arrays (3x3 Matrix)");

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Matrix contents:");
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.printf("%4d", matrix[row][col]);
            }
            System.out.println();
        }

        System.out.println("Element at [1][2]: " + matrix[1][2]);
        System.out.println("Rows: " + matrix.length + "  Cols: " + matrix[0].length);
    }

    // -----------------------------------------------------------------------
    // 3. java.util.Arrays Utility Class
    // -----------------------------------------------------------------------

    /**
     * Showcases the most commonly used methods from {@link java.util.Arrays}:
     * <ul>
     *   <li>{@link Arrays#sort(int[])} – sorts in ascending order in-place</li>
     *   <li>{@link Arrays#binarySearch(int[], int)} – O(log n) search on a sorted array</li>
     *   <li>{@link Arrays#fill(int[], int)} – fills every element with a value</li>
     *   <li>{@link Arrays#copyOf(int[], int)} – copies with a new length</li>
     *   <li>{@link Arrays#toString(int[])} – human-readable string representation</li>
     * </ul>
     */
    private static void showArraysClass() {
        printHeader("3. java.util.Arrays Utility Methods");

        int[] numbers = {42, 7, 19, 3, 55, 28, 11};
        System.out.println("Original : " + Arrays.toString(numbers));

        // sort
        Arrays.sort(numbers);
        System.out.println("Sorted   : " + Arrays.toString(numbers));

        // binarySearch (array must be sorted first)
        int target = 28;
        int idx = Arrays.binarySearch(numbers, target);
        System.out.println("binarySearch(" + target + ") -> index " + idx);

        // fill
        int[] filled = new int[5];
        Arrays.fill(filled, 7);
        System.out.println("fill(7)  : " + Arrays.toString(filled));

        // copyOf – extend length
        int[] extended = Arrays.copyOf(numbers, numbers.length + 3);
        System.out.println("copyOf (extended by 3): " + Arrays.toString(extended));

        // copyOf – truncate length
        int[] truncated = Arrays.copyOf(numbers, 4);
        System.out.println("copyOf (first 4 only) : " + Arrays.toString(truncated));
    }

    // -----------------------------------------------------------------------
    // 4. Linear Search
    // -----------------------------------------------------------------------

    /**
     * Demonstrates a linear (sequential) search on an unsorted integer array.
     *
     * <p>Time complexity: O(n). Each element is compared to the target until
     * a match is found or the array is exhausted.
     */
    private static void showLinearSearch() {
        printHeader("4. Linear Search");

        int[] data = {34, 7, 23, 32, 5, 62, 18};
        System.out.println("Array : " + Arrays.toString(data));

        int[] targets = {23, 99};
        for (int target : targets) {
            int result = -1;
            for (int i = 0; i < data.length; i++) {
                if (data[i] == target) {
                    result = i;
                    break;
                }
            }
            if (result >= 0) {
                System.out.println("Search " + target + " -> found at index " + result);
            } else {
                System.out.println("Search " + target + " -> not found");
            }
        }
    }

    // -----------------------------------------------------------------------
    // 5. Bubble Sort
    // -----------------------------------------------------------------------

    /**
     * Implements and demonstrates the bubble sort algorithm on an integer array.
     *
     * <p>Bubble sort repeatedly steps through the array, compares adjacent
     * elements, and swaps them if they are in the wrong order. The pass is
     * repeated until no swaps occur (early-exit optimisation).
     *
     * <p>Time complexity: O(n²) worst case, O(n) best case (already sorted).
     */
    private static void showBubbleSort() {
        printHeader("5. Bubble Sort");

        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Before: " + Arrays.toString(arr));

        int n = arr.length;
        for (int pass = 0; pass < n - 1; pass++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - pass; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j]     = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break; // already sorted – early exit
        }

        System.out.println("After : " + Arrays.toString(arr));
    }

    // -----------------------------------------------------------------------
    // 6. Array Copy – Shallow vs Arrays.copyOf
    // -----------------------------------------------------------------------

    /**
     * Contrasts a shallow (reference) copy with a true independent copy
     * produced by {@link Arrays#copyOf}.
     *
     * <ul>
     *   <li><b>Shallow copy</b> – both variables point to the same array
     *       object; mutating one affects the other.</li>
     *   <li>{@code Arrays.copyOf}</b> – allocates a new array and copies
     *       element values; the two arrays are fully independent.</li>
     * </ul>
     */
    private static void showArrayCopy() {
        printHeader("6. Array Copy – Shallow vs Arrays.copyOf");

        int[] original = {10, 20, 30, 40, 50};

        // Shallow copy (same reference)
        int[] shallowCopy = original;
        shallowCopy[0] = 999;
        System.out.println("After shallow copy mutation:");
        System.out.println("  original   : " + Arrays.toString(original));
        System.out.println("  shallowCopy: " + Arrays.toString(shallowCopy));
        System.out.println("  Same object? " + (original == shallowCopy));

        // Reset original
        original[0] = 10;

        // Independent copy via Arrays.copyOf
        int[] deepCopy = Arrays.copyOf(original, original.length);
        deepCopy[0] = 777;
        System.out.println("\nAfter Arrays.copyOf mutation:");
        System.out.println("  original : " + Arrays.toString(original));
        System.out.println("  deepCopy : " + Arrays.toString(deepCopy));
        System.out.println("  Same object? " + (original == deepCopy));
    }
}
