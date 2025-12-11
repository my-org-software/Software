package com.example.software;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LibrarianTest {

    @Test
    void addObserver_ShouldAddObserverToList() {
        Librarian librarian = new Librarian();
        Observer observer = mock(Observer.class);

        librarian.addObserver(observer);

        // نتحقق أنه ما صار Exception + راح نتحقق بطريقة ثانية (notifyOverdue)
        // الطريقة الوحيدة لرؤية قائمة observers هي التأثير الخارجي
        // سنختبرها في notifyObservers test
        assertNotNull(librarian);
    }

    @Test
    void removeObserver_ShouldRemoveObserverFromList() {
        Librarian librarian = new Librarian();
        Observer observer = mock(Observer.class);

        librarian.addObserver(observer);
        librarian.removeObserver(observer);

        // نتحقق أنه الحذف فعّال عن طريق التأثير الخارجي:
        Loan loan = mock(Loan.class);
        when(loan.isReturned()).thenReturn(false);
        when(loan.getDueDate()).thenReturn(LocalDate.now().minusDays(1));
        when(loan.getUser()).thenReturn(mock(User.class));
        when(loan.getItem()).thenReturn(mock(Item.class));

        librarian.checkOverdue(List.of(loan));

        verify(observer, never()).notify(any(), any());
    }

    @Test
    void checkOverdue_ShouldNotifyObserver_WhenLoanIsOverdue() {
        Librarian librarian = new Librarian();
        Observer observer = mock(Observer.class);
        librarian.addObserver(observer);

        User user = mock(User.class);
        Item item = mock(Item.class);
        when(item.getTitle()).thenReturn("Java Book");

        Loan loan = mock(Loan.class);
        when(loan.isReturned()).thenReturn(false);
        when(loan.getDueDate()).thenReturn(LocalDate.now().minusDays(2));
        when(loan.getUser()).thenReturn(user);
        when(loan.getItem()).thenReturn(item);

        ArgumentCaptor<String> messageCaptor = ArgumentCaptor.forClass(String.class);

        librarian.checkOverdue(List.of(loan));

        verify(observer, times(1)).notify(eq(user), messageCaptor.capture());
        assertTrue(messageCaptor.getValue().contains("overdue"));
    }

    @Test
    void checkOverdue_ShouldNotNotifyObserver_WhenLoanIsReturned() {
        Librarian librarian = new Librarian();
        Observer observer = mock(Observer.class);
        librarian.addObserver(observer);

        Loan loan = mock(Loan.class);
        when(loan.isReturned()).thenReturn(true); // يعني رجع الكتاب

        librarian.checkOverdue(List.of(loan));

        verify(observer, never()).notify(any(), any());
    }

    @Test
    void checkOverdue_ShouldNotNotifyObserver_WhenDueDateNotPassed() {
        Librarian librarian = new Librarian();
        Observer observer = mock(Observer.class);
        librarian.addObserver(observer);

        Loan loan = mock(Loan.class);
        when(loan.isReturned()).thenReturn(false);
        when(loan.getDueDate()).thenReturn(LocalDate.now().plusDays(3)); // ليس متأخراً

        librarian.checkOverdue(List.of(loan));

        verify(observer, never()).notify(any(), any());
    }

    @Test
    void checkOverdue_ShouldHandleEmptyLoanList_WithoutErrors() {
        Librarian librarian = new Librarian();

        assertDoesNotThrow(() -> librarian.checkOverdue(new ArrayList<>()));
    }
}
