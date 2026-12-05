package ascii_art;

import image.ImageProcessor;
import image_char_matching.SubImgCharMatcher;

public class AsciiArtAlgorithm {
    private final int res;
    private final ImageProcessor imageProcessor;
    private final SubImgCharMatcher subImgCharMatcher;
    public AsciiArtAlgorithm(int res,
                             ImageProcessor imageProcessor,
                             SubImgCharMatcher subImgCharMatcher) {
        this.res = res;
        this.imageProcessor = imageProcessor;
        this.subImgCharMatcher = subImgCharMatcher;

    }
    public char[][] run(){
        double[][] brightnessMatrix = imageProcessor.getBrightnessMatrix(res);
        char [][] charMatrix = new char[brightnessMatrix.length][brightnessMatrix[0].length];



        for (int i = 0; i < brightnessMatrix.length; i++){
            for (int j = 0; j < brightnessMatrix[i].length; j++){
                double brightness = brightnessMatrix[i][j];
                char c = subImgCharMatcher.getCharByImageBrightness(brightness);
                charMatrix[i][j] = c;
            }
        }
        return charMatrix;
    }
}
