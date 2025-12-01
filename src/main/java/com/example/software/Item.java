package com.example.software;

import java.time.LocalDate;

enum Status {
    Not_borrowed,
    borrowed
}

enum Category {
    Book,
    CD,
}

public abstract class Item {
    protected String title;
    protected Status status;
    protected LocalDate dueDate;
    protected Category category;
    private String isbn;

    public Item(String title, String isbn) {
        this.isbn = isbn;
        this.title = title;
        this.status = Status.Not_borrowed;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public abstract int getBorrowDuration();

    public void borrow() {
        this.status = Status.borrowed;
        this.dueDate = LocalDate.now().plusDays(getBorrowDuration());
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public void setBorrowed(boolean borrowed) {
        this.status = Status.borrowed;
    }

    public void returnItem() {
        this.status = Status.Not_borrowed;
        this.dueDate = null;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isBorrowed() {
        return this.status == Status.borrowed;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public abstract double claculateFine(int overDueDays);

    public Category getCategory() {
        return category;
    }

    public abstract int getDueDays();


}
