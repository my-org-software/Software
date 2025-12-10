package com.example.software;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BookFineStrategyTest {

    @Test
    public void testNoOverdueLoanReturnsZero() {
        Loan mockLoan = mock(Loan.class);
        when(mockLoan.getOverdue()).thenReturn(false);

        BookFineStrategy strategy = new BookFineStrategy();

        double fine = strategy.calculateFine(mockLoan);
        assertEquals(0.0, fine);
    }

    @Test
    public void testOverdueLoanWithBookReturnsDefaultAmount() {
        Loan mockLoan = mock(Loan.class);
        Book mockBook = mock(Book.class);

        when(mockLoan.getOverdue()).thenReturn(true);
        when(mockLoan.getItem()).thenReturn(mockBook);

        BookFineStrategy strategy = new BookFineStrategy();

        double fine = strategy.calculateFine(mockLoan);
        assertEquals(10.0, fine);
    }

    @Test
    public void testOverdueLoanWithBookReturnsCustomAmount() {
        Loan mockLoan = mock(Loan.class);
        Book mockBook = mock(Book.class);

        when(mockLoan.getOverdue()).thenReturn(true);
        when(mockLoan.getItem()).thenReturn(mockBook);

        BookFineStrategy strategy = new BookFineStrategy(25.0);

        double fine = strategy.calculateFine(mockLoan);
        assertEquals(25.0, fine);
    }

    @Test
    public void testOverdueLoanWithNonBookReturnsZero() {
        Loan mockLoan = mock(Loan.class);
        Item mockItem = mock(Item.class); // مش Book

        when(mockLoan.getOverdue()).thenReturn(true);
        when(mockLoan.getItem()).thenReturn(mockItem);

        BookFineStrategy strategy = new BookFineStrategy();

        double fine = strategy.calculateFine(mockLoan);
        assertEquals(0.0, fine);
    }
}
