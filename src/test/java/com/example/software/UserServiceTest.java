package com.example.software;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {
    private Repository repoMock;
    private UserService userService;
    private User user;
    private Book book;//

    @BeforeEach
    public void setup() {
        // إنشاء mock للRepository
        repoMock = mock(Repository.class);

        // إنشاء UserService مع mock
        userService = new UserService(repoMock);

        user = new User("Ali", "Hassan", "ali123", "al@gmail");
        book = new Book("123", "Java Programming", "John Doe");
    }

    @Test
    public void testBorrowItem_Success() {
        // إعداد الحالة: الكتاب غير مستعار
        book.setStatus(Status.Not_borrowed);

        boolean result = userService.borrowItem(user, book);

        assertTrue(result);

        // التأكد من أن repo.addLoan تم استدعاؤه مرة واحدة
        verify(repoMock, times(1)).addLoan(any(Loan.class));
    }

    @Test
    public void testGetUserLoans() {
        // إعداد قائمة Loans في repo mock
        Loan loan1 = new Loan(user, book);
        List<Loan> loans = new ArrayList<>();
        loans.add(loan1);

        when(repoMock.getLoans()).thenReturn(loans);

        List<Loan> userLoans = userService.getUserLoans(user);

        assertEquals(1, userLoans.size());
        assertEquals(user, userLoans.get(0).getUser());
    }

    @Test
    public void testCheckItemInWaitingList() {
        // إعداد waiting list
        HashMap<User, Item> waitingList = new HashMap<>();
        waitingList.put(user, book);

        when(repoMock.getWaitingList()).thenReturn(waitingList);

        userService.checkItemInWaitingList(book);

        // التأكد من أن المستخدم أزيل من waiting list
        assertFalse(waitingList.containsKey(user));
    }
}
