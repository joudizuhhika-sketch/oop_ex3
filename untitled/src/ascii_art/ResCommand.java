package ascii_art;

/** Displays or changes the character-column resolution used by the shell. */
public class ResCommand extends AbstractCommand {

    private static final String INCORRECT_ARGUMENTS_MESSAGE
            = "Did not change resolution due to incorrect format.";
    private static final String INCORRECT_RESOLUTION_MESSAGE
            = "Did not change resolution due to exceeding boundaries.";


    private static final int RES_FACTOR = 2;

    private static final String RESOLUTION_ARG = "Resolution set to %d.";
    private static final String UP_RES="up";
    private static final String DOWN_RES="down";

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
     * @throws CommandException if the operand is invalid or the new resolution is out of bounds
     */
    @Override
    public void execute(String[] args) throws CommandException {
        if (args.length == 1) {
            System.out.println(String.format(RESOLUTION_ARG, state.getRes()));
        }
        else if (args[1].equals(UP_RES)) {
            int newRes= state.getRes()*RES_FACTOR;
            updateResolution(newRes);
        }else if (args[1].equals(DOWN_RES)) {
            int newRes= state.getRes()/RES_FACTOR;
            updateResolution(newRes);
        } else {
            throw new CommandException(INCORRECT_ARGUMENTS_MESSAGE);
        }
    }
    private void updateResolution(int newRes) throws CommandException {
        int paddedWidth=state.getProcessor().getWidth();
        int paddedHeight=state.getProcessor().getHeight();
        int maxCharsInRow = paddedWidth;
        int minCharsInRow = Math.max(1, paddedWidth / paddedHeight);
        if (newRes > maxCharsInRow || newRes < minCharsInRow) {
            throw new CommandException(INCORRECT_RESOLUTION_MESSAGE);
        }
        state.setRes(newRes);
        System.out.println(String.format(RESOLUTION_ARG, state.getRes()));
    }
}
