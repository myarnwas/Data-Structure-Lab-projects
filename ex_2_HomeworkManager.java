import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Assignment {
    String title;
    LocalDate dueDate;

    public Assignment(String title, LocalDate dueDate) {
        this.title = title;
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return "Title: " + title + " | Due Date: " + dueDate;
    }
}


public class ex_2_HomeworkManager {
    private static List<Assignment> assignments = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Homework Manager ---");
            System.out.println("1. Add Assignment");
            System.out.println("2. Remove Assignment");
            System.out.println("3. List Assignments");
            System.out.println("4. Find Earliest Due Date");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // تفريغ السطر

            switch (choice) {
                case 1 -> addAssignment();
                case 2 -> removeAssignment();
                case 3 -> listAssignments();
                case 4 -> findEarliestDueDate();
                case 5 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void addAssignment() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.print("Enter due date (YYYY-MM-DD): ");
        LocalDate dueDate = LocalDate.parse(scanner.nextLine());
        assignments.add(new Assignment(title, dueDate));
        System.out.println("Assignment added!");
    }

    private static void removeAssignment() {
        System.out.print("Enter title to remove: ");
        String title = scanner.nextLine();
        assignments.removeIf(a -> a.title.equalsIgnoreCase(title));
        System.out.println("Assignment removed (if found).");
    }

    private static void listAssignments() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments.");
            return;
        }
        System.out.println("\nAssignments (in order added):");
        for (Assignment a : assignments) {
            System.out.println(a);
        }
    }

    private static void findEarliestDueDate() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments.");
            return;
        }
        LocalDate earliest = assignments.get(0).dueDate;
        for (Assignment a : assignments) {
            if (a.dueDate.isBefore(earliest)) {
                earliest = a.dueDate;
            }
        }
        System.out.println("\nEarliest due date assignments:");
        for (Assignment a : assignments) {
            if (a.dueDate.equals(earliest)) {
                System.out.println(a);
            }
        }
    }
}
