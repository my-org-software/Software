package com.example.software;

import java.util.ArrayList;
import java.util.List;

public class User extends Person {
    private List<Loan> loans = new ArrayList<>();
    private List<Fine> fines = new ArrayList<>();

    public User(String fullName, String userName, String password, Type type) {
        super(fullName, userName, password, Type.user);
    }

    public User() {
        super(null, null, null, Type.user);
    }

    // Loans
    public List<Loan> getLoans() { return loans; }
    public void addLoan(Loan loan) { loans.add(loan); }

    // Fines
    public List<Fine> getFines() { return fines; }
    public void addFine(Fine fine) { fines.add(fine); }
}

