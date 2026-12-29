package bank.model;

/** Savings account: must always keep a minimum balance and earns yearly interest. */
public class SavingsAccount extends Account {
    private static final long serialVersionUID = 1L;
    public static final double MIN_BALANCE = 500.0;
    public static final double INTEREST_RATE = 0.04; // 4% per year

    public SavingsAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public double getMinBalance() { return MIN_BALANCE; }

    @Override
    public String getType() { return "Savings"; }

    /** Adds one year of interest to the balance. */
    public double addInterest() {
        double interest = getBalance() * INTEREST_RATE;
        deposit(interest);
        return interest;
    }
}
