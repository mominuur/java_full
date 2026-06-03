package module19_lambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Module 19 — Lambda Expressions: Theory.
 *
 * <p>Seven concepts with live code: (1) what is a lambda / SAM, (2) syntax forms,
 * (3) {@code Predicate/Function/Consumer/Supplier/BiFunction}, (4) method references,
 * (5) effectively-final capturing, (6) {@code andThen/compose/and/or/negate} composition,
 * (7) lambda vs anonymous class ({@code this}-scoping). Read source alongside console output.
 *
 * @since Java 21
 */
public class Theory {

    /** Visual divider printed between every concept section. */
    private static final String SEPARATOR = "=".repeat(60);

    /** Runs all seven concept demonstrations in order. */
    public static void main(String[] args) {
        printSection("MODULE 19 — LAMBDA EXPRESSIONS: THEORY");
        explainWhatIsLambda();
        explainSyntax();
        explainFunctionalInterfaces();
        explainMethodReferences();
        explainCapturing();
        explainComposition();
        explainVsAnonymousClass();
        printSection("END OF MODULE 19 — THEORY  |  Next: Examples");
    }

    /** Concept 1: a lambda is an anonymous function assigned to a {@code @FunctionalInterface} (SAM type),
     *  enabling behaviour to be passed as data with no boilerplate class declaration. */
    private static void explainWhatIsLambda() {
        printSection("CONCEPT 1 — WHAT IS A LAMBDA");
        System.out.println("  Lambda = anonymous function assigned to a @FunctionalInterface (SAM type).");
        Runnable r = () -> System.out.println("  Demo: Runnable lambda fired!");
        r.run();
        Predicate<String> notEmpty = s -> !s.isEmpty();
        System.out.println("  notEmpty(\"\")   : " + notEmpty.test(""));
        System.out.println("  notEmpty(\"hi\") : " + notEmpty.test("hi"));
    }

    /** Concept 2: four syntax forms — no-arg {@code () -> expr}, one-arg {@code x -> expr} (parens optional),
     *  multi-arg {@code (x,y) -> expr}, block-body {@code (x,y) -> { stmts; return val; }}. Types are inferred. */
    private static void explainSyntax() {
        printSection("CONCEPT 2 — SYNTAX FORMS");
        Supplier<String>                      noArg    = () -> "no-arg lambda";
        Function<String, Integer>             oneArg   = s -> s.length();
        BiFunction<Integer, Integer, Integer> multiArg = (a, b) -> a + b;
        BiFunction<Integer, Integer, String>  block    = (a, b) -> { int s = a + b; return "block: " + s; };
        System.out.println("  No-arg    : " + noArg.get());
        System.out.println("  One-arg   : length(\"lambda\") = " + oneArg.apply("lambda"));
        System.out.println("  Multi-arg : 7 + 3 = " + multiArg.apply(7, 3));
        System.out.println("  Block     : " + block.apply(7, 3));
    }

    /** Concept 3: {@code java.util.function} built-ins — {@code Predicate<T>} (test/filter),
     *  {@code Function<T,R>} (transform), {@code Consumer<T>} (side-effect),
     *  {@code Supplier<T>} (produce), {@code BiFunction<T,U,R>} (two inputs, one output). */
    private static void explainFunctionalInterfaces() {
        printSection("CONCEPT 3 — FUNCTIONAL INTERFACES");
        Predicate<Integer>                  isPos   = n -> n > 0;
        Function<String, String>            shout   = s -> s.toUpperCase() + "!";
        Consumer<String>                    log     = s -> System.out.println("  [LOG] " + s);
        Supplier<List<String>>              newList = ArrayList::new;
        BiFunction<String, Integer, String> repeat  = (s, n) -> s.repeat(n);
        System.out.println("  Predicate  isPos(5)       : " + isPos.test(5));
        System.out.println("  Function   shout(\"hello\") : " + shout.apply("hello"));
        log.accept("Consumer fires a side-effect");
        System.out.println("  Supplier   newList type   : " + newList.get().getClass().getSimpleName());
        System.out.println("  BiFunction repeat(\"ab\",3) : " + repeat.apply("ab", 3));
    }

