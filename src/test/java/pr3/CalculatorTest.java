package pr3;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    // 1. Перевірка базових операцій
    @Test
    public void testBasicOperations() throws InvalidInputException {
        Assertions.assertEquals(10.0, calculator.add(6.0, 4.0));
        Assertions.assertEquals(2.0, calculator.subtract(6.0, 4.0));
        Assertions.assertEquals(24.0, calculator.multiply(6.0, 4.0));
        Assertions.assertEquals(2.5, calculator.divide(5.0, 2.0));
        Assertions.assertEquals(4.0, calculator.sqrt(16.0));
    }

    // 2. Тест на ділення на нуль (ArithmeticException)
    @Test
    public void testDivisionByZero() {
        Assertions.assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10.0, 0.0);
        });
    }

    // 3. Тест на невірні вхідні дані (рядок замість числа)
    @Test
    public void testInvalidStringInput() {
        Assertions.assertThrows(InvalidInputException.class, () -> {
            calculator.parseNumber("abc");
        });
    }

    // 4. Тести на власне виключення (InvalidInputException)
    @Test
    public void testCustomInvalidInputException() {
        // Від'ємне число для квадратного кореня
        Assertions.assertThrows(InvalidInputException.class, () -> {
            calculator.sqrt(-9.0);
        });

        // Некоректне число (NaN) в арифметичній операції
        Assertions.assertThrows(InvalidInputException.class, () -> {
            calculator.add(Double.NaN, 5.0);
        });
    }
}