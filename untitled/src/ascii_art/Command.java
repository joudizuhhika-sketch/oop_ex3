package ascii_art;

/**
 * A shell operation that can be invoked with command-line tokens.
 *
 * @author Hudaifa and Joudi
 */
public interface Command {

    /**
     * Executes this command.
     *
     * @param args command-line tokens, with the command name at index zero
     * @throws CommandException if the command cannot be completed
     */
    void execute(String[] args) throws CommandException;
}
