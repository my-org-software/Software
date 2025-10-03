package com.example.software;

public class Fine {
    private User user;
    private double amount;

    public Fine(User user, double amount) {
        this.user = user;
        this.amount = amount;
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
