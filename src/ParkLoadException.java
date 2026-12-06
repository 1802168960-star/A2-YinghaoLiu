/**
 * Signals that saved park data could not be restored.
 */
public class ParkLoadException extends Exception {
    private static final long serialVersionUID = 1L;

    /**
     * Creates an exception with a clear message.
     */
    public ParkLoadException(String message) {
        super(message);
    }

    /**
     * Creates an exception with a message and cause.
     */
    public ParkLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}

