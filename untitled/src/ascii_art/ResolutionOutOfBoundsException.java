package ascii_art;

/**
 * Indicates that a requested image resolution is outside the supported bounds.
 *
 * @author Hudaifa and Joudi
 */
public class ResolutionOutOfBoundsException extends CommandException {
    private static final String MESSAGE =
            "Did not change resolution due to exceeding boundaries.";

    /** Creates the exception for a resolution outside the supported bounds. */
    public ResolutionOutOfBoundsException() {
        super(MESSAGE);
    }
}
