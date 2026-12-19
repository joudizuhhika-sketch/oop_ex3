package ascii_art;

/** Indicates that ASCII-art generation was requested with too few characters. */
public class CharsetTooSmallException extends CommandException {
    private static final String MSG = "Did not execute. Charset is too small.";

    /** Creates the exception for a charset that is too small to generate ASCII art. */
    public CharsetTooSmallException() {
        super(MSG);
    }
}
