package student;

import student.model.Student;
import student.service.ResultService;
import student.service.StudentStore;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

/** Console menu. Run this class. */
public class App {
    private static final Path DATA_FILE = Paths.get("students.csv");
    private static final Path REPORT_FILE = Paths.get("report.txt");

    public static void main(String[] args) {
        ResultService service = new ResultService(StudentStore.load(DATA_FILE));
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Student Result Manager ===");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            boolean changed = false;
            try {
                switch (choice) {
                    case "1":
                        addStudent(service, sc);
                        changed = true;
                        break;
                    case "2":
                        int id = askInt(sc, "Student ID: ");
                        String subject = ask(sc, "Subject (" + String.join("/", Student.SUBJECTS) + "): ");
                        service.updateMark(id, subject, askInt(sc, "New marks: "));
                        System.out.println("Marks updated.");
                        changed = true;
                        break;
                    case "3": printTable(service.all()); break;
                    case "4": showTopper(service); break;
                    case "5": printTable(service.rankList()); break;
                    case "6": showSubjectStats(service); break;
                    case "7": showSummary(service); break;
                    case "8": printTable(service.searchByName(ask(sc, "Name contains: "))); break;
                    case "9": exportReport(service); break;
                    case "10":
                        int delId = askInt(sc, "Student ID to delete: ");
                        System.out.println(service.delete(delId) ? "Student deleted." : "No student with that ID.");
                        changed = true;
                        break;
                    case "0": running = false; break;
                    default: System.out.println("Please choose a number from the menu.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
            if (changed) {
                save(service);
            }
        }
        System.out.println("Bye!");
    }

    private static void printMenu() {
        System.out.println("\n1. Add student        2. Update marks      3. View all");
        System.out.println("4. Topper             5. Rank list         6. Subject stats");
        System.out.println("7. Pass/fail summary  8. Search by name    9. Export report");
        System.out.println("10. Delete student    0. Exit");
        System.out.print("Choose: ");
    }

    private static void addStudent(ResultService service, Scanner sc) {
        String name = ask(sc, "Student name: ");
        int[] marks = new int[Student.SUBJECTS.length];
        for (int i = 0; i < marks.length; i++) {
            marks[i] = askInt(sc, Student.SUBJECTS[i] + " marks (0-100): ");
        }
        Student s = service.addStudent(name, marks);
        System.out.println("Added! ID " + s.getId() + " | " + s.getPercentage() + "% | Grade " + s.getGrade());
    }

    private static void printTable(List<Student> list) {
        if (list.isEmpty()) {
            System.out.println("No students to show.");
            return;
        }
        System.out.println(Student.tableHeader());
        list.forEach(System.out::println);
    }

    private static void showTopper(ResultService service) {
        service.topper().ifPresentOrElse(
                t -> {
                    System.out.println("Topper:");
                    System.out.println(Student.tableHeader());
                    System.out.println(t);
                },
                () -> System.out.println("No students yet."));
    }

    private static void showSubjectStats(ResultService service) {
        if (service.all().isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        System.out.printf("%-10s %8s %8s %8s%n", "Subject", "Average", "Highest", "Lowest");
        service.subjectStats().forEach((subject, st) ->
                System.out.printf("%-10s %8.2f %8d %8d%n", subject, st.getAverage(), st.getMax(), st.getMin()));
    }

    private static void showSummary(ResultService service) {
        int total = service.all().size();
        if (total == 0) {
            System.out.println("No students yet.");
            return;
        }
        System.out.printf("Total: %d | Passed: %d | Failed: %d | Class average: %.2f%%%n",
                total, service.passCount(), total - service.passCount(), service.classAverage());
        System.out.println("Grade distribution:");
        service.gradeDistribution().forEach((grade, count) -> System.out.printf("  %-3s : %d%n", grade, count));
    }

    private static void exportReport(ResultService service) {
        try {
            Files.writeString(REPORT_FILE, service.buildReport());
            System.out.println("Report saved to " + REPORT_FILE.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Could not write report: " + e.getMessage());
        }
    }

    private static void save(ResultService service) {
        try {
            StudentStore.save(DATA_FILE, service.allForSaving());
        } catch (IOException e) {
            System.out.println("Warning: could not save data: " + e.getMessage());
        }
    }

    private static String ask(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int askInt(Scanner sc, String prompt) {
        String text = ask(sc, prompt);
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("'" + text + "' is not a whole number.");
        }
    }
}
