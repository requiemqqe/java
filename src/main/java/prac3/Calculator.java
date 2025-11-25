package prac3;

public class Calculator {

    /**
     * Додавання двох чисел.
     */
    public double add(double a, double b) {
        return a + b;
    }

    /**
     * Віднімання двох чисел.
     */
    public double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Множення двох чисел.
     */
    public double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Ділення двох чисел з обробкою ділення на нуль.
     * @throws ArithmeticException якщо дільник (b) дорівнює нулю.
     */
    public double divide(double a, double b) throws ArithmeticException {
        if (b == 0) {
            // Вбудоване виключення для ділення на нуль
            throw new ArithmeticException("Помилка: Ділення на нуль неможливе.");
        }
        return a / b;
    }

    /**
     * Обчислення квадратного кореня (приклад використання власного виключення).
     * @throws InvalidInputException якщо число менше нуля.
     */
    public double squareRoot(double a) throws InvalidInputException {
        if (a < 0) {
            // Виклик власного виключення
            throw new InvalidInputException("Помилка: Неможливо обчислити квадратний корінь з від'ємного числа.");
        }
        return Math.sqrt(a);
    }
}
