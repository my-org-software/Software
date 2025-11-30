package com.example.software;

public class BookFineStrategy implements FineStrategy {
    private final double amount;

    public BookFineStrategy() {
        this.amount = 10.0;
    }

    @Override
    public double calculateFine(Loan loan) {
        if (!loan.getOverdue()) return 0.0;
        if (loan.getItem() instanceof Book) return amount;
        return 0.0;
    }

    public BookFineStrategy(double amount) {
        this.amount = amount;
    }
}
