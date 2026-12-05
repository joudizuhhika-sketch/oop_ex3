package ascii_art;

public interface Command {
    public void execute(String[] args) throws CommandException;
}
