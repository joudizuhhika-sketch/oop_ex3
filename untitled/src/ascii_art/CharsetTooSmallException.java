package ascii_art;

/**
 * Indicates that ASCII-art generation was requested with too few characters.
 *
 * @author Hudaifa and Joudi
 */
public class CharsetTooSmallException extends CommandException {
    private static final String MESSAGE =
            "Did not execute. Charset is too small.";

    /** Creates the exception for a charset that is too small to generate ASCII art. */
    public CharsetTooSmallException() {
        super(MESSAGE);
    }
}
