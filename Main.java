
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Scanner;

class Task {
    private int id;
    private String description;
    private int priority;
    private long sequence;

    public Task(int id, String description, int priority, long sequence) {
        this.id = id;
        this.description = description;
        this.priority = priority;
        this.sequence = sequence;
    }

    public int getId() {
        return id;
    }

    public int getPriority() {
        return priority;
    }

    public long getSequence() {
        return sequence;
    }

    public void display() {
        System.out.println(
            "ID: " + id +
            " | Task: " + description +
            " | Priority: " + priority
        );
    }
}


class TaskScheduler {
    private PriorityQueue<Task> tasks;
    private int nextId = 1;
    private long sequence = 0;

    public TaskScheduler() {
        tasks = new PriorityQueue<>(
            Comparator.comparingInt(Task::getPriority)
                .reversed()
                .thenComparingLong(Task::getSequence)
        );
    }

    public void addTask(String description, int priority) {
        if (description.trim().isEmpty() || priority < 1 || priority > 5) {
            System.out.println("Invalid task details!");
            return;
        }

        Task task = new Task(
            nextId++,
            description,
            priority,
            sequence++
        );

        tasks.offer(task);

        System.out.println("Task added successfully!");
    }

    public void executeTask() {
        if (tasks.isEmpty()) {
            System.out.println("No pending tasks!");
            return;
        }

        Task task = tasks.poll();

        System.out.println("\nExecuting Task:");
        task.display();
        System.out.println("Task completed!");
    }

    public void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No pending tasks!");
            return;
        }

        PriorityQueue<Task> copy = new PriorityQueue<>(tasks);

        System.out.println("\n===== PENDING TASKS =====");

        while (!copy.isEmpty()) {
            copy.poll().display();
        }
    }

    public void cancelTask(int id) {
        boolean removed = tasks.removeIf(task -> task.getId() == id);

        if (removed) {
            System.out.println("Task cancelled successfully!");
        } else {
            System.out.println("Task ID not found!");
        }
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskScheduler scheduler = new TaskScheduler();

        while (true) {
            System.out.println("\n===== PRIORITY TASK SCHEDULER =====");
            System.out.println("1. Add Task");
            System.out.println("2. Execute Next Task");
            System.out.println("3. Show Pending Tasks");
            System.out.println("4. Cancel Task");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            String input = sc.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter task description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter priority (1-5): ");

                    try {
                        int priority = Integer.parseInt(sc.nextLine());
                        scheduler.addTask(description, priority);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid priority!");
                    }
                    break;

                case 2:
                    scheduler.executeTask();
                    break;

                case 3:
                    scheduler.showTasks();
                    break;

                case 4:
                    System.out.print("Enter task ID to cancel: ");

                    try {
                        int id = Integer.parseInt(sc.nextLine());
                        scheduler.cancelTask(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid task ID!");
                    }
                    break;

                case 5:
                    System.out.println("Scheduler closed!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
