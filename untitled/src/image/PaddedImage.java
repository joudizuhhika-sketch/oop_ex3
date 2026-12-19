package image;

import java.awt.*;

/**
 * Centers an image in a white canvas with power-of-two dimensions.
 *
 * @author Hudaifa and Joudi
 */
public class PaddedImage {
    private static final int PADDING_SPLIT_COUNT = 2;
    private static final int INITIAL_POWER_OF_TWO = 1;
    private static final int POWER_OF_TWO_MULTIPLIER = 2;

    private final Image originalImage;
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
        this.originalImage = image;
        this.paddedWidth = closestPowerOfTwo(image.getWidth());
        this.paddedHeight = closestPowerOfTwo(image.getHeight());
        this.paddedPixelArray = new Color[paddedHeight][paddedWidth];

        if (paddedHeight > image.getHeight()) {
            padVertical();
        }
        if (paddedWidth > image.getWidth()) {
            padHorizontal();
        }
        setOriginalPixels();
        this.paddedImage = new Image(paddedPixelArray, paddedWidth, paddedHeight);
    }

    // Adds white rows above and below the original image.
    private void padVertical() {
        int originalHeight = originalImage.getHeight();
        int padding = (paddedHeight - originalHeight) / PADDING_SPLIT_COUNT;

        for (int i = 0; i < padding; i++) {
            for (int j = 0; j < paddedWidth; j++) {
                paddedPixelArray[i][j] = Color.WHITE;
            }
        }
        for (int i = padding + originalHeight; i < paddedHeight; i++) {
            for (int j = 0; j < paddedWidth; j++) {
                paddedPixelArray[i][j] = Color.WHITE;
            }
        }
    }

    // Adds white columns to the left and right of the original image.
    private void padHorizontal() {
        int originalWidth = originalImage.getWidth();
        int padding = (paddedWidth - originalWidth) / PADDING_SPLIT_COUNT;

        for (int i = 0; i < paddedHeight; i++) {
            for (int j = 0; j < padding; j++) {
                paddedPixelArray[i][j] = Color.WHITE;
            }
        }
        for (int i = 0; i < paddedHeight; i++) {
            for (int j = padding + originalWidth; j < paddedWidth; j++) {
                paddedPixelArray[i][j] = Color.WHITE;
            }
        }
    }

    // Copies original pixels into the center of the padded pixel matrix.
    private void setOriginalPixels() {
        int originalHeight = originalImage.getHeight();
        int originalWidth = originalImage.getWidth();
        int paddingHeight = (paddedHeight - originalHeight) / PADDING_SPLIT_COUNT;
        int paddingWidth = (paddedWidth - originalWidth) / PADDING_SPLIT_COUNT;

        for (int i = paddingHeight; i < paddingHeight + originalHeight; i++) {
            for (int j = paddingWidth; j < paddingWidth + originalWidth; j++) {
                paddedPixelArray[i][j] = originalImage.getPixel(i - paddingHeight, j - paddingWidth);
            }
        }
    }

    // Returns the smallest power of two greater than or equal to the input.
    private int closestPowerOfTwo(int dimension) {
        int power = INITIAL_POWER_OF_TWO;
        while (power < dimension) {
            power *= POWER_OF_TWO_MULTIPLIER;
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
