package com.example.software;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Repository {

    private final HashMap<User, Item> waitingList = new HashMap<>();
    private final List<User> users = new ArrayList<>();
    private final List<Item> items = new ArrayList<>();
    private final List<Loan> loans = new ArrayList<>();
    private final List<Loan> loansOverDue = new ArrayList<>();
    private final List<Person> persons = new ArrayList<>();
    private Librarian librarian;

    // ------------------ Constructor ------------------
    public Repository() {
        librarian = new Librarian();
    }

    // ------------------ Users ------------------
    public void addUser(User user) {
        users.add(user);
    }

    public List<User> getUsers() {
        return users;
    }

    public Person checkPerson(String userName, String password) {
        for (Person person : persons) {
            if (person.getUserName().equals(userName) && person.getPassword().equals(password)) {
                return person;
            }
        }
        return null;
    }

    // ------------------ Books/CDs ------------------
    public void addBook(Book book) {
        items.add(book);
    }

    public void addCD(CD cd) {
        items.add(cd);
    }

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

    public Book searchBook(String isbn) {
        return getBooks().stream()
                .filter(book -> book.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    public CD searchCD(String isbn) {
        return getCDs().stream()
                .filter(cd -> cd.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    // ------------------ Loans ------------------
    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public Loan searchLoan(String isbn) {
        for (Loan loan : loans) {
            if (Objects.equals(loan.getItem().getIsbn(), isbn)) {
                return loan;
            }
        }
        return null;
    }

    public boolean removeLoan(String isbn) {
        Loan loan = searchLoan(isbn);
        if (loan != null) {
            loan.getItem().setStatus(Status.Not_borrowed);
            loans.remove(loan);
            return true;
        }
        return false;
    }

    public void addLoanOverdue(Loan loan) {
        loansOverDue.add(loan);
    }

    public List<Loan> getLoansOverDue() {
        return loansOverDue;
    }

    // ------------------ Persons ------------------
    public void addPerson(Person person) {
        boolean exists = persons.stream()
                .anyMatch(p -> p.getUserName().equals(person.getUserName()));
        if (!exists) {
            persons.add(person);
        }
    }

    public List<Person> getPersons() {
        return persons;
    }

    // ------------------ Waiting List ------------------
    public void addToWaitingList(User user, Item item) {
        waitingList.put(user, item);
    }

    public void removeFromWaitingList(User user) {
        waitingList.remove(user);
    }

    public HashMap<User, Item> getWaitingList() {
        return waitingList;
    }

    public void printWaitingList() {
        for (User user : waitingList.keySet()) {
            System.out.println(user.getFullName());
        }
    }
}
