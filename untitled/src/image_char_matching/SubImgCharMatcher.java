package image_char_matching;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Selects the character whose rendered brightness best matches an image region.
 *
 * @author Hudaifa and Joudi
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

    // Returns a cached character brightness or renders and caches it on first use.
    private double getOrCalculateBrightness(char c) {
        if (!rawBrightnessCache.containsKey(c)) {
            boolean[][] charBoolArray = CharConverter.convertToBoolArray(c);
            rawBrightnessCache.put(c, getBrightness(charBoolArray));
        }
        return rawBrightnessCache.get(c);
    }

    // Calculates the fraction of white pixels in the rendered character.
    private double getBrightness(boolean[][] charBoolArray) {
        double whitePixels = 0;

        for (int i = 0; i < charBoolArray.length; i++) {
            for (int j = 0; j < charBoolArray[i].length; j++) {
                if (charBoolArray[i][j]) {
                    whitePixels++;
                }
            }
        }
        return whitePixels / (charBoolArray.length * charBoolArray[0].length);
    }

    /**
     * Finds the candidate with brightness closest to the requested image brightness.
     *
     * @param brightness normalized image brightness, from 0.0 (dark) to 1.0 (light)
     * @return the closest matching character; ties are resolved by character order
     */
    public char getCharByImageBrightness(double brightness) {
        double min = brightnessMap.firstKey();
        double max = brightnessMap.lastKey();
        double targetBrightness = brightness * (max - min) + min;
        Map.Entry<Double, TreeSet<Character>> lowerEntry = brightnessMap.floorEntry(targetBrightness);
        Map.Entry<Double, TreeSet<Character>> higherEntry = brightnessMap.ceilingEntry(targetBrightness);
        if (lowerEntry == null) {
            return higherEntry.getValue().first();
        }
        if (higherEntry == null) {
            return lowerEntry.getValue().first();
        }
        double lowerDifference = Math.abs(lowerEntry.getKey() - targetBrightness);
        double higherDifference = Math.abs(higherEntry.getKey() - targetBrightness);
        if (lowerDifference < higherDifference) {
            return lowerEntry.getValue().first();
        }
        if (higherDifference < lowerDifference) {
            return higherEntry.getValue().first();
        }
        return (char) Math.min(lowerEntry.getValue().first(), higherEntry.getValue().first());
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

