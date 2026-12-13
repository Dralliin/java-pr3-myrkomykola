package pr3;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    public void testBasicOperations() throws InvalidInputException {
        Assertions.assertEquals(10.0, calculator.add(6.0, 4.0));
        Assertions.assertEquals(2.0, calculator.subtract(6.0, 4.0));
        Assertions.assertEquals(24.0, calculator.multiply(6.0, 4.0));
        Assertions.assertEquals(2.5, calculator.divide(5.0, 2.0));
        Assertions.assertEquals(4.0, calculator.sqrt(16.0));
    }

    @Test
    public void testDivisionByZero() {
        Assertions.assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10.0, 0.0);
        });
    }

    @Test
    public void testInvalidStringInput() {
        Assertions.assertThrows(InvalidInputException.class, () -> {
            calculator.parseNumber("abc");
        });
    }

    @Test
    public void testCustomInvalidInputException() {
        Assertions.assertThrows(InvalidInputException.class, () -> {
            calculator.sqrt(-9.0);
        });

        Assertions.assertThrows(InvalidInputException.class, () -> {
            calculator.add(Double.NaN, 5.0);
        });
    }
}
