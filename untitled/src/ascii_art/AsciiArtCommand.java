package ascii_art;

/** Generates ASCII art from the image and charset in the shell state. */
public class AsciiArtCommand extends AbstractCommand {

    private static final String ASCII_ART_EXCEPTION="Did not execute. Charset is too small.";
    private static final int MIN_CHARSET_SIZE = 2;

    /**
     * Creates an ASCII-art command for the given shell state.
     *
     * @param state shared shell state containing the image and output settings
     */
    public AsciiArtCommand(ShellState state) {
        super(state);
    }

    /**
     * Generates and outputs ASCII art using the current shell settings.
     *
     * @param args command-line tokens, including the command name
     * @throws CommandException if the configured character set is too small
     */
    @Override
    public void execute(String[] args) throws CommandException{
        if(state.getCharset().size()<MIN_CHARSET_SIZE){
            throw new CommandException(ASCII_ART_EXCEPTION);
        }
        AsciiArtAlgorithm algorithm = new AsciiArtAlgorithm(state.getRes()
                ,state.getProcessor(),
                state.getMatcher());
        char [][] asciiArt = algorithm.run();
        state.getOutput().out(asciiArt);
    }
}
