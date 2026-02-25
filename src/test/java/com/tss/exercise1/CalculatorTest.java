package com.tss.exercise1;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calc;

    public CalculatorTest(){
        this.calc = Calculator.getInstance();
    }

    @Test
    void checkDivisibility(){
        assertTrue(calc.checkDivisibility(5, 2));
        assertFalse(calc.checkDivisibility(5, 0));
    }

    @Test
    void instanceChecker(){
        assertInstanceOf(Calculator.class, calc);
    }

    @Test
    void addition() {
        double actual = calc.addition(2, 6);
        double actual2 = calc.addition(5, 5);

        assertEquals(8, actual);
        assertEquals(10, actual2);
    }

    @Test
    void subtraction() {
        double actual = calc.subtraction(2, 6);
        double actual2 = calc.subtraction(5, 5);

        assertEquals(-4, actual);
        assertEquals(0, actual2);
    }

    @Test
    void multiply() {
        double actual = calc.multiply(2, 6);
        double actual2 = calc.multiply(5, 5);

        assertEquals(12, actual);
        assertEquals(25, actual2);
    }

    @Test
    void divide() {
        double actual = calc.divide(6, 2);

        assertEquals(3, actual);
        assertThrows(ArithmeticException.class, ()->calc.divide(5, 0));
    }

}