package ascii_art;

import image.Image;

import java.io.IOException;
import java.util.Map;


/**
 * Runs the interactive ASCII-art command shell.
 */
public class Shell {
    private static final String PROMPT = ">>> ";
    private static final String COMMAND_SPLIT = " ";
    private static final String INCORRECT_COMMAND_MSG =
            "Did not execute due to incorrect command.";

    /**
     * Starts the shell using the image path supplied as the first argument.
     *
     * @param args command-line arguments; the first entry is the image filename
     */
    public static void main(String[] args) {
        new Shell().run(args[0]);
    }

    /**
     * Loads the image and processes commands until the shell is stopped.
     *
     * @param imageName path to the image to render
     */
    public void run(String imageName) {
        Image image;
        try {
            image = new Image(imageName);
        } catch (IOException e) {
            return;
        }
        ShellState shellState = new ShellState(image);
        Map<String, Command> commands = CommandFactory.addCommands(shellState);
        while (shellState.isRunning()) {
            System.out.print(PROMPT);
            String input = KeyboardInput.readLine();
            String[] split = input.split(COMMAND_SPLIT);
            try {
                Command command = null;
                if (split.length > 0) {
                    command = commands.get(split[0]);
                }
                if (command == null) {
                    throw new CommandException(INCORRECT_COMMAND_MSG);
                }
                command.execute(split);
            } catch (CommandException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
}
