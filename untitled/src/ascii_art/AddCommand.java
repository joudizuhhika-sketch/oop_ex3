package ascii_art;

public class AddCommand extends CharSetCommand {

    private static final String ERROR_ADDING_CHAR="Did not add due to incorrect format.";
    public AddCommand(ShellState state) {
        super(state);
    }
    @Override
    protected void applyChar(char c){
        state.addChar(c);
    }
    @Override
    protected String getErrorMessage(){
        return ERROR_ADDING_CHAR;
    }
}
