package ascii_art;

/**
 * Base class for shell commands that operate on shared shell state.
 */
public abstract class AbstractCommand implements Command  {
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

