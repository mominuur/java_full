package module17_file_io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Module 17 - File I/O: Theory
 *
 * <p>Every concept explained in the comments is also demonstrated in the
 * {@code main} method so you can read the theory and immediately see its
 * effect in the console output.</p>
 *
 * <p>Topics covered:
 * <ol>
 *   <li>Path and Files — the modern NIO.2 API (java.nio.file)</li>
 *   <li>Reading files — Files.readString, readAllLines, BufferedReader</li>
 *   <li>Writing files — Files.writeString, write, BufferedWriter</li>
 *   <li>Metadata — exists, isFile, size, lastModified</li>
 *   <li>Directory operations — createDirectory, list, walk</li>
 *   <li>Serialization — ObjectOutputStream / ObjectInputStream overview</li>
 *   <li>Encoding — UTF-8, StandardCharsets</li>
 * </ol>
 *
 * @author  LearningApp - Module 17
 * @version 1.0
 * @since   Java 21
 */
public class Theory {

    private static final String SEPARATOR = "=".repeat(60);

    public static void main(String[] args) {
        printSection("MODULE 17 - FILE I/O: THEORY");
        System.out.println("  Source: src/main/java/module17_file_io/Theory.java");

        explainPathAndFiles();
        explainReading();
        explainWriting();
        explainMetadata();
        explainDirectoryOps();
        explainSerialization();
        explainEncoding();

        printSection("END OF MODULE 17 - THEORY");
        System.out.println("  Next: module17_file_io.Examples -> hands-on examples");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 1 - PATH AND FILES
    // =========================================================================

    /**
     * Explains {@link java.nio.file.Path} and {@link java.nio.file.Files}.
     *
     * <p>{@code Path} is an immutable object that represents a file-system path.
     * It replaces the old {@code java.io.File} class and is the entry point for
     * all NIO.2 operations. {@code Files} is a companion utility class that
     * provides static methods for reading, writing, copying, moving, and
     * inspecting paths.</p>
     */
    private static void explainPathAndFiles() {
        printSection("CONCEPT 1 - Path AND Files (java.nio.file)");

        System.out.println("  Path — immutable representation of a file-system location");
        System.out.println("    Path p = Path.of(\"data\", \"report.txt\");");
        System.out.println("    Path p = Path.of(\"/home/user/notes.txt\");");
        System.out.println("    Path p = Paths.get(\"relative/path\");  // older style");
        System.out.println();
        System.out.println("  Useful Path methods:");
        System.out.println("    p.getFileName()   -> last element  (report.txt)");
        System.out.println("    p.getParent()     -> parent path   (data)");
        System.out.println("    p.toAbsolutePath()-> full OS path");
        System.out.println("    p.resolve(\"sub\") -> appends a child segment");
        System.out.println("    p.relativize(q)  -> relative path from p to q");
        System.out.println();
        System.out.println("  Files — static utility class for I/O operations");
        System.out.println("    Files.readString(path)          // read entire file as String");
        System.out.println("    Files.writeString(path, text)   // write String to file");
        System.out.println("    Files.copy(src, dst)            // copy file");
        System.out.println("    Files.move(src, dst)            // move / rename");
        System.out.println("    Files.delete(path)              // delete file");
        System.out.println("    Files.exists(path)              // check existence");
        System.out.println();

        // Live demo: build and inspect a Path without touching the file system
        Path p = Path.of("data", "report.txt");
        System.out.println("  LIVE DEMO — Path.of(\"data\", \"report.txt\"):");
        System.out.println("    toString()    : " + p);
        System.out.println("    getFileName() : " + p.getFileName());
        System.out.println("    getParent()   : " + p.getParent());
        System.out.println("    isAbsolute()  : " + p.isAbsolute());
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 2 - READING FILES
    // =========================================================================

    /**
     * Explains three common strategies for reading file content.
     *
     * <ul>
     *   <li>{@link Files#readString(Path)} — reads the entire file into a single
     *       {@code String}. Convenient for small files; avoid for large files
     *       because the whole content is loaded into memory at once.</li>
     *   <li>{@link Files#readAllLines(Path)} — reads every line into a
     *       {@code List<String>}. Same memory caveat as {@code readString}.</li>
     *   <li>{@link BufferedReader} — streams the file line by line, making it
     *       suitable for arbitrarily large files. Wrap in try-with-resources so
     *       the reader is closed automatically.</li>
     * </ul>
     */
    private static void explainReading() {
        printSection("CONCEPT 2 - READING FILES");

        System.out.println("  Option A — Files.readString(path)");
        System.out.println("    String content = Files.readString(Path.of(\"file.txt\"));");
        System.out.println("    + One-liner, great for small config / template files");
        System.out.println("    - Loads entire file into memory");
        System.out.println();
        System.out.println("  Option B — Files.readAllLines(path)");
        System.out.println("    List<String> lines = Files.readAllLines(Path.of(\"file.txt\"));");
        System.out.println("    + Returns a List you can iterate or stream");
        System.out.println("    - Also loads entire file into memory");
        System.out.println();
        System.out.println("  Option C — BufferedReader (streaming, memory-efficient)");
        System.out.println("    try (BufferedReader br = Files.newBufferedReader(path)) {");
        System.out.println("        String line;");
        System.out.println("        while ((line = br.readLine()) != null) { ... }");
        System.out.println("    }");
        System.out.println("    + Handles files of any size");
        System.out.println("    + Auto-closed by try-with-resources");
        System.out.println();

        // Live demo using an in-memory reader to simulate file reading
        System.out.println("  LIVE DEMO — BufferedReader line-by-line:");
        String simulatedFile = "alpha\nbeta\ngamma";
        try (BufferedReader br = new BufferedReader(new StringReader(simulatedFile))) {
            String line;
            int lineNum = 1;
            while ((line = br.readLine()) != null) {
                System.out.println("    Line " + lineNum++ + ": " + line);
            }
        } catch (IOException e) {
            System.out.println("    Error: " + e.getMessage());
        }
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 3 - WRITING FILES
    // =========================================================================

    /**
     * Explains three common strategies for writing file content.
     *
     * <ul>
     *   <li>{@link Files#writeString(Path, CharSequence, java.nio.file.OpenOption...)}
     *       — writes a {@code String} in one call. Overwrites by default;
     *       pass {@code StandardOpenOption.APPEND} to append.</li>
     *   <li>{@link Files#write(Path, Iterable, java.nio.file.OpenOption...)}
     *       — writes a collection of lines, adding the platform line separator
     *       after each one.</li>
     *   <li>{@link BufferedWriter} — streams output, ideal for large or
     *       incrementally built content. Obtain via
     *       {@code Files.newBufferedWriter(path)}.</li>
     * </ul>
     */
    private static void explainWriting() {
        printSection("CONCEPT 3 - WRITING FILES");

        System.out.println("  Option A — Files.writeString(path, text)");
        System.out.println("    Files.writeString(Path.of(\"out.txt\"), \"Hello\");");
        System.out.println("    Files.writeString(path, \"more\", StandardOpenOption.APPEND);");
        System.out.println("    + Simple one-liner for small content");
        System.out.println();
        System.out.println("  Option B — Files.write(path, lines)");
        System.out.println("    Files.write(path, List.of(\"line1\", \"line2\"));");
        System.out.println("    + Writes each element followed by a newline");
        System.out.println();
        System.out.println("  Option C — BufferedWriter (streaming)");
        System.out.println("    try (BufferedWriter bw = Files.newBufferedWriter(path)) {");
        System.out.println("        bw.write(\"Hello\");");
        System.out.println("        bw.newLine();");
        System.out.println("    }");
        System.out.println("    + Efficient for large or incremental writes");
        System.out.println();

        // Live demo: write to a StringWriter to show the pattern without disk I/O
        System.out.println("  LIVE DEMO — BufferedWriter pattern (in-memory):");
        StringWriter sw = new StringWriter();
        try (BufferedWriter bw = new BufferedWriter(sw)) {
            bw.write("First line");
            bw.newLine();
            bw.write("Second line");
            bw.newLine();
        } catch (IOException e) {
            System.out.println("    Error: " + e.getMessage());
        }
        System.out.println("    Written content:");
        for (String line : sw.toString().split(System.lineSeparator())) {
            System.out.println("      " + line);
        }
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 4 - METADATA
    // =========================================================================

    /**
     * Explains how to query file-system metadata using {@link Files}.
     *
     * <p>Common metadata checks:
     * <ul>
     *   <li>{@code Files.exists(path)} — returns {@code true} if the path exists</li>
     *   <li>{@code Files.isFile(path)} — {@code true} for a regular file</li>
     *   <li>{@code Files.isDirectory(path)} — {@code true} for a directory</li>
     *   <li>{@code Files.size(path)} — file size in bytes</li>
     *   <li>{@code Files.getLastModifiedTime(path)} — last-modified timestamp</li>
     * </ul>
     * </p>
     */
    private static void explainMetadata() {
        printSection("CONCEPT 4 - FILE METADATA");

        System.out.println("  Files.exists(path)              -> boolean");
        System.out.println("  Files.isFile(path)              -> boolean (regular file)");
        System.out.println("  Files.isDirectory(path)         -> boolean");
        System.out.println("  Files.isReadable(path)          -> boolean");
        System.out.println("  Files.isWritable(path)          -> boolean");
        System.out.println("  Files.size(path)                -> long (bytes)");
        System.out.println("  Files.getLastModifiedTime(path) -> FileTime");
        System.out.println();
        System.out.println("  LIVE DEMO — metadata of the current working directory:");
        Path cwd = Path.of(".");
        System.out.println("    Path         : " + cwd.toAbsolutePath().normalize());
        System.out.println("    exists()     : " + Files.exists(cwd));
        System.out.println("    isDirectory(): " + Files.isDirectory(cwd));
        System.out.println("    isFile()     : " + Files.isRegularFile(cwd));
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 5 - DIRECTORY OPERATIONS
    // =========================================================================

    /**
     * Explains how to create and traverse directories using {@link Files}.
     *
     * <ul>
     *   <li>{@code Files.createDirectory(path)} — creates a single directory;
     *       fails if the parent does not exist.</li>
     *   <li>{@code Files.createDirectories(path)} — creates the full path,
     *       including any missing parent directories.</li>
     *   <li>{@code Files.list(dir)} — returns a lazy {@code Stream<Path>} of
     *       the direct children of a directory (non-recursive).</li>
     *   <li>{@code Files.walk(dir)} — returns a lazy {@code Stream<Path>} that
     *       recursively visits every file and directory under {@code dir}.</li>
     * </ul>
     */
    private static void explainDirectoryOps() {
        printSection("CONCEPT 5 - DIRECTORY OPERATIONS");

        System.out.println("  Files.createDirectory(path)     // single level");
        System.out.println("  Files.createDirectories(path)   // full path, no error if exists");
        System.out.println();
        System.out.println("  Files.list(dir)   — direct children (non-recursive Stream<Path>)");
        System.out.println("    try (Stream<Path> s = Files.list(dir)) {");
        System.out.println("        s.forEach(System.out::println);");
        System.out.println("    }");
        System.out.println();
        System.out.println("  Files.walk(dir)   — recursive Stream<Path>");
        System.out.println("    try (Stream<Path> s = Files.walk(dir)) {");
        System.out.println("        s.filter(Files::isRegularFile).forEach(System.out::println);");
        System.out.println("    }");
        System.out.println();
        System.out.println("  Files.find(dir, depth, matcher) — walk with a BiPredicate filter");
        System.out.println();
        System.out.println("  KEY RULE: Always close Stream<Path> from list/walk/find");
        System.out.println("            (they hold an open directory handle).");
        System.out.println("            Use try-with-resources.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 6 - SERIALIZATION
    // =========================================================================

    /**
     * Provides an overview of Java object serialization.
     *
     * <p>Serialization converts a Java object graph into a byte stream so it can
     * be persisted to disk or sent over a network. Deserialization reverses the
     * process. Key points:
     * <ul>
     *   <li>The class must implement {@link java.io.Serializable} (marker interface).</li>
     *   <li>Declare {@code serialVersionUID} to control version compatibility.</li>
     *   <li>{@link ObjectOutputStream} wraps a {@code FileOutputStream} to write.</li>
     *   <li>{@link ObjectInputStream} wraps a {@code FileInputStream} to read.</li>
     *   <li>Fields marked {@code transient} are excluded from serialization.</li>
     *   <li>Prefer modern alternatives (JSON, Protocol Buffers) for new code.</li>
     * </ul>
     * </p>
     */
    private static void explainSerialization() {
        printSection("CONCEPT 6 - SERIALIZATION OVERVIEW");

        System.out.println("  Serialization  — object -> byte stream (persist / transmit)");
        System.out.println("  Deserialization — byte stream -> object (restore)");
        System.out.println();
        System.out.println("  Requirements:");
        System.out.println("    class Person implements Serializable {");
        System.out.println("        private static final long serialVersionUID = 1L;");
        System.out.println("        private String name;");
        System.out.println("        private transient String password; // excluded");
        System.out.println("    }");
        System.out.println();
        System.out.println("  Writing:");
        System.out.println("    try (ObjectOutputStream oos =");
        System.out.println("             new ObjectOutputStream(new FileOutputStream(\"data.ser\"))) {");
        System.out.println("        oos.writeObject(person);");
        System.out.println("    }");
        System.out.println();
        System.out.println("  Reading:");
        System.out.println("    try (ObjectInputStream ois =");
        System.out.println("             new ObjectInputStream(new FileInputStream(\"data.ser\"))) {");
        System.out.println("        Person p = (Person) ois.readObject();");
        System.out.println("    }");
        System.out.println();
        System.out.println("  CAUTION: Java serialization has security risks.");
        System.out.println("           Prefer JSON (Jackson/Gson) or Protobuf for new projects.");
        System.out.println();
    }

    // =========================================================================
    // CONCEPT 7 - ENCODING
    // =========================================================================

    /**
     * Explains character encoding and why it matters for file I/O.
     *
     * <p>A {@code Charset} maps between characters and bytes. If the encoding
     * used to write a file differs from the one used to read it, the content
     * will be corrupted. Always specify the charset explicitly:
     * <ul>
     *   <li>{@link StandardCharsets#UTF_8} — the universal default; handles all
     *       Unicode characters and is the default for {@code Files.readString}
     *       and {@code Files.writeString} in Java 11+.</li>
     *   <li>{@link StandardCharsets#ISO_8859_1} — Latin-1, legacy Western European.</li>
     *   <li>{@link StandardCharsets#US_ASCII} — 7-bit ASCII only.</li>
     * </ul>
     * </p>
     */
    private static void explainEncoding() {
        printSection("CONCEPT 7 - ENCODING (UTF-8, StandardCharsets)");

        System.out.println("  A Charset maps characters <-> bytes.");
        System.out.println("  Mismatched charsets cause garbled or corrupted text.");
        System.out.println();
        System.out.println("  StandardCharsets constants (no checked exception):");
        System.out.println("    StandardCharsets.UTF_8       — universal, recommended default");
        System.out.println("    StandardCharsets.ISO_8859_1  — Latin-1, legacy");
        System.out.println("    StandardCharsets.US_ASCII    — 7-bit ASCII only");
        System.out.println("    StandardCharsets.UTF_16      — 16-bit Unicode");
        System.out.println();
        System.out.println("  Explicit charset in Files API:");
        System.out.println("    Files.readString(path, StandardCharsets.UTF_8)");
        System.out.println("    Files.writeString(path, text, StandardCharsets.UTF_8)");
        System.out.println("    Files.newBufferedReader(path, StandardCharsets.UTF_8)");
        System.out.println();
        System.out.println("  LIVE DEMO — encode and decode a string with UTF-8:");
        String original = "Cafe\u0301 au lait";   // e + combining accent
        byte[] bytes = original.getBytes(StandardCharsets.UTF_8);
        String decoded = new String(bytes, StandardCharsets.UTF_8);
        System.out.println("    Original : " + original);
        System.out.println("    UTF-8 bytes: " + bytes.length + " bytes");
        System.out.println("    Decoded  : " + decoded);
        System.out.println("    Match    : " + original.equals(decoded));
        System.out.println();
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    /**
     * Prints a visually distinct section header to the console.
     *
     * @param title the section title to display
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
