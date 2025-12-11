package com.example.software;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AdminTest {

    @Test
    void testAdminConstructor() {
        Admin admin = new Admin("Admin", "admin", "password", "email@gm.com");
        assertNotNull(admin);
        assertEquals("admin", admin.getUserName());
        assertEquals(Type.admin, admin.getType());
    }
}
