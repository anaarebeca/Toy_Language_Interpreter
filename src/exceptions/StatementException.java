package exceptions;

public class StatementException extends MyException {
    public StatementException(String message){
        super(message);
    }

    public StatementException(String message, Exception cause) {
        super(message, cause); //pass to Exception
    }

}
