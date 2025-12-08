package com.example.software;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FineTest {

    @Test
    void addAmount_and_pay_behaviour() {

        Fine fine = new Fine(null, 10.0, null, "2", LocalDate.now(), false);
        fine.addAmount(5.0);
        assertEquals(15.0, fine.getAmount(), 0.0001);
        fine.pay(4.0);
        assertEquals(11.0, fine.getAmount(), 0.0001);
        fine.pay(20.0);
        assertEquals(0.0, fine.getAmount(), 0.0001);
    }
}

