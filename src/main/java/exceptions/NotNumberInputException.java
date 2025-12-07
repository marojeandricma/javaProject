package exceptions;

public class NotNumberInputException extends Exception {

    public NotNumberInputException() {
    }

    public NotNumberInputException(String message) {
        super(message);
    }

    public NotNumberInputException(String message, Throwable cause) {
        super(message, cause);
    }

    public NotNumberInputException(Throwable cause) {
        super(cause);
    }

    public NotNumberInputException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
