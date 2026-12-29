# Java Bank (Console App)

A console-based bank account system written in **pure Java** (no frameworks).

## Features
- Create **Savings** (min balance 500, 4% yearly interest) and **Current** (overdraft up to 5000) accounts
- Deposit, withdraw, transfer between accounts
- Balance check and full transaction history
- Custom exception (`InsufficientFundsException`) for rejected withdrawals/transfers
- Data is saved to `bank.dat` and loaded again on the next run

## Concepts used
Classes and objects, abstraction, inheritance, polymorphism, custom exceptions,
`ArrayList` / `LinkedHashMap`, `Serializable` file I/O, `LocalDateTime`, Streams-style `forEach`.

## Project structure
```
src/bank/
  App.java                          -> console menu (run this)
  exception/InsufficientFundsException.java
  model/Account.java                -> abstract base class
  model/SavingsAccount.java
  model/CurrentAccount.java
  model/Transaction.java
  service/BankService.java          -> business logic + save/load
```

## How to run
```bash
javac -d out $(find src -name "*.java")     # Linux / Mac / Git Bash
java -cp out bank.App
```
On Windows PowerShell:
```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out bank.App
```

## Ideas to extend
- Replace the `bank.dat` file with MySQL using JDBC
- Add a PIN for each account
- Add JUnit tests for `Account.withdraw` and `BankService.transfer`
