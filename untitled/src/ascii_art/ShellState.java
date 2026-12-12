package ascii_art;

import ascii_output.AsciiOutput;
import ascii_output.ConsoleAsciiOutput;
import image.Image;
import image.ImageProcessor;
import image_char_matching.SubImgCharMatcher;

import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;

public class ShellState {

    private static final int DEFAULT_RES = 2;
    private static final char[] DEFAULT_CHARSET =
            {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};

    private boolean isRunning;
    private AsciiOutput output;
    private final SubImgCharMatcher matcher;
    private final ImageProcessor processor;
    private final TreeSet<Character> charset;
    private int res;


    public ShellState(Image image) {
        this.isRunning = true;
        this.res = DEFAULT_RES;
        this.processor = new ImageProcessor(image);
        this.output = new ConsoleAsciiOutput();
        this.matcher = new SubImgCharMatcher(DEFAULT_CHARSET);
        this.charset = new TreeSet<>();
        for (char c : DEFAULT_CHARSET) {
            this.charset.add(c);
        }
    }
    public void stop(){
        isRunning = false;
    }
    public boolean isRunning(){
        return  isRunning;
    }
    public int getRes() {
        return res;
    }

    public void setRes(int res) {
        this.res = res;
    }

    public void addChar(char c) {
        if (charset.add(c)) {
            matcher.addChar(c);
        }
    }

    public void removeChar(char c) {
        if (charset.remove(c)) {
            matcher.removeChar(c);
        }
    }
    public AsciiOutput getOutput() {
        return output;
    }

    public void setOutput(AsciiOutput output) {
        this.output = output;
    }

    public SubImgCharMatcher getMatcher() {
        return matcher;
    }

    public ImageProcessor getProcessor() {
        return processor;
    }

    public Set<Character> getCharset() {

        return Collections.unmodifiableSet(charset);
    }
}
