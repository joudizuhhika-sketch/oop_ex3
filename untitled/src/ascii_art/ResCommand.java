package ascii_art;

/**
 * Displays or changes the character-column resolution used by the shell.
 *
 * @author Hudaifa and Joudi
 */
public class ResCommand extends AbstractCommand {

    private static final int COMMAND_ONLY_ARGUMENT_COUNT = 1;
    private static final int OPERATION_ARGUMENT_INDEX = 1;
    private static final int MINIMUM_RESOLUTION = 1;
    private static final String INCORRECT_ARGUMENTS_MESSAGE
            = "Did not change resolution due to incorrect format.";
    private static final int RESOLUTION_FACTOR = 2;

    private static final String RESOLUTION_MESSAGE = "Resolution set to %d.";
    private static final String UP_ARGUMENT = "up";
    private static final String DOWN_ARGUMENT = "down";

    /**
     * Creates a resolution command for the given shell state.
     *
     * @param state shared shell state whose resolution is read or changed
     */
    public ResCommand(ShellState state) {
        super(state);
    }

    /**
     * Displays the current resolution or changes it one step up or down.
     *
     * @param args command-line tokens, optionally followed by {@code up} or {@code down}
     * @throws InvalidFormatException if the operand is invalid
     * @throws ResolutionOutOfBoundsException if the new resolution is outside the supported bounds
     */
    @Override
    public void execute(String[] args) throws CommandException {
        if (args.length == COMMAND_ONLY_ARGUMENT_COUNT) {
            System.out.println(
                    String.format(RESOLUTION_MESSAGE, state.getResolution()));
        } else if (args[OPERATION_ARGUMENT_INDEX].equals(UP_ARGUMENT)) {
            int newResolution = state.getResolution() * RESOLUTION_FACTOR;
            updateResolution(newResolution);
        } else if (args[OPERATION_ARGUMENT_INDEX].equals(DOWN_ARGUMENT)) {
            int newResolution = state.getResolution() / RESOLUTION_FACTOR;
            updateResolution(newResolution);
        } else {
            throw new InvalidFormatException(INCORRECT_ARGUMENTS_MESSAGE);
        }
    }

    // Checks the requested resolution against image bounds, then updates shared state.
    private void updateResolution(int newResolution)
            throws CommandException {
        int paddedWidth = state.getProcessor().getWidth();
        int paddedHeight = state.getProcessor().getHeight();
        int maxCharsInRow = paddedWidth;
        int minCharsInRow =
                Math.max(MINIMUM_RESOLUTION, paddedWidth / paddedHeight);
        if (newResolution > maxCharsInRow || newResolution < minCharsInRow) {
            throw new ResolutionOutOfBoundsException();
        }
        state.setResolution(newResolution);
        System.out.println(
                String.format(RESOLUTION_MESSAGE, state.getResolution()));
    }
}
