package image;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * Stores image pixels and exposes basic image access operations.
 *
 * @author Dan Nirel
 */
public class Image {

    private final Color[][] pixelArray;
    private final int width;
    private final int height;

    /**
     * Loads an image from the given file.
     *
     * @param filename path to the image file
     * @throws IOException if the image cannot be read
     */
    public Image(String filename) throws IOException {
        BufferedImage im = ImageIO.read(new File(filename));
        width = im.getWidth();
        height = im.getHeight();

        pixelArray = new Color[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                pixelArray[i][j] = new Color(im.getRGB(j, i));
            }
        }
    }

    /**
     * Creates an image from a two-dimensional array of pixels.
     *
     * @param pixelArray pixel colors indexed by row and column
     * @param width      image width in pixels
     * @param height     image height in pixels
     */
    public Image(Color[][] pixelArray, int width, int height) {
        this.pixelArray = createPixelArrayCopy(pixelArray);
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the image width in pixels.
     *
     * @return image width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Returns the image height in pixels.
     *
     * @return image height
     */
    public int getHeight() {
        return height;
    }

    /**
     * Returns the color at the specified pixel coordinates.
     *
     * @param row    zero-based pixel row
     * @param column zero-based pixel column
     * @return color at the requested position
     */
    public Color getPixel(int row, int column) {
        return pixelArray[row][column];
    }

    /**
     * Saves the image as a JPEG file, appending the {@code .jpeg} extension.
     *
     * @param fileName destination path without the extension
     */
    public void saveImage(String fileName) {
        // Initialize BufferedImage, assuming Color[][] is already properly populated.
        BufferedImage bufferedImage = new BufferedImage(pixelArray[0].length, pixelArray.length,
                BufferedImage.TYPE_INT_RGB);
        // Set each pixel of the BufferedImage to the color from the Color[][].
        for (int x = 0; x < pixelArray.length; x++) {
            for (int y = 0; y < pixelArray[x].length; y++) {
                bufferedImage.setRGB(y, x, pixelArray[x][y].getRGB());
            }
        }
        File outputfile = new File(fileName + ".jpeg");
        try {
            ImageIO.write(bufferedImage, "jpeg", outputfile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Color[][] createPixelArrayCopy(Color[][] pixelArray) {
        Color[][] copy = new Color[pixelArray.length][pixelArray[0].length];
        for (int i = 0; i < pixelArray.length; i++) {
            for (int j = 0; j < pixelArray[i].length; j++) {
                copy[i][j] = pixelArray[i][j];
            }
        }
        return copy;
    }
}
