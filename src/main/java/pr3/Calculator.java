package pr3;

public class Calculator {

    private void validateNumbers(double a, double b) throws InvalidInputException {
        if (Double.isNaN(a) || Double.isNaN(b) || Double.isInfinite(a) || Double.isInfinite(b)) {
            throw new InvalidInputException("Вхідні параметри повинні бути коректними скінченними числами.");
        }
    }

    public double add(double a, double b) throws InvalidInputException {
        validateNumbers(a, b);
        return a + b;
    }

    public double subtract(double a, double b) throws InvalidInputException {
        validateNumbers(a, b);
        return a - b;
    }

    public double multiply(double a, double b) throws InvalidInputException {
        validateNumbers(a, b);
        return a * b;
    }

    public double divide(double a, double b) throws InvalidInputException {
        validateNumbers(a, b);
        if (b == 0) {
            throw new ArithmeticException("Помилка: ділення на нуль неможливе!");
        }
        return a / b;
    }

    public double sqrt(double a) throws InvalidInputException {
        if (Double.isNaN(a) || Double.isInfinite(a)) {
            throw new InvalidInputException("Вхідний параметр повинен бути коректним числом.");
        }
        if (a < 0) {
            throw new InvalidInputException("Помилка: неможливо обчислити квадратний корінь з від'ємного числа (" + a + ").");
        }
        return Math.sqrt(a);
    }

    public double parseNumber(String input) throws InvalidInputException {
        try {
            return Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Невірний формат числа: '" + input + "'. Очікувалось число.");
        }
    }
}