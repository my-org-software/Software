package com.example.software;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
public class AuthServiceTest {

    @Test
    public void testLoginSuccess() {
        Repository mockRepo = mock(Repository.class);
        AuthService authService = new AuthService(mockRepo);

        Person mockPerson = mock(Person.class);
        when(mockRepo.checkPerson("user1", "pass1")).thenReturn(mockPerson);

        Person result = authService.login("user1", "pass1");

        assertNotNull(result);
        assertEquals(mockPerson, result);
        verify(mockRepo, times(1)).checkPerson("user1", "pass1");
    }

    @Test
    public void testLoginWithNullValues() {
        Repository mockRepo = mock(Repository.class);
        AuthService authService = new AuthService(mockRepo);

        assertNull(authService.login(null, "pass"));
        assertNull(authService.login("user", null));
        verify(mockRepo, never()).checkPerson(anyString(), anyString());
    }

    @Test
    public void testRegisterSuccess() {
        Repository mockRepo = mock(Repository.class);
        AuthService authService = new AuthService(mockRepo);

        when(mockRepo.getPersons()).thenReturn(Arrays.asList());

        boolean result = authService.register("Mohammad Ali", "mohammad", "1234", "mohammad@example.com");

        assertTrue(result);
        verify(mockRepo, times(1)).addPerson(any(User.class));
    }

    @Test
    public void testRegisterFailsIfUserExists() {
        Repository mockRepo = mock(Repository.class);
        AuthService authService = new AuthService(mockRepo);

        User existingUser = new User("Ali", "mohammad", "1234", "ali@example.com");
        when(mockRepo.getPersons()).thenReturn(Arrays.asList(existingUser));

        boolean result = authService.register("Mohammad Ali", "mohammad", "1234", "mohammad@example.com");

        assertFalse(result);
        verify(mockRepo, never()).addPerson(any(User.class));
    }

    @Test
    public void testRegisterFailsIfNullValues() {
        Repository mockRepo = mock(Repository.class);
        AuthService authService = new AuthService(mockRepo);

        assertFalse(authService.register(null, "user", "pass", "email"));
        assertFalse(authService.register("name", null, "pass", "email"));
        assertFalse(authService.register("name", "user", null, "email"));

        verify(mockRepo, never()).addPerson(any(User.class));
    }
}
