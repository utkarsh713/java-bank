# Student Result Manager (Console App)

A console app in **pure Java** that stores student marks and works out totals, percentages, grades, rankings and class statistics.

## Features
- Add, update and delete students (5 subjects, marks out of 100)
- Automatic total, percentage, grade (A+ to F) and PASS/FAIL
  (a student fails if any subject is below 33)
- Topper, rank list, search by name
- Subject-wise average, highest and lowest marks
- Pass/fail summary and grade distribution
- Export a full class report to `report.txt`
- Data saved in `students.csv` and loaded on the next run

## Concepts used
`enum` with a method, encapsulation, `ArrayList` and `LinkedHashMap`,
Streams (`filter`, `map`, `sorted`, `max`, `allMatch`, `groupingBy`, `counting`, `summaryStatistics`),
`Comparator` chaining, `Optional`, `java.nio.file.Files`, input validation and exceptions.

## Project structure
```
src/student/
  App.java                      -> console menu (run this)
  model/Grade.java              -> enum of grades
  model/Student.java            -> student data, total, %, grade, CSV
  service/ResultService.java    -> all the logic (Streams)
  service/StudentStore.java     -> read/write students.csv
```

## How to run
Linux / Mac / Git Bash:
```bash
javac -d out $(find src -name "*.java")
java -cp out student.App
```
Windows PowerShell:
```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out student.App
```

## Ideas to extend
- Add JUnit tests for `Student.getGrade()` and `ResultService.rankList()`
- Let the user choose the subjects
- Store the data in MySQL with JDBC
