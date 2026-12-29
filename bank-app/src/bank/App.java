package bank;

import bank.exception.InsufficientFundsException;
import bank.model.Account;
import bank.model.Transaction;
import bank.service.BankService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner; 

/** Console menu for the bank. Run this class. */
public class App {
    private static final String DATA_FILE = "bank.dat";

    public static void main(String[] args) {
        BankService bank = BankService.load(DATA_FILE);
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Welcome to Java Bank ===");
        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1": createAccount(bank, sc); break;
                    case "2": bank.deposit(ask(sc, "Account number: "), askAmount(sc, "Amount to deposit: "));
                              System.out.println("Deposit successful."); break;
                    case "3": bank.withdraw(ask(sc, "Account number: "), askAmount(sc, "Amount to withdraw: "));
                              System.out.println("Withdrawal successful."); break;
                    case "4": bank.transfer(ask(sc, "From account: "), ask(sc, "To account: "), askAmount(sc, "Amount: "));
                              System.out.println("Transfer successful."); break;
                    case "5": showBalance(bank, sc); break;
                    case "6": showHistory(bank, sc); break;
                    case "7": double interest = bank.addInterest(ask(sc, "Savings account number: "));
                              System.out.printf("Interest added: %.2f%n", interest); break;
                    case "8": listAll(bank); break;
                    case "0": running = false; break;
                    default:  System.out.println("Please choose a number from the menu.");
                }
            } catch (InsufficientFundsException e) {
                System.out.println("Not enough funds: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
            saveQuietly(bank);
        }
        System.out.println("Thank you for banking with us. Data saved.");
    }

    private static void printMenu() {
        System.out.println("\n1. Create account    2. Deposit      3. Withdraw");
        System.out.println("4. Transfer          5. Balance      6. Transaction history");
        System.out.println("7. Add interest      8. List all     0. Exit");
        System.out.print("Choose: ");
    }

    private static void createAccount(BankService bank, Scanner sc) {
        String type = ask(sc, "Type (savings/current): ");
        String name = ask(sc, "Holder name: ");
        double opening = askAmount(sc, "Opening balance: ");
        Account acc = bank.createAccount(type, name, opening);
        System.out.println("Account created! Your account number is " + acc.getAccountNumber());
    }

    private static void showBalance(BankService bank, Scanner sc) {
        Account acc = bank.find(ask(sc, "Account number: "));
        System.out.println(acc);
    }

    private static void showHistory(BankService bank, Scanner sc) {
        Account acc = bank.find(ask(sc, "Account number: "));
        List<Transaction> history = acc.getHistory();
        System.out.println("--- History for " + acc.getAccountNumber() + " ---");
        history.forEach(System.out::println);
    }

    private static void listAll(BankService bank) {
        List<Account> all = bank.allAccounts();
        if (all.isEmpty()) {
            System.out.println("No accounts yet.");
        } else {
            all.forEach(System.out::println);
        }
    }

    private static String ask(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static double askAmount(Scanner sc, String prompt) {
        String text = ask(sc, prompt);
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("'" + text + "' is not a valid number.");
        }
    }

    private static void saveQuietly(BankService bank) {
        try {
            bank.save(DATA_FILE);
        } catch (IOException e) {
            System.out.println("Warning: could not save data: " + e.getMessage());
        }
    }
}
