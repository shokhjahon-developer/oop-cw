package model;

// The main contract for every hoodie in the shop.
// Plain hoodies and customised hoodies both follow it, so the rest of the
// program can work with any hoodie in the same way.
public interface Hoodie {

    String getDescription();

    double getPrice();

    // returns true if this customisation is already on the hoodie
    boolean hasCustomisation(String customisationName);
}
