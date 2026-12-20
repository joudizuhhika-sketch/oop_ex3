package ascii_art;

/**
 * Adds characters to the shell's character set.
 *
 * @author Hudaifa and Joudi
 */
public class AddCommand extends CharSetCommand {

    private static final String ERROR_ADDING_CHAR
            = "Did not add due to incorrect format.";

    /**
     * Creates an add command using the given shell state.
     *
     * @param state shared shell state to update
     */
    public AddCommand(ShellState state) {
        super(state);
    }

    /**
     * Adds the character to the shell's charset.
     *
     * @param c character to add
     */
    @Override
    protected void applyChar(char c) {
        state.addChar(c);
    }

    /**
     * Returns the error message used for invalid add operands.
     *
     * @return the add-specific error message
     */
    @Override
    protected String getErrorMessage() {
        return ERROR_ADDING_CHAR;
    }
}
