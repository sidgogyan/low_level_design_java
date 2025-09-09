package exceptions;

public class InvalidNumberOfPlayer extends RuntimeException {
    public InvalidNumberOfPlayer(String message) {
        super(message);
    }
}
