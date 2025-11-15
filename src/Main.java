import java.util.InputMismatchException;
import java.util.Scanner;


class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }
}

class Calculator {

    // Метод додавання
    public double add(double a, double b) {
        return a + b;
    }

    // Метод віднімання
    public double subtract(double a, double b) {
        return a - b;
    }

    // Метод множення
    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            // генеруємо виключення
            throw new ArithmeticException("Ділення на нуль неможливе.");
        }
        return a / b;
    }

    public double sqrt(double a) throws InvalidInputException {
        if (a < 0) {
            // власне виключення
            throw new InvalidInputException("Квадратний корінь з від'ємного числа неможливий.");
        }
        return Math.sqrt(a);
    }
}

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        // Блок try для коду, що може викликати виключення
        try {
            System.out.print("Введіть операцію (+, -, *, /, sqrt): ");
            String operation = scanner.next();

            double num1, num2, result;

            // Логіка для операцій, що потребують одного числа
            if (operation.equals("sqrt")) {
                System.out.print("Введіть число: ");
                num1 = scanner.nextDouble(); // Може кинути InputMismatchException
                result = calculator.sqrt(num1); // Може кинути InvalidInputException
                System.out.println("Результат: " + result);

                // Логіка для операцій, що потребують двох чисел
            } else if (operation.equals("+") || operation.equals("-") || operation.equals("*") || operation.equals("/")) {

                System.out.print("Введіть перше число: ");
                num1 = scanner.nextDouble(); // Може кинути InputMismatchException

                System.out.print("Введіть друге число: ");
                num2 = scanner.nextDouble(); // Може кинути InputMismatchException

                switch (operation) {
                    case "+":
                        result = calculator.add(num1, num2);
                        System.out.println("Результат: " + result);
                        break;
                    case "-":
                        result = calculator.subtract(num1, num2);
                        System.out.println("Результат: " + result);
                        break;
                    case "*":
                        result = calculator.multiply(num1, num2);
                        System.out.println("Результат: " + result);
                        break;
                    case "/":
                        result = calculator.divide(num1, num2); // Може кинути ArithmeticException
                        System.out.println("Результат: " + result);
                        break;
                }
            } else {
                System.out.println("Невідома операція.");
            }

            // Блоки catch для обробки конкретних виключень
        } catch (ArithmeticException e) {
            // Ділення на нуль
            System.out.println("Помилка: " + e.getMessage());
        } catch (InvalidInputException e) {
            // Власне виключення (напр., sqrt(-9))
            System.out.println("Помилка вводу: " + e.getMessage());
        } catch (InputMismatchException e) {
            // Рядки замість чисел
            System.out.println("Помилка: Введено не число.");
        } catch (Exception e) {
            // Загальний обробник для інших непередбачених помилок
            System.out.println("Виникла неочікувана помилка: " + e.getMessage());

            // Блок finally, який виконується завжди
        } finally {
            System.out.println("\nОбробка запиту завершена.");
            scanner.close();
        }
    }
}