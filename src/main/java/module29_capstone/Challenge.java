package module29_capstone;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Module 29 - Capstone: Challenge. Five tasks extending Library (in Examples.java).
 * @author LearningApp - Module 29  @version 1.0  @since Java 21
 */
public class Challenge {
    public static void main(String[] args) {
        System.out.println("=".repeat(65));
        System.out.println("  MODULE 29 - CAPSTONE: CHALLENGE");
        System.out.println("=".repeat(65));
        task1_borrowAndReturn(); task2_searchByYearRange();
        task3_sortCatalogue();   task4_statistics(); task5_exportToCsv();
    }
    // TASK 1: Borrow/Return -- TODO 1a: borrow(isbn,borrower) add BorrowRecord(book,borrower,LocalDate.now())
    //                          TODO 1b: returnBook(isbn)->boolean  TODO 1c: currentBorrowings()->List<BorrowRecord>
    private static void task1_borrowAndReturn() {
        System.out.println("\n--- TASK 1: Borrow / Return Tracking ---");
        ExtendedLibrary lib = buildLib();
        // TODO: lib.borrow("978-0-13-468599-1","Alice"); lib.borrow("978-0-13-235088-4","Bob");
        // TODO: print lib.currentBorrowings() (expect 2); lib.returnBook("978-0-13-468599-1");
        // TODO: print lib.currentBorrowings() (expect 1)
        System.out.println("  (implement TODOs and remove this line)");
    }
    // TASK 2: findByYearRange(from,to) -- filter b.year()>=from && b.year()<=to
    private static void task2_searchByYearRange() {
        System.out.println("\n--- TASK 2: Search by Year Range ---");
        // TODO: buildLib().findByYearRange(2000,2020) -- expect Clean Code, Effective Java, Pragmatic
        System.out.println("  (implement findByYearRange and remove this line)");
    }
    // TASK 3: sortedByTitle/Author/Year -- Comparator.comparing(Book::title/author), comparingInt(Book::year)
    private static void task3_sortCatalogue() {
        System.out.println("\n--- TASK 3: Sort Catalogue ---");
        // TODO: print buildLib().sortedByTitle(), sortedByAuthor(), sortedByYear()
        System.out.println("  (implement sort methods and remove this line)");
    }
    // TASK 4: mostBorrowed() -- groupingBy isbn, counting, max, flatMap findByIsbn
    private static void task4_statistics() {
        System.out.println("\n--- TASK 4: Statistics (Most Borrowed) ---");
        ExtendedLibrary lib = buildLib();
        lib.borrow("978-0-13-468599-1","Alice"); lib.returnBook("978-0-13-468599-1");
        lib.borrow("978-0-13-468599-1","Bob");   lib.returnBook("978-0-13-468599-1");
        lib.borrow("978-0-13-235088-4","Carol");
        // TODO: lib.mostBorrowed() -- expect Effective Java (borrowed twice)
        System.out.println("  (implement mostBorrowed and remove this line)");
    }
    // TASK 5: exportCsv() -- "isbn,title,author,year" header + one csv line per book
    private static void task5_exportToCsv() {
        System.out.println("\n--- TASK 5: Export to CSV ---");
        // TODO: System.out.println(buildLib().exportCsv())
        System.out.println("  (implement exportCsv and remove this line)");
    }
    private static ExtendedLibrary buildLib() {
        ExtendedLibrary lib = new ExtendedLibrary();
        lib.add(new Book("978-0-13-468599-1","Effective Java",          "Joshua Bloch", 2018));
        lib.add(new Book("978-0-13-235088-4","Clean Code",              "Robert Martin",2008));
        lib.add(new Book("978-0-20-163361-0","The Pragmatic Programmer","David Thomas", 2019));
        return lib;
    }
}
class BorrowRecord {
    private final Book book; private final String borrower; private final LocalDate borrowDate;
    BorrowRecord(Book b, String br, LocalDate d) { book=b; borrower=br; borrowDate=d; }
    Book book() { return book; } String borrower() { return borrower; }
    LocalDate borrowDate() { return borrowDate; }
    @Override public String toString() { return book.title()+" -> "+borrower+" (since "+borrowDate+")"; }
}
class ExtendedLibrary extends Library {
    final List<BorrowRecord> borrowRecords = new ArrayList<>();
    public void borrow(String isbn, String borrower) { /* TODO 1a */ }
    public boolean returnBook(String isbn)           { /* TODO 1b */ return false; }
    public List<BorrowRecord> currentBorrowings()    { /* TODO 1c */ return List.of(); }
    public List<Book> findByYearRange(int from, int to) { /* TODO 2a */ return List.of(); }
    public List<Book> sortedByTitle()  { /* TODO 3a */ return List.of(); }
    public List<Book> sortedByAuthor() { /* TODO 3b */ return List.of(); }
    public List<Book> sortedByYear()   { /* TODO 3c */ return List.of(); }
    public Optional<Book> mostBorrowed() { /* TODO 4a */ return Optional.empty(); }
    public String exportCsv()            { /* TODO 5a */ return "isbn,title,author,year"; }
}
// SOLUTION:
// T1: borrow->findByIsbn.orElseThrow; borrowRecords.add(new BorrowRecord(b,borrower,LocalDate.now()))
//     returnBook->borrowRecords.removeIf(r->r.book().isbn().equals(isbn))
//     currentBorrowings->List.copyOf(borrowRecords)
// T2: listAll().stream().filter(b->b.year()>=from&&b.year()<=to).toList()
// T3: listAll().stream().sorted(Comparator.comparing(Book::title)).toList()  (same for author/year)
// T4: borrowRecords.stream().collect(groupingBy(r->r.book().isbn(),counting()))
//     .entrySet().stream().max(Map.Entry.comparingByValue()).flatMap(e->findByIsbn(e.getKey()))
// T5: "isbn,title,author,year"+lineSep+listAll().stream()
//     .map(b->b.isbn()+","+b.title()+","+b.author()+","+b.year()).collect(joining(lineSep))
