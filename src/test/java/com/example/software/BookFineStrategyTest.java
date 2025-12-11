package com.example.software;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

 class BookFineStrategyTest {
    @Test
     void testLoanNotOverdueReturnsZero() {
        Loan loan = mock(Loan.class);
        when(loan.getOverdue()).thenReturn(false);

        BookFineStrategy strategy = new BookFineStrategy();

        double result = strategy.calculateFine(loan);

        assertEquals(0.0, result);
        verify(loan).getOverdue();
        verify(loan, never()).getItem(); // لن يصل للحالة هذه
    }
    @Test
     void testOverdueLoanWithBookReturnsDefaultAmount() {
        Loan loan = mock(Loan.class);
        Book book = mock(Book.class);

        when(loan.getOverdue()).thenReturn(true);
        when(loan.getItem()).thenReturn(book);

        BookFineStrategy strategy = new BookFineStrategy();

        double result = strategy.calculateFine(loan);

        assertEquals(10.0, result);
        verify(loan).getOverdue();
        verify(loan).getItem();
    }

    @Test
    void testOverdueLoanWithBookReturnsCustomAmount() {
        Loan loan = mock(Loan.class);
        Book book = mock(Book.class);

        when(loan.getOverdue()).thenReturn(true);
        when(loan.getItem()).thenReturn(book);

        BookFineStrategy strategy = new BookFineStrategy(25.0);

        double result = strategy.calculateFine(loan);

        assertEquals(25.0, result);
    }

    @Test void testOverdueLoanWithNonBookReturnsZero() {
        Loan loan = mock(Loan.class);
        Item nonBook = mock(Item.class); // not instance of Book

        when(loan.getOverdue()).thenReturn(true);
        when(loan.getItem()).thenReturn(nonBook);

        BookFineStrategy strategy = new BookFineStrategy();

        double result = strategy.calculateFine(loan);

        assertEquals(0.0, result);
    }

    // --------------------------
    // 5) Loan is overdue AND item is null → return 0
    // (حالة إضافية ممتازة لجودة التست)
    // --------------------------
    @Test
    void testOverdueLoanWithNullItemReturnsZero() {
        Loan loan = mock(Loan.class);

        when(loan.getOverdue()).thenReturn(true);
        when(loan.getItem()).thenReturn(null);

        BookFineStrategy strategy = new BookFineStrategy();

        double result = strategy.calculateFine(loan);

        assertEquals(0.0, result);
    }
}
