package exceptions;

public class ListException extends MyException {
    public ListException(String message) {
        super(message); //pass to MyException
    }
}
