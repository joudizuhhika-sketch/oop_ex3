package ascii_art;

/**
 * Indicates that a command is invalid.
 */
public class InvalidCommandException extends CommandException {
    private static final String MSG = "Did not execute due to incorrect command.";

    /** Creates the exception for an unsupported shell command. */
    public InvalidCommandException() {
        super(MSG);
    }
}
