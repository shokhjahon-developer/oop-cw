package com.hoodieshop;

public class OversizedHoodie extends BaseHoodie {

    public OversizedHoodie(String colour, Size size) {
        super("oversized hoodie", 32.0, colour, size);
    }

    @Override
    public String getFeature() {
        return "a loose, relaxed fit";
    }
}
