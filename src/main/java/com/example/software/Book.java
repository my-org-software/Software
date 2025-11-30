package com.example.software;


public class Book extends Item{
    private String author;

    public Book(String title , String author, String isbn) {
        super(title,isbn);
        this.author = author;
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

    @Override
    public String toString() {
        return "Book{" +
                "title='" + getTitle() + '\'' +
                ", author='" + author + '\'' +
                ", dueDays=" + getDueDays() +
                '}';
    }

}
