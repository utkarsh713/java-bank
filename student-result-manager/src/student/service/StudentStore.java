package student.service;

import student.model.Student;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/** Reads and writes students to a simple CSV file. */
public class StudentStore {

    public static List<Student> load(Path file) {
        List<Student> students = new ArrayList<>();
        if (!Files.exists(file)) {
            return students; // first run: nothing saved yet
        }
        try {
            for (String line : Files.readAllLines(file)) {
                if (line.isBlank()) continue;
                try {
                    students.add(Student.fromCsv(line));
                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping bad line in " + file + ": " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read " + file + ": " + e.getMessage());
        }
        return students;
    }

    public static void save(Path file, List<Student> students) throws IOException {
        List<String> lines = students.stream().map(Student::toCsv).collect(Collectors.toList());
        Files.write(file, lines);
    }
}
