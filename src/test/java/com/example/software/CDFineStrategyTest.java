package com.example.software;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CDFineStrategyTest {

    @Test
    public void testNoOverdueLoan() {
        Loan mockLoan = mock(Loan.class);
        when(mockLoan.getOverdue()).thenReturn(false);

        CDFineStrategy strategy = new CDFineStrategy();

        double fine = strategy.calculateFine(mockLoan);
        assertEquals(0.0, fine);
    }

    @Test
    public void testOverdueLoanWithCD() {
        Loan mockLoan = mock(Loan.class);
        CD mockCD = mock(CD.class);

        when(mockLoan.getOverdue()).thenReturn(true);
        when(mockLoan.getItem()).thenReturn(mockCD);

        CDFineStrategy strategy = new CDFineStrategy(30.0);

        double fine = strategy.calculateFine(mockLoan);
        assertEquals(30.0, fine);
    }

    @Test
    public void testOverdueLoanWithNonCDItem() {
        Loan mockLoan = mock(Loan.class);
        Item mockBook = mock(Item.class); // مش CD

        when(mockLoan.getOverdue()).thenReturn(true);
        when(mockLoan.getItem()).thenReturn(mockBook);

        CDFineStrategy strategy = new CDFineStrategy();

        double fine = strategy.calculateFine(mockLoan);
        assertEquals(0.0, fine);
    }
}
