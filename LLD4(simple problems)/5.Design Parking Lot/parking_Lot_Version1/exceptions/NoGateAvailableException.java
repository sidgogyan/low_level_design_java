package exceptions;

public class NoGateAvailableException extends RuntimeException {
    public NoGateAvailableException(String message) {
        super(message);
    }
}
