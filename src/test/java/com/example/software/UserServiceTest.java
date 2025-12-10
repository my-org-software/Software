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
    private Book book;

    @BeforeEach
    public void setup() {
        repoMock = mock(Repository.class);

        userService = new UserService(repoMock);

        user = new User("Ali", "Hassan", "ali123", "al@gmail");
        book = new Book("123", "Java Programming", "John Doe");
    }

    @Test
    public void testBorrowItem_Success() {
        book.setStatus(Status.Not_borrowed);
        boolean result = userService.borrowItem(user, book);
        assertTrue(result);
        verify(repoMock, times(1)).addLoan(any(Loan.class));
    }

    @Test
    public void testGetUserLoans() {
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
        HashMap<User, Item> waitingList = new HashMap<>();
        waitingList.put(user, book);

        when(repoMock.getWaitingList()).thenReturn(waitingList);

        userService.checkItemInWaitingList(book);

        assertFalse(waitingList.containsKey(user));
    }
}
