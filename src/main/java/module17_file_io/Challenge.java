package module17_file_io;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Module 17 - File I/O: Challenge
 *
 * <p>Five tasks that cover the core file I/O skills from this module.
 * Attempt each TODO before reading the solution at the bottom of the file.</p>
 *
 * <p>Tasks:
 * <ol>
 *   <li>{@code writeLines(Path, List)} — write a list of strings to a file</li>
 *   <li>{@code countLines(Path)} — count the number of lines in a file</li>
 *   <li>{@code copyFile(Path, Path)} — copy a file without using Files.copy</li>
 *   <li>{@code findFilesWithExtension(Path, String)} — walk a directory tree</li>
 *   <li>{@code wordCount(Path)} — build a word-frequency map from a file</li>
 * </ol>
 * </p>
 *
 * @author  LearningApp - Module 17
 * @version 1.0
 * @since   Java 21
 */
public class Challenge {

    public static void main(String[] args) throws IOException {
        printHeader("MODULE 17 - FILE I/O: CHALLENGE");

        // Shared temp directory for all tasks
        Path tempDir = Files.createTempDirectory("module17_challenge_");
        System.out.println("  Working directory: " + tempDir);

        // =====================================================================
        // TASK 1 — writeLines
        // =====================================================================
        /*
         * Implement writeLines(Path p, List<String> lines) below.
         * - Writes each string in 'lines' as a separate line in the file at p.
         * - Creates the file if it does not exist; overwrites if it does.
         * - Use UTF-8 encoding.
         *
         * Hint: Files.write(path, lines, charset) does exactly this.
         */

        // TODO: implement writeLines, then uncomment:
        // System.out.println("\nTask 1 - writeLines:");
        // Path task1File = tempDir.resolve("task1.txt");
        // writeLines(task1File, List.of("apple", "banana", "cherry"));
        // System.out.println("  Written: " + Files.readAllLines(task1File));

        // =====================================================================
        // TASK 2 — countLines
        // =====================================================================
        /*
         * Implement countLines(Path p) below.
         * - Returns the number of lines in the file at p.
         * - An empty file returns 0.
         * - Declare 'throws IOException'.
         *
         * Hint: Files.readAllLines(p).size() is the simplest approach.
         *       For large files, consider Files.lines(p) with a stream count.
         */

        // TODO: implement countLines, then uncomment:
        // System.out.println("\nTask 2 - countLines:");
        // Path task2File = tempDir.resolve("task2.txt");
        // Files.writeString(task2File, "one\ntwo\nthree\n");
        // System.out.println("  Line count: " + countLines(task2File));  // expected: 3

        // =====================================================================
        // TASK 3 — copyFile
        // =====================================================================
        /*
         * Implement copyFile(Path src, Path dst) below.
         * - Copies the content of src into dst WITHOUT using Files.copy.
         * - Read src as a String, write it to dst.
         * - Declare 'throws IOException'.
         *
         * Hint: Files.readString + Files.writeString is the simplest approach.
         */

        // TODO: implement copyFile, then uncomment:
        // System.out.println("\nTask 3 - copyFile:");
        // Path src = tempDir.resolve("source.txt");
        // Path dst = tempDir.resolve("destination.txt");
        // Files.writeString(src, "copy me!\n");
        // copyFile(src, dst);
        // System.out.println("  dst content: " + Files.readString(dst).strip());

        // =====================================================================
        // TASK 4 — findFilesWithExtension
        // =====================================================================
        /*
         * Implement findFilesWithExtension(Path dir, String ext) below.
         * - Walks the directory tree rooted at dir.
         * - Returns a List<Path> of all regular files whose name ends with ext.
         * - ext should include the dot, e.g. ".txt".
         * - Declare 'throws IOException'.
         *
         * Hint: Files.walk(dir) returns a Stream<Path>. Filter with
         *       Files::isRegularFile and p.toString().endsWith(ext).
         *       Remember to close the stream (try-with-resources).
         */

        // TODO: implement findFilesWithExtension, then uncomment:
        // System.out.println("\nTask 4 - findFilesWithExtension:");
        // Files.writeString(tempDir.resolve("a.txt"), "a");
        // Files.writeString(tempDir.resolve("b.txt"), "b");
        // Files.writeString(tempDir.resolve("c.log"), "c");
        // List<Path> txtFiles = findFilesWithExtension(tempDir, ".txt");
        // System.out.println("  .txt files found: " + txtFiles.size());  // expected: 2+

        // =====================================================================
        // TASK 5 — wordCount
        // =====================================================================
        /*
         * Implement wordCount(Path p) below.
         * - Reads the file at p and returns a Map<String, Integer> where each
         *   key is a word (lowercase, split on whitespace) and the value is
         *   the number of times it appears.
         * - Punctuation attached to words should be stripped (e.g. "hello," -> "hello").
         * - Declare 'throws IOException'.
         *
         * Hint: Files.readString, then split("\\s+"), then strip punctuation
         *       with replaceAll("[^a-zA-Z0-9]", ""), then count with a Map.
         */

        // TODO: implement wordCount, then uncomment:
        // System.out.println("\nTask 5 - wordCount:");
        // Path task5File = tempDir.resolve("task5.txt");
        // Files.writeString(task5File, "the cat sat on the mat the cat");
        // Map<String, Integer> counts = wordCount(task5File);
        // System.out.println("  'the' appears : " + counts.get("the"));  // expected: 3
        // System.out.println("  'cat' appears : " + counts.get("cat"));  // expected: 2

        System.out.println();
        System.out.println("  Implement each TODO, then scroll down to compare with the solution.");

        // Cleanup temp directory
        try (var stream = Files.walk(tempDir)) {
            stream.sorted(java.util.Comparator.reverseOrder())
                  .forEach(p -> { try { Files.deleteIfExists(p); } catch (IOException ignored) {} });
        }
        System.out.println();
    }

