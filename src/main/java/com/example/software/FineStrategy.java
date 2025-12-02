package com.example.software;


/**
 * Strategy interface for calculating fines for library loans.
 * <p>
 * Implementations of this interface define how fines should be computed
 * for different types of items (e.g., books, CDs).
 * This follows the Strategy design pattern.
 * </p>
 */
public interface FineStrategy {

    /**
     * Calculates the fine for a given loan.
     *
     * @param loan the {@link Loan} representing the borrowed item
     * @return the fine amount as a double
     */
    double calculateFine(Loan loan);
}
