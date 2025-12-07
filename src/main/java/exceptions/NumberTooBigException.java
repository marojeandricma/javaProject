package exceptions;

public class NumberTooBigException extends RuntimeException{
    public NumberTooBigException() {
    }

    public NumberTooBigException(String message) {
        super(message);
    }

    public NumberTooBigException(String message, Throwable cause) {
        super(message, cause);
    }

    public NumberTooBigException(Throwable cause) {
        super(cause);
    }

    public NumberTooBigException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
