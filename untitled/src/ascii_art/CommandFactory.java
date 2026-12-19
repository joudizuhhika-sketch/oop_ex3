package ascii_art;

import java.util.HashMap;
import java.util.Map;

/**
 * Creates the commands supported by the interactive shell.
 *
 * @author Hudaifa and Joudi
 */
public class CommandFactory {
    private static final String EXIT_COMMAND = "exit";
    private static final String CHARS_COMMAND = "chars";
    private static final String OUTPUT_COMMAND = "output";
    private static final String ASCII_ART_COMMAND = "asciiArt";
    private static final String RESOLUTION_COMMAND = "res";
    private static final String ADD_COMMAND = "add";
    private static final String REMOVE_COMMAND = "remove";

    /**
     * Creates all built-in commands bound to the supplied shell state.
     *
     * @param shellState shared state used by the created commands
     * @return a map from command names to their implementations
     */
    public static Map<String, Command> addCommands(ShellState shellState) {
        HashMap<String, Command> commands = new HashMap<>();
        commands.put(EXIT_COMMAND, new ExitCommand(shellState));
        commands.put(CHARS_COMMAND, new CharsCommand(shellState));
        commands.put(OUTPUT_COMMAND, new OutputCommand(shellState));
        commands.put(ASCII_ART_COMMAND, new AsciiArtCommand(shellState));
        commands.put(RESOLUTION_COMMAND, new ResCommand(shellState));
        commands.put(ADD_COMMAND, new AddCommand(shellState));
        commands.put(REMOVE_COMMAND, new RemoveCommand(shellState));
        return commands;
    }
}
