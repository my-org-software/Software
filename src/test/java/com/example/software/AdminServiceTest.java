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

    // =====================================================================
    // ADD BOOK
    // =====================================================================

    @Test
    void addBook_ShouldReturnFalse_WhenAnyFieldIsNullOrEmpty() {
        assertFalse(adminService.addBook(null, "Author", "123"));
        assertFalse(adminService.addBook("Title", null, "123"));
        assertFalse(adminService.addBook("Title", "Author", ""));
    }

    @Test
    void addBook_ShouldReturnFalse_WhenBookAlreadyExists() {
        when(repoMock.searchBook("123")).thenReturn(new Book("T", "A", "123"));

        assertFalse(adminService.addBook("T", "A", "123"));
    }

    @Test
    void addBook_ShouldAddBook_WhenValid() {
        when(repoMock.searchBook("123")).thenReturn(null);

        boolean result = adminService.addBook("T", "A", "123");

        assertTrue(result);

        ArgumentCaptor<Book> captor = ArgumentCaptor.forClass(Book.class);
        verify(repoMock).addBook(captor.capture());

        Book added = captor.getValue();
        assertEquals("T", added.getTitle());
        assertEquals("A", added.getAuthor());
        assertEquals("123", added.getIsbn());
    }

    // =====================================================================
    // ADD CD
    // =====================================================================

    // 1) params invalid -> false
    @Test
    void addCD_ShouldReturnFalse_WhenAnyFieldIsNullOrEmpty() {
        assertFalse(adminService.addCD(null, "Artist", "123"));
        assertFalse(adminService.addCD("Title", null, "123"));
        assertFalse(adminService.addCD("Title", "Artist", ""));
    }


    @Test
    void addCD_ShouldReturnFalse_WhenAnyFieldIsInvalid() {
        assertFalse(adminService.addCD(null, "Artist", "123"));
        assertFalse(adminService.addCD("Title", null, "123"));
        assertFalse(adminService.addCD("Title", "Artist", ""));
    }

    // 2) CD already exists -> false
    @Test
    void addCD_ShouldReturnFalse_WhenCDAlreadyExists() {
        CD existing = new CD("OldTitle", "OldArtist", "123");
        when(repoMock.searchCD("123")).thenReturn(existing);

        boolean result = adminService.addCD("Title", "Artist", "123");

        assertFalse(result);
        verify(repoMock, never()).addCD(any(CD.class));
    }

    // 3) Valid data & not exists -> true + repo.addCD called with correct CD
    @Test
    void addCD_ShouldReturnTrueAndSaveCD_WhenValidAndNotExists() {
        when(repoMock.searchCD("123")).thenReturn(null);

        boolean result = adminService.addCD("My CD", "Artist", "123");

        assertTrue(result);

        ArgumentCaptor<CD> captor = ArgumentCaptor.forClass(CD.class);
        verify(repoMock, times(1)).addCD(captor.capture());

        CD saved = captor.getValue();
        assertEquals("My CD", saved.getTitle());
        assertEquals("Artist", saved.getArtist());
        assertEquals("123", saved.getIsbn());
    }


    @Test
    void addCD_ShouldAddCD_WhenValid() {
        when(repoMock.searchCD("123")).thenReturn(null);

        boolean result = adminService.addCD("T", "Artist", "123");
        assertTrue(result);

        ArgumentCaptor<CD> captor = ArgumentCaptor.forClass(CD.class);
        verify(repoMock).addCD(captor.capture());

        CD added = captor.getValue();
        assertEquals("T", added.getTitle());
        assertEquals("Artist", added.getArtist());
        assertEquals("123", added.getIsbn());
    }

    // =====================================================================
    // DELETE BOOK
    // =====================================================================

    @Test
    void deleteBook_ShouldReturnFalse_WhenBookNotFound() {
        when(repoMock.searchBook("123")).thenReturn(null);

        assertFalse(adminService.deleteBook("123"));
    }

    @Test
    void deleteBook_ShouldReturnTrue_WhenBookExists() {
        Book book = new Book("T", "A", "123");
        when(repoMock.searchBook("123")).thenReturn(book);

        boolean result = adminService.deleteBook("123");

        assertTrue(result);
        verify(repoMock).removeBook(book);
    }

    // =====================================================================
    // DELETE CD
    // =====================================================================

    // 1) CD not found -> false
    @Test
    void deleteCD_ShouldReturnFalse_WhenCDNotFound() {
        when(repoMock.searchCD("999")).thenReturn(null);

        boolean result = adminService.deleteCD("999");

        assertFalse(result);
        verify(repoMock, never()).removeCD(any(CD.class));
    }


    // 2) CD found -> true + removeCD called
    @Test
    void deleteCD_ShouldReturnTrue_WhenCDExists() {
        CD cd = new CD("T", "Artist", "123");
        when(repoMock.searchCD("123")).thenReturn(cd);

        boolean result = adminService.deleteCD("123");

        assertTrue(result);
        verify(repoMock, times(1)).removeCD(cd);
    }


    @Test
    void getAllItems_ShouldReturnExactlyItemsFromRepository() {
        Item book = new Book("BookTitle", "Author", "B001");
        Item cd = new CD("CDTitle", "Singer", "C001");

        when(repoMock.getItems()).thenReturn(List.of(book, cd));

        List<Item> result = adminService.getAllItems();

        assertEquals(2, result.size());
        assertTrue(result.contains(book));
        assertTrue(result.contains(cd));
        // مهم للتغطية: نتأكد إنه بيرجع نفس اللي من الريبو
        verify(repoMock, times(1)).getItems();
    }


    // =====================================================================
    // GET ALL ITEMS
    // =====================================================================

    @Test
    void getAllItems_ShouldReturnAllRepositoryItems() {
        Book b = new Book("B", "A", "001");
        CD c = new CD("C", "Singer", "002");

        when(repoMock.getItems()).thenReturn(List.of(b, c));

        List<Item> result = adminService.getAllItems();

        assertEquals(2, result.size());
        assertTrue(result.contains(b));
        assertTrue(result.contains(c));
    }

    // =====================================================================
    // UPDATE BOOK
    // =====================================================================

    @Test
    void updateBook_ShouldReturnNotFound_WhenBookIsNull() {
        assertEquals("NOT_FOUND", adminService.updateBook(null, "X", "Y", "Z"));
    }

    @Test
    void updateBook_ShouldReturnNoChanges_WhenSameData() {
        Book book = new Book("T", "A", "123");

        assertEquals("NO_CHANGES",
                adminService.updateBook(book, "T", "A", "123"));
    }

    @Test
    void updateBook_ShouldReturnSuccess_WhenUpdated() {
        Book book = new Book("T", "A", "123");

        String res = adminService.updateBook(book, "NewT", "NewA", "456");

        assertEquals("SUCCESS", res);
        assertEquals("NewT", book.getTitle());
        assertEquals("NewA", book.getAuthor());
        assertEquals("456", book.getIsbn());
    }

    // =====================================================================
    // UPDATE CD
    // =====================================================================

    // 1) null CD -> "NOT_FOUND"
    @Test
    void updateCD_ShouldReturnNotFound_WhenCDIsNull() {
        String result = adminService.updateCD(null, "New", "NewArtist", "123");
        assertEquals("NOT_FOUND", result);
    }

    // 2) same data -> "NO_CHANGES"
    @Test
    void updateCD_ShouldReturnNoChanges_WhenDataIsSame() {
        CD cd = new CD("Old", "Artist", "123");

        String result = adminService.updateCD(cd, "Old", "Artist", "123");

        assertEquals("NO_CHANGES", result);
        // تأكيد إنه ما تغير إشي
        assertEquals("Old", cd.getTitle());
        assertEquals("Artist", cd.getArtist());
        assertEquals("123", cd.getIsbn());
    }

    // 1) null or empty isbn -> null
    @Test
    void findBookByIsbn_ShouldReturnNull_WhenIsbnIsNullOrEmpty() {
        assertNull(adminService.findBookByIsbn(null));
        assertNull(adminService.findBookByIsbn(""));
        verify(repoMock, never()).searchBook(anyString());
    }


    // 2) valid isbn -> delegates to repo and returns result
    @Test
    void findBookByIsbn_ShouldReturnBook_WhenExistsInRepository() {
        Book book = new Book("SomeTitle", "SomeAuthor", "123");
        when(repoMock.searchBook("123")).thenReturn(book);

        Book result = adminService.findBookByIsbn("123");

        assertEquals(book, result);
        verify(repoMock, times(1)).searchBook("123");
    }

    // 3) valid isbn but repo returns null -> null
    @Test
    void findBookByIsbn_ShouldReturnNull_WhenRepositoryReturnsNull() {
        when(repoMock.searchBook("404")).thenReturn(null);

        Book result = adminService.findBookByIsbn("404");

        assertNull(result);
        verify(repoMock, times(1)).searchBook("404");
    }


    // 3) different data -> "SUCCESS" + CD fields updated
    @Test
    void updateCD_ShouldReturnSuccessAndUpdateFields_WhenDataDifferent() {
        CD cd = new CD("Old", "Artist", "123");

        String result = adminService.updateCD(cd, "NewTitle", "NewArtist", "999");

        assertEquals("SUCCESS", result);
        assertEquals("NewTitle", cd.getTitle());
        assertEquals("NewArtist", cd.getArtist());
        assertEquals("999", cd.getIsbn());
    }


    @Test
    void updateCD_ShouldReturnNoChanges_WhenSameData() {
        CD cd = new CD("T", "A", "123");

        assertEquals("NO_CHANGES",
                adminService.updateCD(cd, "T", "A", "123"));
    }

    @Test
    void updateCD_ShouldReturnSuccess_WhenUpdated() {
        CD cd = new CD("T", "A", "123");

        String result = adminService.updateCD(cd, "NewT", "NewA", "456");

        assertEquals("SUCCESS", result);
        assertEquals("NewT", cd.getTitle());
        assertEquals("NewA", cd.getArtist());
        assertEquals("456", cd.getIsbn());
    }

    // =====================================================================
    // FIND BOOK BY ISBN
    // =====================================================================

    @Test
    void findBookByIsbn_ShouldReturnNull_WhenInvalid() {
        assertNull(adminService.findBookByIsbn(null));
        assertNull(adminService.findBookByIsbn(""));
    }

    @Test
    void findBookByIsbn_ShouldReturnBook_WhenExists() {
        Book book = new Book("T", "A", "123");
        when(repoMock.searchBook("123")).thenReturn(book);

        assertEquals(book, adminService.findBookByIsbn("123"));
    }

    // =====================================================================
    // FIND CD BY ISBN
    // =====================================================================

    @Test
    void findCDByIsbn_ShouldReturnNull_WhenInvalid() {
        assertNull(adminService.findCDByIsbn(null));
        assertNull(adminService.findCDByIsbn(""));
    }

    @Test
    void findCDByIsbn_ShouldReturnCD_WhenExists() {
        CD cd = new CD("T", "Artist", "123");
        when(repoMock.searchCD("123")).thenReturn(cd);

        assertEquals(cd, adminService.findCDByIsbn("123"));
    }

    // =====================================================================
    // GET USERS
    // =====================================================================

    @Test
    void getUsers_ShouldReturnOnlyActualUsers() {
        User u1 = new User("Ali", "ali123", "pwd", "mail1");
        User u2 = new User("John", "john123", "pwd2", "mail2");

        when(repoMock.getPersons()).thenReturn(new ArrayList<>(List.of(u1, u2)));

        List<User> result = adminService.getUsers();

        assertEquals(2, result.size());
        assertTrue(result.contains(u1));
        assertTrue(result.contains(u2));
    }

    @Test
    void getUserCount_ShouldReturnCorrectCount() {
        when(repoMock.getPersons()).thenReturn(
                new ArrayList<>(List.of(new User("Ali", "a", "p", "m")))
        );

        assertEquals(1, adminService.getUserCount());
    }

    // =====================================================================
    // BOOK COUNT
    // =====================================================================

    @Test
    void getBookCount_ShouldReturnCorrectNumber() {
        when(repoMock.getBooks()).thenReturn(
                List.of(new Book("T", "A", "123"))
        );

        assertEquals(1, adminService.getBookCount());
    }

    // =====================================================================
    // BORROWED ITEMS
    // =====================================================================

    @Test

    void getBorrowedItems_ShouldReturnOnlyBorrowed() {
        Book book1 = new Book("Title1", "Author1", "111");
        book1.setStatus(Status.BORROWED);
        Book book2 = new Book("Title2", "Author2", "222");
        book2.setStatus(Status.NOT_BORROWED);

        Book b2 = new Book("T2", "A2", "222");
        b2.setStatus(Status.NOT_BORROWED);

        when(repoMock.getItems()).thenReturn(List.of(book1, b2));

        List<Item> result = adminService.getBorrowedItems();

        assertEquals(1, result.size());
        assertEquals(book1, result.get(0));

        assertEquals("1", adminService.getNumberOfBorrowedItems());
    }

    // =====================================================================
    // SEARCH USER
    // =====================================================================

    @Test
    void searchUser_ShouldReturnUser_WhenExists() {
        User u = new User("Ali", "ali123", "pwd", "mail");
        when(repoMock.getPersons()).thenReturn(new ArrayList<>(List.of(u)));

        assertEquals(u, adminService.searchUser(u));
    }

    @Test
    void searchUser_ShouldReturnNull_WhenNotFound() {
        when(repoMock.getPersons()).thenReturn(new ArrayList<>());

        User u = new User("Ali", "ali123", "pwd", "mail");

        assertNull(adminService.searchUser(u));
    }

    // =====================================================================
    // DELETE USER
    // =====================================================================

    @Test
    void deleteUser_ShouldReturnFalse_WhenUserIsNull() {
        assertFalse(adminService.deleteUser(null));
    }

    @Test
    void deleteUser_ShouldReturnFalse_WhenUserNotInList() {
        when(repoMock.getPersons()).thenReturn(new ArrayList<>());

        User u = new User("Ali", "ali123", "pwd", "mail");

        assertFalse(adminService.deleteUser(u));
    }

    @Test
    void deleteUser_ShouldReturnTrue_WhenUserFound() {
        User u = new User("Ali", "ali123", "pwd", "mail");

        List<Person> persons = new ArrayList<>();
        persons.add(u);

        when(repoMock.getPersons()).thenReturn(persons);

        assertTrue(adminService.deleteUser(u));
        assertFalse(persons.contains(u)); // removed
    }
}