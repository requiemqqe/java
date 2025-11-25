package prac3;

public class InvalidInputException extends Exception {

    /**
     * Конструктор для створення виключення з повідомленням.
     * @param message детальний опис помилки
     */
    public InvalidInputException(String message) {
        super(message);
    }
}
