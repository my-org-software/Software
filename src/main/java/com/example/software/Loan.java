package com.example.software;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    private Item item;
    private User user;
    private boolean returned;

    public Loan(User user, Item item) {
        this.user = user;
        this.item = item;
        this.returned = false;
    }

    public Item getItem() {
        return item;
    }

    public User getUser() {
        return user;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    @Override
    public String toString() {
        return "Loan Details {" +
                "\n  User: " + (user != null ? user.getFullName() : "Unknown") +
                "\n  Item: " + (item != null ? item.getTitle() : "Unknown") +
                "\n  Borrow Date: " + getBorrowDate() +
                "\n  Due Date: " + getDueDate() +
                "\n  Returned: " + (returned ? "Yes" : "No") +
                "\n  Overdue Days: " + getRemiringLoan() +
                "\n}";
    }

    public String getTitle() {
        return item != null ? item.getTitle() : "";
    }

    public String getIsbn() {
        return "ناسيين نحطها";
    }

    public LocalDate getBorrowDate() {
        return this.item.dueDate.minusDays(28);
    }

    public LocalDate getDueDate() {
        return item.getDueDate();
    }
    public String getRemiringLoan(){
        long days = ChronoUnit.DAYS.between(LocalDate.now(), this.item.getDueDate());
        return String.valueOf(days);
    }

    public String getCategory(){
        return this.item.getCategory().toString();
    }
}
