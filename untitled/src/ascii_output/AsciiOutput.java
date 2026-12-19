package ascii_output;

/**
 * An object implementing this interface can output a 2D array of chars
 * in some fashion.
 *
 * @author Dan Nirel
 */
public interface AsciiOutput {
    /**
     * Outputs the specified two-dimensional array of characters.
     *
     * @param chars character matrix to output
     */
    void out(char[][] chars);
}
