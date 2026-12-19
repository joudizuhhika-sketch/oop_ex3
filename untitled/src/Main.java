import ascii_art.AsciiArtAlgorithm;
import ascii_output.ConsoleAsciiOutput;
import image.Image;
import image.ImageProcessor;
import image.PaddedImage;
import image_char_matching.SubImgCharMatcher;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/**
 * Runs a sample ASCII-art conversion for the bundled image.
 *
 * @author Hudaifa and Joudi
 * @throws IOException if the sample image cannot be loaded
 */
public static void main() throws IOException {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Image image = new Image("cat.jpeg");
    PaddedImage paddedImage = new PaddedImage(image);
    ImageProcessor processor = new ImageProcessor(paddedImage);
    char[] charset = {'h', 'u', 'd', 'a', 'i', 'f', 'a'};
    SubImgCharMatcher matcher = new SubImgCharMatcher(charset);

    AsciiArtAlgorithm algorithm = new AsciiArtAlgorithm(40, processor, matcher);
    char[][] result = algorithm.run();

    // لازم يطبع بالضبط: [[m, o], [o, m]]
    System.out.println(Arrays.deepToString(result));

    // ولو بدك تشوفها عن طريق ConsoleAsciiOutput:
    new ConsoleAsciiOutput().out(result);
}
