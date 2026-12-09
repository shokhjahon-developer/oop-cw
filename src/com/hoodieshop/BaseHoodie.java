package com.hoodieshop;

public abstract class BaseHoodie implements Hoodie {

    private final String typeName;
    private final double basePrice;
    private String colour;
    private Size size;

    public BaseHoodie(String typeName, double basePrice, String colour, Size size) {
        this.typeName = typeName;
        this.basePrice = basePrice;
        setColour(colour);
        setSize(size);
    }

    public abstract String getFeature();

    public String getTypeName() {
        return typeName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        if (colour == null || colour.trim().isEmpty()) {
            this.colour = "Black";
        } else {
            this.colour = colour.trim();
        }
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        if (size == null) {
            this.size = Size.MEDIUM;
        } else {
            this.size = size;
        }
    }

    @Override
    public String getDescription() {
        return colour + " " + typeName + " with " + getFeature() + ", size " + size.getLabel();
    }

    @Override
    public double getPrice() {
        return basePrice + size.getExtraPrice();
    }

    @Override
    public boolean hasCustomisation(String customisationName) {
        return false;
    }
}
