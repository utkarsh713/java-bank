package student.model;

import java.util.LinkedHashMap;
import java.util.Map;

/** One student with marks (out of 100) in every subject. */
public class Student {
    public static final String[] SUBJECTS = {"Maths", "Physics", "Chemistry", "English", "Computer"};
    public static final int PASS_MARK = 33; // minimum marks needed in EACH subject

    private final int id;
    private String name;
    private final Map<String, Integer> marks = new LinkedHashMap<>();

    public Student(int id, String name, int[] subjectMarks) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (subjectMarks.length != SUBJECTS.length) {
            throw new IllegalArgumentException("Marks needed for " + SUBJECTS.length + " subjects.");
        }
        this.id = id;
        this.name = name.trim().replace(",", " ");
        for (int i = 0; i < SUBJECTS.length; i++) {
            marks.put(SUBJECTS[i], checkMark(subjectMarks[i]));
        }
    }

    private static int checkMark(int mark) {
        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100 (got " + mark + ").");
        }
        return mark;
    }

    /** Matches the subject name ignoring upper/lower case, e.g. "maths" -> "Maths". */
    public static String resolveSubject(String input) {
        for (String subject : SUBJECTS) {
            if (subject.equalsIgnoreCase(input.trim())) {
                return subject;
            }
        }
        throw new IllegalArgumentException("Unknown subject '" + input + "'. Choose from: " + String.join(", ", SUBJECTS));
    }

    public void setMark(String subject, int mark) {
        marks.put(resolveSubject(subject), checkMark(mark));
    }

    public int getMark(String subject) {
        return marks.get(subject);
    }

    public int getTotal() {
        return marks.values().stream().mapToInt(Integer::intValue).sum();
    }

    public double getPercentage() {
        return getTotal() * 100.0 / (SUBJECTS.length * 100);
    }

    public boolean isPassed() {
        return marks.values().stream().allMatch(m -> m >= PASS_MARK);
    }

    public Grade getGrade() {
        return isPassed() ? Grade.fromPercentage(getPercentage()) : Grade.F;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    // ---------- CSV (for saving to a file) ----------

    public String toCsv() {
        StringBuilder sb = new StringBuilder();
        sb.append(id).append(',').append(name);
        for (String subject : SUBJECTS) {
            sb.append(',').append(marks.get(subject));
        }
        return sb.toString();
    }

    public static Student fromCsv(String line) {
        String[] parts = line.split(",");
        if (parts.length != 2 + SUBJECTS.length) {
            throw new IllegalArgumentException("Bad line: " + line);
        }
        int[] m = new int[SUBJECTS.length];
        for (int i = 0; i < m.length; i++) {
            m[i] = Integer.parseInt(parts[2 + i].trim());
        }
        return new Student(Integer.parseInt(parts[0].trim()), parts[1], m);
    }

    // ---------- Display ----------

    public static String tableHeader() {
        StringBuilder sb = new StringBuilder(String.format("%-4s %-16s", "ID", "Name"));
        for (String subject : SUBJECTS) {
            sb.append(String.format(" %9s", subject));
        }
        sb.append(String.format(" %6s %7s %5s %6s", "Total", "%", "Grade", "Result"));
        return sb.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(String.format("%-4d %-16s", id, name));
        for (String subject : SUBJECTS) {
            sb.append(String.format(" %9d", marks.get(subject)));
        }
        sb.append(String.format(" %6d %6.2f%% %5s %6s", getTotal(), getPercentage(), getGrade(), isPassed() ? "PASS" : "FAIL"));
        return sb.toString();
    }
}
