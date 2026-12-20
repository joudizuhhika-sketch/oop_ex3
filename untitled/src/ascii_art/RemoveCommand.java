package ascii_art;

/**
 * Removes characters from the shell's character set.
 *
 * @author Hudaifa and Joudi
 */
public class RemoveCommand extends CharSetCommand {
    private static final String ERROR_REMOVING_CHAR =
            "Did not remove due to incorrect format.";

    /**
     * Creates a remove command using the given shell state.
     *
     * @param state shared shell state to update
     */
    public RemoveCommand(ShellState state) {
        super(state);
    }

    /**
     * Removes the character from the shell's charset.
     *
     * @param c character to remove
     */
    @Override
    protected void applyChar(char c) {
        state.removeChar(c);
    }

    /**
     * Returns the error message used for invalid remove operands.
     *
     * @return the remove-specific error message
     */
    @Override
    protected String getErrorMessage() {
        return ERROR_REMOVING_CHAR;
    }
}
