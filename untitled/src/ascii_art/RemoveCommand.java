package ascii_art;

/**
 * Removes characters from the shell's character set.
 */
public class RemoveCommand extends CharSetCommand {
    private static final String ERROR_REMOVING_CHAR = "Did not remove due to incorrect format.";

    /**
     * Creates a remove command using the given shell state.
     *
     * @param state shared shell state to update
     */
    public RemoveCommand(ShellState state) {
        super(state);
    }

    @Override
    protected void applyChar(char c) {
        state.removeChar(c);
    }

    @Override
    protected String getErrorMessage() {
        return ERROR_REMOVING_CHAR;
    }
}
