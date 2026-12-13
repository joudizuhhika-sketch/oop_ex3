package ascii_art;

import image.Image;

import java.io.IOException;
import java.util.HashMap;


public class Shell {
    private static final String PROMPT = ">>> ";
    private static final String COMMAND_SPLIT = " ";
    private static final String INCORRECT_COMMAND_MSG =
            "Did not execute due to incorrect command.";
    private static final String EXIT_CMD = "exit";
    private static final String CHARS_CMD = "chars";
    private static final String OUTPUT_CMD = "output";
    private static final String ASCII_ART_CMD = "asciiArt";
    private static final String RES_CMD = "res";
    private static final String ADD_CMD = "add";
    private static final String REMOVE_CMD = "remove";
    private HashMap<String, Command> commands;
    public static void main(String[] args) {
        new Shell().run(args[0]);
    }



    public void run(String imageName)  {
        Image image;
        try {
            image = new Image(imageName);
        } catch (IOException e) {
            return;
        }

        ShellState shellState = new ShellState(image);
        commands = addCommands(shellState);
        //still need fixing
        while (shellState.isRunning()){
            System.out.print(PROMPT);
            String input = KeyboardInput.readLine();
            String[] split=input.split(COMMAND_SPLIT);
            try {
                Command command = null;
                if (split.length > 0) {
                    command = commands.get(split[0]);
                }
                if (command == null) {
                    throw new CommandException(INCORRECT_COMMAND_MSG);
                }
                command.execute(split);
            } catch (CommandException exception){
                System.out.println(exception.getMessage());
            }
        }
    }

    private HashMap<String, Command> addCommands(ShellState shellState){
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
