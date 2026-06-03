package module11_arrays;

/**
 * Module 11 - Arrays Challenge
 *
 * <p>This class contains five array-manipulation tasks designed to reinforce
 * core array concepts in Java. Each method has a {@code TODO} marker where
 * the student must supply the implementation.
 *
 * <p>A fully-worked {@link ChallengeSolution} class is provided at the bottom
 * of this file (commented out) for reference after the student has attempted
 * each task independently.
 *
 * <p>Tasks overview:
 * <ol>
 *   <li>{@link #reverseArray(int[])}   – reverse an array in-place</li>
 *   <li>{@link #findMax(int[])}        – find the maximum element</li>
 *   <li>{@link #removeDuplicates(int[])} – remove duplicates using a boolean seen-array</li>
 *   <li>{@link #matrixMultiply(int[][], int[][])} – multiply two 2x2 matrices</li>
 *   <li>{@link #rotateLeft(int[], int)} – rotate an array left by k positions</li>
 * </ol>
 *
 * @author  Learning App
 * @version 1.0
 * @since   2026-04-10
 */
public class Challenge {

    // -------------------------------------------------------------------------
    // main – drives all five tasks with sample data
    // -------------------------------------------------------------------------

    /**
     * Entry point. Calls each task method with sample data and prints results
     * so the student can verify correctness at a glance.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // --- Task 1: reverseArray ---
        System.out.println("=== Task 1: reverseArray ===");
        int[] arr1 = {1, 2, 3, 4, 5};
        reverseArray(arr1);
        System.out.println("Reversed: " + java.util.Arrays.toString(arr1));
        // Expected: [5, 4, 3, 2, 1]

        // --- Task 2: findMax ---
        System.out.println("\n=== Task 2: findMax ===");
        int[] arr2 = {3, 7, 1, 9, 4};
        int max = findMax(arr2);
        System.out.println("Max: " + max);
        // Expected: 9

        // --- Task 3: removeDuplicates ---
        System.out.println("\n=== Task 3: removeDuplicates ===");
        int[] arr3 = {4, 2, 7, 2, 4, 9, 7, 1};
        int[] noDups = removeDuplicates(arr3);
        System.out.println("No duplicates: " + java.util.Arrays.toString(noDups));
        // Expected: [4, 2, 7, 9, 1]  (first-occurrence order preserved)

        // --- Task 4: matrixMultiply ---
        System.out.println("\n=== Task 4: matrixMultiply ===");
        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = {{5, 6}, {7, 8}};
        int[][] product = matrixMultiply(a, b);
        System.out.println("Matrix product:");
        for (int[] row : product) {
            System.out.println("  " + java.util.Arrays.toString(row));
        }
        // Expected: [19, 22]
        //           [43, 50]

        // --- Task 5: rotateLeft ---
        System.out.println("\n=== Task 5: rotateLeft ===");
        int[] arr5 = {1, 2, 3, 4, 5};
        int[] rotated = rotateLeft(arr5, 2);
        System.out.println("Rotated left by 2: " + java.util.Arrays.toString(rotated));
        // Expected: [3, 4, 5, 1, 2]
    }

    // -------------------------------------------------------------------------
    // Task 1
    // -------------------------------------------------------------------------

    /**
     * Reverses the given array <em>in-place</em> using a two-pointer approach.
     *
     * <p>Example:
     * <pre>
     *   Input : [1, 2, 3, 4, 5]
     *   Output: [5, 4, 3, 2, 1]  (same array, mutated)
     * </pre>
     *
     * @param arr the array to reverse; must not be {@code null}
     */
    public static void reverseArray(int[] arr) {
        // TODO: use two pointers (left = 0, right = arr.length - 1).
        //       Swap arr[left] and arr[right], then move the pointers inward
        //       until left >= right.
    }

    // -------------------------------------------------------------------------
    // Task 2
    // -------------------------------------------------------------------------

