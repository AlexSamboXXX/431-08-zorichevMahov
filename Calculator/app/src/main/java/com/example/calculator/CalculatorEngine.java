package com.example.calculator;

import java.util.LinkedList;

public class CalculatorEngine {

    // Память для последних 3 решений
    private LinkedList<String> history = new LinkedList<>();

    public double add(double a, double b) { return a + b; }
    public double subtract(double a, double b) { return a - b; }
    public double multiply(double a, double b) { return a * b; }

    public double divide(double a, double b) {
        return a / b; // В Java 2.0 / 0.0 = Infinity, 0.0 / 0.0 = NaN
    }

    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public double sqrt(double a) {
        return Math.sqrt(a); // Корень из отрицательного = NaN
    }

    public double factorial(int n) {
        if (n < 0 || n > 20) return Double.NaN; // Ограничение для красивого вывода
        if (n == 0) return 1;
        double result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // Добавление в память (храним не более 3 последних)
    public void saveToHistory(String expression) {
        if (history.size() == 3) {
            history.removeFirst();
        }
        history.addLast(expression);
    }

    public String getHistory() {
        return String.join("\n", history);
    }

    public void clearHistory() {
        history.clear();
    }
}