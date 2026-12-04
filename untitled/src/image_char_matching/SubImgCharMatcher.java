package image_char_matching;

import java.util.TreeMap;
import java.util.TreeSet;

public class SubImgCharMatcher{
    private final TreeMap<Double, TreeSet<Character>> brightnessMap  = new TreeMap<>();

    public SubImgCharMatcher(char[] chars) {
        for(char c : chars) {
           addChar(c);
        }
    }
    public void addChar(char c) {
        boolean[][] arr = CharConverter.convertToBoolArray(c);
        double brightness = getBrightness(arr);
        if(!brightnessMap.containsKey(brightness)) {
            brightnessMap.put(brightness, new TreeSet<>());
        }
        brightnessMap.get(brightness).add(c);
    }

    private double getBrightness(boolean[][] arr) {
        double whitePixels = 0;

        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[i].length; j++) {
                if(arr[i][j]) {
                    whitePixels++;
                }
            }
        }
        return whitePixels / (arr.length * arr[0].length);
    }

    public char getCharByImageBrightness(double brightness) {
        char c;
        if (brightnessMap.containsKey(brightness)) {
            c = brightnessMap.get(brightness).first();
        } else {
            Double lowerKey = brightnessMap.lowerKey(brightness);
            Double higherKey = brightnessMap.higherKey(brightness);
            if (lowerKey == null) {
                c = brightnessMap.get(higherKey).first();
            } else if (higherKey == null) {
                c = brightnessMap.get(lowerKey).first();
            } else {
                double lowerDiff = Math.abs(lowerKey - brightness);
                double higherDiff = Math.abs(higherKey - brightness);
                if (lowerDiff <= higherDiff) {
                    c = brightnessMap.get(lowerKey).first();
                } else {
                    c = brightnessMap.get(higherKey).first();
                }
            }
        }
        return c;
    }

    public void removeChar(char c){
        boolean[][] arr = CharConverter.convertToBoolArray(c);
        double brightness = getBrightness(arr);
        if(brightnessMap.containsKey(brightness)) {
            TreeSet<Character> charSet = brightnessMap.get(brightness);
            charSet.remove(c);
            if(charSet.isEmpty()) {
                brightnessMap.remove(brightness);
            }
        }
    }
}

