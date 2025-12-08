package com.example.software;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class FineServiceTest {

    @Mock
    private FineStrategy fineStrategy;

    @InjectMocks
    private FineService fineService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void computeFine_delegatesToStrategy_andReturnsValue() {
        Loan loan = mock(Loan.class);

        when(fineStrategy.calculateFine(loan)).thenReturn(7.5);

        double result = fineService.computeFine(loan);
        verify(fineStrategy, times(1)).calculateFine(loan);

        // نتحقق القيمة المرجعة
        assertEquals(7.5, result);
    }

    @Test
    void computeFine_withoutSettingStrategy_throwsNullPointer() {
        FineService s = new FineService(); // بدون setStrategy => يجب ان يرمِ NPE
        Loan loan = mock(Loan.class);

        assertThrows(NullPointerException.class, () -> s.computeFine(loan));
    }
}
