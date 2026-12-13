package pr3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        try {
            System.out.print("Введіть перше число: ");
            double num1 = calculator.parseNumber(scanner.nextLine());

            System.out.print("Оберіть операцію (+, -, *, /, sqrt): ");
            String operation = scanner.nextLine().trim();

            double result;

            if (operation.equals("sqrt")) {
                result = calculator.sqrt(num1);
                System.out.println("Результат: " + result);
            } else {
                System.out.print("Введіть друге число: ");
                double num2 = calculator.parseNumber(scanner.nextLine());

                switch (operation) {
                    case "+":
                        result = calculator.add(num1, num2);
                        break;
                    case "-":
                        result = calculator.subtract(num1, num2);
                        break;
                    case "*":
                        result = calculator.multiply(num1, num2);
                        break;
                    case "/":
                        result = calculator.divide(num1, num2);
                        break;
                    default:
                        throw new InvalidInputException("Невідома операція: '" + operation + "'");
                }
                System.out.println("Результат: " + result);
            }

        } catch (ArithmeticException e) {
            System.out.println("Арифметична помилка: " + e.getMessage());
        } catch (InvalidInputException e) {
            System.out.println("Помилка введення: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Непередбачена помилка: " + e.getMessage());
        } finally {
            System.out.println("Обробку запиту завершено.");
            scanner.close();
        }
    }
}