package ascii_art;

/**
 * Indicates that a shell command could not be completed.
 *
 * @author Hudaifa and Joudi
 */
public abstract class CommandException extends Exception {

    /**
     * Creates an exception with a message suitable for displaying to the user.
     *
     * @param message explanation of why the command failed
     */
    public CommandException(String message) {
        super(message);
    }


}

