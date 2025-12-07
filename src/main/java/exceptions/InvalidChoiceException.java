package exceptions;

public class InvalidChoiceException extends Exception{
    public InvalidChoiceException() {
    }

    public InvalidChoiceException(String message) {
        super(message);
    }

    public InvalidChoiceException(String message, Throwable cause) {
        super(message, cause);
    }

    public InvalidChoiceException(Throwable cause) {
        super(cause);
    }

    public InvalidChoiceException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
