package com.hoodieshop;

public class PulloverHoodie extends BaseHoodie {

    public PulloverHoodie(String colour, Size size) {
        super("pullover hoodie", 25.0, colour, size);
    }

    @Override
    public String getFeature() {
        return "a kangaroo pocket";
    }
}
