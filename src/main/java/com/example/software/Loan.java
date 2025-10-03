package com.example.software;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class Loan {
    private Item item;
    private User user;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private boolean returned;

    public Loan(User user, Item item) {
        this.user = user;
        this.item = item;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(item.getDueDays());
        this.returned = false;
        item.setBorrowed(true);
    }


    public boolean isOverdue() {
        return !returned && LocalDate.now().isAfter(dueDate);
    }

    public int getOverdueDays() {
        if (!isOverdue()) return 0;
        return (int) java.time.temporal.ChronoUnit.DAYS.between(dueDate, LocalDate.now());
    }

    public Item getItem() { return item; }
    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }
}
