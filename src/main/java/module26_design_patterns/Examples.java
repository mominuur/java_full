package module26_design_patterns;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Module 26 - Design Patterns: Examples
 *
 * <p>Six runnable demonstrations of classic design patterns in Java 21:
 * <ol>
 *   <li>Singleton with double-checked locking</li>
 *   <li>Factory Method for Shape creation</li>
 *   <li>Observer pattern (EventBus with listeners)</li>
 *   <li>Strategy pattern with lambda (Sorter with Comparator)</li>
 *   <li>Decorator pattern (LoggingList wrapping ArrayList)</li>
 *   <li>Command pattern (simple undo stack)</li>
 * </ol>
 *
 * @author  LearningApp
 * @version 1.0
 * @since   Java 21
 */
public class Examples {

    public static void main(String[] args) {
        printHeader("MODULE 26 - DESIGN PATTERNS: EXAMPLES");

        showSingleton();
        showFactoryMethod();
        showObserver();
        showStrategyWithLambda();
        showDecorator();
        showCommand();

        printHeader("END OF EXAMPLES");
    }

    // =========================================================================
    // EXAMPLE 1 - SINGLETON (double-checked locking)
    // =========================================================================

    /**
     * Thread-safe Singleton using double-checked locking.
     *
     * <p>The {@code volatile} keyword ensures that the partially-constructed
     * instance is never visible to other threads. The outer null-check avoids
     * acquiring the lock on every call once the instance is initialised.</p>
     */
    static final class AppConfig {
        // volatile: guarantees visibility of the write across all threads
        private static volatile AppConfig instance;
        private final String environment;

        private AppConfig() {
            this.environment = System.getProperty("env", "development");
        }

        static AppConfig getInstance() {
            if (instance == null) {                    // first check (no lock)
                synchronized (AppConfig.class) {
                    if (instance == null) {            // second check (with lock)
                        instance = new AppConfig();
                    }
                }
            }
            return instance;
        }

        String getEnvironment() { return environment; }
    }

    private static void showSingleton() {
        printHeader("1. SINGLETON - Double-Checked Locking");

        AppConfig cfg1 = AppConfig.getInstance();
        AppConfig cfg2 = AppConfig.getInstance();

        System.out.println("  cfg1 == cfg2 (same instance): " + (cfg1 == cfg2));
        System.out.println("  Environment: " + cfg1.getEnvironment());
        System.out.println("  Identity hash cfg1: " + System.identityHashCode(cfg1));
        System.out.println("  Identity hash cfg2: " + System.identityHashCode(cfg2));
    }

    // =========================================================================
    // EXAMPLE 2 - FACTORY METHOD for Shape creation
    // =========================================================================

    /** Common interface for all shapes. */
    interface Shape {
        double area();
        String name();
    }

    record Circle(double radius) implements Shape {
        public double area()  { return Math.PI * radius * radius; }
        public String name()  { return "Circle(r=" + radius + ")"; }
    }

    record Rectangle(double width, double height) implements Shape {
        public double area()  { return width * height; }
        public String name()  { return "Rectangle(" + width + "x" + height + ")"; }
    }

    record Triangle(double base, double height) implements Shape {
        public double area()  { return 0.5 * base * height; }
        public String name()  { return "Triangle(b=" + base + ",h=" + height + ")"; }
    }

    /** Factory: the caller asks for a shape by type string; no 'new' in client code. */
    static Shape createShape(String type, double... dims) {
        return switch (type.toLowerCase()) {
            case "circle"    -> new Circle(dims[0]);
            case "rectangle" -> new Rectangle(dims[0], dims[1]);
            case "triangle"  -> new Triangle(dims[0], dims[1]);
            default          -> throw new IllegalArgumentException("Unknown shape: " + type);
        };
    }

    private static void showFactoryMethod() {
        printHeader("2. FACTORY METHOD - Shape Creation");

        List<Shape> shapes = List.of(
            createShape("circle",    5),
            createShape("rectangle", 4, 6),
            createShape("triangle",  3, 8)
        );

        shapes.forEach(s ->
            System.out.printf("  %-30s area = %.2f%n", s.name(), s.area()));
    }

