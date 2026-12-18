package ascii_art;

import java.util.Scanner;

/** Provides shared, trimmed line input from the standard input stream. */
class KeyboardInput
{
    private static ascii_art.KeyboardInput keyboardInputObject = null;
    private Scanner scanner;

    private KeyboardInput()
    {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Returns the lazily initialized keyboard input instance.
     *
     * @return the shared keyboard input instance
     */
    public static ascii_art.KeyboardInput getObject()
    {
        if(ascii_art.KeyboardInput.keyboardInputObject == null)
        {
            ascii_art.KeyboardInput.keyboardInputObject = new ascii_art.KeyboardInput();
        }
        return ascii_art.KeyboardInput.keyboardInputObject;
    }

    /**
     * Reads the next line from standard input and removes surrounding whitespace.
     *
     * @return the trimmed input line
     */
    public static String readLine()
    {
        return ascii_art.KeyboardInput.getObject().scanner.nextLine().trim();
    }
}