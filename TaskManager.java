import java.util.ArrayList;
import java.util.Scanner;
class Task {
    String description;
    boolean isDone;
    Task(String description) {
        this.description = description;
        this.isDone = false;
    }
    void markDone() {
        isDone = true;
    }
    @Override
    public String toString() {
        return (isDone ? "[Done] " : "[Todo] ") + description;
    }
}
public class TaskManager {
    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        while (true) {
            System.out.println("\nTask Manager");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Done");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    markTaskDone();
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
    static void addTask() {
        System.out.print("Enter task description: ");
        String desc = scanner.nextLine();
        tasks.add(new Task(desc));
        System.out.println("Task added.");
    }
    static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        System.out.println("\nTasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }
    static void markTaskDone() {
        viewTasks();
        if (tasks.isEmpty()) return;

        System.out.print("Enter task number to mark as done: ");
        int num = Integer.parseInt(scanner.nextLine());
        if (num < 1 || num > tasks.size()) {
            System.out.println("Invalid task number.");
        } else {
            tasks.get(num - 1).markDone();
            System.out.println("Task marked as done.");
        }
    }
}
