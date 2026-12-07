package com.example.calculator;

import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {
    CalculatorEngine engine = new CalculatorEngine();

    @Test
    public void testAdd() {
        assertEquals(5.0, engine.add(2, 3), 0.0001);
        assertEquals(0.0, engine.add(-2, 2), 0.0001);
    }

    @Test
    public void testDivide() {
        assertEquals(2.0, engine.divide(4, 2), 0.0001);
        // Проверка деления на ноль по законам математики
        assertEquals(Double.POSITIVE_INFINITY, engine.divide(2, 0), 0.0001);
        assertEquals(Double.NEGATIVE_INFINITY, engine.divide(-2, 0), 0.0001);
        assertEquals(Double.NaN, engine.divide(0, 0), 0.0001);
    }

    @Test
    public void testFactorial() {
        assertEquals(1.0, engine.factorial(0), 0.0001);
        assertEquals(120.0, engine.factorial(5), 0.0001);
        assertEquals(Double.NaN, engine.factorial(-1), 0.0001); // Отрицательное
        assertEquals(Double.NaN, engine.factorial(21), 0.0001); // Слишком большое
    }

    @Test
    public void testSqrt() {
        assertEquals(3.0, engine.sqrt(9), 0.0001);
        assertEquals(Double.NaN, engine.sqrt(-9), 0.0001); // Корень из отриц.
    }

    @Test
    public void testMemoryLimit() {
        engine.clearHistory();
        engine.saveToHistory("1");
        engine.saveToHistory("2");
        engine.saveToHistory("3");
        engine.saveToHistory("4"); // Это должно вытеснить "1"

        String hist = engine.getHistory();
        assertFalse(hist.contains("1")); // Проверяем, что 1 удалилось
        assertTrue(hist.contains("4"));  // И 4 добавилось
    }
}