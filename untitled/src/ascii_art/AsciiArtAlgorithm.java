package ascii_art;

import image.ImageProcessor;
import image_char_matching.SubImgCharMatcher;

/**
 * Converts image brightness values into characters at a selected resolution.
 *
 * @author Hudaifa and Joudi
 */
public class AsciiArtAlgorithm {
    private final int resolution;
    private final ImageProcessor imageProcessor;
    private final SubImgCharMatcher subImgCharMatcher;

    /**
     * Creates an algorithm using the supplied image processor and character matcher.
     *
     * @param resolution        number of character columns in the output
     * @param imageProcessor    processor that supplies image brightness values
     * @param subImgCharMatcher matcher used to select characters for brightness values
     */
    public AsciiArtAlgorithm(int resolution,
                             ImageProcessor imageProcessor,
                             SubImgCharMatcher subImgCharMatcher) {
        this.resolution = resolution;
        this.imageProcessor = imageProcessor;
        this.subImgCharMatcher = subImgCharMatcher;

    }

    /**
     * Generates the character matrix representing the processed image.
     *
     * @return the generated ASCII-art matrix
     */
    public char[][] run() {
        double[][] brightnessMatrix =
                imageProcessor.getBrightnessMatrix(resolution);
        char[][] charMatrix =
                new char[brightnessMatrix.length][brightnessMatrix[0].length];
        for (int i = 0; i < brightnessMatrix.length; i++) {
            for (int j = 0; j < brightnessMatrix[i].length; j++) {
                double brightness = brightnessMatrix[i][j];
                char c = subImgCharMatcher.getCharByImageBrightness(brightness);
                charMatrix[i][j] = c;
            }
        }
        return charMatrix;
    }
}
