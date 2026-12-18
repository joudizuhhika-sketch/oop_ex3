package ascii_art;

import java.util.HashMap;
import java.util.Map;

/**
 * Creates the commands supported by the interactive shell.
 */
public class CommandFactory {
    private static final String EXIT_CMD = "exit";
    private static final String CHARS_CMD = "chars";
    private static final String OUTPUT_CMD = "output";
    private static final String ASCII_ART_CMD = "asciiArt";
    private static final String RES_CMD = "res";
    private static final String ADD_CMD = "add";
    private static final String REMOVE_CMD = "remove";

    /**
     * Creates all built-in commands bound to the supplied shell state.
     *
     * @param shellState shared state used by the created commands
     * @return a map from command names to their implementations
     */
    public static Map<String, Command> addCommands(ShellState shellState) {
        HashMap<String, Command> commands = new HashMap<>();
        commands.put(EXIT_CMD, new ExitCommand(shellState));
        commands.put(CHARS_CMD, new CharsCommand(shellState));
        commands.put(OUTPUT_CMD, new OutputCommand(shellState));
        commands.put(ASCII_ART_CMD, new AsciiArtCommand(shellState));
        commands.put(RES_CMD, new ResCommand(shellState));
        commands.put(ADD_CMD, new AddCommand(shellState));
        commands.put(REMOVE_CMD, new RemoveCommand(shellState));
        return commands;
    }
}
