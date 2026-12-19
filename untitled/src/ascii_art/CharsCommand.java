package ascii_art;

import java.util.Set;

/**
 * Prints the characters currently available to the shell.
 *
 * @author Hudaifa and Joudi
 */
public class CharsCommand extends AbstractCommand {
    private static final String SPACE = " ";

    /**
     * Creates a charset-display command.
     *
     * @param state shared shell state whose charset is displayed
     */
    public CharsCommand(ShellState state) {
        super(state);
    }

    /**
     * Prints the current charset, or nothing if it is empty.
     *
     * @param args command-line tokens, including the command name
     */
    @Override
    public void execute(String[] args) {
        Set<Character> charset = state.getCharset();
        if (charset.isEmpty()) {
            return;
        }

        for (char c : charset) {
            System.out.print(c + SPACE);
        }
        System.out.println();
    }

}
