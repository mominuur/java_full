package module29_capstone;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Module 29 - Capstone: Examples
 * Defines Book (record) and Library (class); demonstrates all core operations.
 * Book and Library are package-private so Challenge.java can extend them.
 *
 * @author  LearningApp - Module 29
 * @version 1.0
 * @since   Java 21
 */
public class Examples {

    public static void main(String[] args) {
        printHeader("MODULE 29 - CAPSTONE: EXAMPLES");
        demoAddAndList();
        demoFindByIsbn();
        demoFindByAuthor();
        demoRemove();
        demoDuplicateGuard();
        printHeader("END OF EXAMPLES");
        System.out.println("  Next: module29_capstone.Challenge  ->  extend the system");
    }

    private static void demoAddAndList() {
        printHeader("DEMO 1 - ADD BOOKS AND LIST ALL");
        Library lib = new Library();
        lib.add(new Book("978-0-13-468599-1", "Effective Java",            "Joshua Bloch",    2018));
        lib.add(new Book("978-0-13-235088-4", "Clean Code",                "Robert Martin",   2008));
        lib.add(new Book("978-0-20-163361-0", "The Pragmatic Programmer",  "David Thomas",    2019));
        lib.add(new Book("978-0-13-110362-7", "The C Programming Language","Brian Kernighan", 1988));
        lib.listAll().forEach(b -> System.out.printf("  [%s] %s by %s (%d)%n",
            b.isbn(), b.title(), b.author(), b.year()));
    }

    private static void demoFindByIsbn() {
        printHeader("DEMO 2 - FIND BY ISBN (Optional<Book>)");
        Library lib = buildSampleLibrary();
        lib.findByIsbn("978-0-13-468599-1")
           .ifPresentOrElse(b -> System.out.println("  Found: " + b.title() + " by " + b.author()),
                            ()  -> System.out.println("  Not found"));
        lib.findByIsbn("000-0-00-000000-0")
           .ifPresentOrElse(b -> System.out.println("  Found: " + b.title()),
                            ()  -> System.out.println("  Not found (Optional empty - no NPE)"));
    }

    private static void demoFindByAuthor() {
        printHeader("DEMO 3 - FIND BY AUTHOR");
        Library lib = buildSampleLibrary();
        lib.add(new Book("978-0-13-235089-1", "Clean Architecture", "Robert Martin", 2017));
        System.out.println("  Books by Robert Martin:");
        lib.findByAuthor("Robert Martin")
           .forEach(b -> System.out.printf("    - %s (%d)%n", b.title(), b.year()));
    }

    private static void demoRemove() {
        printHeader("DEMO 4 - REMOVE BY ISBN");
        Library lib = buildSampleLibrary();
        String isbn = "978-0-13-235088-4";
        System.out.println("  Before: " + lib.listAll().size() + " book(s)");
        System.out.println("  Removed: " + lib.remove(isbn));
        System.out.println("  After : " + lib.listAll().size() + " book(s)");
        System.out.println("  Remove again: " + lib.remove(isbn) + " (already gone)");
    }

    private static void demoDuplicateGuard() {
        printHeader("DEMO 5 - DUPLICATE ISBN GUARD");
        Library lib = new Library();
        lib.add(new Book("978-0-13-468599-1", "Effective Java", "Joshua Bloch", 2018));
        try {
            lib.add(new Book("978-0-13-468599-1", "Effective Java 4th Ed", "Joshua Bloch", 2025));
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught: " + e.getMessage());
        }
        System.out.println("  Catalogue size: " + lib.listAll().size());
    }

    static Library buildSampleLibrary() {
        Library lib = new Library();
        lib.add(new Book("978-0-13-468599-1", "Effective Java",           "Joshua Bloch",  2018));
        lib.add(new Book("978-0-13-235088-4", "Clean Code",               "Robert Martin", 2008));
        lib.add(new Book("978-0-20-163361-0", "The Pragmatic Programmer", "David Thomas",  2019));
        return lib;
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(65));
        System.out.println("  " + title);
        System.out.println("=".repeat(65));
    }
}

// =============================================================================
// DOMAIN MODEL -- package-private; visible to Challenge.java in same package
// =============================================================================

/** Immutable value object. isbn is the unique business key. */
record Book(String isbn, String title, String author, int year) {}

/** Stateful repository. Private catalogue; all access via public API. */
class Library {
    private final List<Book> catalogue = new ArrayList<>();

    public void add(Book book) {
        if (findByIsbn(book.isbn()).isPresent())
            throw new IllegalArgumentException("Duplicate isbn: " + book.isbn());
        catalogue.add(book);
    }

    public boolean remove(String isbn) {
        return catalogue.removeIf(b -> b.isbn().equals(isbn));
    }

    public Optional<Book> findByIsbn(String isbn) {
        return catalogue.stream().filter(b -> b.isbn().equals(isbn)).findFirst();
    }

    public List<Book> findByAuthor(String author) {
        return catalogue.stream().filter(b -> b.author().equals(author)).toList();
    }

    public List<Book> listAll() { return List.copyOf(catalogue); }
}
