package exceptions;

public class MyException extends Exception {
    public MyException(String message) {
        super(message); //pass to Exception
    }

    public MyException(String message, Exception cause) {
        super(message, cause); //pass to Exception
    }
}
