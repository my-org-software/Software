package com.example.software;

import java.util.List;
import java.util.stream.Collectors;

public class AdminService {
    private final Repository repo = Repository.getInstance();

    public boolean addBook(String title, String author, String isbn) {
        if (title == null || author == null || isbn == null ||
                title.isEmpty() || author.isEmpty() || isbn.isEmpty()) {
            return false;
        }
        if (repo.searchBook(isbn) != null) {
            return false;
        }
        Book book = new Book(title, author, isbn);
        repo.addBook(book);
        return true;
    }

    public boolean deleteBook(String isbn) {
        Book book = repo.searchBook(isbn);
        if (book != null) {
            repo.getBooks().remove(book);
            return true;
        }
        return false;
    }

    public List<Book> getAllBooks() {
        return repo.getBooks();
    }

    public int getUserCount() {
        return repo.getUsers().size();
    }
    public int getBookCount() {
        return repo.getBooks().size();
    }

    public String updateBook(Book locatedBook, String newTitle, String newAuthor, String newIsbn) {
        if (locatedBook == null) {
            return "NOT_FOUND";
        }

        boolean sameData =
                locatedBook.getTitle().equals(newTitle) &&
                        locatedBook.getAuthor().equals(newAuthor) &&
                        locatedBook.getIsbn().equals(newIsbn);

        if (sameData) {
            return "NO_CHANGES";
        }

        locatedBook.setTitle(newTitle);
        locatedBook.setAuthor(newAuthor);
        locatedBook.setIsbn(newIsbn);
        return "SUCCESS";
    }

    public Book findBookByIsbn(String isbn) {
        if (isbn == null || isbn.isEmpty()) {
            return null;
        }
        return repo.searchBook(isbn);
    }

    public List<Book> getBorrowedBooks() {
        return repo.getBooks()
                .stream()
                .filter(Book::isBorrowed)
                .collect(Collectors.toList());
    }
}
