package com.hoodieshop;

// Factory pattern, creates the right type of hoodie
public class HoodieFactory {

    public static final String PULLOVER = "pullover";
    public static final String ZIP_UP = "zip-up";
    public static final String OVERSIZED = "oversized";

    public Hoodie createHoodie(String type, String colour, Size size) {
        if (PULLOVER.equals(type)) {
            return new PulloverHoodie(colour, size);
        } else if (ZIP_UP.equals(type)) {
            return new ZipUpHoodie(colour, size);
        } else if (OVERSIZED.equals(type)) {
            return new OversizedHoodie(colour, size);
        }
        throw new IllegalArgumentException("Unknown hoodie type: " + type);
    }
}
