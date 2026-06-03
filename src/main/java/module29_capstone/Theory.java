package module29_capstone;

/**
 * Module 29 - Capstone: Theory
 * Library Management System requirements, design decisions, and module concept map.
 *
 * @author  LearningApp - Module 29
 * @version 1.0
 * @since   Java 21
 */
public class Theory {

    private static final String SEPARATOR = "=".repeat(65);

    public static void main(String[] args) {
        printSection("MODULE 29 - CAPSTONE: THEORY");
        System.out.println("  Library Management System — unifies modules 01-28.");
        printRequirements();
        printDesignDecisions();
        printConceptMap();
        printSection("END OF MODULE 29 - THEORY");
        System.out.println("  Next: module29_capstone.Examples  ->  working implementation");
    }

    private static void printRequirements() {
        printSection("SECTION 1 - REQUIREMENTS");
        System.out.println("  ENTITIES");
        System.out.println("  Book         - record(String isbn, String title, String author, int year)");
        System.out.println("  Library      - class; List<Book> catalogue; add/remove/find/list");
        System.out.println("  BorrowRecord - class(Book book, String borrower, LocalDate borrowDate)");
        System.out.println();
        System.out.println("  FUNCTIONAL REQUIREMENTS");
        System.out.println("  FR-1  Add a book (duplicate isbn rejected).");
        System.out.println("  FR-2  Remove a book by isbn.");
        System.out.println("  FR-3  findByIsbn(isbn) -> Optional<Book>.");
        System.out.println("  FR-4  findByAuthor(author) -> List<Book>.");
        System.out.println("  FR-5  listAll() -> List<Book>.");
        System.out.println("  FR-6  Borrow a book (creates BorrowRecord).");
        System.out.println("  FR-7  Return a book (removes BorrowRecord).");
        System.out.println("  FR-8  Search by year range.");
        System.out.println("  FR-9  Sort by title / author / year.");
        System.out.println("  FR-10 Most-borrowed statistics.");
        System.out.println("  FR-11 Export catalogue to CSV.");
    }

    private static void printDesignDecisions() {
        printSection("SECTION 2 - DESIGN DECISIONS");
        System.out.println("  1. RECORD FOR Book");
        System.out.println("     Value object; isbn is the unique key. Records give");
        System.out.println("     equals/hashCode/toString for free and enforce immutability.");
        System.out.println();
        System.out.println("  2. Optional<Book> FOR LOOKUPS");
        System.out.println("     findByIsbn returns Optional, not null. Forces callers to");
        System.out.println("     handle the absent case, eliminating NullPointerException.");
        System.out.println();
        System.out.println("  3. ArrayList<Book> FOR CATALOGUE");
        System.out.println("     Preserves insertion order; isbn uniqueness enforced in add().");
        System.out.println();
        System.out.println("  4. STREAMS FOR QUERIES AND SORTING");
        System.out.println("     filter, sorted, Comparator.comparing — declarative and concise.");
        System.out.println();
        System.out.println("  5. LocalDate FOR BorrowRecord");
        System.out.println("     Immutable, timezone-free — correct for a library due-date.");
    }

    private static void printConceptMap() {
        printSection("SECTION 3 - MODULE CONCEPT MAP");
        String[][] map = {
            {"01-04 Basics/Methods",  "Book fields, variables, add/remove/find methods"},
            {"06-10 OOP",             "Library class, ExtendedLibrary extends Library"},
            {"11-15 Data Structures", "ArrayList<Book>, Optional<Book>, List.copyOf()"},
            {"16    Exceptions",      "IllegalArgumentException for duplicate isbn"},
            {"17    File I/O",        "CSV export writes lines to a file (Challenge)"},
            {"18-20 Streams/Lambda",  "filter, sorted, Comparator.comparing, groupingBy"},
            {"26    Design Patterns", "Repository pattern for Library"},
            {"27    Best Practices",  "Meaningful names, small methods, Optional over null"},
            {"28    Testing",         "Each public method has a corresponding test scenario"},
        };
        for (String[] row : map) {
            System.out.printf("  Module %-22s -> %s%n", row[0], row[1]);
        }
    }

    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int pad = (SEPARATOR.length() - title.length() - 2) / 2;
        System.out.println(" ".repeat(Math.max(0, pad)) + " " + title);
        System.out.println(SEPARATOR);
    }
}
