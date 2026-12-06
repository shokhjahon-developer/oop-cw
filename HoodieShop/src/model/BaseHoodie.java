package model;

// Parent class for all plain hoodies.
// It keeps the common data (type, base price, colour, size) and the common
// methods, so the child classes only need to give their own details.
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

    // each hoodie type has its own special feature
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
        // a hoodie always needs a colour, so black is used if nothing was given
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
        // a plain hoodie has no customisations yet
        return false;
    }
}
