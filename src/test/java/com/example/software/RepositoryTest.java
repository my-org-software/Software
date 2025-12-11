package com.example.software;

import org.junit.jupiter.api.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class RepositoryTest {

    private Repository repo;

    @BeforeEach
    void setup() {
        repo = new Repository();
    }

    // ----------------------------------------------------
    // USERS / PERSONS
    // ----------------------------------------------------

    @Test
    void addUser_ShouldAddSuccessfully() {
        User u = new User("Ali Hassan", "ali", "123", "mail@gmail.com");
        repo.addUser(u);

        assertEquals(1, repo.getUsers().size());
        assertEquals("ali", repo.getUsers().get(0).getUserName());
    }

    @Test
    void addPerson_ShouldNotAddDuplicateUserName() {
        User u1 = new User("Ali Hassan", "ali", "123", "a@gmail.com");
        User u2 = new User("Omar Test", "ali", "999", "b@gmail.com"); // duplicate username

        repo.addPerson(u1);
        repo.addPerson(u2);

        assertEquals(1, repo.getPersons().size());
    }

    @Test
    void checkPerson_ShouldReturnPerson_WhenCredentialsMatch() {
        User u = new User("Ali Hassan", "ali", "123", "a@gmail.com");
        repo.addPerson(u);

        Person found = repo.checkPerson("ali", "123");

        assertNotNull(found);
        assertEquals("ali", found.getUserName());
    }

    @Test
    void checkPerson_ShouldReturnNull_WhenNotFound() {
        assertNull(repo.checkPerson("unknown", "pw"));
    }

    // ----------------------------------------------------
    // ITEMS (BOOK & CD)
    // ----------------------------------------------------

    @Test
    void addBook_ShouldAddSuccessfully() {
        Book b = new Book("Java", "John", "1");
        repo.addBook(b);

        assertEquals(1, repo.getBooks().size());
        assertEquals("1", repo.getBooks().get(0).getIsbn());
    }

    @Test
    void addCD_ShouldAddSuccessfully() {

        CD cd = new CD("Album", "Artist", "2");

        repo.addCD(cd);

        assertEquals(1, repo.getCDs().size());
        assertEquals("2", repo.getCDs().get(0).getIsbn());
    }

    @Test
    void searchBook_ShouldReturnCorrectBook() {
        Book b = new Book("Java", "John", "1");

        repo.addBook(b);

        Book result = repo.searchBook("1");

        assertNotNull(result);
        assertEquals("Java", result.getTitle());
    }

    @Test
    void searchBook_ShouldReturnNull_WhenNotFound() {
        assertNull(repo.searchBook("900"));
    }

    @Test
    void searchCD_ShouldReturnCorrectCD() {

        CD cd = new CD("Pop", "ArtistX", "10");

        repo.addCD(cd);

        CD result = repo.searchCD("10");

        assertNotNull(result);
        assertEquals("Pop", result.getTitle());
    }

    @Test
    void searchCD_ShouldReturnNull_WhenNotFound() {
        assertNull(repo.searchCD("999"));
    }

    @Test
    void removeBook_ShouldRemoveSuccessfully() {
        Book b = new Book("22", "Data", "Mike");
        repo.addBook(b);

        boolean result = repo.removeBook(b);

        assertTrue(result);
        assertFalse(repo.getItems().stream().anyMatch(i -> i.getIsbn().equals("22")));
    }

    @Test
    void removeCD_ShouldRemoveSuccessfully() {
        CD cd = new CD("33", "Hits", "DJ");
        repo.addCD(cd);

        boolean result = repo.removeCD(cd);

        assertTrue(result);
        assertFalse(repo.getItems().stream().anyMatch(i -> i.getIsbn().equals("33")));
    }

    // ----------------------------------------------------
    // LOANS
    // ----------------------------------------------------

    @Test
    void addLoan_ShouldAddSuccessfully() {
        User u = new User("Ali", "ali", "123", "m@gmail.com");
        Book b = new Book("Java", "John", "1");

        Loan loan = new Loan(u, b);
        repo.addLoan(loan);

        assertEquals(1, repo.getLoans().size());
        assertEquals("1", repo.getLoans().get(0).getItem().getIsbn());
    }

    @Test
    void searchLoan_ShouldReturnCorrectLoan() {
        User u = new User("Ali", "ali", "123", "m@gmail.com");
        Book b = new Book("Java", "John", "1");

        Loan loan = new Loan(u, b);
        repo.addLoan(loan);

        Loan result = repo.searchLoan("1");

        assertNotNull(result);
        assertEquals("1", result.getItem().getIsbn());
    }

    @Test
    void searchLoan_ShouldReturnNull_WhenNotFound() {
        assertNull(repo.searchLoan("none"));
    }

    @Test
    void removeLoan_ShouldRemoveAndSetStatusNotBorrowed() {
        User u = new User("Ali", "ali", "123", "m@gmail.com");
        Book b = new Book("Java", "John", "1");
        b.setStatus(Status.borrowed);

        Loan loan = new Loan(u, b);
        repo.addLoan(loan);

        boolean result = repo.removeLoan("1");

        assertTrue(result);
        assertEquals(Status.Not_borrowed, b.getStatus());
        assertEquals(0, repo.getLoans().size());
    }

    @Test
    void removeLoan_ShouldReturnFalse_WhenLoanDoesNotExist() {
        assertFalse(repo.removeLoan("wrong"));
    }

    @Test
    void addLoanOverdue_ShouldStoreLoan() {
        User u = new User("Ali", "ali", "123", "m@gmail.com");
        Book b = new Book("1", "Java", "John");

        Loan loan = new Loan(u, b);
        repo.addLoanOverdue(loan);

        assertEquals(1, repo.getLoansOverDue().size());
    }

    // ----------------------------------------------------
    // WAITING LIST
    // ----------------------------------------------------

    @Test
    void addToWaitingList_ShouldStoreCorrectItem() {
        User u = new User("Ali", "ali", "123", "mail@mail.com");
        Book b = new Book("AI", "Tom", "20");

        repo.addToWaitingList(u, b);

        assertEquals(1, repo.getWaitingList().size());
        assertEquals("20", repo.getWaitingList().get(u).getIsbn());
    }

    @Test
    void removeFromWaitingList_ShouldRemoveSuccessfully() {
        User u = new User("Ali", "ali", "123", "mail@mail.com");
        Book b = new Book("20", "AI", "Tom");

        repo.addToWaitingList(u, b);
        repo.removeFromWaitingList(u);

        assertEquals(0, repo.getWaitingList().size());
    }

    @Test
    void printWaitingList_ShouldPrintName() {
        User u = new User("Ali", "ali", "123", "mail@mail.com");
        Book b = new Book("20", "AI", "Tom");

        repo.addToWaitingList(u, b);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        repo.printWaitingList();

        assertTrue(out.toString().contains(u.getFullName()));
    }

    // ----------------------------------------------------
    // GET ALL ITEMS
    // ----------------------------------------------------

    @Test
    void getItems_ShouldReturnAllAddedItems() {
        Book b = new Book("1", "Java", "John");
        CD cd = new CD("2", "Album", "Artist");

        repo.addBook(b);
        repo.addCD(cd);

        assertEquals(2, repo.getItems().size());
    }
}
