package com.example.software;
import java.util.ArrayList;
import java.util.List;

public class Repository {
    private static Repository instance; // 🔸 Singleton
    private List<User> users = new ArrayList<>();
    private List<Book> books = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();
    private List<Loan>loansOverDue = new ArrayList<>();
    public void addLoanOverdue(Loan loan) {
        loansOverDue.add(loan);
    }
    public List<Loan> getLoansOverDue() {
        return loansOverDue;
    }
    private List<Person> persons = new ArrayList<>();
    Librarian librarian;
    private Repository() {
        librarian = new Librarian();
    }

    public static Repository getInstance() {
        if (instance == null) {
            instance = new Repository();
        }
        return instance;
    }

    // ---------------- Users ----------------
    public void addUser(User user) { users.add(user); }
    public List<User> getUsers() { return users; }

    public Person checkPerson(String userName,String password) {
        for (Person person : persons) {
            if(person.getUserName().equals(userName)){
                if(person.getPassword().equals(password)){
                    return person;
                }
            }
        }
        return null;
    }
    // ---------------- Books ----------------
    public void addBook(Book book) { books.add(book); }
    public List<Book> getBooks() { return books; }

    public Book searchBook(String isbn) {
        for (Book book : books) {
            if(book.getIsbn().equals(isbn)){
                return book;
            }
        }
        return null;
    }
    //----------loans-----------
    public void addLoan(Loan loan) { loans.add(loan); }

    public List<Loan> getLoans() { return loans; }
    //--------------persons-----------
    public List<Person> getPersons() { return persons; }
    public void  addPerson(Person person) { persons.add(person); }
}
