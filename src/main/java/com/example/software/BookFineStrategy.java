package com.example.software;

/**
 * Implements a fine calculation strategy specifically for books.
 * <p>
 * Fines are calculated based on a fixed amount per overdue book.
 * If the loaned item is not a book or is not overdue, the fine is zero.
 * </p>
 */
public class BookFineStrategy implements FineStrategy {

    /**
     * The fixed fine amount for overdue books.
     */
    private final double amount;

    /**
     * Constructs a BookFineStrategy with the default fine amount of 10.0.
     */
    public BookFineStrategy() {
        this.amount = 10.0;
    }


    /**
     * Calculates the fine for a given loan.
     * <p>
     * Returns the fixed fine amount if the loan is overdue and the item is a {@link Book}.
     * Returns 0.0 if the loan is not overdue or the item is not a book.
     * </p>
     *
     * @param loan the loan for which the fine should be calculated
     * @return the fine amount as a double
     */
    @Override
    public double calculateFine(Loan loan) {
        if (!loan.getOverdue()) return 0.0;
        if (loan.getItem() instanceof Book) return amount;
        return 0.0;
    }

    /**
     * Constructs a BookFineStrategy with a custom fine amount.
     *
     * @param amount the fine amount per overdue book
     */
    public BookFineStrategy(double amount) {
        this.amount = amount;
    }
}
