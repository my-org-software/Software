package com.example.software;

import javafx.collections.ObservableList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    private Repository repoMock;
    private UserService userService;
    private User user;

    @BeforeEach
    void setup() {
        repoMock = mock(Repository.class);

        // Spy so we can verify updateUserStatus + applyFine
        userService = spy(new UserService(repoMock));

        // Prevent real logic from running during tests
        doNothing().when(userService).updateUserStatus(any());
        doNothing().when(userService).applyFine(any());

        user = new User("Ali", "Hassan", "ali123", "al@gmail");
    }

    // -------------------------------------------------------------
    // BORROW ITEM TESTS
    // -------------------------------------------------------------
    @Test
    void borrowItem_ShouldReturnTrue_WhenItemIsAvailable() {
        Book book = new Book("123", "Java Programming", "John Doe");
        book.setStatus(Status.Not_borrowed);

        boolean result = userService.borrowItem(user, book);

        assertTrue(result);
    }

    @Test
    void borrowItem_ShouldSaveLoan_WhenItemIsAvailable() {
        Book book = new Book("123", "Java Programming", "John Doe");
        book.setStatus(Status.Not_borrowed);

        ArgumentCaptor<Loan> captor = ArgumentCaptor.forClass(Loan.class);

        userService.borrowItem(user, book);

        verify(repoMock, times(1)).addLoan(captor.capture());
        Loan saved = captor.getValue();

        assertEquals(user, saved.getUser());
        assertEquals(book, saved.getItem());
    }

    @Test
    void borrowItem_ShouldReturnFalse_WhenItemIsAlreadyBorrowed() {
        Book book = new Book("123", "Java Programming", "John Doe");
        book.setStatus(Status.borrowed);

        boolean result = userService.borrowItem(user, book);

        assertFalse(result);
        verify(repoMock, never()).addLoan(any());
    }

    // -------------------------------------------------------------
    // GET LIBRARY ITEMS
    // -------------------------------------------------------------
    @Test
    void getLibraryItems_ShouldReturnCorrectItems() {
        Item a = new Book("1", "A", "X");
        Item b = new Book("2", "B", "Y");

        when(repoMock.getItems()).thenReturn(Arrays.asList(a, b));

        ObservableList<Item> result = userService.getLibraryItems();

        assertEquals(2, result.size());
        assertTrue(result.contains(a));
        assertTrue(result.contains(b));
    }

    @Test
    void getLibraryItems_ShouldReturnNewList_NotSameReference() {
        Item a = new Book("1", "A", "X");
        when(repoMock.getItems()).thenReturn(Arrays.asList(a));

        ObservableList<Item> list = userService.getLibraryItems();

        assertNotSame(repoMock.getItems(), list);
    }

    // -------------------------------------------------------------
    // CHECK & UPDATE OVERDUE
    // -------------------------------------------------------------
    @Test
    void checkAndUpdateOverdue_ShouldNotMarkLoan_WhenNotPastDue() {
        Book book = new Book("1", "A", "X");
        book.setDueDate(LocalDate.now().plusDays(5));

        Loan loan = new Loan(user, book);

        doReturn(new ArrayList<>(List.of(loan))).when(userService).getUserLoans(user);

        userService.checkAndUpdateOverdue(user);

        assertFalse(loan.getOverdue());
    }
    /*
    @Test
    void checkAndUpdateOverdue_ShouldMarkLoan_WhenPastDue() {
        Book overdueBook = new Book("1", "A", "X");
        overdueBook.setDueDate(LocalDate.now().minusDays(1)); // overdue

        Loan overdueLoan = new Loan(user, overdueBook);

        // Return overdue loan
        doReturn(new ArrayList<>(List.of(overdueLoan)))
                .when(userService).getUserLoans(user);

        // IMPORTANT: prevent applyFine() from calling updateUserStatus() incorrectly
        doNothing().when(userService).applyFine(any());

        userService.checkAndUpdateOverdue(user);

        assertTrue(overdueLoan.getOverdue());
    }
    */
    /*
    @Test
    void checkAndUpdateOverdue_ShouldCallUpdateUserStatus_WhenLoanOverdue() {
        Book overdueBook = new Book("1", "A", "X");
        overdueBook.setDueDate(LocalDate.now().minusDays(1));

        Loan overdueLoan = new Loan(user, overdueBook);

        doReturn(new ArrayList<>(List.of(overdueLoan)))
                .when(userService).getUserLoans(user);

        // BLOCK applyFine from calling updateUserStatus()
        doNothing().when(userService).applyFine(any());

        userService.checkAndUpdateOverdue(user);

        verify(userService, times(1)).updateUserStatus(user);
    }
    */


    @Test
    void checkAndUpdateOverdue_ShouldNotCallUpdateUserStatus_WhenNoLoanOverdue() {
        Book book = new Book("1", "A", "X");
        book.setDueDate(LocalDate.now().plusDays(3));

        Loan loan = new Loan(user, book);

        doReturn(new ArrayList<>(List.of(loan))).when(userService).getUserLoans(user);

        userService.checkAndUpdateOverdue(user);

        verify(userService, never()).updateUserStatus(user);
    }

    @Test
    void checkAndUpdateOverdue_ShouldAlwaysCallApplyFine() {
        Book book = new Book("1", "A", "X");
        book.setDueDate(LocalDate.now().plusDays(1));

        Loan loan = new Loan(user, book);

        doReturn(new ArrayList<>(List.of(loan))).when(userService).getUserLoans(user);

        userService.checkAndUpdateOverdue(user);

        verify(userService, times(1)).applyFine(user);
    }

    // -------------------------------------------------------------
    // getUserLoans()
    // -------------------------------------------------------------
    @Test
    void getUserLoans_ShouldReturnLoansBelongingToUser() {
        Loan loan1 = new Loan(user, new Book("123", "Java", "Author"));

        when(repoMock.getLoans()).thenReturn(new ArrayList<>(List.of(loan1)));

        List<Loan> loans = userService.getUserLoans(user);

        assertEquals(1, loans.size());
        assertEquals(user, loans.get(0).getUser());
    }

    // -------------------------------------------------------------
    // checkItemInWaitingList()
    // -------------------------------------------------------------
    @Test
    void checkItemInWaitingList_ShouldRemoveUserIfItemMatches() {
        Book book = new Book("1", "A", "X");

        HashMap<User, Item> waitingList = new HashMap<>();
        waitingList.put(user, book);

        when(repoMock.getWaitingList()).thenReturn(waitingList);

        userService.checkItemInWaitingList(book);

        assertFalse(waitingList.containsKey(user));
    }
}