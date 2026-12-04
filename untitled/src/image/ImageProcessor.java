package image;

import image_char_matching.CharConverter;

import java.awt.*;

public class ImageProcessor {

    private static final double RED_WEIGHT = 0.2126;
    private static final double GREEN_WEIGHT = 0.7152;
    private static final double BLUE_WEIGHT = 0.0722;
    private static final double MAX_RGB = 255.0;

    private final Image paddedImage;
    private double[][] brightnessMatrix;

    public ImageProcessor(Image originalImage) {    //constructor
        this.paddedImage = new PaddedImage(originalImage).getPaddedImage();
        this.brightnessMatrix = null;
    }

    //general methods to help
    public int getWidth() {
        return paddedImage.getWidth();
    }

    public int getHeight() {
        return paddedImage.getHeight();
    }

    //Dividing the Image into sub-images of size res x res, and storing them in a 2D array
    public Image[][] divideImage(int res) {
        int cols = res;
        int rows = getHeight() / res;
        int subSize = getWidth() / res;

        Image[][] subImageArray = new Image[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Color[][] subPixelArray = new Color[subSize][subSize];
                for (int k = 0; k < subSize; k++) {
                    for (int l = 0; l < subSize; l++) {
                        subPixelArray[k][l] = paddedImage.getPixel(i * res + k, j * res + l);
                    }
                }
                subImageArray[i][j] = new Image(subPixelArray, subSize, subSize);
            }
        }
        return subImageArray;
    }

    //Calculating the brightness
    private double calculatePixelGrayScale  (Color pixel) {
        return (RED_WEIGHT * pixel.getRed() + GREEN_WEIGHT * pixel.getGreen() + BLUE_WEIGHT * pixel.getBlue()) / MAX_RGB;
    }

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

    public double[][] getBrightnessMatrix(int res) {
        Image[][] subImages = divideImage(res);
        int rows = subImages.length;
        int cols = subImages[0].length;
        brightnessMatrix = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                double brightness = calculateSubImageBrightness(subImages[i][j]);
                brightnessMatrix[i][j] = brightness;
            }
        }
        return brightnessMatrix;
    }

}




