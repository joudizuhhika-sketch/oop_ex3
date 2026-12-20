package ascii_art;

import ascii_output.ConsoleAsciiOutput;
import ascii_output.HtmlAsciiOutput;

/**
 * Changes the shell's ASCII-art output destination.
 *
 * @author Hudaifa and Joudi
 */
public class OutputCommand extends AbstractCommand {

    private static final int MINIMUM_ARGUMENT_COUNT = 2;
    private static final int OUTPUT_FORMAT_INDEX = 1;
    private static final String ERROR_OUTPUT_MESSAGE =
            "Did not change output method due to incorrect format.";
    private static final String HTML_ARGUMENT = "html";
    private static final String CONSOLE_ARGUMENT = "console";
    private static final String HTML_FILE_NAME = "out.html";
    private static final String HTML_FONT = "Courier New";

    /**
     * Creates an output-selection command.
     *
     * @param state shared shell state whose output destination is changed
     */
    public OutputCommand(ShellState state) {
        super(state);
    }

    /**
     * Selects console or HTML output based on the command operand.
     *
     * @param args command-line tokens, including the output format
     * @throws CommandException if the format operand is missing or unsupported
     */
    @Override
    public void execute(String[] args) throws CommandException {
        if (args.length < MINIMUM_ARGUMENT_COUNT) {
            throw new InvalidFormatException(ERROR_OUTPUT_MESSAGE);
        } else if (args[OUTPUT_FORMAT_INDEX].equals(HTML_ARGUMENT)) {
            state.setOutput(new HtmlAsciiOutput(HTML_FILE_NAME, HTML_FONT));
        } else if (args[OUTPUT_FORMAT_INDEX].equals(CONSOLE_ARGUMENT)) {
            state.setOutput(new ConsoleAsciiOutput());
        } else {
            throw new InvalidFormatException(ERROR_OUTPUT_MESSAGE);
        }
    }
}
