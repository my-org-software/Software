package com.example.software;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.*;

public class LibrarianTest {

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

    // ---------------------------------------------------------------
    // 1️⃣ Loan NOT overdue → must NOT notify observers
    // ---------------------------------------------------------------
    @Test
    void checkOverdue_ShouldNotNotifyObserver_WhenLoanIsNotOverdue() {
        Item book = new Book("1", "Java", "Author");
        book.setDueDate(LocalDate.now().plusDays(3)); // NOT overdue

        Loan loan = new Loan(user, book);
        loan.setReturned(false);

        librarian.checkOverdue(List.of(loan));

        verify(observerMock, never()).notify(any(), any());
    }

    // ---------------------------------------------------------------
    // 2️⃣ Loan overdue → MUST notify observers
    // ---------------------------------------------------------------
    @Test
    void checkOverdue_ShouldNotifyObserver_WhenLoanIsOverdue() {
        Item book = new Book("1", "Java", "Author");
        book.setDueDate(LocalDate.now().minusDays(1)); // overdue

        Loan loan = new Loan(user, book);
        loan.setReturned(false);

        librarian.checkOverdue(List.of(loan));

        verify(observerMock, times(1))
                .notify(eq(user), contains("overdue"));
    }

    // ---------------------------------------------------------------
    // 3️⃣ Loan returned → must NOT notify observers
    // ---------------------------------------------------------------
    @Test
    void checkOverdue_ShouldNotNotifyObserver_WhenLoanIsReturned() {
        Item book = new Book("1", "Java", "Author");
        book.setDueDate(LocalDate.now().minusDays(2)); // overdue but returned

        Loan loan = new Loan(user, book);
        loan.setReturned(true);

        librarian.checkOverdue(List.of(loan));

        verify(observerMock, never()).notify(any(), any());
    }

    // ---------------------------------------------------------------
    // 4️⃣ Overdue loans must be marked overdue = true
    // ---------------------------------------------------------------
    @Test
    void checkOverdue_ShouldMarkLoanAsOverdue_WhenDueDatePassed() {
        Item book = new Book("1", "Java", "Author");
        book.setDueDate(LocalDate.now().minusDays(1)); // overdue

        Loan loan = new Loan(user, book);
        loan.setReturned(false);

        librarian.checkOverdue(List.of(loan));

        assert(loan.getOverdue());
    }

    // ---------------------------------------------------------------
    // 5️⃣ Only overdue loans should trigger notifications
    // ---------------------------------------------------------------
    @Test
    void checkOverdue_ShouldNotifyOnlyForOverdueLoans() {
        Item overdueBook = new Book("1", "A", "AuthA");
        overdueBook.setDueDate(LocalDate.now().minusDays(5));

        Item okBook = new Book("2", "B", "AuthB");
        okBook.setDueDate(LocalDate.now().plusDays(4));

        Loan overdueLoan = new Loan(user, overdueBook);
        overdueLoan.setReturned(false);

        Loan goodLoan = new Loan(user, okBook);
        goodLoan.setReturned(false);

        librarian.checkOverdue(List.of(overdueLoan, goodLoan));

        verify(observerMock, times(1)).notify(eq(user), contains("overdue"));
    }
}