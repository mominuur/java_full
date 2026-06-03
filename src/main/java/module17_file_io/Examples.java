package module17_file_io;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Module 17 - File I/O: Practical Examples
 *
 * <p>Each section is self-contained and prints labeled output so you can
 * correlate the source code with what you see on the console.</p>
 *
 * <p>All file operations use a temporary file created at the start of
 * {@code main} and deleted at the end, so no permanent files are left on disk.</p>
 *
 * <p>Topics demonstrated:
 * <ul>
 *   <li>Write a temp file with {@code Files.writeString}</li>
 *   <li>Read it back with {@code Files.readString}</li>
 *   <li>Append content with {@code StandardOpenOption.APPEND}</li>
 *   <li>Read all lines with {@code Files.readAllLines}</li>
 *   <li>Inspect file metadata (size, last-modified, attributes)</li>
 *   <li>Delete the file with {@code Files.delete}</li>
 * </ul>
 * </p>
 *
 * @author  LearningApp - Module 17
 * @version 1.0
 * @since   Java 21
 */
public class Examples {

    /** Formatter used when displaying last-modified timestamps. */
    private static final DateTimeFormatter TIMESTAMP_FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                             .withZone(ZoneId.systemDefault());

    public static void main(String[] args) {
        printHeader("MODULE 17 - FILE I/O: EXAMPLES");

        // All examples share a single temp file created here.
        Path tempFile;
        try {
            tempFile = Files.createTempFile("module17_", ".txt");
        } catch (IOException e) {
            System.out.println("  Could not create temp file: " + e.getMessage());
            return;
        }

        System.out.println("  Temp file: " + tempFile);
        System.out.println();

        showWriteString(tempFile);
        showReadString(tempFile);
        showAppend(tempFile);
        showReadAllLines(tempFile);
        showMetadata(tempFile);
        showDelete(tempFile);
    }

    // =========================================================================
    // Example 1 - Write with Files.writeString
    // =========================================================================

    /**
     * Writes initial content to {@code path} using {@link Files#writeString}.
     *
     * <p>{@code Files.writeString} creates the file if it does not exist and
     * overwrites it if it does. The charset defaults to UTF-8 when not specified,
     * but we pass {@link StandardCharsets#UTF_8} explicitly for clarity.</p>
     *
     * @param path the file to write to
     */
    private static void showWriteString(Path path) {
        printHeader("1. WRITE WITH Files.writeString");

        String content = "Hello, File I/O!\nJava NIO.2 makes file handling simple.\n";

        try {
            Files.writeString(path, content, StandardCharsets.UTF_8);
            System.out.println("  Written content:");
            System.out.println("  ----------------");
            System.out.print(content.indent(2));
            System.out.println("  File written successfully -> " + path.getFileName());
        } catch (IOException e) {
            System.out.println("  Write failed: " + e.getMessage());
        }
        System.out.println();
    }

    // =========================================================================
    // Example 2 - Read back with Files.readString
    // =========================================================================

    /**
     * Reads the entire file content as a single {@code String} using
     * {@link Files#readString}.
     *
     * <p>This is the simplest approach for small files. The entire content is
     * loaded into memory in one call, so avoid it for very large files.</p>
     *
     * @param path the file to read from
     */
    private static void showReadString(Path path) {
        printHeader("2. READ WITH Files.readString");

        try {
            String content = Files.readString(path, StandardCharsets.UTF_8);
            System.out.println("  Read " + content.length() + " characters from " + path.getFileName());
            System.out.println("  Content:");
            System.out.println("  --------");
            System.out.print(content.indent(2));
        } catch (IOException e) {
            System.out.println("  Read failed: " + e.getMessage());
        }
        System.out.println();
    }

    // =========================================================================
    // Example 3 - Append with StandardOpenOption.APPEND
    // =========================================================================

