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

        // Spy على UserService حتى نقدر نعمل stub لبعض الدوال
        userService = spy(new UserService(repoMock));

        // بشكل افتراضي: ما ننفّذ المنطق الحقيقي لهذول (إلا في بعض الاختبارات)
        doNothing().when(userService).updateUserStatus(any());
        doNothing().when(userService).applyFine(any());

        user = new User("Ali", "Hassan", "ali123", "ali@gmail.com");
    }

    // -------------------------------------------------------------
    // BORROW ITEM TESTS
    // -------------------------------------------------------------
    @Test
    void borrowItem_ShouldReturnTrue_WhenItemIsAvailable() {
        Book book = new Book("123", "Java", "John");
        book.setStatus(Status.Not_borrowed);

        boolean result = userService.borrowItem(user, book);

        assertTrue(result);
    }

    @Test
    void borrowItem_ShouldSaveLoan_WhenItemIsAvailable() {
        Book book = new Book("123", "Java", "John");
        book.setStatus(Status.Not_borrowed);

        ArgumentCaptor<Loan> captor = ArgumentCaptor.forClass(Loan.class);

        userService.borrowItem(user, book);

        verify(repoMock, times(1)).addLoan(captor.capture());
        Loan loan = captor.getValue();

        assertEquals(user, loan.getUser());
        assertEquals(book, loan.getItem());
    }

    @Test
    void borrowItem_ShouldReturnFalse_WhenItemIsAlreadyBorrowed() {
        Book book = new Book("123", "Java", "John");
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
    void getLibraryItems_ShouldReturnNewCopy_NotSameReference() {
        Item a = new Book("1", "A", "X");
        when(repoMock.getItems()).thenReturn(List.of(a));

        ObservableList<Item> list = userService.getLibraryItems();

        assertNotSame(repoMock.getItems(), list);
    }

    // -------------------------------------------------------------
    // checkAndUpdateOverdue()
    // -------------------------------------------------------------
    @Test
    void checkAndUpdateOverdue_ShouldNotMarkLoan_WhenNotOverdue() {
        Book book = new Book("1", "A", "X");
        Loan loan = new Loan(user, book);
        // نضبط الـ dueDate بعد إنشاء الـ Loan (لأن الconstructor قد يغيرها)
        book.setDueDate(LocalDate.now().plusDays(3));

        doReturn(new ArrayList<>(List.of(loan))).when(userService).getUserLoans(user);

        userService.checkAndUpdateOverdue(user);

        assertFalse(loan.getOverdue());
    }

    @Test
    void checkAndUpdateOverdue_ShouldMarkLoan_WhenOverdue() {
        Book book = new Book("1", "A", "X");
        Loan loan = new Loan(user, book);
        // نخلي التاريخ قديم حتى يكون overdue
        book.setDueDate(LocalDate.now().minusDays(1));

        doReturn(new ArrayList<>(List.of(loan))).when(userService).getUserLoans(user);
        doNothing().when(userService).applyFine(any()); // نتجنب تغيير الـ balance فعلياً

        userService.checkAndUpdateOverdue(user);

        assertTrue(loan.getOverdue());
    }

    @Test
    void checkAndUpdateOverdue_ShouldCallApplyFineAlways() {
        Book book = new Book("1", "A", "X");
        Loan loan = new Loan(user, book);
        book.setDueDate(LocalDate.now().plusDays(1));

        doReturn(new ArrayList<>(List.of(loan))).when(userService).getUserLoans(user);

        userService.checkAndUpdateOverdue(user);

        verify(userService, times(1)).applyFine(user);
    }

    @Test
    void checkAndUpdateOverdue_ShouldCallUpdateUserStatus_WhenOverdueExists() {
        Book book = new Book("1", "A", "X");
        Loan loan = new Loan(user, book);
        book.setDueDate(LocalDate.now().minusDays(1));

        doReturn(new ArrayList<>(List.of(loan))).when(userService).getUserLoans(user);
        doNothing().when(userService).applyFine(any());

        userService.checkAndUpdateOverdue(user);

        verify(userService, times(1)).updateUserStatus(user);
    }

    @Test
    void checkAndUpdateOverdue_ShouldNotCallUpdateUserStatus_WhenNoOverdue() {
        Book book = new Book("1", "A", "X");
        Loan loan = new Loan(user, book);
        book.setDueDate(LocalDate.now().plusDays(2));

        doReturn(new ArrayList<>(List.of(loan))).when(userService).getUserLoans(user);

        userService.checkAndUpdateOverdue(user);

        verify(userService, never()).updateUserStatus(user);
    }

    // -------------------------------------------------------------
    // overDueLoans()
    // -------------------------------------------------------------
    @Test
    void overDueLoans_ShouldReturnOnlyOverdueLoans() {
        Loan overdueLoan = mock(Loan.class);
        when(overdueLoan.getOverdue()).thenReturn(true);

        Loan normalLoan = mock(Loan.class);
        when(normalLoan.getOverdue()).thenReturn(false);

        doReturn(new ArrayList<>(List.of(overdueLoan, normalLoan)))
                .when(userService).getUserLoans(user);

        List<Loan> result = userService.overDueLoans(user);

        assertEquals(1, result.size());
        assertTrue(result.contains(overdueLoan));
    }

    // -------------------------------------------------------------
    // payLoan / payFine
    // -------------------------------------------------------------
    @Test
    void payLoan_ShouldReturnTrue_WhenRepoRemovesLoan() {
        when(repoMock.removeLoan("111")).thenReturn(true);

        assertTrue(userService.payLoan("111"));
        verify(repoMock).removeLoan("111");
    }

    @Test
    void payFine_ShouldReturnFalse_WhenRepoFailsToRemoveLoan() {
        when(repoMock.removeLoan("222")).thenReturn(false);

        assertFalse(userService.payFine("222"));
        verify(repoMock).removeLoan("222");
    }

    // -------------------------------------------------------------
    // updateUserStatus()
    // -------------------------------------------------------------
    @Test
    void updateUserStatus_ShouldSetInactive_WhenNoLoans() {
        // نرجّع التنفيذ الحقيقي لـ updateUserStatus في هذا التست
        doCallRealMethod().when(userService).updateUserStatus(any());

        doReturn(new ArrayList<>()).when(userService).getUserLoans(user);
        doReturn(new ArrayList<>()).when(userService).overDueLoans(user);

        userService.updateUserStatus(user);

        assertEquals(UserStatus.INACTIVE, user.getStatus());
    }

    @Test
    void updateUserStatus_ShouldSetActive_WhenLoansExistAndNoneOverdue() {
        doCallRealMethod().when(userService).updateUserStatus(any());

        Loan loan = mock(Loan.class);

        doReturn(new ArrayList<>(List.of(loan))).when(userService).getUserLoans(user);
        doReturn(new ArrayList<>()).when(userService).overDueLoans(user);

        userService.updateUserStatus(user);

        assertEquals(UserStatus.ACTIVE, user.getStatus());
    }

    @Test
    void updateUserStatus_ShouldSetBlocked_WhenOverdueExists() {
        doCallRealMethod().when(userService).updateUserStatus(any());

        Loan overdueLoan = mock(Loan.class);

        doReturn(new ArrayList<>(List.of(overdueLoan))).when(userService).overDueLoans(user);
        doReturn(new ArrayList<>(List.of(overdueLoan))).when(userService).getUserLoans(user);

        userService.updateUserStatus(user);

        assertEquals(UserStatus.BLOCKED, user.getStatus());
    }

    // -------------------------------------------------------------
    // WAITING LIST
    // -------------------------------------------------------------
    @Test
    void addUserToWaitingList_ShouldCallRepo() {
        Book book = new Book("1", "Book", "Author");

        userService.addUserToWaitingList(user, book);

        verify(repoMock).addToWaitingList(user, book);
    }

    @Test
    void removeUserFromWaitingList_ShouldCallRepo() {
        userService.removeUserFromWaitingList(user);

        verify(repoMock).removeFromWaitingList(user);
    }

    @Test
    void checkItemInWaitingList_ShouldRemoveUser_WhenItemMatches() {
        Book book = new Book("1", "A", "X");

        HashMap<User, Item> map = new HashMap<>();
        map.put(user, book);

        when(repoMock.getWaitingList()).thenReturn(map);

        userService.checkItemInWaitingList(book);

        assertFalse(map.containsKey(user));
    }

    // -------------------------------------------------------------
    // searchLoan()
    // -------------------------------------------------------------
    @Test
    void searchLoan_ShouldReturnTrue_WhenLoanBelongsToUser() {
        Loan loan = new Loan(user, new Book("1", "A", "X"));
        when(repoMock.searchLoan("1")).thenReturn(loan);

        assertTrue(userService.searchLoan("1", user));
    }

    @Test
    void searchLoan_ShouldReturnFalse_WhenLoanBelongsToDifferentUser() {
        User other = new User("B", "C", "123", "b@c.com");

        Loan loan = new Loan(other, new Book("1", "A", "X"));
        when(repoMock.searchLoan("1")).thenReturn(loan);

        assertFalse(userService.searchLoan("1", user));
    }
}
