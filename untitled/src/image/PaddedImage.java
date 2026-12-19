package image;

import java.awt.*;

/**
 * Centers an image in a white canvas with power-of-two dimensions.
 */
public class PaddedImage {
    private final Image origImage;
    private int paddedWidth;
    private int paddedHeight;
    private Color[][] paddedPixelArray;
    private final Image paddedImage;

    /**
     * Creates a padded copy of the supplied image.
     *
     * @param image image to center and pad
     */
    public PaddedImage(Image image) {
        this.origImage = image;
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
        this.paddedImage = new Image(paddedPixelArray, paddedWidth, paddedHeight);
    }

    private void padAboveAndBelow() {
        int originalHeight = origImage.getHeight();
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
        int originalWidth = origImage.getWidth();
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
        int originalHeight = origImage.getHeight();
        int originalWidth = origImage.getWidth();
        int paddingHeight = (paddedHeight - originalHeight) / 2;
        int paddingWidth = (paddedWidth - originalWidth) / 2;

        for (int i = (paddedHeight - originalHeight) / 2; i < (paddedHeight - originalHeight) / 2 + originalHeight; i++) {
            for (int j = (paddedWidth - originalWidth) / 2; j < (paddedWidth - originalWidth) / 2 + originalWidth; j++) {
                paddedPixelArray[i][j] = origImage.getPixel(i - paddingHeight, j - paddingWidth);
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
        return paddedImage;
    }

}
