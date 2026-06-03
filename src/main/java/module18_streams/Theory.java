package module18_streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Module 18 — Streams: Theory
 *
 * <p>Seven core Stream concepts demonstrated live. Read the source alongside
 * the console output — every concept is shown with a runnable example.
 *
 * <ol>
 *   <li>What is a Stream — lazy pipeline, not a data structure</li>
 *   <li>Creating streams — collection, array, Stream.of, generate, iterate</li>
 *   <li>Intermediate operations — filter, map, flatMap, sorted, distinct, limit, skip</li>
 *   <li>Terminal operations — collect, forEach, reduce, count, min, max, anyMatch, findFirst</li>
 *   <li>Collectors — toList, toSet, toMap, groupingBy, joining</li>
 *   <li>Optional&lt;T&gt; — avoiding null, map / filter / orElse</li>
 *   <li>Parallel streams — parallelStream(), when to use vs. avoid</li>
 * </ol>
 *
 * @since Java 21
 */
public class Theory {

    private static final String SEPARATOR = "=".repeat(60);

    /** Entry point — runs all seven concept demonstrations in order. */
    public static void main(String[] args) {
        printSection("MODULE 18 — STREAMS: THEORY");
        explainWhatIsStream();
        explainCreating();
        explainIntermediate();
        explainTerminal();
        explainCollectors();
        explainOptional();
        explainParallel();
        printSection("END OF MODULE 18 — THEORY  |  Next: Examples");
    }

    // -------------------------------------------------------------------------
    // CONCEPT 1 — WHAT IS A STREAM
    // A Stream<T> is a lazy, declarative pipeline over a sequence of elements.
    // It is NOT a data structure — it never stores data.
    // Key traits: LAZY (runs only when a terminal op fires), ONCE (single-use),
    // PURE (the source collection is never modified).
    // Pipeline shape:  Source --> [intermediate ops, lazy] --> Terminal op --> Result
    // -------------------------------------------------------------------------
    private static void explainWhatIsStream() {
        printSection("CONCEPT 1 — WHAT IS A STREAM");
        System.out.println("  Stream<T> is a PIPELINE, not a data structure.");
        System.out.println("  Source --> [filter/map/... lazy] --> Terminal op --> Result");
        System.out.println("  LAZY  : intermediate ops do nothing until a terminal op fires.");
        System.out.println("  ONCE  : a stream can be consumed exactly once.");
        System.out.println("  PURE  : the source collection is never modified.");
        List<Integer> src = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> out = src.stream().filter(n -> n > 3).map(n -> n * 10).collect(Collectors.toList());
        System.out.println("  Demo  filter(>3) + map(*10): " + src + " -> " + out);
    }

    // -------------------------------------------------------------------------
    // CONCEPT 2 — CREATING STREAMS
    //   Collection.stream()       — any List, Set, Queue, etc.
    //   Arrays.stream(array)      — primitive or object array
    //   Stream.of(values...)      — varargs / individual values
    //   Stream.generate(supplier) — infinite; always pair with limit()
    //   Stream.iterate(seed, fn)  — infinite sequence; always pair with limit()
    // -------------------------------------------------------------------------
    private static void explainCreating() {
        printSection("CONCEPT 2 — CREATING STREAMS");
        System.out.println("  1. Collection  : " + List.of("Java","Go","Rust").stream().collect(Collectors.toList()));
        System.out.println("  2. Arrays      : sum=" + Arrays.stream(new int[]{10, 20, 30}).sum());
        System.out.println("  3. Stream.of   : " + Stream.of("a","b","c").collect(Collectors.toList()));
        System.out.println("  4. generate(42): " + Stream.generate(() -> 42).limit(4).collect(Collectors.toList()));
        System.out.println("  5. iterate(*2) : " + Stream.iterate(1, n -> n * 2).limit(6).collect(Collectors.toList()));
        System.out.println("  6. IntStream   : " + IntStream.rangeClosed(1, 5).boxed().collect(Collectors.toList()));
    }

