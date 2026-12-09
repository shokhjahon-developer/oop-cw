package com.hoodieshop;

// Decorator pattern, wraps a hoodie and adds one customisation
public abstract class HoodieDecorator implements Hoodie {

    private final Hoodie hoodie;
    private final String name;
    private final double extraPrice;

    public HoodieDecorator(Hoodie hoodie, String name, double extraPrice) {
        this.hoodie = hoodie;
        this.name = name;
        this.extraPrice = extraPrice;
    }

    protected abstract String getDetails();

    public String getName() {
        return name;
    }

    public double getExtraPrice() {
        return extraPrice;
    }

    @Override
    public String getDescription() {
        return hoodie.getDescription() + "\n   + " + getDetails() + " (+" + PriceFormatter.format(extraPrice) + ")";
    }

    @Override
    public double getPrice() {
        return hoodie.getPrice() + extraPrice;
    }

    @Override
    public boolean hasCustomisation(String customisationName) {
        if (name.equals(customisationName)) {
            return true;
        }
        return hoodie.hasCustomisation(customisationName);
    }
}
