package com.hoodieshop;

public class ZipUpHoodie extends BaseHoodie {

    public ZipUpHoodie(String colour, Size size) {
        super("zip-up hoodie", 30.0, colour, size);
    }

    @Override
    public String getFeature() {
        return "a full front zip";
    }
}
