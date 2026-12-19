package ascii_art;

/**
 * Base class for shell commands that operate on shared shell state.
 *
 * @author Hudaifa and Joudi
 */
public abstract class AbstractCommand implements Command {
    /** Shared state used by this command. */
    protected final ShellState state;

    /**
     * Creates a command bound to the given shell state.
     *
     * @param state shared state used by this command
     */
    public AbstractCommand(ShellState state) {
        this.state = state;
    }
}

