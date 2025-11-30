package com.example.software;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    private Item item;
    private User user;
    private boolean returned;
    private boolean overdue;
    private final FineService fineService = new FineService();

    public Loan(User user, Item item) {
        this.user = user;
        this.item = item;
        this.returned = false;
        this.overdue = false;
        item.borrow();

    }

    public void setOverdue(boolean overdue) {
        this.overdue = overdue;
    }

    public boolean getOverdue() {
        return this.overdue;
    }

    public boolean isLate() {
        LocalDate now = LocalDate.now();
        LocalDate dateItem = item.getDueDate();
        return now.isAfter(dateItem);
    }

    public Category getType() {
        return this.item.getCategory();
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

    public String getRemiringLoan() {
        long days = ChronoUnit.DAYS.between(LocalDate.now(), this.item.getDueDate());
        return String.valueOf(days);
    }

    public String getCategory() {
        return this.item.getCategory().toString();
    }

    public String getFine() {
        if (this.getItem() instanceof Book) {
            fineService.setStrategy(new BookFineStrategy());
        } else if (this.getItem() instanceof CD) {
            fineService.setStrategy(new CDFineStrategy());
        } else {
            return ""+0.0;
        }
        return ""+fineService.computeFine(this);
    }
}
