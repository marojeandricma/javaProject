package exceptions;

public class StringMustNotBeEmptyException extends Exception{
    public StringMustNotBeEmptyException() {
    }

    public StringMustNotBeEmptyException(String message) {
        super(message);
    }

    public StringMustNotBeEmptyException(String message, Throwable cause) {
        super(message, cause);
    }

    public StringMustNotBeEmptyException(Throwable cause) {
        super(cause);
    }

    public StringMustNotBeEmptyException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
