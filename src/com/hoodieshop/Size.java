package com.hoodieshop;

public enum Size {
    SMALL("Small (S)", 0.0),
    MEDIUM("Medium (M)", 0.0),
    LARGE("Large (L)", 2.0),
    EXTRA_LARGE("Extra large (XL)", 4.0);

    private final String label;
    private final double extraPrice;

    Size(String label, double extraPrice) {
        this.label = label;
        this.extraPrice = extraPrice;
    }

    public String getLabel() {
        return label;
    }

    public double getExtraPrice() {
        return extraPrice;
    }
}
