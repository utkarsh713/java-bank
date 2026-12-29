package bank.model;

import bank.exception.InsufficientFundsException;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/** Base class for every kind of bank account. */
public abstract class Account implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<Transaction> history = new ArrayList<>();

    protected Account(String accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
        history.add(new Transaction("ACCOUNT OPENED", openingBalance, balance));
    }

    /** Lowest balance this account type is allowed to reach (can be negative for overdraft). */
    public abstract double getMinBalance();

    /** Name shown to the user, e.g. "Savings". */
    public abstract String getType();

    public void deposit(double amount) {
        validateAmount(amount);
        balance += amount;
        history.add(new Transaction("DEPOSIT", amount, balance));
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        validateAmount(amount);
        if (balance - amount < getMinBalance()) {
            throw new InsufficientFundsException(String.format(
                    "Cannot withdraw %.2f. Balance %.2f, minimum allowed %.2f.", amount, balance, getMinBalance()));
        }
        balance -= amount;
        history.add(new Transaction("WITHDRAW", amount, balance));
    }

    /** Used by transfer: records the money coming in from another account. */
    public void receiveTransfer(double amount, String fromAccount) {
        validateAmount(amount);
        balance += amount;
        history.add(new Transaction("TRANSFER IN <- " + fromAccount, amount, balance));
    }

    /** Used by transfer: records the money going out to another account. */
    public void sendTransfer(double amount, String toAccount) throws InsufficientFundsException {
        validateAmount(amount);
        if (balance - amount < getMinBalance()) {
            throw new InsufficientFundsException(String.format(
                    "Cannot transfer %.2f. Balance %.2f, minimum allowed %.2f.", amount, balance, getMinBalance()));
        }
        balance -= amount;
        history.add(new Transaction("TRANSFER OUT -> " + toAccount, amount, balance));
    }

    private void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
    public List<Transaction> getHistory() { return history; }

    @Override
    public String toString() {
        return String.format("%s | %-8s | %-15s | Balance: %.2f", accountNumber, getType(), holderName, balance);
    }
}