    // -------------------------------------------------------------------------
    // CONCEPT 3 — INTERMEDIATE OPERATIONS  (all lazy; each returns a new Stream)
    //   filter(Predicate)  — keeps elements matching the predicate
    //   map(Function)      — transforms each element (1-to-1)
    //   flatMap(Function)  — maps each element to a stream, then flattens (1-to-many)
    //   sorted()           — natural order; sorted(Comparator) for custom order
    //   distinct()         — removes duplicates via equals/hashCode
    //   limit(n)           — truncates to at most n elements
    //   skip(n)            — discards the first n elements
    // -------------------------------------------------------------------------
    private static void explainIntermediate() {
        printSection("CONCEPT 3 — INTERMEDIATE OPERATIONS (lazy)");
        List<Integer> n = List.of(5, 3, 8, 1, 9, 2, 7, 4, 6, 3, 8);
        System.out.println("  Source            : " + n);
        System.out.println("  filter(>=5)       : " + n.stream().filter(x -> x >= 5).collect(Collectors.toList()));
        System.out.println("  map(x*x)          : " + n.stream().map(x -> x * x).collect(Collectors.toList()));
        System.out.println("  distinct          : " + n.stream().distinct().collect(Collectors.toList()));
        System.out.println("  sorted            : " + n.stream().sorted().collect(Collectors.toList()));
        System.out.println("  sorted.limit(4)   : " + n.stream().sorted().limit(4).collect(Collectors.toList()));
        System.out.println("  sorted.skip(8)    : " + n.stream().sorted().skip(8).collect(Collectors.toList()));
        List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3, 4), List.of(5));
        System.out.println("  flatMap " + nested + " : " + nested.stream().flatMap(List::stream).collect(Collectors.toList()));
    }

    // -------------------------------------------------------------------------
    // CONCEPT 4 — TERMINAL OPERATIONS  (trigger the pipeline; stream is consumed)
    //   collect(Collector)           — accumulate into a collection or single value
    //   forEach(Consumer)            — side-effect action on each element
    //   reduce(identity, BinaryOp)   — fold all elements into one value
    //   count()                      — number of elements passing through
    //   min(Comparator)/max(...)     — smallest/largest element as Optional
    //   anyMatch/allMatch/noneMatch  — short-circuit boolean predicates
    //   findFirst()                  — first element wrapped in Optional
    // -------------------------------------------------------------------------
    private static void explainTerminal() {
        printSection("CONCEPT 4 — TERMINAL OPERATIONS (trigger the pipeline)");
        List<Integer> n = List.of(4, 7, 2, 9, 1, 5, 3, 8, 6);
        System.out.println("  Source                  : " + n);
        System.out.println("  count()                 : " + n.stream().count());
        System.out.println("  min()                   : " + n.stream().min(Integer::compareTo));
        System.out.println("  max()                   : " + n.stream().max(Integer::compareTo));
        System.out.println("  reduce(0, sum)          : " + n.stream().reduce(0, Integer::sum));
        System.out.println("  anyMatch(>8)            : " + n.stream().anyMatch(x -> x > 8));
        System.out.println("  allMatch(>0)            : " + n.stream().allMatch(x -> x > 0));
        System.out.println("  findFirst()             : " + n.stream().findFirst());
        System.out.print("  forEach (first 4)       : ");
        n.stream().limit(4).forEach(x -> System.out.print(x + " "));
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // CONCEPT 5 — COLLECTORS  (ready-made reduction strategies for collect())
    //   toList()              — mutable List preserving encounter order
    //   toSet()               — removes duplicates; no guaranteed order
    //   toMap(keyFn, valFn)   — builds a Map from stream elements
    //   groupingBy(fn)        — groups into Map<K, List<V>>
    //   joining(delim,pre,suf)— concatenates CharSequences with separator/wrap
    // -------------------------------------------------------------------------
    private static void explainCollectors() {
        printSection("CONCEPT 5 — COLLECTORS");
        List<String> words = List.of("apple","banana","avocado","blueberry","cherry","apricot");
        System.out.println("  Source                  : " + words);
        List<String> aWords = words.stream().filter(w -> w.startsWith("a")).collect(Collectors.toList());
        System.out.println("  toList (starts 'a')     : " + aWords);
        Set<Integer> asSet = List.of(1,2,2,3,3).stream().collect(Collectors.toSet());
        System.out.println("  toSet [1,2,2,3,3]       : " + asSet + "  (order may vary)");
        Map<String,Integer> toMap = aWords.stream().collect(Collectors.toMap(w -> w, String::length));
        System.out.println("  toMap (word->length)    : " + toMap);
        Map<Character,List<String>> grouped = words.stream().collect(Collectors.groupingBy(w -> w.charAt(0)));
        System.out.println("  groupingBy(firstChar)   : " + grouped);
        System.out.println("  joining(\", \",\"[\",\"]\") : " + words.stream().collect(Collectors.joining(", ","[","]")));
    }

    // -------------------------------------------------------------------------
    // CONCEPT 6 — Optional<T>
    // A container that may or may not hold a non-null value.
    // Eliminates null references and NullPointerExceptions from pipelines.
    //   Optional.of(v)        — wraps a guaranteed non-null value
    //   Optional.empty()      — empty container
    //   Optional.ofNullable(v)— wraps value, or empty if null
    //   map(fn)               — transforms value if present; returns Optional
    //   filter(pred)          — keeps value only if predicate holds
    //   orElse(default)       — returns value or a fallback
    //   orElseThrow()         — throws NoSuchElementException if empty
    //   ifPresent(consumer)   — runs action only when value is present
    // -------------------------------------------------------------------------
    private static void explainOptional() {
        printSection("CONCEPT 6 — Optional<T>");
        Optional<String> present  = Optional.of("Java 21");
        Optional<String> empty    = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);
        System.out.println("  of(\"Java 21\")  isPresent : " + present.isPresent());
        System.out.println("  empty()        isPresent : " + empty.isPresent());
        System.out.println("  ofNullable(null) isEmpty : " + nullable.isEmpty());
        System.out.println("  present.map(length)      : " + present.map(String::length));
        System.out.println("  empty.map(length)        : " + empty.map(String::length));
        System.out.println("  present.filter(has '21') : " + present.filter(s -> s.contains("21")));
        System.out.println("  empty.orElse(\"default\") : " + empty.orElse("default"));
        System.out.print("  present.ifPresent(print) : ");
        present.ifPresent(System.out::println);
        long count = Stream.of(Optional.of("x"), Optional.empty(), Optional.of("y"))
                .flatMap(Optional::stream).count();
        System.out.println("  flatMap(Optional::stream) present count: " + count);
    }

    // -------------------------------------------------------------------------
    // CONCEPT 7 — PARALLEL STREAMS
    // parallelStream() splits work across the common ForkJoinPool automatically.
    // WHEN TO USE : large data (10 000+ elements), CPU-bound, stateless, independent ops.
    // AVOID FOR   : small lists, I/O-bound work, shared mutable state, ordered output.
    // Use forEachOrdered() when encounter order must be preserved in a parallel stream.
    // -------------------------------------------------------------------------
    private static void explainParallel() {
        printSection("CONCEPT 7 — PARALLEL STREAMS");
        System.out.println("  parallelStream() splits work across the ForkJoinPool.");
        System.out.println("  Best for : large, CPU-bound, stateless, independent operations.");
        System.out.println("  Avoid for: small lists, I/O, shared mutable state, ordered output.");
        int size = 2_000_000;
        List<Long> big = Stream.iterate(1L, n -> n + 1).limit(size).collect(Collectors.toList());
        long t0 = System.currentTimeMillis();
        long seqSum = big.stream().mapToLong(Long::longValue).sum();
        long seqMs  = System.currentTimeMillis() - t0;
        long t1 = System.currentTimeMillis();
        long parSum = big.parallelStream().mapToLong(Long::longValue).sum();
        long parMs  = System.currentTimeMillis() - t1;
        System.out.printf("  Sum 1..%,d  seq=%,d (%dms)  par=%,d (%dms)%n", size, seqSum, seqMs, parSum, parMs);
        System.out.print("  parallel forEach [1..5] (order varies) : ");
        IntStream.rangeClosed(1, 5).parallel().forEach(n -> System.out.print(n + " "));
        System.out.println();
        System.out.print("  forEachOrdered  [1..5] (order fixed)   : ");
        IntStream.rangeClosed(1, 5).parallel().forEachOrdered(n -> System.out.print(n + " "));
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // UTILITY
    // -------------------------------------------------------------------------

    /** Prints a centred section header surrounded by separator lines. */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        int pad = Math.max(0, (SEPARATOR.length() - title.length()) / 2);
        System.out.println(" ".repeat(pad) + title);
        System.out.println(SEPARATOR);
    }
}
