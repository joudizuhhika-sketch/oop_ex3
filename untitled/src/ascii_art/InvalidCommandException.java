package ascii_art;

/**
 * Indicates that a command is invalid.
 *
 * @author Hudaifa and Joudi
 */
public class InvalidCommandException extends CommandException {
    private static final String MESSAGE =
            "Did not execute due to incorrect command.";

    /** Creates the exception for an unsupported shell command. */
    public InvalidCommandException() {
        super(MESSAGE);
    }
}
