package com.example.software;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class RepositoryTest {

    private Repository repo;
    private User user;
    private Book book;
    private CD cd;

    @BeforeEach
    void setUp() {
        repo = new Repository();

        // إعداد بيانات مستخدم
        user = new User("John", "Doe","123","jo@gmail.com");

        // إعداد بيانات Items
        book = new Book("123", "Test Book", "Author");
        cd = new CD("456", "Test CD", "Artist");

        // إضافة Items وUser
        repo.addUser(user);
        repo.addBook(book);
        repo.addCD(cd);
    }

    // ------------------ Users ------------------
    @Test
    void addUser_ShouldAddUserToRepo() {
        List<User> users = repo.getUsers();
        assertTrue(users.contains(user), "Repository should contain added user");
    }

    // ------------------ Items ------------------
    @Test
    void addBook_ShouldAddBookToRepo() {
        List<Book> books = repo.getBooks();
        assertTrue(books.contains(book), "Repository should contain added book");
    }

    @Test
    void addCD_ShouldAddCDToRepo() {
        List<CD> cds = repo.getCDs();
        assertTrue(cds.contains(cd), "Repository should contain added CD");
    }

    @Test
    void removeBook_ShouldRemoveBookFromRepo() {
        boolean removed = repo.removeBook(book);
        assertTrue(removed, "Book should be removed successfully");
        assertFalse(repo.getBooks().contains(book), "Repository should not contain removed book");
    }

    @Test
    void removeCD_ShouldRemoveCDFromRepo() {
        boolean removed = repo.removeCD(cd);
        assertTrue(removed, "CD should be removed successfully");
        assertFalse(repo.getCDs().contains(cd), "Repository should not contain removed CD");
    }

    @Test
    void searchBook_ShouldReturnBookIfExists() {
        Book found = repo.searchBook(book.getIsbn());
        assertEquals(book, found, "Should find the correct book by ISBN");
    }

    @Test
    void searchCD_ShouldReturnCDIfExists() {
        CD found = repo.searchCD(cd.getIsbn());
        assertEquals(cd, found, "Should find the correct CD by ISBN");
    }

    // ------------------ Loans ------------------
    @Test
    void addLoan_ShouldAddLoanToRepo() {
        Loan loan = new Loan(user, book);
        repo.addLoan(loan);
        assertTrue(repo.getLoans().contains(loan), "Loan should be added to repo");
    }

    @Test
    void removeLoan_ShouldRemoveLoanFromRepo() {
        Loan loan = new Loan(user, book);
        repo.addLoan(loan);
        boolean removed = repo.removeLoan(book.getIsbn());
        assertTrue(removed, "Loan should be removed successfully");
        assertFalse(repo.getLoans().contains(loan), "Repository should not contain removed loan");
        assertEquals(Status.NOT_BORROWED, book.getStatus(), "Book status should be Not_borrowed after removal");
    }

    @Test
    void searchLoan_ShouldReturnLoanIfExists() {
        Loan loan = new Loan(user, book);
        repo.addLoan(loan);
        Loan found = repo.searchLoan(book.getIsbn());
        assertEquals(loan, found, "Should find the correct loan by ISBN");
    }

    // ------------------ Waiting List ------------------
    @Test
    void addToWaitingList_ShouldAddUserToWaitingList() {
        repo.addToWaitingList(user, book);
        Map<User, Item> waitingList = repo.getWaitingList();
        assertTrue(waitingList.containsKey(user), "Waiting list should contain the user");
        assertEquals(book, waitingList.get(user), "Waiting list should map to the correct item");
    }

    @Test
    void removeFromWaitingList_ShouldRemoveUserFromWaitingList() {
        repo.addToWaitingList(user, book);
        repo.removeFromWaitingList(user);
        assertFalse(repo.getWaitingList().containsKey(user), "Waiting list should not contain removed user");
    }

}
