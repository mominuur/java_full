package module30_review;

/**
 * Module 30 - Final Review: Complete Course Roadmap.
 * Prints a one-line summary of all 30 modules, a mastery checklist,
 * and next steps after the course.
 *
 * @since Java 21
 */
public class Theory {

    private static final String SEP = "=".repeat(68);
    private static final String SUB = "-".repeat(68);

    public static void main(String[] args) {
        section("MODULE 30 - FINAL REVIEW: COMPLETE COURSE ROADMAP");
        System.out.println("  You have reached the end of the Java 21 Learning Path.");

        printRoadmap();
        printMasteryChecklist();
        printNextSteps();

        section("END OF MODULE 30 - THEORY");
        System.out.println("  Next: module30_review.Examples -> greatest hits demo");
        System.out.println("  Then: module30_review.Challenge -> final challenge");
    }

    private static void printRoadmap() {
        section("COMPLETE COURSE ROADMAP - ALL 30 MODULES");

        System.out.println("  PHASE 1 - FOUNDATIONS (Modules 01-05)");
        System.out.println(SUB);
        mod( 1, "Java Foundations",         "JVM/JRE/JDK, compilation, class anatomy, main method");
        mod( 2, "Operators",                "Arithmetic, relational, logical, bitwise, ternary");
        mod( 3, "Control Flow",             "if/else, switch expressions, for/while/do-while");
        mod( 4, "Methods",                  "Declaration, parameters, return types, overloading");
        mod( 5, "Recursion",                "Base case, recursive case, call stack, memoisation");

        System.out.println();
        System.out.println("  PHASE 2 - OBJECT-ORIENTED PROGRAMMING (Modules 06-10)");
        System.out.println(SUB);
        mod( 6, "Classes & Objects",        "Fields, constructors, methods, this, object lifecycle");
        mod( 7, "Inheritance",              "extends, super, method overriding, IS-A relationship");
        mod( 8, "Polymorphism",             "Runtime dispatch, casting, instanceof pattern matching");
        mod( 9, "Interfaces & Abstraction", "interface, abstract class, default methods, sealed types");
        mod(10, "Encapsulation & Design",   "Access modifiers, immutability, records");

        System.out.println();
        System.out.println("  PHASE 3 - CORE APIS (Modules 11-15)");
        System.out.println(SUB);
        mod(11, "Arrays",                   "Declaration, initialisation, multi-dimensional, Arrays util");
        mod(12, "Strings",                  "Immutability, String pool, StringBuilder, regex, format");
        mod(13, "Collections",              "List, Set, Map, Queue, Deque - choosing the right structure");
        mod(14, "Generics",                 "Type parameters, bounded wildcards, type erasure, PECS");
        mod(15, "Iterators",                "Iterable, Iterator, for-each, ListIterator, fail-fast");

        System.out.println();
        System.out.println("  PHASE 4 - MODERN JAVA (Modules 16-20)");
        System.out.println(SUB);
        mod(16, "Exceptions",               "Checked/unchecked, try-catch-finally, try-with-resources");
        mod(17, "File I/O",                 "Path, Files, BufferedReader/Writer, NIO.2, serialisation");
        mod(18, "Streams",                  "Stream pipeline, filter/map/reduce, collectors, parallel");
        mod(19, "Lambda Expressions",       "Functional interfaces, method references, closure rules");
        mod(20, "Functional Java",          "Function, Predicate, Supplier, Consumer, Optional, compose");

        System.out.println();
        System.out.println("  PHASE 5 - CONCURRENCY & JVM (Modules 21-25)");
        System.out.println(SUB);
        mod(21, "Threads",                  "Thread, Runnable, lifecycle, sleep, join, daemon threads");
        mod(22, "Concurrency",              "ExecutorService, Future, CompletableFuture, thread pools");
        mod(23, "Memory Model",             "JMM, happens-before, volatile, atomic variables");
        mod(24, "JVM Internals",            "Class loading, bytecode, JIT, GC algorithms, heap regions");
        mod(25, "Advanced JVM",             "GraalVM, virtual threads (Loom), JFR, profiling");

        System.out.println();
        System.out.println("  PHASE 6 - ENGINEERING EXCELLENCE (Modules 26-30)");
        System.out.println(SUB);
        mod(26, "Design Patterns",          "Creational, structural, behavioural - GoF patterns in Java");
        mod(27, "Best Practices",           "SOLID, DRY, YAGNI, clean code, code review, refactoring");
        mod(28, "Testing",                  "JUnit 5, Mockito, TDD, test pyramid, coverage, assertions");
        mod(29, "Capstone Project",         "Library Management System - full application from scratch");
        mod(30, "Final Review",             "Roadmap recap, mastery checklist, next steps");
        System.out.println();
    }

