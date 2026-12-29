package bank.service;

import bank.exception.InsufficientFundsException;
import bank.model.Account;
import bank.model.CurrentAccount;
import bank.model.SavingsAccount;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** All the bank's business logic plus saving/loading data to a file. */
public class BankService implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private int nextNumber = 1001;

    public Account createAccount(String type, String holderName, double openingBalance) {
        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        String number = "ACC" + nextNumber++;
        Account acc;
        if (type.equalsIgnoreCase("savings")) {
            if (openingBalance < SavingsAccount.MIN_BALANCE) {
                nextNumber--;
                throw new IllegalArgumentException("Savings account needs at least " + SavingsAccount.MIN_BALANCE + " to open.");
            }
            acc = new SavingsAccount(number, holderName.trim(), openingBalance);
        } else if (type.equalsIgnoreCase("current")) {
            if (openingBalance < 0) {
                nextNumber--;
                throw new IllegalArgumentException("Opening balance cannot be negative.");
            }
            acc = new CurrentAccount(number, holderName.trim(), openingBalance);
        } else {
            nextNumber--;
            throw new IllegalArgumentException("Account type must be 'savings' or 'current'.");
        }
        accounts.put(number, acc);
        return acc;
    }

    public Account find(String accountNumber) {
        Account acc = accounts.get(accountNumber.trim().toUpperCase());
        if (acc == null) {
            throw new IllegalArgumentException("No account found with number " + accountNumber);
        }
        return acc;
    }

    public void deposit(String accountNumber, double amount) {
        find(accountNumber).deposit(amount);
    }

    public void withdraw(String accountNumber, double amount) throws InsufficientFundsException {
        find(accountNumber).withdraw(amount);
    }

    public void transfer(String from, String to, double amount) throws InsufficientFundsException {
        if (from.equalsIgnoreCase(to)) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }
        Account source = find(from);
        Account target = find(to);
        source.sendTransfer(amount, target.getAccountNumber()); // throws if not enough money
        target.receiveTransfer(amount, source.getAccountNumber());
    }

    public double addInterest(String accountNumber) {
        Account acc = find(accountNumber);
        if (!(acc instanceof SavingsAccount)) {
            throw new IllegalArgumentException("Interest is only for savings accounts.");
        }
        return ((SavingsAccount) acc).addInterest();
    }

    public List<Account> allAccounts() {
        return new ArrayList<>(accounts.values());
    }

    // ---------- Saving / loading ----------

    public void save(String fileName) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(this);
        }
    }

    public static BankService load(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            return new BankService();
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (BankService) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not read saved data (" + e.getMessage() + "). Starting fresh.");
            return new BankService();
        }
    }
}
