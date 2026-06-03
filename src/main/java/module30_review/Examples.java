package module30_review;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Module 30 - Final Review: Greatest Hits Demo.
 * One representative example from each major course phase in a single file.
 *
 * @since Java 21
 */

// Top-level types for the OOP demo (sealed interfaces cannot be local in Java 21)
sealed interface ShapeEx permits CircleEx, RectEx, TriEx {}
record CircleEx(double r)           implements ShapeEx {}
record RectEx(double w, double h)   implements ShapeEx {}
record TriEx(double b, double h)    implements ShapeEx {}

public class Examples {

    private static final String SEP = "=".repeat(64);

    public static void main(String[] args) throws Exception {
        section("MODULE 30 - GREATEST HITS DEMO");
        System.out.println("  One example per phase - the full journey in one runnable file.");

        demoFoundations();
        demoOop();
        demoCollectionsAndGenerics();
        demoStreamsAndFunctional();
        demoConcurrency();

        section("END OF MODULE 30 - EXAMPLES");
        System.out.println("  Next: module30_review.Challenge -> final challenge");
    }

    // PHASE 1: Foundations - Recursive Fibonacci with memoisation
    private static void demoFoundations() {
        section("PHASE 1 - FOUNDATIONS: Recursive Fibonacci + Memoisation");

        Map<Integer, Long> memo = new java.util.HashMap<>();

        @SuppressWarnings("unchecked")
        Function<Integer, Long>[] fib = new Function[1];
        fib[0] = n -> (n <= 1) ? (long) n
                : memo.computeIfAbsent(n, k -> fib[0].apply(k - 1) + fib[0].apply(k - 2));

        System.out.println("  fib(0..12):");
        for (int i = 0; i <= 12; i++) {
            System.out.printf("    fib(%2d) = %d%n", i, fib[0].apply(i));
        }
        System.out.println("  Memo entries cached: " + memo.size());
    }

    // PHASE 2: OOP - Sealed interface + records + pattern matching switch
    private static void demoOop() {
        section("PHASE 2 - OOP: Sealed Interface + Pattern Matching Switch");

        Function<ShapeEx, Double> area = s -> switch (s) {
            case CircleEx c -> Math.PI * c.r() * c.r();
            case RectEx   r -> r.w() * r.h();
            case TriEx    t -> 0.5 * t.b() * t.h();
        };

        List.<ShapeEx>of(new CircleEx(5), new RectEx(4, 6), new TriEx(3, 8)).forEach(s ->
            System.out.printf("  %-30s area = %.2f%n", s, area.apply(s)));
    }

    // PHASE 3: Collections & Generics - Generic min-stack
    private static void demoCollectionsAndGenerics() {
        section("PHASE 3 - COLLECTIONS & GENERICS: Typed Min-Stack");

        class MinStack<T extends Comparable<T>> {
            private final java.util.ArrayDeque<T> data = new java.util.ArrayDeque<>();
            void push(T v) { data.push(v); }
            java.util.Optional<T> pop() {
                return data.isEmpty() ? java.util.Optional.empty()
                                      : java.util.Optional.of(data.pop());
            }
            java.util.Optional<T> min() { return data.stream().min(Comparator.naturalOrder()); }
            int size()                  { return data.size(); }
            @Override public String toString() { return data.toString(); }
        }

        MinStack<Integer> stack = new MinStack<>();
        List.of(42, 7, 19, 3, 55, 11).forEach(stack::push);
        System.out.println("  Stack : " + stack);
        System.out.println("  Min   : " + stack.min().orElse(-1));
        System.out.println("  Pop   : " + stack.pop().orElse(-1));
        System.out.println("  After : " + stack + "  size=" + stack.size());
    }

    // PHASE 4: Streams & Functional - Word frequency analysis
    private static void demoStreamsAndFunctional() {
        section("PHASE 4 - STREAMS & FUNCTIONAL: Word Frequency Analysis");

        String text = "the quick brown fox jumps over the lazy dog "
                    + "the fox was quick and the dog was lazy";

        Map<String, Long> freq = List.of(text.split("\\s+")).stream()
                .map(String::toLowerCase)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println("  Top 5 words:");
        freq.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder())
                             .thenComparing(Map.Entry.comparingByKey()))
            .limit(5)
            .forEach(e -> System.out.printf("    %-12s %d%n", e.getKey(), e.getValue()));

        long total    = freq.values().stream().mapToLong(Long::longValue).sum();
        long distinct = freq.size();
        System.out.printf("  Total words: %d  |  Distinct: %d%n", total, distinct);
    }

    // PHASE 5: Concurrency - CompletableFuture parallel pipeline
    private static void demoConcurrency() throws Exception {
        section("PHASE 5 - CONCURRENCY: CompletableFuture Parallel Pipeline");

        ExecutorService pool = Executors.newFixedThreadPool(3);

        CompletableFuture<String> a = CompletableFuture.supplyAsync(() -> { sleep(50); return "A"; }, pool);
        CompletableFuture<String> b = CompletableFuture.supplyAsync(() -> { sleep(30); return "B"; }, pool);
        CompletableFuture<String> c = CompletableFuture.supplyAsync(() -> { sleep(40); return "C"; }, pool);

        String result = CompletableFuture.allOf(a, b, c)
                .thenApply(v -> {
                    try { return a.get() + " + " + b.get() + " + " + c.get(); }
                    catch (Exception e) { return "error"; }
                }).get();

        System.out.println("  Three async tasks ran in parallel.");
        System.out.println("  Combined result: " + result);
        pool.shutdown();
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    private static void section(String title) {
        System.out.println();
        System.out.println(SEP);
        System.out.println("  " + title);
        System.out.println(SEP);
    }
}
