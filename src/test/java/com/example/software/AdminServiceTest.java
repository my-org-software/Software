package com.example.software;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AdminServiceTest {

    private Repository repoMock;
    private AdminService adminService;

    @BeforeEach
    void setup() {
        repoMock = mock(Repository.class);
        adminService = new AdminService(repoMock);
    }

    // ----------------- addBook -----------------
    @Test
    void addBook_ShouldReturnFalse_WhenTitleAuthorOrIsbnIsNullOrEmpty() {
        assertFalse(adminService.addBook(null, "Author", "123"));
        assertFalse(adminService.addBook("Title", null, "123"));
        assertFalse(adminService.addBook("Title", "Author", ""));
    }

    @Test
    void addBook_ShouldReturnFalse_WhenBookAlreadyExists() {
        when(repoMock.searchBook("123")).thenReturn(new Book("Title", "Author", "123"));
        assertFalse(adminService.addBook("Title", "Author", "123"));
    }

    @Test
    void addBook_ShouldReturnTrue_WhenBookIsValid() {
        when(repoMock.searchBook("123")).thenReturn(null);

        boolean result = adminService.addBook("Title", "Author", "123");
        assertTrue(result);

        ArgumentCaptor<Book> bookCaptor = ArgumentCaptor.forClass(Book.class);
        verify(repoMock).addBook(bookCaptor.capture());

        Book capturedBook = bookCaptor.getValue();
        assertEquals("Title", capturedBook.getTitle());
        assertEquals("Author", capturedBook.getAuthor());
        assertEquals("123", capturedBook.getIsbn());
    }

    // ----------------- deleteBook -----------------
    @Test
    void deleteBook_ShouldReturnFalse_WhenBookNotFound() {
        when(repoMock.searchBook("123")).thenReturn(null);
        assertFalse(adminService.deleteBook("123"));
    }

    @Test
    void deleteBook_ShouldReturnTrue_WhenBookExists() {
        Book book = new Book("Title", "Author", "123");
        when(repoMock.searchBook("123")).thenReturn(book);

        boolean result = adminService.deleteBook("123");
        assertTrue(result);
        verify(repoMock).removeBook(book);
    }

    // ----------------- updateBook -----------------
    @Test
    void updateBook_ShouldReturnNotFound_WhenBookIsNull() {
        assertEquals("NOT_FOUND", adminService.updateBook(null, "NewTitle", "NewAuthor", "456"));
    }

    @Test
    void updateBook_ShouldReturnNoChanges_WhenDataIsSame() {
        Book book = new Book("Title", "Author", "123");
        assertEquals("NO_CHANGES", adminService.updateBook(book, "Title", "Author", "123"));
    }

    @Test
    void updateBook_ShouldReturnSuccess_WhenDataIsUpdated() {
        Book book = new Book("Title", "Author", "123");
        String result = adminService.updateBook(book, "NewTitle", "NewAuthor", "456");

        assertEquals("SUCCESS", result);
        assertEquals("NewTitle", book.getTitle());
        assertEquals("NewAuthor", book.getAuthor());
        assertEquals("456", book.getIsbn());
    }

    // ----------------- getUsers / getUserCount -----------------
    @Test
    void getUsers_ShouldReturnAllUsers() {
        List<User> users = new ArrayList<>();
        User user1 = new User("Ali Hassan", "ali123", "password123", "ali@gmail.com");
        User user2 = new User("John Admin", "john123", "adminpass", "john@gmail.com");
        users.add(user1);
        users.add(user2);

        // repo.getPersons() returns a list of User objects (simulating concrete users)
        when(repoMock.getPersons()).thenReturn(new ArrayList<>(users));

        List<User> result = adminService.getUsers();
        assertEquals(2, result.size());
        assertTrue(result.contains(user1));
        assertTrue(result.contains(user2));
    }

    @Test
    void getUserCount_ShouldReturnCorrectNumber() {
        List<User> users = new ArrayList<>();
        users.add(new User("Ali Hassan", "ali123", "password123", "ali@gmail.com"));
        when(repoMock.getPersons()).thenReturn(new ArrayList<>(users));

        assertEquals(1, adminService.getUserCount());
    }

    // ----------------- getBookCount -----------------
    @Test
    void getBookCount_ShouldReturnCorrectNumber() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Title", "Author", "123"));
        when(repoMock.getBooks()).thenReturn(books);

        assertEquals(1, adminService.getBookCount());
    }

    // ----------------- getBorrowedItems / getNumberOfBorrowedItems -----------------
    @Test
    void getBorrowedItems_ShouldReturnOnlyBorrowed() {
        Book book1 = new Book("Title1", "Author1", "111");
        book1.setStatus(Status.borrowed);
        Book book2 = new Book("Title2", "Author2", "222");
        book2.setStatus(Status.Not_borrowed);

        List<Item> items = new ArrayList<>();
        items.add(book1);
        items.add(book2);
        when(repoMock.getItems()).thenReturn(items);

        List<Item> borrowed = adminService.getBorrowedItems();
        assertEquals(1, borrowed.size());
        assertEquals(book1, borrowed.get(0));
        assertEquals("1", adminService.getNumberOfBorrowedItems());
    }

    // ----------------- searchUser / deleteUser -----------------
    @Test
    void searchUser_ShouldReturnUser_WhenExists() {
        User user = new User("Ali Hassan", "ali123", "password123", "ali@gmail.com");
        List<User> users = new ArrayList<>();
        users.add(user);
        when(repoMock.getPersons()).thenReturn(new ArrayList<>(users));

        assertEquals(user, adminService.searchUser(user));
    }

    @Test
    void deleteUser_ShouldReturnFalse_WhenUserNotFoundOrNull() {
        assertFalse(adminService.deleteUser(null));

        User user = new User("Ali Hassan", "ali123", "password123", "ali@gmail.com");
        List<User> users = new ArrayList<>();
        when(repoMock.getPersons()).thenReturn(new ArrayList<>(users));

        assertFalse(adminService.deleteUser(user));
    }

    @Test
    void deleteUser_ShouldReturnTrue_WhenUserFound() {
        User user = new User("Ali Hassan", "ali123", "password123", "ali@gmail.com");
        List<Person> persons = new ArrayList<>();
        persons.add(user);
        when(repoMock.getPersons()).thenReturn(persons);

        assertTrue(adminService.deleteUser(user));
        assertFalse(persons.contains(user));
    }
}