    // =========================================================================
    // EXAMPLE 3 - OBSERVER (EventBus with listeners)
    // =========================================================================

    /** Observer contract: any listener must implement this. */
    @FunctionalInterface
    interface EventListener<T> {
        void onEvent(T event);
    }

    /** Subject: holds listeners and publishes events to all of them. */
    static final class EventBus<T> {
        // CopyOnWriteArrayList: safe for concurrent add/remove during iteration
        private final List<EventListener<T>> listeners = new CopyOnWriteArrayList<>();

        void subscribe(EventListener<T> listener)   { listeners.add(listener); }
        void unsubscribe(EventListener<T> listener) { listeners.remove(listener); }

        void publish(T event) {
            listeners.forEach(l -> l.onEvent(event));
        }
    }

    private static void showObserver() {
        printHeader("3. OBSERVER - EventBus with Listeners");

        EventBus<String> bus = new EventBus<>();

        // Listeners registered as lambdas — each is a concrete Observer
        EventListener<String> logger  = e -> System.out.println("  [Logger]  received: " + e);
        EventListener<String> auditor = e -> System.out.println("  [Auditor] recorded: " + e);

        bus.subscribe(logger);
        bus.subscribe(auditor);

        System.out.println("  Publishing 'UserLoggedIn':");
        bus.publish("UserLoggedIn");

        System.out.println("  Unsubscribing auditor, publishing 'UserLoggedOut':");
        bus.unsubscribe(auditor);
        bus.publish("UserLoggedOut");
    }

    // =========================================================================
    // EXAMPLE 4 - STRATEGY with lambda (Sorter with Comparator)
    // =========================================================================

    /**
     * Sorter accepts any Comparator as its strategy.
     * No concrete Strategy class needed — a lambda IS the strategy.
     */
    static final class Sorter<T> {
        private Comparator<T> strategy;

        Sorter(Comparator<T> strategy) { this.strategy = strategy; }

        void setStrategy(Comparator<T> strategy) { this.strategy = strategy; }

        List<T> sort(List<T> items) {
            List<T> copy = new ArrayList<>(items);
            copy.sort(strategy);
            return copy;
        }
    }

    private static void showStrategyWithLambda() {
        printHeader("4. STRATEGY - Sorter with Comparator Lambda");

        List<String> words = List.of("banana", "apple", "cherry", "date");

        Sorter<String> sorter = new Sorter<String>(Comparator.<String>naturalOrder());
        System.out.println("  Alphabetical : " + sorter.sort(words));

        sorter.setStrategy(Comparator.comparingInt(String::length));
        System.out.println("  By length    : " + sorter.sort(words));

        sorter.setStrategy(Comparator.reverseOrder());
        System.out.println("  Reverse alpha: " + sorter.sort(words));
    }

    // =========================================================================
    // EXAMPLE 5 - DECORATOR (LoggingList wrapping ArrayList)
    // =========================================================================

    /**
     * LoggingList wraps any List and logs every add/remove operation.
     * It delegates all other List operations to the wrapped instance.
     */
    static final class LoggingList<E> implements List<E> {
        private final List<E> delegate;
        private final String  label;

        LoggingList(List<E> delegate, String label) {
            this.delegate = delegate;
            this.label    = label;
        }

        @Override
        public boolean add(E e) {
            System.out.println("  [" + label + "] add(" + e + ")");
            return delegate.add(e);
        }

        @Override
        public boolean remove(Object o) {
            boolean removed = delegate.remove(o);
            System.out.println("  [" + label + "] remove(" + o + ") -> " + removed);
            return removed;
        }

