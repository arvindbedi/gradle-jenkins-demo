package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CalculatorServiceTest {

    private final CalculatorService service = new CalculatorService();

    @Test
    void addSumsTwoNumbers() {
        assertEquals(5, service.add(2, 3));
    }

    @Test
    void multiplyMultipliesTwoNumbers() {
        assertEquals(20, service.multiply(4, 5));
    }

    @Test
    void isEvenDetectsEvenAndOdd() {
        assertTrue(service.isEven(10));
        assertFalse(service.isEven(7));
    }
}
