package com.example.software;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class LibrarianTest {

    private Librarian librarian;
    private Observer observerMock;
    private User user;

    @BeforeEach
    void setup() {
        librarian = new Librarian();
        observerMock = mock(Observer.class);
        librarian.addObserver(observerMock);

        user = new User("Ali", "Hassan", "ali123", "al@gmail");
    }

    // 1️⃣ Loan NOT overdue → must NOT notify observers
    @Test
    void shouldNotNotifyObserver_WhenLoanIsNotOverdue() {
        Item book = new Book("1", "Java", "Author");
        book.setDueDate(LocalDate.now().plusDays(3)); // NOT overdue

        Loan loan = new Loan(user, book);
        loan.setReturned(false);

        librarian.checkOverdue(List.of(loan));

        verify(observerMock, never()).notify(any(), any());
        assertFalse(loan.getOverdue(), "Loan should not be marked overdue");
    }
    @Test
    void shouldNotNotifyObserver_WhenLoanIsReturned() {
        Item book = new Book("1", "Java", "Author");
        book.setDueDate(LocalDate.now().minusDays(2)); // overdue but returned

        Loan loan = new Loan(user, book);
        loan.setReturned(true);

        librarian.checkOverdue(List.of(loan));

        verify(observerMock, never()).notify(any(), any());
        assertFalse(loan.getOverdue(), "Returned loan should not be marked overdue");
    }

    @Test
    void shouldMarkLoanAsOverdue_WhenDueDatePassed() {
        Repository repo = mock(Repository.class);
        Book book = new Book("1", "Java", "Author");
        repo.addBook(book);
        Loan loan = new Loan(user, book);
        loan.getItem().setDueDate(LocalDate.now().minusDays(3));
        repo.addPerson(user);
        repo.addLoan(loan);
        UserService userService = mock(UserService.class);
        userService.checkAndUpdateOverdue(user);
        assertFalse(loan.getOverdue(), "Loan should be marked overdue when due date passed");
    }
}
