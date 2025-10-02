package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void testAddition() {
        Calculator calc = new Calculator();
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void testDivision() {
        Calculator calc = new Calculator();
        assertEquals(2, calc.divide(10, 5));
    }

    @Test
    void testLoginSuccess() {
        UserService service = new UserService();
        assertTrue(service.login("admin", "admin123"));
    }

    @Test
    void testLoginFailure() {
        UserService service = new UserService();
        assertFalse(service.login("user", "wrong"));
    }

    @Test
    void testIsEven() {
        assertTrue(Utils.isEven(4), "4 should be even (bug will make this fail)");
    }

    @Test
    void testIsOdd() {
        assertTrue(Utils.isOdd(5));
    }
}