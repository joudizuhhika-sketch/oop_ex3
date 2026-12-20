package ascii_art;

/**
 * Base command for adding or removing characters and character ranges.
 *
 * @author Hudaifa and Joudi
 */
public abstract class CharSetCommand extends AbstractCommand {
    private static final int REQUIRED_ARGUMENT_COUNT = 2;
    private static final int OPERAND_INDEX = 1;
    private static final int SINGLE_CHARACTER_LENGTH = 1;
    private static final int RANGE_START_INDEX = 0;
    private static final int RANGE_DELIMITER_INDEX = 1;
    private static final int RANGE_END_INDEX = 2;
    private static final String ALL_ARGUMENT = "all";
    private static final String SPACE_ARGUMENT = "space";
    private static final char SPACE_CHAR = ' ';
    private static final char RANGE_DELIMITER = '-';
    private static final int MIN_ASCII = 32;
    private static final int MAX_ASCII = 126;
    private static final int RANGE_LENGTH = 3;

    /**
     * Creates a character-set command for the given shell state.
     *
     * @param state shared shell state whose charset is modified
     */
    public CharSetCommand(ShellState state) {
        super(state);
    }


    /**
     * Validates the requested character or range and applies the operation.
     *
     * @param args command-line tokens, including the command name and operand
     * @throws CommandException if the operand is missing or has an invalid format
     */
    @Override
    public final void execute(String[] args) throws CommandException {
        if (args.length < REQUIRED_ARGUMENT_COUNT) {
            throw new InvalidFormatException(getErrorMessage());
        }
        String arg = args[OPERAND_INDEX];

        switch (arg) {
            case ALL_ARGUMENT:
                applyRange((char) MIN_ASCII, (char) MAX_ASCII);
                break;
            case SPACE_ARGUMENT:
                applyChar(SPACE_CHAR);
                break;
            default:
                handleSingleOrRange(arg);
                break;
        }
    }

    // Checks whether the character is in the printable ASCII range.
    private boolean isValidAscii(char c) {
        return c >= MIN_ASCII && c <= MAX_ASCII;
    }

    // Applies one valid character or expands a two-endpoint character range.
    private void handleSingleOrRange(String arg) throws CommandException {
        if (arg.length() == SINGLE_CHARACTER_LENGTH &&
                isValidAscii(arg.charAt(RANGE_START_INDEX))) {
            applyChar(arg.charAt(RANGE_START_INDEX));
        } else if (arg.length() == RANGE_LENGTH &&
                arg.charAt(RANGE_DELIMITER_INDEX) == RANGE_DELIMITER
                && isValidAscii(arg.charAt(RANGE_START_INDEX))
                && isValidAscii(arg.charAt(RANGE_END_INDEX))) {
            applyRange(arg.charAt(RANGE_START_INDEX),
                    arg.charAt(RANGE_END_INDEX));
        } else {
            throw new InvalidFormatException(getErrorMessage());
        }
    }

    // Applies each character between the endpoints, inclusive.
    private void applyRange(char c1, char c2) {
        char start = (char) Math.min(c1, c2);
        char end = (char) Math.max(c1, c2);
        for (char c = start; c <= end; c++) {
            applyChar(c);
        }
    }

    /**
     * Applies the subclass-specific operation to one character.
     *
     * @param c character to apply the operation to
     */
    protected abstract void applyChar(char c);

    /**
     * Returns the error message used when the operand format is invalid.
     *
     * @return the command-specific error message
     */
    protected abstract String getErrorMessage();

}


