package com.example.software;

public class FineService {
    private FineStrategy  fineStrategy;

    public void setStrategy(FineStrategy fineStrategy) {
        this.fineStrategy = fineStrategy;
    }

    public double computeFine(Loan loan) {
        return fineStrategy.calculateFine(loan);
    }
}
