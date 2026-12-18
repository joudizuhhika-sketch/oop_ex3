package image_char_matching;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Selects the character whose rendered brightness best matches an image region.
 */
public class SubImgCharMatcher {
    private final TreeMap<Double, TreeSet<Character>> brightnessMap = new TreeMap<>();
    private final HashMap<Character, Double> rawBrightnessCache = new HashMap<>();

    /**
     * Creates a matcher initialized with the supplied characters.
     *
     * @param chars characters available for matching
     */
    public SubImgCharMatcher(char[] chars) {
        for (char c : chars) {
            addChar(c);
        }
    }

    /**
     * Adds a character to the set of candidates.
     *
     * @param c character to add
     */
    public void addChar(char c) {
        double brightness = getOrCalculateBrightness(c);
        if (!brightnessMap.containsKey(brightness)) {
            brightnessMap.put(brightness, new TreeSet<>());
        }
        brightnessMap.get(brightness).add(c);
    }

    private double getOrCalculateBrightness(char c) {
        if (!rawBrightnessCache.containsKey(c)) {
            boolean[][] arr = CharConverter.convertToBoolArray(c);
            rawBrightnessCache.put(c, getBrightness(arr));
        }
        return rawBrightnessCache.get(c);
    }

    private double getBrightness(boolean[][] arr) {
        double whitePixels = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j]) {
                    whitePixels++;
                }
            }
        }
        return whitePixels / (arr.length * arr[0].length);
    }

    /**
     * Finds the candidate with brightness closest to the requested image brightness.
     *
     * @param brightness normalized image brightness, from 0.0 (dark) to 1.0 (light)
     * @return the closest matching character; ties are resolved by character order
     */
    public char getCharByImageBrightness(double brightness) {
        char c;
        double min = brightnessMap.firstKey();
        double max = brightnessMap.lastKey();
        double targetRaw = brightness * (max - min) + min;
        if (brightnessMap.containsKey(targetRaw)) {
            c = brightnessMap.get(targetRaw).first();
        } else {
            Double lowerKey = brightnessMap.lowerKey(targetRaw);
            Double higherKey = brightnessMap.higherKey(targetRaw);
            if (lowerKey == null) {
                c = brightnessMap.get(higherKey).first();
            } else if (higherKey == null) {
                c = brightnessMap.get(lowerKey).first();
            } else {
                double lowerDiff = Math.abs(lowerKey - targetRaw);
                double higherDiff = Math.abs(higherKey - targetRaw);
                if (lowerDiff < higherDiff) {
                    c = brightnessMap.get(lowerKey).first();
                } else if (higherDiff < lowerDiff) {
                    c = brightnessMap.get(higherKey).first();
                } else {
                    char lowerChar = brightnessMap.get(lowerKey).first();
                    char higherChar = brightnessMap.get(higherKey).first();
                    c = (char) Math.min(lowerChar, higherChar);
                }
            }
        }
        return c;
    }

    /**
     * Removes a character from the set of candidates if it is present.
     *
     * @param c character to remove
     */
    public void removeChar(char c) {

        if (!rawBrightnessCache.containsKey(c)) {
            return;
        }
        double brightness = getOrCalculateBrightness(c);
        if (brightnessMap.containsKey(brightness)) {
            TreeSet<Character> charSet = brightnessMap.get(brightness);
            charSet.remove(c);
            if (charSet.isEmpty()) {
                brightnessMap.remove(brightness);
            }
        }
    }
}

