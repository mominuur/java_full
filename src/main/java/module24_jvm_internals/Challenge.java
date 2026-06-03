package module24_jvm_internals;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Module 24 — JVM Internals: Challenge
 *
 * <p>Five skeleton tasks to implement:
 * <ol>
 *   <li>{@link #callPrivateMethod}    — invoke a private method via reflection</li>
 *   <li>{@link #listStringMethods}    — list all methods of String via reflection</li>
 *   <li>{@link #validateNotNull}      — @NotNull annotation validated at runtime</li>
 *   <li>{@link #inject}               — simple dependency injector using reflection</li>
 *   <li>{@link #measureJitWarmup}     — compare first vs last call timing over 10 000 runs</li>
 * </ol>
 *
 * <p>Scroll to {@link JvmSolution} at the bottom for the full reference solution.
 *
 * @since Java 21
 */
public class Challenge {

    // =========================================================================
    // TASK 1 — Call a private method via reflection
    // =========================================================================

    /** Target class whose private method must be invoked reflectively. */
    static class Vault {
        private String unlock(String key) {
            return "SECRET-" + key.toUpperCase();
        }
    }

    /**
     * Uses reflection to call the private {@code unlock(String)} method on a
     * {@link Vault} instance and returns its result.
     *
     * <p>Hint: {@code getDeclaredMethod("unlock", String.class)},
     * then {@code setAccessible(true)}, then {@code invoke(instance, arg)}.
     *
     * @param key argument to pass to the private method
     * @return the String returned by {@code Vault.unlock(key)}
     */
    public static String callPrivateMethod(String key) throws Exception {
        // TODO: use reflection to call Vault.unlock(key)
        return "";
    }

    // =========================================================================
    // TASK 2 — List all methods of String via reflection
    // =========================================================================

    /**
     * Returns a list of method signatures for every method declared in
     * {@link String}, formatted as {@code "returnType methodName(paramType, ...)"},
     * sorted alphabetically by method name.
     *
     * <p>Hint: {@code String.class.getDeclaredMethods()}, build a signature string
     * per method, collect into a list, sort with {@code Collections.sort}.
     *
     * @return sorted list of String method signatures
     */
    public static List<String> listStringMethods() {
        // TODO: use reflection to list all declared methods of String
        return List.of();
    }

    // =========================================================================
    // TASK 3 — @NotNull annotation validated at runtime
    // =========================================================================

    /** Marks a field as non-null; validated at runtime via reflection. */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    @interface NotNull {
        String message() default "Field must not be null";
    }

    /** Sample bean whose fields are annotated with @NotNull. */
    static class UserBean {
        @NotNull String username;
        @NotNull String email;
        String nickname; // optional — no @NotNull
    }

    /**
     * Inspects all declared fields of {@code obj} for {@link NotNull} annotations.
     * Returns a list of violation messages for every {@code @NotNull} field whose
     * value is {@code null}.
     *
     * <p>Hint: {@code obj.getClass().getDeclaredFields()}, call
     * {@code field.setAccessible(true)}, check {@code field.get(obj) == null}.
     *
     * @param obj the object to validate
     * @return list of violation messages (empty if all @NotNull fields are set)
     */
    public static List<String> validateNotNull(Object obj) throws Exception {
        // TODO: scan @NotNull fields and return violation messages
        return List.of();
    }

    // =========================================================================
    // TASK 4 — Simple dependency injector using reflection
    // =========================================================================

    /** Marks a field for injection by the simple DI container. */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    @interface Inject {}

    /** A service that will be injected into a component. */
    static class GreetingService {
        public String greet(String name) { return "Hello, " + name + "!"; }
    }

    /** A component that declares a dependency via @Inject. */
    static class GreetingComponent {
        @Inject GreetingService greetingService;

        public String sayHello(String name) {
            return greetingService.greet(name);
        }
    }

    /**
     * Injects dependencies into {@code target} by scanning its declared fields
     * for {@link Inject}. For each annotated field, look up an instance in
     * {@code registry} (keyed by the field's type) and set it via reflection.
     *
     * <p>Hint: {@code field.getType()} gives the Class of the field.
     * {@code registry.get(field.getType())} retrieves the instance.
     * {@code field.set(target, instance)} performs the injection.
     *
     * @param target   the object to inject into
     * @param registry map of Class -> instance (the DI container's bindings)
     */
    public static void inject(Object target, Map<Class<?>, Object> registry) throws Exception {
        // TODO: scan @Inject fields and set them from registry
    }

    // =========================================================================
    // TASK 5 — Measure JIT warmup
    // =========================================================================

    /**
     * Runs {@code compute(n)} exactly {@code iterations} times, recording the
     * elapsed nanoseconds for the <em>first</em> call and the <em>last</em> call.
     * Returns a two-element array: {@code [firstNanos, lastNanos]}.
     *
     * <p>After enough iterations the JIT will have compiled and optimised
     * {@code compute}, so {@code lastNanos} should be significantly smaller
     * than {@code firstNanos}.
     *
     * <p>Hint: use {@code System.nanoTime()} before and after each timed call.
     * Call {@code compute(n)} in a loop for {@code iterations} times, but only
     * record timing for index 0 and index {@code iterations - 1}.
     *
     * @param iterations number of times to call compute (e.g. 10 000)
     * @param n          input value passed to compute on every call
     * @return {@code long[]{firstCallNanos, lastCallNanos}}
     */
    public static long[] measureJitWarmup(int iterations, long n) {
        // TODO: run compute(n) `iterations` times, return [firstNanos, lastNanos]
        return new long[]{0L, 0L};
    }

    /** CPU-bound computation used as the JIT warmup target. */
    static long compute(long n) {
        long result = 0;
        for (long i = 1; i <= n; i++) result += i;
        return result;
    }

    // =========================================================================
    // MAIN — run to verify your implementations
    // =========================================================================

    public static void main(String[] args) throws Exception {
        String bar = "=".repeat(60);
        System.out.println(bar);
        System.out.println("  MODULE 24 — JVM INTERNALS CHALLENGE");
        System.out.println(bar);

        // Task 1
        System.out.println("\n  TASK 1 — callPrivateMethod");
        String t1 = callPrivateMethod("alpha");
        System.out.println("  Expected : SECRET-ALPHA");
        System.out.println("  Yours    : " + t1);
        System.out.println("  " + ("SECRET-ALPHA".equals(t1) ? "PASS" : "FAIL — implement callPrivateMethod()"));

        // Task 2
        System.out.println("\n  TASK 2 — listStringMethods");
        List<String> t2 = listStringMethods();
        System.out.println("  Method count (expected >= 70): " + t2.size());
        System.out.println("  First 3 entries              : " + t2.subList(0, Math.min(3, t2.size())));
        System.out.println("  " + (t2.size() >= 70 ? "PASS" : "FAIL — implement listStringMethods()"));

        // Task 3
        System.out.println("\n  TASK 3 — validateNotNull");
        UserBean bean = new UserBean();
        bean.username = "alice";
        // email is null -> violation expected
        List<String> t3 = validateNotNull(bean);
        System.out.println("  Violations (expected 1 for email): " + t3);
        System.out.println("  " + (t3.size() == 1 && t3.get(0).contains("email")
                ? "PASS" : "FAIL — implement validateNotNull()"));

        // Task 4
        System.out.println("\n  TASK 4 — inject");
        GreetingComponent component = new GreetingComponent();
        Map<Class<?>, Object> registry = new HashMap<>();
        registry.put(GreetingService.class, new GreetingService());
        inject(component, registry);
        String t4 = component.sayHello("World");
        System.out.println("  Expected : Hello, World!");
        System.out.println("  Yours    : " + t4);
        System.out.println("  " + ("Hello, World!".equals(t4) ? "PASS" : "FAIL — implement inject()"));

        // Task 5
        System.out.println("\n  TASK 5 — measureJitWarmup");
        long[] t5 = measureJitWarmup(10_000, 1_000L);
        System.out.println("  First call (ns) : " + t5[0]);
        System.out.println("  Last  call (ns) : " + t5[1]);
        boolean t5ok = t5[0] > 0 && t5[1] > 0;
        System.out.println("  " + (t5ok ? "PASS (observe last < first after warmup)"
                : "FAIL — implement measureJitWarmup()"));

        System.out.println("\n" + bar);
        System.out.println("  Scroll down to JvmSolution for the full solution.");
        System.out.println(bar);
    }
}

// =============================================================================
// SOLUTION — attempt the challenge before reading this section
// =============================================================================

/**
 * Reference solutions for the Module 24 JVM Internals challenge.
 *
 * <p>Each method includes a step-by-step explanation.
 * To run the solutions directly, execute {@link JvmSolution#main}.
 */
class JvmSolution {

    // -------------------------------------------------------------------------
    // TASK 1 — callPrivateMethod
    // getDeclaredMethod finds the method regardless of access modifier.
    // setAccessible(true) disables the Java access check for this Method object.
    // invoke() wraps any exception thrown by the target in InvocationTargetException.
    // -------------------------------------------------------------------------
    public static String callPrivateMethod(String key) throws Exception {
        Challenge.Vault vault = new Challenge.Vault();
        Method unlock = Challenge.Vault.class.getDeclaredMethod("unlock", String.class);
        unlock.setAccessible(true);
        return (String) unlock.invoke(vault, key);
    }

    // -------------------------------------------------------------------------
    // TASK 2 — listStringMethods
    // getDeclaredMethods() returns all methods declared in String itself.
    // We build a human-readable signature and sort alphabetically.
    // -------------------------------------------------------------------------
    public static List<String> listStringMethods() {
        Method[] methods = String.class.getDeclaredMethods();
        List<String> signatures = new ArrayList<>();
        for (Method m : methods) {
            StringBuilder sig = new StringBuilder();
            sig.append(m.getReturnType().getSimpleName()).append(" ").append(m.getName()).append("(");
            Class<?>[] params = m.getParameterTypes();
            for (int i = 0; i < params.length; i++) {
                if (i > 0) sig.append(", ");
                sig.append(params[i].getSimpleName());
            }
            sig.append(")");
            signatures.add(sig.toString());
        }
        signatures.sort(String::compareTo);
        return signatures;
    }

    // -------------------------------------------------------------------------
    // TASK 3 — validateNotNull
    // getDeclaredFields() returns all fields including private ones.
    // setAccessible(true) allows reading private field values.
    // field.get(obj) returns the current value; null means a violation.
    // -------------------------------------------------------------------------
    public static List<String> validateNotNull(Object obj) throws Exception {
        List<String> violations = new ArrayList<>();
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(Challenge.NotNull.class)) {
                field.setAccessible(true);
                if (field.get(obj) == null) {
                    Challenge.NotNull ann = field.getAnnotation(Challenge.NotNull.class);
                    violations.add("Field '" + field.getName() + "': " + ann.message());
                }
            }
        }
        return violations;
    }

    // -------------------------------------------------------------------------
    // TASK 4 — inject
    // Scans declared fields for @Inject, looks up the matching instance in the
    // registry by field type, and sets the field value via reflection.
    // setAccessible(true) handles package-private or private fields.
    // -------------------------------------------------------------------------
    public static void inject(Object target, Map<Class<?>, Object> registry) throws Exception {
        for (Field field : target.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(Challenge.Inject.class)) {
                Object dependency = registry.get(field.getType());
                if (dependency != null) {
                    field.setAccessible(true);
                    field.set(target, dependency);
                }
            }
        }
    }

    // -------------------------------------------------------------------------
    // TASK 5 — measureJitWarmup
    // System.nanoTime() gives high-resolution elapsed time (not wall-clock).
    // The first call is interpreted (slow); after thousands of calls the JIT
    // compiles compute() to native code, making the last call much faster.
    // The loop itself prevents the JIT from eliminating the call as dead code
    // because the result is accumulated (side-effect visible to the JVM).
    // -------------------------------------------------------------------------
    public static long[] measureJitWarmup(int iterations, long n) {
        long firstNanos = 0L;
        long lastNanos  = 0L;
        long sink = 0L; // prevent dead-code elimination

        for (int i = 0; i < iterations; i++) {
            long start = System.nanoTime();
            sink += Challenge.compute(n);
            long elapsed = System.nanoTime() - start;

            if (i == 0)              firstNanos = elapsed;
            if (i == iterations - 1) lastNanos  = elapsed;
        }
        // Use sink so the JVM cannot eliminate the loop
        if (sink == Long.MIN_VALUE) System.out.println(sink);
        return new long[]{firstNanos, lastNanos};
    }

    // -------------------------------------------------------------------------
    // MAIN — runs all five solutions with the same test data as Challenge.main
    // -------------------------------------------------------------------------
    public static void main(String[] args) throws Exception {
        String bar = "=".repeat(60);
        System.out.println(bar);
        System.out.println("  MODULE 24 — JVM INTERNALS CHALLENGE SOLUTION");
        System.out.println(bar);

        System.out.println("\n  Task 1 — callPrivateMethod(\"alpha\")  : " + callPrivateMethod("alpha"));

        List<String> methods = listStringMethods();
        System.out.println("  Task 2 — listStringMethods count     : " + methods.size());
        System.out.println("           first 3                     : " + methods.subList(0, 3));

        Challenge.UserBean bean = new Challenge.UserBean();
        bean.username = "alice";
        List<String> violations = validateNotNull(bean);
        System.out.println("  Task 3 — validateNotNull violations  : " + violations);

        Challenge.GreetingComponent comp = new Challenge.GreetingComponent();
        Map<Class<?>, Object> reg = new HashMap<>();
        reg.put(Challenge.GreetingService.class, new Challenge.GreetingService());
        inject(comp, reg);
        System.out.println("  Task 4 — inject -> sayHello(\"World\") : " + comp.sayHello("World"));

        long[] timing = measureJitWarmup(10_000, 1_000L);
        System.out.println("  Task 5 — JIT warmup first call (ns)  : " + timing[0]);
        System.out.println("           JIT warmup last  call (ns)  : " + timing[1]);
        System.out.println("           Speedup factor              : "
                + (timing[0] > 0 && timing[1] > 0
                   ? String.format("%.1fx", (double) timing[0] / timing[1])
                   : "N/A"));

        System.out.println("\n" + bar);
    }
}
