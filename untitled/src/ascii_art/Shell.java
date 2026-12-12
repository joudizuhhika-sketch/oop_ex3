package ascii_art;

import image.Image;

import java.io.IOException;
import java.util.HashMap;


public class Shell {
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
            System.out.print(">>> ");
            String input = KeyboardInput.readLine();
            String[] split=input.split(" ");
            try {
                commands.get(split[0]).execute(split);
            }catch (CommandException exception){
                System.out.println(exception.getMessage());
            }
        }
    }

    private HashMap<String, Command> addCommands(ShellState shellState){
        HashMap<String, Command> commands = new HashMap<>();
        commands.put("exit", new ExitCommand(shellState));
        commands.put("chars", new CharsCommand(shellState));
        commands.put("output", new OutputCommand(shellState));
        commands.put("asciiArt", new AsciiArtCommand(shellState));
        commands.put("res", new ResCommand(shellState));
        return commands;
    }
}
