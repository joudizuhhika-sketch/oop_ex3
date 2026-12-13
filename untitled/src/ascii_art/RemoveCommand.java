package ascii_art;

public class RemoveCommand extends CharSetCommand {
    private static final String ERROR_REMOVING_CHAR="Did not remove due to incorrect format.";
    public RemoveCommand(ShellState state) {
        super(state);
    }
    @Override
    protected void applyChar(char c){
        state.removeChar(c);
    }
    @Override
    protected String getErrorMessage(){
        return ERROR_REMOVING_CHAR;
    }
}
