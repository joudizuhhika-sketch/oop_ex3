package image;

import java.awt.*;

/**
 * Splits a padded image into sub-images and computes their normalized brightness.
 *
 * @author Hudaifa and Joudi
 */
public class ImageProcessor {
    private static final double RED_WEIGHT = 0.2126;
    private static final double GREEN_WEIGHT = 0.7152;
    private static final double BLUE_WEIGHT = 0.0722;
    private static final double MAX_RGB = 255.0;
    private static final int UNINITIALIZED_RESOLUTION = -1;

    private final Image paddedImage;
    private double[][] brightnessMatrix;
    private int lastResolution = UNINITIALIZED_RESOLUTION;

    /**
     * Creates a processor for an image that has already been padded.
     *
     * @param paddedImage pre-padded image to process
     */
    public ImageProcessor(PaddedImage paddedImage) {
        this.paddedImage = paddedImage.getPaddedImage();
        this.brightnessMatrix = null;

    }

    /**
     * Returns the width of the internally padded image.
     *
     * @return padded image width in pixels
     */
    public int getWidth() {
        return paddedImage.getWidth();
    }

    /**
     * Returns the height of the internally padded image.
     *
     * @return padded image height in pixels
     */
    public int getHeight() {
        return paddedImage.getHeight();
    }

    // Divides the padded image into square sub-images at the requested resolution.
    private Image[][] divideImage(int resolution) {
        int columns = resolution;
        int subImageSize = getWidth() / resolution;
        int rows = getHeight() / subImageSize;
        Image[][] subImageArray = new Image[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                subImageArray[i][j] = extractSubImage(i * subImageSize,
                        j * subImageSize, subImageSize);
            }
        }
        return subImageArray;
    }

    // Copies the specified square region from the padded image into a new image.
    private Image extractSubImage(int startRow,
                                  int startColumn, int subImageSize) {
        Color[][] subPixelArray = new Color[subImageSize][subImageSize];
        for (int i = 0; i < subImageSize; i++) {
            for (int j = 0; j < subImageSize; j++) {
                subPixelArray[i][j] =
                        paddedImage.getPixel(startRow + i,
                                startColumn + j);
            }
        }
        return new Image(subPixelArray, subImageSize, subImageSize);
    }

    // Calculates weighted grayscale intensity for one pixel.
    private double calculatePixelGrayScale(Color pixel) {
        return (RED_WEIGHT * pixel.getRed() +
                GREEN_WEIGHT * pixel.getGreen() +
                BLUE_WEIGHT * pixel.getBlue());
    }

    // Calculates the normalized average brightness of a sub-image.
    private double calculateSubImageBrightness(Image subImage) {
        double totalBrightness = 0.0;
        int width = subImage.getWidth();
        int height = subImage.getHeight();
        int totalPixels = width * height;

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                Color pixel = subImage.getPixel(i, j);
                totalBrightness += calculatePixelGrayScale(pixel);
            }
        }
        return totalBrightness / (totalPixels * MAX_RGB);
    }

    /**
     * Computes normalized brightness for each sub-image at the requested resolution.
     *
     * @param resolution number of sub-image columns
     * @return a matrix of brightness values in the range from 0.0 to 1.0
     */
    public double[][] getBrightnessMatrix(int resolution) {
        if (brightnessMatrix != null && lastResolution == resolution) {
            return brightnessMatrix;
        }
        Image[][] subImages = divideImage(resolution);
        int rows = subImages.length;
        int columns = subImages[0].length;
        brightnessMatrix = new double[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                double brightness =
                        calculateSubImageBrightness(subImages[i][j]);
                brightnessMatrix[i][j] = brightness;
            }
        }
        this.lastResolution = resolution;
        return brightnessMatrix;
    }
}



