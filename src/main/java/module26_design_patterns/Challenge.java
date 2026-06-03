package module26_design_patterns;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Module 26 - Design Patterns: Challenge
 *
 * <p>Five skeleton tasks to implement. Work through each TODO, then compare
 * your solution against the SOLUTION section at the bottom of this file.</p>
 *
 * <ol>
 *   <li>Thread-safe Singleton</li>
 *   <li>Factory for Payment types</li>
 *   <li>Observer for stock price updates</li>
 *   <li>Strategy for text formatting (upper / lower / title case)</li>
 *   <li>Decorator adding logging to any List</li>
 * </ol>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   Java 21
 */
public class Challenge {

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("  MODULE 26 - DESIGN PATTERNS: CHALLENGE");
        System.out.println("=".repeat(60));

        task1_singleton();
        task2_factory();
        task3_observer();
        task4_strategy();
        task5_decorator();
    }

    // =========================================================================
    // TASK 1 - Thread-safe Singleton
    // =========================================================================
    /*
     * Implement a thread-safe DatabaseConnection Singleton using
     * double-checked locking.
     *
     * Requirements:
     *   - Private constructor that sets a 'url' field
     *   - Static volatile instance field
     *   - Static getInstance() that uses double-checked locking
     *   - getUrl() accessor
     *
     * Expected output (identity hashes will differ but must be equal):
     *   conn1 == conn2: true
     *   URL: jdbc:h2:mem:testdb
     */
    private static void task1_singleton() {
        System.out.println("\n--- TASK 1: Thread-safe Singleton ---");

        // TODO: call DatabaseConnection.getInstance() twice, assert same instance
        // DatabaseConnection conn1 = DatabaseConnection.getInstance();
        // DatabaseConnection conn2 = DatabaseConnection.getInstance();
        // System.out.println("conn1 == conn2: " + (conn1 == conn2));
        // System.out.println("URL: " + conn1.getUrl());

        System.out.println("  [implement DatabaseConnection below and uncomment above]");
    }

    // TODO: implement DatabaseConnection here
    // static final class DatabaseConnection { ... }


    // =========================================================================
    // TASK 2 - Factory for Payment types
    // =========================================================================
    /*
     * Implement a PaymentFactory that creates Payment objects by type string.
     *
     * Payment types to support:
     *   "credit"  -> CreditCardPayment  (fee: 2.5%)
     *   "paypal"  -> PayPalPayment      (fee: 1.5%)
     *   "crypto"  -> CryptoPayment      (fee: 0.5%)
     *
     * Requirements:
     *   - Payment interface with: void process(double amount); String type();
     *   - Three concrete implementations (records are fine)
     *   - PaymentFactory.create(String type) static factory method
     *   - Throw IllegalArgumentException for unknown types
     *
     * Expected output:
     *   Processing CREDIT_CARD payment of $100.00 (fee: $2.50)
     *   Processing PAYPAL payment of $100.00 (fee: $1.50)
     *   Processing CRYPTO payment of $100.00 (fee: $0.50)
     */
    private static void task2_factory() {
        System.out.println("\n--- TASK 2: Payment Factory ---");

        // TODO: uncomment after implementing Payment, PaymentFactory, and concrete types
        // double amount = 100.0;
        // for (String type : List.of("credit", "paypal", "crypto")) {
        //     PaymentFactory.create(type).process(amount);
        // }

        System.out.println("  [implement Payment, PaymentFactory, and concrete types below]");
    }

    // TODO: implement Payment interface, concrete types, and PaymentFactory here


    // =========================================================================
    // TASK 3 - Observer for stock price updates
    // =========================================================================
    /*
     * Implement an Observer pattern for stock price updates.
     *
     * Requirements:
     *   - StockObserver @FunctionalInterface with onPriceChange(String ticker, double price)
     *   - StockMarket class (Subject) with:
     *       subscribe(StockObserver)
     *       unsubscribe(StockObserver)
     *       updatePrice(String ticker, double price)  <- notifies all observers
     *   - Use CopyOnWriteArrayList for thread-safe observer storage
     *
     * Expected output (after subscribing two observers and updating AAPL):
     *   [Dashboard] AAPL -> $182.50
     *   [AlertBot]  AAPL -> $182.50 *** HIGH PRICE ***
     */
    private static void task3_observer() {
        System.out.println("\n--- TASK 3: Stock Price Observer ---");

        // TODO: uncomment after implementing StockObserver and StockMarket
        // StockMarket market = new StockMarket();
        // market.subscribe((ticker, price) ->
        //     System.out.printf("  [Dashboard] %s -> $%.2f%n", ticker, price));
        // StockObserver alertBot = (ticker, price) -> {
        //     String alert = price > 150 ? " *** HIGH PRICE ***" : "";
        //     System.out.printf("  [AlertBot]  %s -> $%.2f%s%n", ticker, price, alert);
        // };
        // market.subscribe(alertBot);
        // market.updatePrice("AAPL", 182.50);
        // market.unsubscribe(alertBot);
        // market.updatePrice("AAPL", 140.00);  // only Dashboard receives this

        System.out.println("  [implement StockObserver and StockMarket below]");
    }

    // TODO: implement StockObserver and StockMarket here


    // =========================================================================
    // TASK 4 - Strategy for text formatting
    // =========================================================================
    /*
     * Implement a TextFormatter that accepts a formatting strategy as a lambda.
     *
     * Requirements:
     *   - TextFormatter class with:
     *       constructor(java.util.function.UnaryOperator<String> strategy)
     *       setStrategy(UnaryOperator<String>)
     *       String format(String input)
     *   - Demonstrate three strategies:
     *       UPPERCASE  : "hello world" -> "HELLO WORLD"
     *       LOWERCASE  : "HELLO WORLD" -> "hello world"
     *       TITLE CASE : "hello world" -> "Hello World"
     *         (capitalize first letter of each word)
     *
     * Expected output:
     *   HELLO WORLD
     *   hello world
     *   Hello World
     */
    private static void task4_strategy() {
        System.out.println("\n--- TASK 4: Text Formatting Strategy ---");

        // TODO: uncomment after implementing TextFormatter
        // TextFormatter formatter = new TextFormatter(String::toUpperCase);
        // System.out.println("  " + formatter.format("hello world"));
        //
        // formatter.setStrategy(String::toLowerCase);
        // System.out.println("  " + formatter.format("HELLO WORLD"));
        //
        // formatter.setStrategy(s -> {
        //     String[] words = s.split(" ");
        //     StringBuilder sb = new StringBuilder();
        //     for (String w : words) {
        //         if (!sb.isEmpty()) sb.append(" ");
        //         sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1).toLowerCase());
        //     }
        //     return sb.toString();
        // });
        // System.out.println("  " + formatter.format("hello world"));

        System.out.println("  [implement TextFormatter below]");
    }

    // TODO: implement TextFormatter here


    // =========================================================================
    // TASK 5 - Decorator adding logging to any List
    // =========================================================================
    /*
     * Implement a generic AuditList<E> that wraps any List<E> and logs
     * every add and remove call to System.out.
     *
     * Requirements:
     *   - AuditList<E> implements List<E>
     *   - Constructor: AuditList(List<E> delegate, String listName)
     *   - add(E e)      prints: [listName] ADD: e
     *   - remove(Object o) prints: [listName] REMOVE: o -> true/false
     *   - All other methods delegate to the wrapped list
     *
     * Expected output:
     *   [Wishlist] ADD: Laptop
     *   [Wishlist] ADD: Phone
     *   [Wishlist] ADD: Tablet
     *   [Wishlist] REMOVE: Phone -> true
     *   Contents: [Laptop, Tablet]
     */
    private static void task5_decorator() {
        System.out.println("\n--- TASK 5: AuditList Decorator ---");

        // TODO: uncomment after implementing AuditList
        // List<String> wishlist = new AuditList<>(new ArrayList<>(), "Wishlist");
        // wishlist.add("Laptop");
        // wishlist.add("Phone");
        // wishlist.add("Tablet");
        // wishlist.remove("Phone");
        // System.out.println("  Contents: " + wishlist);

        System.out.println("  [implement AuditList below]");
    }

    // TODO: implement AuditList here

}


