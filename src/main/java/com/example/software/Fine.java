package com.example.software;

import java.time.LocalDate;

public class Fine {
    private User user;
    private double amount;
    private Book book;
    private String daysOverdue;
    private LocalDate issueDate;
    private boolean paid;//حالة الدفع
    public Fine(User user, double amount,Book book, String daysOverdue, LocalDate issueDate, boolean paid) {
        this.user = user;
        this.amount = amount;
        this.book=book;
        this.daysOverdue = daysOverdue;
        this.issueDate = issueDate;
        this.paid = paid;
    }

    public void addAmount(double value) {
        amount += value;
    }

    public void pay(double value) {
        amount -= value;
        if (amount < 0) amount = 0;
    }

    public double getAmount() { return amount; }
    public User getUser() { return user; }
}