    private static void mod(int n, String name, String desc) {
        System.out.printf("  Module %02d  %-28s %s%n", n, name, desc);
    }

    private static void printMasteryChecklist() {
        section("WHAT YOU HAVE MASTERED");

        System.out.println("  LANGUAGE FUNDAMENTALS");
        check("Write, compile, and run a Java 21 program from scratch");
        check("Use all primitive types, operators, and control flow constructs");
        check("Define methods with parameters, return types, and overloads");
        check("Implement recursive algorithms with proper base cases");

        System.out.println();
        System.out.println("  OBJECT-ORIENTED DESIGN");
        check("Model real-world domains with classes, fields, and methods");
        check("Apply inheritance and polymorphism to build extensible hierarchies");
        check("Design with interfaces and abstract classes for loose coupling");
        check("Enforce encapsulation with access modifiers and immutable records");

        System.out.println();
        System.out.println("  COLLECTIONS & GENERICS");
        check("Choose the right collection (List, Set, Map, Queue) for each use case");
        check("Write generic classes and methods with bounded type parameters");
        check("Implement custom Iterable and Iterator types");

        System.out.println();
        System.out.println("  MODERN JAVA FEATURES");
        check("Handle errors with checked/unchecked exceptions and try-with-resources");
        check("Read and write files using NIO.2 (Path, Files)");
        check("Build declarative data pipelines with the Stream API");
        check("Write concise code with lambda expressions and method references");
        check("Compose behaviour with Function, Predicate, Consumer, Supplier");
        check("Eliminate null with Optional");

        System.out.println();
        System.out.println("  CONCURRENCY");
        check("Create and manage threads safely");
        check("Use ExecutorService, Future, and CompletableFuture");
        check("Understand the Java Memory Model and happens-before guarantees");
        check("Apply atomic variables and volatile for thread-safe state");

        System.out.println();
        System.out.println("  JVM & ENGINEERING");
        check("Explain class loading, JIT compilation, and GC algorithms");
        check("Apply GoF design patterns (Singleton, Factory, Observer, Strategy...)");
        check("Write clean, SOLID code and perform meaningful code reviews");
        check("Test with JUnit 5 and Mockito using TDD principles");
        check("Build a complete application from requirements to working code");
        System.out.println();
    }

    private static void check(String item) { System.out.println("    [x] " + item); }

    private static void printNextSteps() {
        section("NEXT STEPS - WHERE TO GO FROM HERE");

        System.out.println("  1. Spring Boot");
        System.out.println("     REST APIs, dependency injection, Spring Data JPA,");
        System.out.println("     Spring Security, Spring MVC. Start: https://start.spring.io");
        System.out.println();
        System.out.println("  2. Microservices Architecture");
        System.out.println("     Service discovery (Eureka), API gateway, circuit breaker,");
        System.out.println("     distributed tracing, event-driven design with Kafka.");
        System.out.println();
        System.out.println("  3. Cloud & DevOps");
        System.out.println("     Deploy to AWS / GCP / Azure. Docker, Kubernetes.");
        System.out.println("     CI/CD pipelines with GitHub Actions or Jenkins.");
        System.out.println();
        System.out.println("  DEEPER JAVA TOPICS");
        System.out.println(SUB);
        System.out.println("  - Project Loom      : virtual threads for massive concurrency");
        System.out.println("  - Project Valhalla  : value types and primitive generics");
        System.out.println("  - GraalVM Native    : compile Java to native executables");
        System.out.println("  - Reactive Streams  : Project Reactor, RxJava, WebFlux");
        System.out.println("  - Jakarta EE        : enterprise Java (CDI, JPA, JAX-RS)");
        System.out.println();
        System.out.println("  RECOMMENDED READING");
        System.out.println(SUB);
        System.out.println("  - Effective Java (3rd ed.)               Joshua Bloch");
        System.out.println("  - Java Concurrency in Practice            Brian Goetz");
        System.out.println("  - Clean Architecture                      Robert C. Martin");
        System.out.println("  - Designing Data-Intensive Applications   Martin Kleppmann");
        System.out.println("  - Release It! (2nd ed.)                  Michael Nygard");
        System.out.println();
    }

    private static void section(String title) {
        System.out.println();
        System.out.println(SEP);
        System.out.println("  " + title);
        System.out.println(SEP);
    }
}
