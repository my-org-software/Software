package com.example.software;

import java.time.LocalDate;

public class Book extends Item{
    private String author;
    private String isbn;

    public Book(String title , String author, String isbn) {
        super(title);
        this.author = author;
        this.isbn = isbn;
        category = Category.Book;
    }

    @Override
    public int getBorrowDuration() {
        return 28;
    }
    @Override
    public double claculateFine(int overDueDays){
        return overDueDays*10;
    }

    @Override
    public int getDueDays() {
        return 28;
    }


    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    @Override
    public String toString() {
        return "Book{" +
                "title='" + getTitle() + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", dueDays=" + getDueDays() +
                '}';
    }

}
