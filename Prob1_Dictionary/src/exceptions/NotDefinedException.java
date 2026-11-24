package exceptions;

public class NotDefinedException extends RuntimeException {
    public NotDefinedException(String message) {
        super(message);
    }
}