    /** Concept 4: method references — shorthand for a single-method lambda. Four kinds:
     *  static ({@code Integer::parseInt}), bound-instance ({@code System.out::println}),
     *  unbound-instance ({@code String::toUpperCase}), constructor ({@code ArrayList::new}). */
    private static void explainMethodReferences() {
        printSection("CONCEPT 4 — METHOD REFERENCES");
        Function<String, Integer>   parse  = Integer::parseInt;    // static
        Consumer<String>            print  = System.out::println;  // bound instance
        Function<String, String>    upper  = String::toUpperCase;  // unbound instance
        Supplier<ArrayList<String>> newArr = ArrayList::new;       // constructor
        System.out.println("  Static ref   Integer::parseInt(\"42\") : " + parse.apply("42"));
        System.out.print  ("  Bound inst   System.out::println      : "); print.accept("ok");
        System.out.println("  Unbound inst String::toUpperCase      : " + upper.apply("java"));
        ArrayList<String> list = newArr.get(); list.add("ctor ref");
        System.out.println("  Constructor  ArrayList::new           : " + list);
    }

    /** Concept 5: a lambda may read enclosing-scope variables that are <em>effectively final</em>
     *  (never reassigned after capture). Mutable accumulation via an array wrapper is possible
     *  but discouraged — prefer the Stream API for aggregation. */
    private static void explainCapturing() {
        printSection("CONCEPT 5 — CAPTURING (EFFECTIVELY FINAL)");
        String prefix = "Hello";                         // effectively final
        Function<String, String> greet = name -> prefix + ", " + name + "!";
        System.out.println("  Captured prefix: " + greet.apply("World"));
        int base = 100;
        List<Integer> nums = Arrays.asList(1, 2, 3);
        nums.replaceAll(n -> n + base);
        System.out.println("  Each + base(100): " + nums);
        int[] counter = {0};
        List.of("a", "b", "c").forEach(s -> counter[0]++);
        System.out.println("  Mutable counter via int[]{}: " + counter[0] + " (prefer streams)");
    }

    /** Concept 6: lambdas compose into pipelines. {@code Function.andThen} is left-to-right;
     *  {@code Function.compose} is right-to-left. {@code Predicate} supports {@code and}/{@code or}/{@code negate}
     *  with short-circuit evaluation. {@code Consumer.andThen} sequences side-effects. */
    private static void explainComposition() {
        printSection("CONCEPT 6 — COMPOSITION");
        Function<Integer, Integer> times2 = n -> n * 2, plus10 = n -> n + 10;
        System.out.println("  times2.andThen(plus10)(5) : " + times2.andThen(plus10).apply(5)); // 20
        System.out.println("  times2.compose(plus10)(5) : " + times2.compose(plus10).apply(5)); // 30
        Predicate<Integer> isEven = n -> n % 2 == 0, isPos = n -> n > 0;
        System.out.println("  isEven.and(isPos)(4)      : " + isEven.and(isPos).test(4));
        System.out.println("  isEven.and(isPos)(-4)     : " + isEven.and(isPos).test(-4));
        System.out.println("  isEven.or(isPos)(3)       : " + isEven.or(isPos).test(3));
        System.out.println("  isEven.negate()(4)        : " + isEven.negate().test(4));
        Consumer<String> up = s -> System.out.print("  [UP] " + s.toUpperCase());
        Consumer<String> ln = s -> System.out.println("  [LEN] " + s.length());
        up.andThen(ln).accept("compose");
    }

    /** Concept 7: lambdas are more concise than anonymous classes and do not shadow {@code this} —
     *  inside a lambda {@code this} is the <em>enclosing</em> class; inside an anonymous class
     *  {@code this} is the anonymous instance. Use an anonymous class when you need fields or
     *  multiple method overrides. */
    private static void explainVsAnonymousClass() {
        printSection("CONCEPT 7 — LAMBDA vs ANONYMOUS CLASS");
        Runnable anon = new Runnable() {
            @Override public void run() { System.out.println("  Anon: 'this' = Runnable instance."); }
        };
        Runnable lambda = () -> System.out.println("  Lambda: 'this' = enclosing Theory class.");
        System.out.println("  Anonymous class:"); anon.run();
        System.out.println("  Lambda:");          lambda.run();
        System.out.println("  Lambda cannot have fields or multiple overrides — use anon class then.");
    }

    /**
     * Prints a centred section header surrounded by {@link #SEPARATOR} lines.
     *
     * @param title the section title to display
     */
    private static void printSection(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        System.out.println(" ".repeat(Math.max(0, (SEPARATOR.length() - title.length()) / 2)) + title);
        System.out.println(SEPARATOR);
    }
}
