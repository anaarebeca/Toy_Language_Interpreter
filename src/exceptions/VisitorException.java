package exceptions;

public class VisitorException extends MyException {
    public VisitorException(String message) {
        super(message);
    }
    public VisitorException(String message, Exception cause) {
        super(message, cause);
    }
}
