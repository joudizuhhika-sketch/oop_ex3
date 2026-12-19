package ascii_art;

/** Indicates that a requested image resolution is outside the supported bounds. */
public class ResolutionOutOfBoundsException extends CommandException {
    private static final String MSG = "Did not change resolution due to exceeding boundaries.";

    /** Creates the exception for a resolution outside the supported bounds. */
    public ResolutionOutOfBoundsException() {
        super(MSG);
    }
}
