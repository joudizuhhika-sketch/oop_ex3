package ascii_art;

import ascii_output.ConsoleAsciiOutput;
import ascii_output.HtmlAsciiOutput;

public class OutputCommand extends AbstractCommand {

    private static final String ERR_OUTPUT_MSG ="Did not change output method due to incorrect format.";
    private static final String HTML_ARG = "html";
    private static final String CONSOLE_ARG = "console";
    private static final String HTML_FILE_NAME = "out.html";
    private static final String HTML_FONT = "Courier New";

    public OutputCommand(ShellState state) {
        super(state);
    }
    @Override
    public void execute(String[] args)throws CommandException {
        if(args.length<2){
            throw new CommandException(ERR_OUTPUT_MSG);
        } else if (args[1].equals(HTML_ARG)) {
            state.setOutput(new HtmlAsciiOutput(HTML_FILE_NAME, HTML_FONT));
        } else if (args[1].equals(CONSOLE_ARG)) {
            state.setOutput(new ConsoleAsciiOutput());
        }else{
            throw new CommandException(ERR_OUTPUT_MSG);
        }
    }
}
