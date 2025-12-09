package com.example.software;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    private Repository mockRepo;
    private UserService userService;
    private User user;
    private Book book;
    private CD cd;

    @BeforeEach
    void setUp() {
        // إنشاء Mock Repository
        mockRepo = mock(Repository.class);

        // إنشاء UserService مع Mock Repository
        userService = new UserService(mockRepo);

        // إنشاء مستخدم وعناصر للاختبار
        user = new User("John", "Doe", "123", "do@gmail");
        book = new Book("12345", "Java Basics", "Author A");
        book.setStatus(Status.Not_borrowed);

        cd = new CD("54321", "Top Hits", "Artist A");
        cd.setStatus(Status.Not_borrowed);
    }


    @Test
    void borrowItem_ItemNotBorrowed_ShouldReturnTrueAndAddLoan() {
        boolean result = userService.borrowItem(user, book);
        assertTrue(result);
        verify(mockRepo, times(1)).addLoan(any(Loan.class));
    }

    @Test
    void borrowItem_ItemAlreadyBorrowed_ShouldReturnFalse() {
        book.setStatus(Status.borrowed);
        boolean result = userService.borrowItem(user, book);
        assertFalse(result);
        verify(mockRepo, never()).addLoan(any());
    }

    @Test
    void getUserLoans_ShouldReturnOnlyUserLoans() {
        Loan loan1 = new Loan(user, book);
        Loan loan2 = new Loan(new User("John", "Doe", "123", "do@gmail"), cd);

        List<Loan> allLoans = new ArrayList<>();
        allLoans.add(loan1);
        allLoans.add(loan2);

        when(mockRepo.getLoans()).thenReturn(allLoans);

        List<Loan> userLoans = userService.getUserLoans(user);
        assertEquals(1, userLoans.size());
        assertEquals(user, userLoans.get(0).getUser());
    }

    @Test
    void overDueLoans_ShouldReturnOnlyOverdueLoans() {
        Loan overdueLoan = new Loan(user, book);
        overdueLoan.setOverdue(true);
        Loan normalLoan = new Loan(user, cd);
        normalLoan.setOverdue(false);

        List<Loan> allLoans = new ArrayList<>();
        allLoans.add(overdueLoan);
        allLoans.add(normalLoan);

        when(mockRepo.getLoans()).thenReturn(allLoans);

        List<Loan> overdueList = userService.overDueLoans(user);
        assertEquals(1, overdueList.size());
        assertTrue(overdueList.contains(overdueLoan));
    }

/*    @Test
    void checkAndUpdateOverdue_ShouldMarkLoanOverdueAndApplyFine() {
        // إعداد الكتاب مع تاريخ استحقاق في الماضي
        Book book = new Book("123", "Test Book", "Author");
        book.setDueDate(LocalDate.now().minusDays(1));

        // إعداد المستخدم والقرض
        User user = new User("John", "Doe","123", "do@gmail");
        Loan loan = new Loan(user, book);

        // Mock Repository
        Repository mockRepo = mock(Repository.class);
        when(mockRepo.getLoans()).thenReturn(List.of(loan));

        // إنشاء الخدمة باستخدام Mock
        UserService userService = new UserService(mockRepo);

        // تنفيذ الدالة
        userService.checkAndUpdateOverdue(user);

        // التحقق
        assertTrue(loan.getOverdue(), "Loan should be marked as overdue");
        assertTrue(user.getBalance() >= 0, "User balance should be >= 0 after applying fine");
    }*/


    @Test
    void addUserToWaitingList_ShouldCallRepoAdd() {
        userService.addUserToWaitingList(user, book);
        verify(mockRepo, times(1)).addToWaitingList(user, book);
    }

    @Test
    void removeUserFromWaitingList_ShouldCallRepoRemove() {
        userService.removeUserFromWaitingList(user);
        verify(mockRepo, times(1)).removeFromWaitingList(user);
    }

    @Test
    void checkItemInWaitingList_ShouldNotifyUserAndRemove() {
        HashMap<User, Item> waitingList = new HashMap<>();
        waitingList.put(user, book);

        when(mockRepo.getWaitingList()).thenReturn(waitingList);

        userService.checkItemInWaitingList(book);

        assertFalse(waitingList.containsKey(user));
    }

}