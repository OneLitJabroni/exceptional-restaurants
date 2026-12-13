/**
 * Thrown when the customer pays less than the order total.
 * It remembers how much more the customer still owes.
 */
public class InsufficientPaymentException extends Exception {

    private final double amountOwed;

    /**
     * Makes the exception and stores how much more the customer owes.
     *
     * @param amountOwed the money still owed, in dollars
     */
    public InsufficientPaymentException(double amountOwed) {
        super("Insufficient payment");
        this.amountOwed = amountOwed;
    }

    /**
     * Gives back how much more the customer still owes.
     *
     * @return the money still owed, in dollars
     */
    public double getAmountOwed() {
        return amountOwed;
    }
}
