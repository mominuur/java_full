package module30_review;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Module 30 - Final Challenge: Mini Task Manager.
 * Uses records, streams, Optional, generics, and proper encapsulation.
 *
 * @since Java 21
 */

enum Priority { LOW, MEDIUM, HIGH }

record Task(String id, String title, Priority priority, LocalDate dueDate, boolean completed) {

    Task {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("title blank");
        if (priority == null)                 throw new IllegalArgumentException("priority null");
        if (dueDate == null)                  throw new IllegalArgumentException("dueDate null");
    }

    static Task of(String title, Priority priority, LocalDate dueDate) {
        return new Task(UUID.randomUUID().toString().substring(0, 8), title, priority, dueDate, false);
    }

    Task complete() {
        return new Task(id, title, priority, dueDate, true);
    }
}

class TaskManager {

    private final List<Task> tasks = new ArrayList<>();

    public TaskManager add(Task task) {
        if (task == null) throw new IllegalArgumentException("task null");
        tasks.add(task);
        return this;
    }

    public Optional<Task> complete(String id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).id().equals(id)) {
                Task done = tasks.get(i).complete();
                tasks.set(i, done);
                return Optional.of(done);
            }
        }
        return Optional.empty();
    }

    public List<Task> all()      { return List.copyOf(tasks); }
    public List<Task> pending()  { return tasks.stream().filter(t -> !t.completed()).toList(); }
    public List<Task> done()     { return tasks.stream().filter(Task::completed).toList(); }

    public List<Task> filterByPriority(Priority p) {
        return tasks.stream().filter(t -> t.priority() == p).toList();
    }

    public List<Task> dueBy(LocalDate date) {
        return tasks.stream()
                .filter(t -> !t.completed() && !t.dueDate().isAfter(date))
                .sorted(Comparator.comparing(Task::dueDate))
                .toList();
    }

    public List<Task> sortedByPriorityThenDue() {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::priority).reversed()
                                  .thenComparing(Task::dueDate))
                .toList();
    }

    public Stats stats() {
        long total = tasks.size();
        long completed = tasks.stream().filter(Task::completed).count();
        Map<Priority, Long> byPriority = tasks.stream()
                .collect(Collectors.groupingBy(Task::priority, Collectors.counting()));
        return new Stats(total, completed, total - completed, byPriority);
    }

    record Stats(long total, long completed, long pending, Map<Priority, Long> byPriority) {
        void print() {
            System.out.printf("  Total: %d  |  Completed: %d  |  Pending: %d%n",
                    total, completed, pending);
            System.out.printf("  By priority -> HIGH: %d  MEDIUM: %d  LOW: %d%n",
                    byPriority.getOrDefault(Priority.HIGH,   0L),
                    byPriority.getOrDefault(Priority.MEDIUM, 0L),
                    byPriority.getOrDefault(Priority.LOW,    0L));
        }
    }
}

public class Challenge {

    private static final String SEP = "=".repeat(64);

    public static void main(String[] args) {
        section("MODULE 30 - FINAL CHALLENGE: MINI TASK MANAGER");

        TaskManager manager = new TaskManager();
        manager
            .add(Task.of("Set up CI/CD pipeline",         Priority.HIGH,   LocalDate.of(2026, 4, 12)))
            .add(Task.of("Write unit tests for API",       Priority.HIGH,   LocalDate.of(2026, 4, 15)))
            .add(Task.of("Refactor authentication module", Priority.MEDIUM, LocalDate.of(2026, 4, 20)))
            .add(Task.of("Update project documentation",   Priority.LOW,    LocalDate.of(2026, 4, 25)))
            .add(Task.of("Review pull requests",           Priority.MEDIUM, LocalDate.of(2026, 4, 11)))
            .add(Task.of("Deploy to staging environment",  Priority.HIGH,   LocalDate.of(2026, 4, 13)))
            .add(Task.of("Performance profiling",          Priority.LOW,    LocalDate.of(2026, 4, 30)));

        section("1. All Tasks");
        manager.all().forEach(t ->
            System.out.printf("  [%s] %-42s %s  due:%s%n",
                t.id(), t.title(), t.priority(), t.dueDate()));

        section("2. Completing Tasks");
        String firstId = manager.all().get(0).id();
        String thirdId = manager.all().get(2).id();
        manager.complete(firstId).ifPresent(t -> System.out.println("  Completed: " + t.title()));
        manager.complete(thirdId).ifPresent(t -> System.out.println("  Completed: " + t.title()));
        manager.complete("nonexistent")
               .ifPresentOrElse(t -> {}, () -> System.out.println("  nonexistent not found (expected)"));

        section("3. Pending Tasks");
        manager.pending().forEach(t ->
            System.out.printf("  [%s] %-42s %s%n", t.id(), t.title(), t.priority()));

        section("4. Filter by Priority: HIGH");
        manager.filterByPriority(Priority.HIGH).forEach(t ->
            System.out.printf("  [%s] %-42s done=%b%n", t.id(), t.title(), t.completed()));

        section("5. Due By Today (2026-04-10)");
        List<Task> overdue = manager.dueBy(LocalDate.of(2026, 4, 10));
        if (overdue.isEmpty()) System.out.println("  No tasks due by today.");
        else overdue.forEach(t ->
            System.out.printf("  [%s] %-42s due:%s%n", t.id(), t.title(), t.dueDate()));

        section("6. Sorted by Priority (HIGH first) then Due Date");
        manager.sortedByPriorityThenDue().forEach(t ->
            System.out.printf("  %-8s %-42s due:%s  done:%b%n",
                t.priority(), t.title(), t.dueDate(), t.completed()));

        section("7. Statistics");
        manager.stats().print();

        section("END OF MODULE 30 - FINAL CHALLENGE");
        System.out.println();
        System.out.println("  Congratulations on completing the Java 21 Learning Path!");
        System.out.println("  30 modules mastered - from JVM basics to a full capstone.");
        System.out.println("  The next step is yours to take.");
    }

    private static void section(String title) {
        System.out.println();
        System.out.println(SEP);
        System.out.println("  " + title);
        System.out.println(SEP);
    }
}
