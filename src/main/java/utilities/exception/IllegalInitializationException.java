package utilities.exception;

public class IllegalInitializationException extends RuntimeException {

    private static final long serialVersionUID = -4439581259417957060L;

    public IllegalInitializationException() {
    }

    public IllegalInitializationException(final String message) {
        super(message);
    }

    public IllegalInitializationException(final Throwable cause) {
        super(cause);
    }

    public IllegalInitializationException(final String message, final Throwable cause) {
        super(message, cause);
    }

    public IllegalInitializationException(final String message, final Throwable cause, final boolean enableSuppression,
            final boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

}
