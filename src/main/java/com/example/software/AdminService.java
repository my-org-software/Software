package com.example.software;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class that handles administrative operations related to books and users.
 * <p>
 * Provides functionality to add, delete, update, and search books, as well as
 * retrieve statistics such as the total number of users or borrowed books.
 * </p>
 */
public class AdminService {
    /**
     * Reference to the main repository containing all users and items.
     */
    private final Repository repo ;

    public AdminService(Repository repo) {
        this.repo=repo;
    }

    /**
     * Adds a new book to the repository.
     *
     * @param title  the title of the book
     * @param author the author of the book
     * @param isbn   the ISBN identifier of the book
     * @return {@code true} if the book was successfully added; {@code false} if
     * any parameter is null/empty or a book with the same ISBN already exists
     */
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

    public boolean addCD(String title, String artist, String isbn) {
        if (title == null || artist == null || isbn == null || title.isEmpty() || artist.isEmpty() || isbn.isEmpty()) {
            return false;
        }
        if (repo.searchCD(isbn) != null) {
            return false;
        }
        CD cd = new CD(title, artist, isbn);
        repo.addCD(cd);
        return true;

    }

    /**
     * Deletes a book from the repository using its ISBN.
     *
     * @param isbn the ISBN of the book to delete
     * @return {@code true} if the book was found and deleted; {@code false} otherwise
     */
    public boolean deleteBook(String isbn) {
        Book book = repo.searchBook(isbn);
        if (book != null) {
            repo.removeBook(book);
            return true;
        }
        return false;
    }

    public boolean deleteCD(String isbn) {
        CD cd = repo.searchCD(isbn);
        if (cd != null) {
            repo.removeCD(cd);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all books from the repository.
     *
     * @return a {@link List} of all {@link Book} objects
     */
    public List<Item> getAllItems() {
        return repo.getItems();
    }

    /**
     * Returns the total number of users in the system.
     *
     * @return the number of users
     */
    public int getUserCount() {
        return getUsers().size();
    }

    public List<User> getUsers() {
        List<Person> p = repo.getPersons();
        List<User> us = new ArrayList<>();
        for (Person p1 : p) {
            if (p1 instanceof User) {
                us.add((User) p1);
            }
        }
        return us;
    }

    /**
     * Returns the total number of books in the system.
     *
     * @return the number of books
     */
    public int getBookCount() {
        return repo.getBooks().size();
    }

    /**
     * Updates the details of a given book.
     *
     * @param locatedBook the {@link Book} object to update
     * @param newTitle    the new title for the book
     * @param newAuthor   the new author for the book
     * @param newIsbn     the new ISBN for the book
     * @return {@code "SUCCESS"} if the book was updated,
     * {@code "NO_CHANGES"} if the new data matches the existing data,
     * {@code "NOT_FOUND"} if the book does not exist
     */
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

    public String updateCD(CD locatedCD, String newTitle, String newArtist, String newIsbn) {
        if (locatedCD == null) {
            return "NOT_FOUND";
        }
        boolean sameData =
                locatedCD.getTitle()
                        .equals(newTitle) && locatedCD
                        .getArtist().equals(newArtist) && locatedCD.
                        getIsbn().equals(newIsbn);
        if (sameData) {
            return "NO_CHANGES";
        }

        locatedCD.setTitle(newTitle);
        locatedCD.setArtist(newArtist);
        locatedCD.setIsbn(newIsbn);
        return "SUCCESS";

    }

    /**
     * Searches for a book in the repository by its ISBN.
     *
     * @param isbn the ISBN to search for
     * @return the {@link Book} object if found; {@code null} if ISBN is null/empty or book is not found
     */
    public Book findBookByIsbn(String isbn) {
        if (isbn == null || isbn.isEmpty()) {
            return null;
        }
        return repo.searchBook(isbn);
    }

    public CD findCDByIsbn(String isbn) {
        if (isbn == null || isbn.isEmpty()) {
            return null;
        }
        return repo.searchCD(isbn);
    }



    public List<Item> getBorrowedItems() {
        return repo.getItems()
                .stream()
                .filter(Item::isBorrowed)
                .collect(Collectors.toList());
    }

    public String getNumberOfBorrowedItems() {
        return getBorrowedItems().size() + "";
    }

    public List<Loan> getLoans() {
        return repo.getLoans();
    }

    public User searchUser(User user) {
        List<Person> persons = repo.getPersons();
        for (Person person : persons) {
            if (person.getUserName().equals(user.getUserName())) {
                return user;
            }
        }
        return null;
    }

    public boolean deleteUser(User user) {
        if (user == null) {//
            return false;
        }else{
            List<Person> persons = repo.getPersons();
            User u = searchUser(user);
            if (u != null) {
                persons.remove(u);
                return true;
            }else {
                return false;
            }
        }
    }
}