    /**
     * Returns the largest element in the array.
     *
     * <p>Example:
     * <pre>
     *   Input : [3, 7, 1, 9, 4]
     *   Output: 9
     * </pre>
     *
     * @param arr the array to search; must not be {@code null} or empty
     * @return the maximum integer value found in {@code arr}
     */
    public static int findMax(int[] arr) {
        // TODO: initialise a variable 'max' to arr[0].
        //       Iterate from index 1 to arr.length - 1.
        //       If arr[i] > max, update max.
        //       Return max.
        return 0; // placeholder
    }

    // -------------------------------------------------------------------------
    // Task 3
    // -------------------------------------------------------------------------

    /**
     * Returns a new array containing only the first occurrence of each value
     * found in {@code arr}, preserving original order.
     *
     * <p>Constraint: use a {@code boolean[] seen} of length 101 (values 0-100).
     *
     * <p>Example:
     * <pre>
     *   Input : [4, 2, 7, 2, 4, 9, 7, 1]
     *   Output: [4, 2, 7, 9, 1]
     * </pre>
     *
     * @param arr the source array; values must be in the range [0, 100]
     * @return a new {@code int[]} with duplicates removed
     */
    public static int[] removeDuplicates(int[] arr) {
        // TODO:
        //  1. Declare boolean[] seen = new boolean[101].
        //  2. First pass: count unique elements (seen[arr[i]] not yet true).
        //  3. Allocate result array of that count.
        //  4. Reset seen (or use a fresh one).
        //  5. Second pass: fill result with first-occurrence values.
        //  6. Return result.
        return new int[0]; // placeholder
    }

    // -------------------------------------------------------------------------
    // Task 4
    // -------------------------------------------------------------------------

    /**
     * Multiplies two 2x2 matrices and returns the resulting 2x2 matrix.
     *
     * <p>Standard matrix multiplication formula for 2x2:
     * <pre>
     *   result[i][j] = a[i][0] * b[0][j]  +  a[i][1] * b[1][j]
     * </pre>
     *
     * <p>Example:
     * <pre>
     *   a = [[1,2],[3,4]]   b = [[5,6],[7,8]]
     *   result = [[19,22],[43,50]]
     * </pre>
     *
     * @param a a 2x2 integer matrix
     * @param b a 2x2 integer matrix
     * @return a new 2x2 {@code int[][]} representing {@code a * b}
     */
    public static int[][] matrixMultiply(int[][] a, int[][] b) {
        // TODO:
        //  1. Declare int[][] result = new int[2][2].
        //  2. Use nested loops: outer over rows i (0..1),
        //     inner over columns j (0..1).
        //  3. result[i][j] = a[i][0]*b[0][j] + a[i][1]*b[1][j].
        //  4. Return result.
        return new int[2][2]; // placeholder
    }

    // -------------------------------------------------------------------------
    // Task 5
    // -------------------------------------------------------------------------

    /**
     * Returns a <em>new</em> array that is {@code arr} rotated left by
     * {@code k} positions.
     *
     * <p>A left rotation by 1 moves the first element to the last position.
     * {@code k} is normalised with {@code k % arr.length} to handle values
     * larger than the array length.
     *
     * <p>Example:
     * <pre>
     *   Input : [1, 2, 3, 4, 5], k = 2
     *   Output: [3, 4, 5, 1, 2]
     * </pre>
     *
     * @param arr the source array; must not be {@code null} or empty
     * @param k   number of positions to rotate left; may be &gt;= arr.length
     * @return a new {@code int[]} rotated left by {@code k} positions
     */
    public static int[] rotateLeft(int[] arr, int k) {
        // TODO:
        //  1. Normalise: k = k % arr.length  (handles k >= length).
        //  2. Allocate int[] result = new int[arr.length].
        //  3. For each index i, result[i] = arr[(i + k) % arr.length].
        //  4. Return result.
        return new int[0]; // placeholder
    }
}