// =============================================================================
// SOLUTION - Read only after attempting the challenge yourself!
// =============================================================================

// ---- TASK 1: Thread-safe Singleton ----
//
// static final class DatabaseConnection {
//     private static volatile DatabaseConnection instance;
//     private final String url;
//
//     private DatabaseConnection() {
//         this.url = "jdbc:h2:mem:testdb";
//     }
//
//     static DatabaseConnection getInstance() {
//         if (instance == null) {
//             synchronized (DatabaseConnection.class) {
//                 if (instance == null) {
//                     instance = new DatabaseConnection();
//                 }
//             }
//         }
//         return instance;
//     }
//
//     String getUrl() { return url; }
// }

// ---- TASK 2: Payment Factory ----
//
// interface Payment {
//     void process(double amount);
//     String type();
// }
//
// record CreditCardPayment() implements Payment {
//     public void process(double amount) {
//         System.out.printf("  Processing CREDIT_CARD payment of $%.2f (fee: $%.2f)%n",
//             amount, amount * 0.025);
//     }
//     public String type() { return "CREDIT_CARD"; }
// }
//
// record PayPalPayment() implements Payment {
//     public void process(double amount) {
//         System.out.printf("  Processing PAYPAL payment of $%.2f (fee: $%.2f)%n",
//             amount, amount * 0.015);
//     }
//     public String type() { return "PAYPAL"; }
// }
//
// record CryptoPayment() implements Payment {
//     public void process(double amount) {
//         System.out.printf("  Processing CRYPTO payment of $%.2f (fee: $%.2f)%n",
//             amount, amount * 0.005);
//     }
//     public String type() { return "CRYPTO"; }
// }
//
// static final class PaymentFactory {
//     static Payment create(String type) {
//         return switch (type.toLowerCase()) {
//             case "credit" -> new CreditCardPayment();
//             case "paypal" -> new PayPalPayment();
//             case "crypto" -> new CryptoPayment();
//             default       -> throw new IllegalArgumentException("Unknown payment type: " + type);
//         };
//     }
// }