    /**
     * Appends additional lines to an existing file using
     * {@link StandardOpenOption#APPEND}.
     *
     * <p>Without {@code APPEND}, {@code Files.writeString} would overwrite the
     * file. Combining {@code APPEND} with {@code CREATE} ensures the file is
     * created if it does not yet exist.</p>
     *
     * @param path the file to append to
     */
    private static void showAppend(Path path) {
        printHeader("3. APPEND WITH StandardOpenOption.APPEND");

        String extra = "Appended line 1\nAppended line 2\n";

        try {
            Files.writeString(path, extra, StandardCharsets.UTF_8,
                    StandardOpenOption.APPEND, StandardOpenOption.CREATE);
            System.out.println("  Appended " + extra.length() + " characters to " + path.getFileName());
            System.out.println("  Appended text:");
            System.out.print(extra.indent(2));
        } catch (IOException e) {
            System.out.println("  Append failed: " + e.getMessage());
        }
        System.out.println();
    }

    // =========================================================================
    // Example 4 - Read all lines with Files.readAllLines
    // =========================================================================

    /**
     * Reads every line of the file into a {@code List<String>} using
     * {@link Files#readAllLines}.
     *
     * <p>Each element in the returned list corresponds to one line; the line
     * terminators are stripped. This is convenient when you need random access
     * to lines or want to process them with the Stream API.</p>
     *
     * @param path the file to read from
     */
    private static void showReadAllLines(Path path) {
        printHeader("4. READ LINES WITH Files.readAllLines");

        try {
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            System.out.println("  Total lines: " + lines.size());
            System.out.println("  Lines:");
            for (int i = 0; i < lines.size(); i++) {
                System.out.printf("    [%2d] %s%n", i + 1, lines.get(i));
            }
        } catch (IOException e) {
            System.out.println("  Read failed: " + e.getMessage());
        }
        System.out.println();
    }

    // =========================================================================
    // Example 5 - File metadata
    // =========================================================================

    /**
     * Inspects file metadata using {@link Files} utility methods and
     * {@link BasicFileAttributes}.
     *
     * <p>Reading {@code BasicFileAttributes} in a single call is more efficient
     * than making individual {@code Files.size()}, {@code Files.isRegularFile()},
     * and {@code Files.getLastModifiedTime()} calls, because the OS only needs
     * to perform one stat operation.</p>
     *
     * @param path the file to inspect
     */
    private static void showMetadata(Path path) {
        printHeader("5. FILE METADATA");

        try {
            BasicFileAttributes attrs =
                    Files.readAttributes(path, BasicFileAttributes.class);

            Instant modified = attrs.lastModifiedTime().toInstant();

            System.out.println("  Path          : " + path.toAbsolutePath());
            System.out.println("  File name     : " + path.getFileName());
            System.out.println("  Exists        : " + Files.exists(path));
            System.out.println("  Is regular    : " + attrs.isRegularFile());
            System.out.println("  Is directory  : " + attrs.isDirectory());
            System.out.println("  Size (bytes)  : " + attrs.size());
            System.out.println("  Last modified : " + TIMESTAMP_FMT.format(modified));
            System.out.println("  Is readable   : " + Files.isReadable(path));
            System.out.println("  Is writable   : " + Files.isWritable(path));
        } catch (IOException e) {
            System.out.println("  Metadata read failed: " + e.getMessage());
        }
        System.out.println();
    }

    // =========================================================================
    // Example 6 - Delete the file
    // =========================================================================

    /**
     * Deletes the file at {@code path} using {@link Files#delete}.
     *
     * <p>{@code Files.delete} throws {@link java.nio.file.NoSuchFileException}
     * if the path does not exist. Use {@link Files#deleteIfExists} when you
     * want a no-op instead of an exception for missing files.</p>
     *
     * @param path the file to delete
     */
    private static void showDelete(Path path) {
        printHeader("6. DELETE FILE");

        System.out.println("  Before delete — exists: " + Files.exists(path));
        try {
            Files.delete(path);
            System.out.println("  Files.delete() called successfully.");
        } catch (IOException e) {
            System.out.println("  Delete failed: " + e.getMessage());
        }
        System.out.println("  After delete  — exists: " + Files.exists(path));
        System.out.println();
    }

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
