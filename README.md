# Java Projects

![Java](https://img.shields.io/badge/Java-11%2B-orange?logo=openjdk&logoColor=white)
![Type](https://img.shields.io/badge/type-console%20apps-blue)
![Dependencies](https://img.shields.io/badge/dependencies-none-brightgreen)

Small, focused projects written in **pure Java**: no frameworks, no external libraries.
Each one practises a different set of core concepts and runs from the terminal.

## Projects

| Project | What it does | Key concepts |
|---|---|---|
| [**Bank App**](bank-app) | Savings and current accounts, deposit, withdraw, transfer, interest and full transaction history | Abstract classes, inheritance, polymorphism, custom exceptions, `Serializable` file I/O |
| [**Student Result Manager**](student-result-manager) | Marks, grades, pass/fail, topper, rank list, subject statistics and an exported class report | `enum`, Streams, `Collectors.groupingBy`, `Optional`, `Comparator`, CSV storage |

---

## Bank App

A console bank that keeps its data between runs.

- **Savings account:** minimum balance of 500 and 4% yearly interest
- **Current account:** overdraft up to 5000
- Transfers between accounts, with a transaction history for every account
- `InsufficientFundsException` blocks any withdrawal or transfer that would break the account rules
- Accounts are saved to `bank.dat` and loaded on the next start

```
1. Create account    2. Deposit      3. Withdraw
4. Transfer          5. Balance      6. Transaction history
7. Add interest      8. List all     0. Exit

ACC1001 | Savings  | Utkarsh         | Balance: 8840.00
ACC1002 | Current  | Rahul           | Balance: -5000.00
```

## Student Result Manager

A class result tool built around Java Streams.

- Five subjects per student, marks out of 100
- Total, percentage, grade (A+ to F) and PASS/FAIL
  (a student fails if any single subject is below 33)
- Topper, rank list, search by name, update and delete
- Subject-wise average, highest and lowest marks
- Grade distribution and a full report exported to `report.txt`
- Students are saved to `students.csv`

```
ID   Name                 Maths   Physics Chemistry   English  Computer  Total       % Grade Result
103  Priya                   95        97        99        94        98    483  96.60%    A+   PASS
101  Utkarsh                 90        85        92        88        95    450  90.00%    A+   PASS
102  Rahul                   70        65        60        75        80    350  70.00%     B   PASS
104  Aman                    80        30        70        60        50    290  58.00%     F   FAIL
```

---

## Run a project

You need **JDK 11 or newer**. Download or clone this repository, open a terminal in the
project folder (`bank-app` or `student-result-manager`) and run:

**Windows PowerShell**
```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out bank.App          # Bank App
java -cp out student.App       # Student Result Manager
```

**Linux / macOS / Git Bash**
```bash
javac -d out $(find src -name "*.java")
java -cp out bank.App          # Bank App
java -cp out student.App       # Student Result Manager
```

Each project's own README has more detail.

## Repository structure

```
java-projects/
├── bank-app/
│   └── src/bank/
│       ├── App.java
│       ├── exception/InsufficientFundsException.java
│       ├── model/        (Account, SavingsAccount, CurrentAccount, Transaction)
│       └── service/BankService.java
└── student-result-manager/
    └── src/student/
        ├── App.java
        ├── model/        (Student, Grade)
        └── service/      (ResultService, StudentStore)
```

Both projects follow the same layout: `model` holds the data classes, `service` holds the
logic and storage, and `App.java` is only the console menu.

## Roadmap

- [ ] JUnit tests for both projects
- [ ] Bank App: store data in MySQL using JDBC
- [ ] Mini text search engine (inverted index)
- [ ] Parking lot system

## About me

**Utkarsh Barnwal**: BCA (Hons.) Computer Science student at Galgotias University, interested in Java, Spring Boot and AI.

- Portfolio: [utkarsh713.github.io/Portfolio](https://utkarsh713.github.io/Portfolio/)
- LinkedIn: [utkarsh-barnwal](https://www.linkedin.com/in/utkarsh-barnwal-1a711b33a/)
- LeetCode: [Utkarsh_Barnwal](https://leetcode.com/u/Utkarsh_Barnwal/)
