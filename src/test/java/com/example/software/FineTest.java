package com.example.software;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

public class FineTest {

    @Test
    public void testAddAmountIncreasesFine() {
        User user = new User("Mohammad Ali", "mohammad", "1234", "mohammad@example.com");
        Book book = new Book("Clean Code", "123456789","123");

        Fine fine = new Fine(user, 20.0, book, "3", LocalDate.now(), false);
        fine.addAmount(10.0);

        assertEquals(30.0, fine.getAmount());
    }

    @Test
    public void testPayReducesFine() {
        User user = new User("Mohammad Ali", "mohammad", "1234", "mohammad@example.com");
        Book book = new Book("Effective Java", "987654321", "231");

        Fine fine = new Fine(user, 50.0, book, "5", LocalDate.now(), false);
        fine.pay(20.0);

        assertEquals(30.0, fine.getAmount());
    }

    @Test
    public void testPayMoreThanFineResetsToZero() {
        User user = new User("Mohammad Ali", "mohammad", "1234", "mohammad@example.com");
        Book book = new Book("Design Patterns", "111222333","123123");

        Fine fine = new Fine(user, 40.0, book, "4", LocalDate.now(), false);
        fine.pay(100.0);

        assertEquals(0.0, fine.getAmount());
    }
}
