package ascii_art;

/**
 * Adds characters to the shell's character set.
 */
public class AddCommand extends CharSetCommand {

    private static final String ERROR_ADDING_CHAR = "Did not add due to incorrect format.";

    /**
     * Creates an add command using the given shell state.
     *
     * @param state shared shell state to update
     */
    public AddCommand(ShellState state) {
        super(state);
    }

    @Override
    protected void applyChar(char c) {
        state.addChar(c);
    }

    @Override
    protected String getErrorMessage() {
        return ERROR_ADDING_CHAR;
    }
}
