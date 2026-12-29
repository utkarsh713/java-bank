package bank.exception;

/** Thrown when a withdrawal or transfer would take the balance below the allowed minimum. */
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
