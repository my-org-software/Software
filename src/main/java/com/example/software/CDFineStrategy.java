package com.example.software;

public class CDFineStrategy implements FineStrategy{
    private final double amount;

    public CDFineStrategy() { this.amount = 20.0; }
    public CDFineStrategy(double amount) { this.amount = amount; }

    @Override
    public double calculateFine(Loan loan) {
        if (!loan.getOverdue()) return 0.0;
        if (loan.getItem() instanceof CD) return amount;
        return 0.0;
    }
}