        // --- pure delegation for all remaining List methods ---
        @Override public int size()                          { return delegate.size(); }
        @Override public boolean isEmpty()                   { return delegate.isEmpty(); }
        @Override public boolean contains(Object o)          { return delegate.contains(o); }
        @Override public Iterator<E> iterator()              { return delegate.iterator(); }
        @Override public Object[] toArray()                  { return delegate.toArray(); }
        @Override public <T> T[] toArray(T[] a)              { return delegate.toArray(a); }
        @Override public boolean containsAll(Collection<?> c){ return delegate.containsAll(c); }
        @Override public boolean addAll(Collection<? extends E> c) { return delegate.addAll(c); }
        @Override public boolean addAll(int i, Collection<? extends E> c) { return delegate.addAll(i, c); }
        @Override public boolean removeAll(Collection<?> c)  { return delegate.removeAll(c); }
        @Override public boolean retainAll(Collection<?> c)  { return delegate.retainAll(c); }
        @Override public void clear()                        { delegate.clear(); }
        @Override public E get(int i)                        { return delegate.get(i); }
        @Override public E set(int i, E e)                   { return delegate.set(i, e); }
        @Override public void add(int i, E e)                { delegate.add(i, e); }
        @Override public E remove(int i)                     { return delegate.remove(i); }
        @Override public int indexOf(Object o)               { return delegate.indexOf(o); }
        @Override public int lastIndexOf(Object o)           { return delegate.lastIndexOf(o); }
        @Override public java.util.ListIterator<E> listIterator()      { return delegate.listIterator(); }
        @Override public java.util.ListIterator<E> listIterator(int i) { return delegate.listIterator(i); }
        @Override public List<E> subList(int f, int t)       { return delegate.subList(f, t); }
    }

    private static void showDecorator() {
        printHeader("5. DECORATOR - LoggingList wrapping ArrayList");

        List<String> raw     = new ArrayList<>();
        List<String> logging = new LoggingList<>(raw, "ShoppingCart");

        logging.add("Apple");
        logging.add("Banana");
        logging.add("Cherry");
        logging.remove("Banana");

        System.out.println("  Final contents: " + raw);
    }

    // =========================================================================
    // EXAMPLE 6 - COMMAND (simple undo stack)
    // =========================================================================

    /** Command contract: every operation must be executable and undoable. */
    interface Command {
        void execute();
        void undo();
    }

    /** A simple text buffer that commands operate on. */
    static final class TextBuffer {
        private final StringBuilder text = new StringBuilder();
        void append(String s) { text.append(s); }
        void deleteLast(int n) { text.delete(Math.max(0, text.length() - n), text.length()); }
        @Override public String toString() { return text.toString(); }
    }

    /** Concrete command: append text, undo by deleting the same number of chars. */
    static final class AppendCommand implements Command {
        private final TextBuffer buffer;
        private final String     text;

        AppendCommand(TextBuffer buffer, String text) {
            this.buffer = buffer;
            this.text   = text;
        }

        @Override public void execute() { buffer.append(text); }
        @Override public void undo()    { buffer.deleteLast(text.length()); }
    }

    /** Invoker: executes commands and maintains an undo stack. */
    static final class CommandInvoker {
        private final Deque<Command> history = new ArrayDeque<>();

        void execute(Command cmd) {
            cmd.execute();
            history.push(cmd);
        }

        void undo() {
            if (!history.isEmpty()) {
                history.pop().undo();
            }
        }
    }

    private static void showCommand() {
        printHeader("6. COMMAND - Undo Stack");

        TextBuffer     buffer  = new TextBuffer();
        CommandInvoker invoker = new CommandInvoker();

        invoker.execute(new AppendCommand(buffer, "Hello"));
        System.out.println("  After append 'Hello'  : \"" + buffer + "\"");

        invoker.execute(new AppendCommand(buffer, ", World"));
        System.out.println("  After append ', World': \"" + buffer + "\"");

        invoker.undo();
        System.out.println("  After undo            : \"" + buffer + "\"");

        invoker.undo();
        System.out.println("  After undo            : \"" + buffer + "\"");
    }

    // =========================================================================
    // UTILITY
    // =========================================================================

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(65));
        System.out.println("  " + title);
        System.out.println("=".repeat(65));
    }
}
