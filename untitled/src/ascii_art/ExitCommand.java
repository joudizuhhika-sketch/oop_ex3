package ascii_art;

public class ExitCommand extends AbstractCommand {
    public ExitCommand(ShellState state) {
        super(state);
    }

    @Override
    public void execute(String[] args) {
        state.stop();
    }
}