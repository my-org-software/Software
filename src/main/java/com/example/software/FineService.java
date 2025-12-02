package com.example.software;

/**
 * Service class responsible for computing fines using a configurable strategy.
 * <p>
 * This class follows the Strategy design pattern, allowing different fine calculation
 * strategies to be applied dynamically at runtime via the {@link FineStrategy} interface.
 * </p>
 */
public class FineService {

    /**
     * The strategy used to calculate fines.
     */
    private FineStrategy  fineStrategy;

    /**
     * Sets the fine calculation strategy.
     *
     * @param fineStrategy an implementation of {@link FineStrategy} to use for calculating fines
     */
    public void setStrategy(FineStrategy fineStrategy) {
        this.fineStrategy = fineStrategy;
    }

    /**
     * Computes the fine for a given loan using the currently set strategy.
     *
     * @param loan the {@link Loan} object representing the borrowed item
     * @return the fine amount as a double
     */
    public double computeFine(Loan loan) {
        return fineStrategy.calculateFine(loan);
    }
}
