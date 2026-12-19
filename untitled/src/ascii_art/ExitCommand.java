package ascii_art;

/**
 * Stops the interactive shell.
 *
 * @author Hudaifa and Joudi
 */
public class ExitCommand extends AbstractCommand {

    /**
     * Creates an exit command for the given shell state.
     *
     * @param state shared shell state to stop
     */
    public ExitCommand(ShellState state) {
        super(state);
    }

    /**
     * Marks the shell as stopped.
     *
     * @param args command-line tokens, including the command name
     */
    @Override
    public void execute(String[] args) {
        state.stop();
    }
}