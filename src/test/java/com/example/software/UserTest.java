package com.example.software;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserTest {

    @Test
    public void testUserBalanceAndStatus() {
        User user = new User("Mohammad Ali", "mohammad", "1234", "mohammad@example.com");
        assertEquals(0.0, user.getBalance());
        assertEquals(UserStatus.INACTIVE, user.getStatus());
        user.setBalance(100.0);
        user.setStatus(UserStatus.ACTIVE);
        assertEquals(100.0, user.getBalance());
        assertEquals(UserStatus.ACTIVE, user.getStatus());
    }

    @Test
    public void testUserWithNotificationService() {
        EmailNotifier notificationService = Mockito.mock(EmailNotifier.class);
        User user = new User("Mohammad Ali", "mohammad", "1234", "mohammad@example.com");
        user.setStatus(UserStatus.ACTIVE);
        notificationService.notify(user, "Some MSG");
        verify(notificationService, times(1)).notify(user, "Some MSG");
    }
}
