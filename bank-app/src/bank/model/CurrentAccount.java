package bank.model;

/** Current account: allows an overdraft up to a fixed limit. */
public class CurrentAccount extends Account {
    private static final long serialVersionUID = 1L;
    public static final double OVERDRAFT_LIMIT = 5000.0;

    public CurrentAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public double getMinBalance() { return -OVERDRAFT_LIMIT; }

    @Override
    public String getType() { return "Current"; }
}
