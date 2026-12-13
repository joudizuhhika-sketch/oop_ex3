package ascii_art;

public class CharSetCommand extends AbstractCommand {
    public CharSetCommand(ShellState state) {
        super(state);
    }

    @Override
    public void execute(String[] args) {
        // Implementation for executing the char set command
    }
    protected abstract void applyChar(char c);
    protected abstract String getErrorMessage();

}


