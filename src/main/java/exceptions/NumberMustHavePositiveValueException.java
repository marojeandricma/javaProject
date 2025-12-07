package exceptions;

public class NumberMustHavePositiveValueException extends RuntimeException{
    public NumberMustHavePositiveValueException() {
    }

    public NumberMustHavePositiveValueException(String message) {
        super(message);
    }

    public NumberMustHavePositiveValueException(String message, Throwable cause) {
        super(message, cause);
    }

    public NumberMustHavePositiveValueException(Throwable cause) {
        super(cause);
    }

    public NumberMustHavePositiveValueException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
