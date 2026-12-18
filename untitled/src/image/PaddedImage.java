package image;

import java.awt.*;

/**
 * Centers an image in a white canvas with power-of-two dimensions.
 */
public class PaddedImage {
    private final Image image;
    private int paddedWidth;
    private int paddedHeight;
    private Color[][] paddedPixelArray;

    /**
     * Creates a padded copy of the supplied image.
     *
     * @param image image to center and pad
     */
    public PaddedImage(Image image) {
        this.image = image;
        this.paddedWidth = closestPowerOfTwo(image.getWidth());
        this.paddedHeight = closestPowerOfTwo(image.getHeight());
        this.paddedPixelArray = new Color[paddedHeight][paddedWidth];

        if (paddedHeight > image.getHeight()) {
            padAboveAndBelow();
        }
        if (paddedWidth > image.getWidth()) {
            padLeftAndRight();
        }
        setOGPixels();
    }

    private void padAboveAndBelow() {
        int originalHeight = image.getHeight();
        int padding = (paddedHeight - originalHeight) / 2;

        for (int i = 0; i < padding; i++) {  //top padding
            for (int j = 0; j < paddedWidth; j++) {
                paddedPixelArray[i][j] = Color.WHITE;
            }
        }
        for (int i = padding + originalHeight; i < paddedHeight; i++) {  //bottom padding
            for (int j = 0; j < paddedWidth; j++) {
                paddedPixelArray[i][j] = Color.WHITE;
            }
        }
    }

    private void padLeftAndRight() {
        int originalWidth = image.getWidth();
        int padding = (paddedWidth - originalWidth) / 2;

        for (int i = 0; i < paddedHeight; i++) {  //left padding
            for (int j = 0; j < padding; j++) {
                paddedPixelArray[i][j] = Color.WHITE;
            }
        }
        for (int i = 0; i < paddedHeight; i++) {    //right padding
            for (int j = padding + originalWidth; j < paddedWidth; j++) {
                paddedPixelArray[i][j] = Color.WHITE;
            }
        }
    }

    private void setOGPixels() {
        int originalHeight = image.getHeight();
        int originalWidth = image.getWidth();
        int paddingHeight = (paddedHeight - originalHeight) / 2;
        int paddingWidth = (paddedWidth - originalWidth) / 2;

        for (int i = (paddedHeight - originalHeight) / 2; i < (paddedHeight - originalHeight) / 2 + originalHeight; i++) {
            for (int j = (paddedWidth - originalWidth) / 2; j < (paddedWidth - originalWidth) / 2 + originalWidth; j++) {
                paddedPixelArray[i][j] = image.getPixel(i - paddingHeight, j - paddingWidth);
            }
        }
    }

    private int closestPowerOfTwo(int n) {
        int power = 1;
        while (power < n) {
            power *= 2;
        }
        return power;
    }

    /**
     * Returns the image containing the original pixels and white padding.
     *
     * @return the padded image
     */
    public Image getPaddedImage() {
        return new Image(paddedPixelArray, paddedWidth, paddedHeight);
    }

}
