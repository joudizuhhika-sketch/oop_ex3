package ascii_art;

public class AsciiArtCommand extends AbstractCommand {

    private static final String ASCII_ART_EXCEPTION="Did not execute. Charset is too small.";
    private static final int MIN_CHARSET_SIZE = 2;

    public AsciiArtCommand(ShellState state) {
        super(state);
    }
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
