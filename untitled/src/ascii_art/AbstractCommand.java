package ascii_art;

public abstract class AbstractCommand implements Command  {
    protected final ShellState state;

    public AbstractCommand(ShellState state) {
        this.state = state;
    }
}

