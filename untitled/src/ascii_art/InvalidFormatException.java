package ascii_art;

/**
 * Indicates that a format is invalid.
 *
 * @author Hudaifa and Joudi
 */
public class InvalidFormatException extends CommandException {

    /**
     * Creates an exception describing the invalid command format.
     *
     * @param message explanation of the format error
     */
    public InvalidFormatException(String message) {
        super(message);
    }
}