/*
 * =============================================================================
 * ChallengeSolution  –  reference implementation (read AFTER attempting tasks)
 * =============================================================================
 *
 * package module11_arrays;
 *
 * import java.util.Arrays;
 *
 * public class ChallengeSolution {
 *
 *     public static void main(String[] args) {
 *
 *         // Task 1
 *         int[] arr1 = {1, 2, 3, 4, 5};
 *         reverseArray(arr1);
 *         System.out.println("Reversed: " + Arrays.toString(arr1));
 *         // [5, 4, 3, 2, 1]
 *
 *         // Task 2
 *         int[] arr2 = {3, 7, 1, 9, 4};
 *         System.out.println("Max: " + findMax(arr2));
 *         // 9
 *
 *         // Task 3
 *         int[] arr3 = {4, 2, 7, 2, 4, 9, 7, 1};
 *         System.out.println("No duplicates: " + Arrays.toString(removeDuplicates(arr3)));
 *         // [4, 2, 7, 9, 1]
 *
 *         // Task 4
 *         int[][] a = {{1, 2}, {3, 4}};
 *         int[][] b = {{5, 6}, {7, 8}};
 *         int[][] product = matrixMultiply(a, b);
 *         System.out.println("Matrix product:");
 *         for (int[] row : product) System.out.println("  " + Arrays.toString(row));
 *         // [19, 22]
 *         // [43, 50]
 *
 *         // Task 5
 *         int[] arr5 = {1, 2, 3, 4, 5};
 *         System.out.println("Rotated left by 2: " + Arrays.toString(rotateLeft(arr5, 2)));
 *         // [3, 4, 5, 1, 2]
 *     }
 *
 *     // --- Task 1: reverseArray ---
 *     public static void reverseArray(int[] arr) {
 *         int left = 0;
 *         int right = arr.length - 1;
 *         while (left < right) {
 *             int temp  = arr[left];
 *             arr[left] = arr[right];
 *             arr[right] = temp;
 *             left++;
 *             right--;
 *         }
 *     }
 *
 *     // --- Task 2: findMax ---
 *     public static int findMax(int[] arr) {
 *         int max = arr[0];
 *         for (int i = 1; i < arr.length; i++) {
 *             if (arr[i] > max) {
 *                 max = arr[i];
 *             }
 *         }
 *         return max;
 *     }
 *
 *     // --- Task 3: removeDuplicates ---
 *     public static int[] removeDuplicates(int[] arr) {
 *         boolean[] seen = new boolean[101];
 *         int count = 0;
 *         for (int v : arr) {
 *             if (!seen[v]) {
 *                 seen[v] = true;
 *                 count++;
 *             }
 *         }
 *         int[] result = new int[count];
 *         boolean[] seen2 = new boolean[101];
 *         int idx = 0;
 *         for (int v : arr) {
 *             if (!seen2[v]) {
 *                 seen2[v] = true;
 *                 result[idx++] = v;
 *             }
 *         }
 *         return result;
 *     }
 *
 *     // --- Task 4: matrixMultiply ---
 *     public static int[][] matrixMultiply(int[][] a, int[][] b) {
 *         int[][] result = new int[2][2];
 *         for (int i = 0; i < 2; i++) {
 *             for (int j = 0; j < 2; j++) {
 *                 result[i][j] = a[i][0] * b[0][j] + a[i][1] * b[1][j];
 *             }
 *         }
 *         return result;
 *     }
 *
 *     // --- Task 5: rotateLeft ---
 *     public static int[] rotateLeft(int[] arr, int k) {
 *         int n = arr.length;
 *         k = k % n;
 *         int[] result = new int[n];
 *         for (int i = 0; i < n; i++) {
 *             result[i] = arr[(i + k) % n];
 *         }
 *         return result;
 *     }
 * }
 * =============================================================================
 */
