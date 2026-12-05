package ascii_art;

public class ExitCommand implements Command {
    private final ShellState state;

    public ExitCommand(ShellState state) {
        this.state = state;
    }

    @Override
    public void execute(String[] args) {
        state.stop();
    }
}