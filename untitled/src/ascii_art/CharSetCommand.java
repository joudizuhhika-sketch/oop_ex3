package ascii_art;

/**
 * Base command for adding or removing characters and character ranges.
 */
public abstract class CharSetCommand extends AbstractCommand {
    private static final String ALL_ARG = "all";
    private static final String SPACE_ARG = "space";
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
        if (args.length < 2) {
            throw new InvalidFormatException(getErrorMessage());
        }
        String arg = args[1];

        switch (arg) {
            case ALL_ARG:
                applyRange((char) MIN_ASCII, (char) MAX_ASCII);
                break;
            case SPACE_ARG:
                applyChar(SPACE_CHAR);
                break;
            default:
                handleSingleOrRange(arg);
                break;
        }
    }

    private boolean isValidAscii(char c) {
        return c >= MIN_ASCII && c <= MAX_ASCII;
    }

    private void handleSingleOrRange(String arg) throws CommandException {
        if (arg.length() == 1 && isValidAscii(arg.charAt(0))) {
            applyChar(arg.charAt(0));
        } else if (arg.length() == RANGE_LENGTH && arg.charAt(1) == RANGE_DELIMITER
                && isValidAscii(arg.charAt(0)) && isValidAscii(arg.charAt(2))) {
            applyRange(arg.charAt(0), arg.charAt(2));
        } else {
            throw new InvalidFormatException(getErrorMessage());
        }
    }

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


