import java.time.LocalDate;

/**
 * Represents one assignment in the Study Assistant.
 */
public class Assignment {
    private String name;
    private String course;
    private LocalDate dueDate;
    private boolean completed;
    private boolean recurringWeekly;

    public Assignment(String name, String course, LocalDate dueDate,
            boolean completed, boolean recurringWeekly) {
        this.name = name;
        this.course = course;
        this.dueDate = dueDate;
        this.completed = completed;
        this.recurringWeekly = recurringWeekly;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public boolean isRecurringWeekly() {
        return recurringWeekly;
    }

    public void markCompleted() {
        completed = true;
    }

    public Assignment createNextWeeklyOccurrence() {
        return new Assignment(name, course, dueDate.plusWeeks(1), false, true);
    }

    public String toFileLine() {
        return clean(name) + "|" + clean(course) + "|" + dueDate + "|"
                + completed + "|" + recurringWeekly;
    }

    private String clean(String value) {
        return value.replace("|", "/").replace("\n", " ").replace("\r", " ");
    }

    public static Assignment fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 5) {
            return null;
        }

        try {
            String name = parts[0];
            String course = parts[1];
            LocalDate dueDate = LocalDate.parse(parts[2]);
            boolean completed = Boolean.parseBoolean(parts[3]);
            boolean recurringWeekly = Boolean.parseBoolean(parts[4]);
            return new Assignment(name, course, dueDate, completed, recurringWeekly);
        } catch (RuntimeException exception) {
            return null;
        }
    }

    public String toString() {
        String status = completed ? "Completed" : "Not completed";
        String recurrence = recurringWeekly ? " (weekly)" : "";
        return name + " | " + course + " | Due: " + dueDate
                + " | " + status + recurrence;
    }
}
