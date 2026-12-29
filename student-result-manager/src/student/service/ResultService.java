package student.service;

import student.model.Grade;
import student.model.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.IntSummaryStatistics;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/** All the logic: add, update, search, rank, topper, statistics and report. */
public class ResultService {
    private final List<Student> students;
    private int nextId;

    public ResultService(List<Student> loaded) {
        this.students = new ArrayList<>(loaded);
        this.nextId = students.stream().mapToInt(Student::getId).max().orElse(100) + 1;
    }

    public Student addStudent(String name, int[] marks) {
        Student s = new Student(nextId, name, marks);
        students.add(s);
        nextId++;
        return s;
    }

    public Optional<Student> findById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst();
    }

    public Student getOrThrow(int id) {
        return findById(id).orElseThrow(() -> new IllegalArgumentException("No student with ID " + id));
    }

    public void updateMark(int id, String subject, int mark) {
        getOrThrow(id).setMark(subject, mark);
    }

    public boolean delete(int id) {
        return students.removeIf(s -> s.getId() == id);
    }

    public List<Student> all() {
        return students.stream().sorted(Comparator.comparingInt(Student::getId)).collect(Collectors.toList());
    }

    public List<Student> allForSaving() {
        return new ArrayList<>(students);
    }

    /** Best percentage first; same percentage -> alphabetical by name. */
    public List<Student> rankList() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getPercentage).reversed()
                        .thenComparing(Student::getName))
                .collect(Collectors.toList());
    }

    public Optional<Student> topper() {
        return students.stream().max(Comparator.comparingDouble(Student::getPercentage));
    }

    public List<Student> searchByName(String text) {
        String q = text.trim().toLowerCase();
        return students.stream().filter(s -> s.getName().toLowerCase().contains(q)).collect(Collectors.toList());
    }

    /** For each subject: average, highest and lowest marks in the class. */
    public Map<String, IntSummaryStatistics> subjectStats() {
        Map<String, IntSummaryStatistics> stats = new LinkedHashMap<>();
        for (String subject : Student.SUBJECTS) {
            stats.put(subject, students.stream().mapToInt(s -> s.getMark(subject)).summaryStatistics());
        }
        return stats;
    }

    public Map<Grade, Long> gradeDistribution() {
        return students.stream().collect(Collectors.groupingBy(
                Student::getGrade, () -> new EnumMap<>(Grade.class), Collectors.counting()));
    }

    public long passCount() {
        return students.stream().filter(Student::isPassed).count();
    }

    public double classAverage() {
        return students.stream().mapToDouble(Student::getPercentage).average().orElse(0);
    }

    public String buildReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("========== CLASS RESULT REPORT ==========\n\n");
        sb.append(Student.tableHeader()).append('\n');
        rankList().forEach(s -> sb.append(s).append('\n'));
        sb.append('\n');
        sb.append(String.format("Students: %d | Passed: %d | Failed: %d | Class average: %.2f%%%n",
                students.size(), passCount(), students.size() - passCount(), classAverage()));
        topper().ifPresent(t -> sb.append(String.format("Topper: %s (%.2f%%)%n", t.getName(), t.getPercentage())));
        sb.append("\nSubject-wise (avg / highest / lowest):\n");
        subjectStats().forEach((subject, st) ->
                sb.append(String.format("  %-10s %6.2f / %3d / %3d%n", subject, st.getAverage(), st.getMax(), st.getMin())));
        sb.append("\nGrade distribution:\n");
        gradeDistribution().forEach((grade, count) -> sb.append(String.format("  %-3s : %d%n", grade, count)));
        return sb.toString();
    }
}