    // =========================================================================
    // TODO: implement the five methods here
    // =========================================================================

    // Task 1
    // static void writeLines(Path p, List<String> lines) throws IOException { ... }

    // Task 2
    // static int countLines(Path p) throws IOException { ... }

    // Task 3
    // static void copyFile(Path src, Path dst) throws IOException { ... }

    // Task 4
    // static List<Path> findFilesWithExtension(Path dir, String ext) throws IOException { ... }

    // Task 5
    // static Map<String, Integer> wordCount(Path p) throws IOException { ... }

    // =========================================================================
    // Utility
    // =========================================================================

    /**
     * Prints a visually distinct section header to the console.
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

// =============================================================================
// SOLUTION — Read only after attempting the challenge yourself!
// =============================================================================

// ---- Task 1 solution --------------------------------------------------------
//
// static void writeLines(Path p, List<String> lines) throws IOException {
//     Files.write(p, lines, StandardCharsets.UTF_8,
//             StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
// }

// ---- Task 2 solution --------------------------------------------------------
//
// static int countLines(Path p) throws IOException {
//     try (var stream = Files.lines(p, StandardCharsets.UTF_8)) {
//         return (int) stream.count();
//     }
// }

// ---- Task 3 solution --------------------------------------------------------
//
// static void copyFile(Path src, Path dst) throws IOException {
//     String content = Files.readString(src, StandardCharsets.UTF_8);
//     Files.writeString(dst, content, StandardCharsets.UTF_8,
//             StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
// }

// ---- Task 4 solution --------------------------------------------------------
//
// static List<Path> findFilesWithExtension(Path dir, String ext) throws IOException {
//     try (var stream = Files.walk(dir)) {
//         return stream
//                 .filter(Files::isRegularFile)
//                 .filter(p -> p.toString().endsWith(ext))
//                 .toList();
//     }
// }

// ---- Task 5 solution --------------------------------------------------------
//
// static Map<String, Integer> wordCount(Path p) throws IOException {
//     Map<String, Integer> counts = new java.util.HashMap<>();
//     String content = Files.readString(p, StandardCharsets.UTF_8);
//     for (String token : content.split("\\s+")) {
//         String word = token.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
//         if (!word.isEmpty()) {
//             counts.merge(word, 1, Integer::sum);
//         }
//     }
//     return counts;
// }