// ---- TASK 3: Stock Price Observer ----
//
// @FunctionalInterface
// interface StockObserver {
//     void onPriceChange(String ticker, double price);
// }
//
// static final class StockMarket {
//     private final List<StockObserver> observers = new CopyOnWriteArrayList<>();
//
//     void subscribe(StockObserver o)   { observers.add(o); }
//     void unsubscribe(StockObserver o) { observers.remove(o); }
//
//     void updatePrice(String ticker, double price) {
//         observers.forEach(o -> o.onPriceChange(ticker, price));
//     }
// }

// ---- TASK 4: Text Formatting Strategy ----
//
// static final class TextFormatter {
//     private java.util.function.UnaryOperator<String> strategy;
//
//     TextFormatter(java.util.function.UnaryOperator<String> strategy) {
//         this.strategy = strategy;
//     }
//
//     void setStrategy(java.util.function.UnaryOperator<String> strategy) {
//         this.strategy = strategy;
//     }
//
//     String format(String input) {
//         return strategy.apply(input);
//     }
// }

// ---- TASK 5: AuditList Decorator ----
//
// static final class AuditList<E> implements List<E> {
//     private final List<E> delegate;
//     private final String  listName;
//
//     AuditList(List<E> delegate, String listName) {
//         this.delegate = delegate;
//         this.listName = listName;
//     }
//
//     @Override
//     public boolean add(E e) {
//         System.out.println("  [" + listName + "] ADD: " + e);
//         return delegate.add(e);
//     }
//
//     @Override
//     public boolean remove(Object o) {
//         boolean result = delegate.remove(o);
//         System.out.println("  [" + listName + "] REMOVE: " + o + " -> " + result);
//         return result;
//     }
//
//     @Override public int size()                          { return delegate.size(); }
//     @Override public boolean isEmpty()                   { return delegate.isEmpty(); }
//     @Override public boolean contains(Object o)          { return delegate.contains(o); }
//     @Override public Iterator<E> iterator()              { return delegate.iterator(); }
//     @Override public Object[] toArray()                  { return delegate.toArray(); }
//     @Override public <T> T[] toArray(T[] a)              { return delegate.toArray(a); }
//     @Override public boolean containsAll(Collection<?> c){ return delegate.containsAll(c); }
//     @Override public boolean addAll(Collection<? extends E> c) { return delegate.addAll(c); }
//     @Override public boolean addAll(int i, Collection<? extends E> c) { return delegate.addAll(i, c); }
//     @Override public boolean removeAll(Collection<?> c)  { return delegate.removeAll(c); }
//     @Override public boolean retainAll(Collection<?> c)  { return delegate.retainAll(c); }
//     @Override public void clear()                        { delegate.clear(); }
//     @Override public E get(int i)                        { return delegate.get(i); }
//     @Override public E set(int i, E e)                   { return delegate.set(i, e); }
//     @Override public void add(int i, E e)                { delegate.add(i, e); }
//     @Override public E remove(int i)                     { return delegate.remove(i); }
//     @Override public int indexOf(Object o)               { return delegate.indexOf(o); }
//     @Override public int lastIndexOf(Object o)           { return delegate.lastIndexOf(o); }
//     @Override public java.util.ListIterator<E> listIterator()      { return delegate.listIterator(); }
//     @Override public java.util.ListIterator<E> listIterator(int i) { return delegate.listIterator(i); }
//     @Override public List<E> subList(int f, int t)       { return delegate.subList(f, t); }
// }
