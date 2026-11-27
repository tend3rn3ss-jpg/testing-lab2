package lab2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    // Проверка сложения
    @ParameterizedTest
    @CsvSource({
        "2, 3, 5",
        "0, 5, 5",
        "-2, -3, -5",
        "2.5, 1.5, 4"
    })
    void testAdd(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), 0.000001);
    }

    // Проверка вычитания
    @ParameterizedTest
    @CsvSource({
        "5, 3, 2",
        "3, 5, -2",
        "5, 5, 0",
        "0, 3, -3"
    })
    void testSubtract(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), 0.000001);
    }

    // Проверка умножения
    @ParameterizedTest
    @CsvSource({
        "2, 3, 6",
        "5, 0, 0",
        "-2, 3, -6",
        "-2, -3, 6"
    })
    void testMultiply(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), 0.000001);
    }

    // Проверка деления
    @ParameterizedTest
    @CsvSource({
        "6, 2, 3",
        "5, 2, 2.5",
        "0, 5, 0",
        "-6, 2, -3"
    })
    void testDivide(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), 0.000001);
    }

    // Проверка деления на ноль
    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> calculator.divide(5, 0));
    }
}
