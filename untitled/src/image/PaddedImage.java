package image;

public class PaddedImage {
    private final Image image;

    PaddedImage(Image image){
        this.image = image;
    }

    private int closestPowerOfTwo(int n) {
        int power = 1;
        while (power < n) {
            power *= 2;
        }
        return power;
    }
}
