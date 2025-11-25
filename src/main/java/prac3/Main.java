package prac3;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);
        double result = 0;

        System.out.println("--- Калькулятор Базових Операцій ---");

        try {
            // 1. Запит операції
            System.out.print("Введіть операцію (+, -, *, /, sqrt): ");
            String operation = scanner.next();

            // 2. Отримання вхідних даних та обробка виключень
            switch (operation) {
                case "+":
                case "-":
                case "*":
                case "/":
                    System.out.print("Введіть перше число (double): ");
                    double num1 = scanner.nextDouble();
                    System.out.print("Введіть друге число (double): ");
                    double num2 = scanner.nextDouble();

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
                            // Обробка ArithmeticException (ділення на нуль)
                            result = calculator.divide(num1, num2);
                            break;
                    }
                    System.out.println("\nРезультат: " + result);
                    break;

                case "sqrt":
                    System.out.print("Введіть число для кореня (double, >= 0): ");
                    double num = scanner.nextDouble();
                    // Обробка власного виключення (InvalidInputException)
                    result = calculator.squareRoot(num);
                    System.out.println("\nРезультат (корінь): " + result);
                    break;

                default:
                    System.out.println("\nПомилка: Непідтримувана операція.");
            }

        } catch (InputMismatchException e) {
            // Тест-кейс: Невірні вхідні дані (рядки замість чисел)
            System.err.println("\nПОМИЛКА ВВЕДЕННЯ: Ви ввели невірний формат даних (очікувалося число).");

        } catch (ArithmeticException e) {
            // Тест-кейс: Ділення на нуль
            System.err.println("\nКРИТИЧНА ПОМИЛКА: " + e.getMessage());

        } catch (InvalidInputException e) {
            // Тест-кейс: Власне виключення (корінь з від'ємного числа)
            System.err.println("\nПОМИЛКА ЛОГІКИ: " + e.getMessage());

        } catch (Exception e) {
            // Загальний обробник на випадок будь-якої іншої непередбаченої помилки
            System.err.println("\nНевідома помилка: " + e.getMessage());

        } finally {
            // Повідомлення про завершення обробки запиту
            System.out.println("\n--- Обробка запиту завершена. ---");
            scanner.close();
        }
    }
}
