package ascii_art;

import java.util.TreeSet;

public class CharsCommand extends AbstractCommand {
    public CharsCommand(ShellState state) {
        super(state);
    }
    @Override
    public void execute(String[] args) {
        TreeSet<Character> charset=state.getCharset();
        if(charset.isEmpty()){
            return;
        }

        for (char c : charset){
            System.out.print(c+" ");
        }
        System.out.println();
    }

}
