package com.example.software;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

public class LoanTest {

    @Test
    public void testLoanInitialization() {
        User mockUser = mock(User.class);
        Item mockItem = mock(Item.class);

        when(mockItem.getDueDate()).thenReturn(LocalDate.now().plusDays(10));

        Loan loan = new Loan(mockUser, mockItem);

        assertFalse(loan.isReturned());
        assertFalse(loan.getOverdue());

        verify(mockItem, times(1)).borrow();
        verify(mockUser, times(1)).setStatus(UserStatus.ACTIVE);
    }

    @Test
    public void testIsLateTrue() {
        User mockUser = mock(User.class);
        Item mockItem = mock(Item.class);

        when(mockItem.getDueDate()).thenReturn(LocalDate.now().minusDays(1));

        Loan loan = new Loan(mockUser, mockItem);

        assertTrue(loan.isLate());
    }

    @Test
    public void testIsLateFalse() {
        User mockUser = mock(User.class);
        Item mockItem = mock(Item.class);

        when(mockItem.getDueDate()).thenReturn(LocalDate.now().plusDays(5));

        Loan loan = new Loan(mockUser, mockItem);

        assertFalse(loan.isLate());
    }

    @Test
    public void testGetFineForBook() {
        User mockUser = mock(User.class);
        Book mockBook = mock(Book.class);

        Loan loan = new Loan(mockUser, mockBook);
        loan.setOverdue(true);

        when(mockBook.getDueDate()).thenReturn(LocalDate.now().minusDays(1));
        when(mockBook.getCategory()).thenReturn(Category.Book);

        String fine = loan.getFine();
        assertNotNull(fine);
        assertTrue(Double.parseDouble(fine) >= 0.0);
    }

    @Test
    public void testGetFineForCD() {
        User mockUser = mock(User.class);
        CD mockCD = mock(CD.class);

        Loan loan = new Loan(mockUser, mockCD);
        loan.setOverdue(true);

        when(mockCD.getDueDate()).thenReturn(LocalDate.now().minusDays(1));
        when(mockCD.getCategory()).thenReturn(Category.CD);

        String fine = loan.getFine();
        assertNotNull(fine);
        assertTrue(Double.parseDouble(fine) >= 0.0);
    }


    @Test
    public void testGetRemiringLoan() {
        User mockUser = mock(User.class);
        Item mockItem = mock(Item.class);

        when(mockItem.getDueDate()).thenReturn(LocalDate.now().plusDays(5));

        Loan loan = new Loan(mockUser, mockItem);

        String remaining = loan.getRemiringLoan();
        assertEquals("5", remaining);
    }
}
