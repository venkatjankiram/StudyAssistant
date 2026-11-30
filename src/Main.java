import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

/**
 * A simple console-based assignment tracker.
 */
public class Main {
    private static final String DATA_FILE = "assignments.csv";
    private static ArrayList<Assignment> assignments = new ArrayList<Assignment>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadAssignments();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                addAssignment();
            } else if (choice.equals("2")) {
                displayAssignments();
            } else if (choice.equals("3")) {
                completeAssignment();
            } else if (choice.equals("4")) {
                saveAssignments();
                running = false;
                System.out.println("Your assignments have been saved. Goodbye!");
            } else {
                System.out.println("Please enter 1, 2, 3, or 4.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== STUDY ASSISTANT =====");
        System.out.println("1. Add assignment");
        System.out.println("2. View assignments");
        System.out.println("3. Mark assignment completed");
        System.out.println("4. Save and exit");
        System.out.print("Choose an option: ");
    }

    private static void addAssignment() {
        System.out.print("Assignment name: ");
        String name = scanner.nextLine().trim();
        if (name.length() == 0) {
            System.out.println("Assignment name cannot be empty.");
            return;
        }

        System.out.print("Course name: ");
        String course = scanner.nextLine().trim();
        if (course.length() == 0) {
            System.out.println("Course name cannot be empty.");
            return;
        }

        System.out.print("Due date (YYYY-MM-DD): ");
        LocalDate dueDate;
        try {
            dueDate = LocalDate.parse(scanner.nextLine().trim());
        } catch (DateTimeParseException exception) {
            System.out.println("Invalid date. Use YYYY-MM-DD, such as 2026-12-10.");
            return;
        }

        System.out.print("Repeat every week? (y/n): ");
        String repeatAnswer = scanner.nextLine().trim();
        boolean recurringWeekly = repeatAnswer.equalsIgnoreCase("y");

        Assignment assignment = new Assignment(name, course, dueDate,
                false, recurringWeekly);
        assignments.add(assignment);
        saveAssignments();
        System.out.println("Assignment added.");
    }

    private static void displayAssignments() {
        if (assignments.size() == 0) {
            System.out.println("No assignments have been added yet.");
            return;
        }

        Collections.sort(assignments, new Comparator<Assignment>() {
            public int compare(Assignment first, Assignment second) {
                return first.getDueDate().compareTo(second.getDueDate());
            }
        });

        System.out.println();
        System.out.println("===== YOUR ASSIGNMENTS =====");
        for (int i = 0; i < assignments.size(); i++) {
            System.out.println((i + 1) + ". " + assignments.get(i));
        }
    }

    private static void completeAssignment() {
        if (assignments.size() == 0) {
            System.out.println("There are no assignments to complete.");
            return;
        }

        displayAssignments();
        System.out.print("Enter the number of the assignment to complete: ");

        int selected;
        try {
            selected = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException exception) {
            System.out.println("Please enter a valid number.");
            return;
        }

        if (selected < 1 || selected > assignments.size()) {
            System.out.println("That assignment number does not exist.");
            return;
        }

        Assignment selectedAssignment = assignments.get(selected - 1);
        if (selectedAssignment.isCompleted()) {
            System.out.println("That assignment is already completed.");
            return;
        }

        selectedAssignment.markCompleted();

        // A weekly assignment creates its next occurrence when the current one is completed.
        if (selectedAssignment.isRecurringWeekly()) {
            assignments.add(selectedAssignment.createNextWeeklyOccurrence());
            System.out.println("Completed. The next weekly occurrence was added.");
        } else {
            System.out.println("Assignment marked as completed.");
        }

        saveAssignments();
    }

    private static void saveAssignments() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_FILE));
            for (int i = 0; i < assignments.size(); i++) {
                writer.write(assignments.get(i).toFileLine());
                writer.newLine();
            }
            writer.close();
        } catch (IOException exception) {
            System.out.println("Could not save assignments: " + exception.getMessage());
        }
    }

    private static void loadAssignments() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                Assignment assignment = Assignment.fromFileLine(line);
                if (assignment != null) {
                    assignments.add(assignment);
                }
            }
            reader.close();
        } catch (IOException exception) {
            System.out.println("Could not load assignments: " + exception.getMessage());
        }
    }
}
