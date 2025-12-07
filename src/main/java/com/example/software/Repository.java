package com.example.software;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Singleton class representing the repository of the library system.
 * <p>
 * Stores all data related to users, books, loans, overdue loans, and persons.
 * Provides methods for adding, retrieving, and searching entities in the system.
 * </p>
 */
public class Repository {
    private final HashMap<User,Item> waitingList =new HashMap<>();

    public HashMap<User,Item> getWaitingList() {
        return waitingList;
    }

    public void addToWaitingList(User user, Item item) {
        waitingList.put(user, item);
    }

    public void printWaitingList(User user) {
        for(User user1:waitingList.keySet()) {
            System.out.println(user1.getFullName());
        }
    }
    public void removeFromWaitingList(User user) {
        waitingList.remove(user);
    }

    /**
     * Singleton instance of the repository.
     */
    private static Repository instance;
    private FineStrategy fineStrategy;
    /**
     * List of registered users.
     */
    private List<User> users = new ArrayList<>();

    private List<Item> items = new ArrayList<>();
    /**
     * List of all loans in the system.
     */
    private List<Loan> loans = new ArrayList<>();

    /**
     * List of loans that are overdue.
     */
    private List<Loan> loansOverDue = new ArrayList<>();

    /**
     * Adds a loan to the overdue loans list.
     *
     * @param loan the {@link Loan} to mark as overdue
     */
    public void addLoanOverdue(Loan loan) {
        loansOverDue.add(loan);
    }

    /**
     * Returns the list of all overdue loans.
     *
     * @return list of overdue loans
     */
    public List<Loan> getLoansOverDue() {
        return loansOverDue;
    }

    /**
     * List of all persons (users and admins) in the system.
     */

    private List<Person> persons = new ArrayList<>();

    /**
     * The librarian object responsible for checking overdue items and notifications.
     */
    Librarian librarian;//

    /**
     * Private constructor to enforce Singleton pattern.
     */
    private Repository() {
        librarian = new Librarian();
    }

    /**
     * Returns the singleton instance of the repository.
     *
     * @return the repository instance
     */
    public static Repository getInstance() {
        if (instance == null) {
            instance = new Repository();
        }
        return instance;
    }

    // ---------------- Users ----------------

    /**
     * Adds a new user to the repository.
     *
     * @param user the {@link User} to add
     */
    public void addUser(User user) {
        users.add(user);
    }

    /**
     * Returns the list of all users.
     *
     * @return list of users
     */


    /**
     * Checks if a person exists with the given username and password.
     *
     * @param userName the username
     * @param password the password
     * @return the {@link Person} if credentials match, {@code null} otherwise
     */
    public Person checkPerson(String userName, String password) {
        for (Person person : persons) {
            if (person.getUserName().equals(userName)) {
                if (person.getPassword().equals(password)) {
                    return person;
                }
            }
        }
        return null;
    }
    // ---------------- Books ----------------

    /**
     * Adds a new book to the repository.
     *
     * @param book the {@link Book} to add
     */
    public void addBook(Book book) {
        items.add(book);
    }

    public void addCD(CD cd) {
        items.add(cd);
    }

    /**
     * Returns the list of all books.
     *
     * @return list of books
     */
    public List<Book> getBooks() {
        return items.stream()
                .filter(item -> item instanceof Book)
                .map(item -> (Book) item)
                .collect(Collectors.toList());
    }

    public List<CD> getCDs() {
        return items.stream()
                .filter(item -> item instanceof CD)
                .map(item -> (CD) item)
                .collect(Collectors.toList());
    }

    public List<Item> getItems() {
        return items;
    }


    public boolean removeBook(Book book) {
        return items.remove(book);
    }

    public boolean removeCD(CD cd) {
        return items.remove(cd);
    }

    /**
     * Searches for a book by its ISBN.
     *
     * @param isbn the ISBN of the book
     * @return the {@link Book} if found, {@code null} otherwise
     */
    public Book searchBook(String isbn) {
        List<Book> b = getBooks();
        for (Book book : b) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    public CD searchCD(String isbn) {
        List<CD> c = getCDs();
        for (CD cd : c) {
            if (cd.getIsbn().equals(isbn)) {
                return cd;
            }
        }
        return null;
    }
    //----------loans-----------

    /**
     * Adds a new loan to the repository.
     *
     * @param loan the {@link Loan} to add
     */
    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    /**
     * Returns the list of all loans.
     *
     * @return list of loans
     */
    public List<Loan> getLoans() {
        return loans;
    }

    public Loan searchLoan(String isbn) {
        for (Loan loan2 : loans) {
            if (Objects.equals(loan2.getItem().getIsbn(), isbn)) {
                return loan2;
            }
        }
        return null;
    }


    public boolean removeLoan(String isbn) {
        if (!isbn.isEmpty()) {
            Loan l = searchLoan(isbn);
            if (l != null) {
                System.out.println("*********************************************");
                l.getItem().setStatus(Status.Not_borrowed);
                loans.remove(l);
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    // ---------------- Persons ----------------

    /**
     * Returns the list of all persons in the system.
     *
     * @return list of persons
     */
    public List<Person> getPersons() {
        return persons;
    }

    /**
     * Adds a new person to the system.
     *
     * @param person the {@link Person} to add
     */
    public void addPerson(Person person) {
        boolean exists = persons.stream()
                .anyMatch(x -> x.getUserName().equals(person.getUserName()));
        if (!exists) persons.add(person);
    }

}
