package ascii_art;

import image.Image;

import java.io.IOException;
import java.util.HashMap;


public class Shell {
    private HashMap<String, Command> commands;
    public static void main(String[] args)  {

        new Shell().run(args[0]);

    }

    public void run(String imageName) {
        Image image;
        try {
            image = new Image(imageName);
        } catch (IOException e) {
            return;
        }


        String input = KeyboardInput.readLine();

    }
}
