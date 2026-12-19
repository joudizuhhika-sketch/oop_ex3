package ascii_art;

import ascii_output.AsciiOutput;
import ascii_output.ConsoleAsciiOutput;
import image.Image;
import image.ImageProcessor;
import image.PaddedImage;
import image_char_matching.SubImgCharMatcher;

import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;

/**
 * Holds mutable configuration and services shared by shell commands.
 *
 * @author Hudaifa and Joudi
 */
public class ShellState {

    private static final int DEFAULT_RESOLUTION = 2;
    private static final char[] DEFAULT_CHARSET =
            {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};

    private boolean isRunning;
    private AsciiOutput output;
    private final SubImgCharMatcher matcher;
    private final ImageProcessor processor;
    private final TreeSet<Character> charset;
    private int resolution;


    /**
     * Initializes shell state with default resolution, charset, and console output.
     *
     * @param image image to be processed by the shell
     */
    public ShellState(Image image) {
        this.isRunning = true;
        this.resolution = DEFAULT_RESOLUTION;
        PaddedImage paddedImage = new PaddedImage(image);
        this.processor = new ImageProcessor(paddedImage);
        this.output = new ConsoleAsciiOutput();
        this.matcher = new SubImgCharMatcher(DEFAULT_CHARSET);
        this.charset = new TreeSet<>();
        for (char c : DEFAULT_CHARSET) {
            this.charset.add(c);
        }
    }

    /**
     * Stops the shell's command loop.
     */
    public void stop() {
        isRunning = false;
    }

    /**
     * Indicates whether the shell should continue accepting commands.
     *
     * @return {@code true} while the shell is running
     */
    public boolean isRunning() {
        return isRunning;
    }

    /**
     * Returns the current number of character columns.
     *
     * @return the current resolution
     */
    public int getResolution() {
        return resolution;
    }

    /**
     * Sets the number of character columns.
     *
     * @param resolution new character-column resolution
     */
    public void setResolution(int resolution) {
        this.resolution = resolution;
    }

    /**
     * Adds a character to the charset and matcher if it is not already present.
     *
     * @param c character to add
     */
    public void addChar(char c) {
        if (charset.add(c)) {
            matcher.addChar(c);
        }
    }

    /**
     * Removes a character from the charset and matcher if it is present.
     *
     * @param c character to remove
     */
    public void removeChar(char c) {
        if (charset.remove(c)) {
            matcher.removeChar(c);
        }
    }

    /**
     * Returns the currently selected output destination.
     *
     * @return the active ASCII output implementation
     */
    public AsciiOutput getOutput() {
        return output;
    }

    /**
     * Selects the output destination used by the shell.
     *
     * @param output output implementation to use
     */
    public void setOutput(AsciiOutput output) {
        this.output = output;
    }

    /**
     * Returns the character matcher maintained for the current charset.
     *
     * @return the shell's character matcher
     */
    public SubImgCharMatcher getMatcher() {
        return matcher;
    }

    /**
     * Returns the image processor for the shell's image.
     *
     * @return the shell's image processor
     */
    public ImageProcessor getProcessor() {
        return processor;
    }

    /**
     * Returns an unmodifiable view of the current character set.
     *
     * @return the current character set
     */
    public Set<Character> getCharset() {

        return Collections.unmodifiableSet(charset);
    }
}
