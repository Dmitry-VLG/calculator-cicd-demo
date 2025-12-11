package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Тест сложения двух положительных чисел")
    void testAddPositiveNumbers() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    @DisplayName("Тест сложения с отрицательным числом")
    void testAddNegativeNumber() {
        assertEquals(2, calculator.add(5, -3));
    }

    @Test
    @DisplayName("Тест вычитания")
    void testSubtract() {
        assertEquals(6, calculator.subtract(10, 4));
    }

    @Test
    @DisplayName("Тест умножения")
    void testMultiply() {
        assertEquals(42, calculator.multiply(6, 7));
    }

    @Test
    @DisplayName("Тест деления")
    void testDivide() {
        assertEquals(5.0, calculator.divide(20, 4));
    }

    @Test
    @DisplayName("Тест деления на ноль - должно выбросить исключение")
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
    }

    @Test
    @DisplayName("Тест факториала 5")
    void testFactorial() {
        assertEquals(120, calculator.factorial(5));
    }

    @Test
    @DisplayName("Тест факториала 0")
    void testFactorialZero() {
        assertEquals(1, calculator.factorial(0));
    }

    @Test
    @DisplayName("Тест факториала отрицательного числа")
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }
}