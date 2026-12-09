package com.hoodieshop;

import java.util.Stack;

public class HoodieCustomiser extends Subject {

    private Hoodie hoodie;
    private final Stack<Hoodie> history = new Stack<>();

    public HoodieCustomiser(Hoodie hoodie) {
        this.hoodie = hoodie;
    }

    public Hoodie getHoodie() {
        return hoodie;
    }

    public void announceHoodie(String title) {
        notifyObservers(title + "\n" + describeHoodie());
    }

    public boolean canAdd(String customisationName) {
        if (hoodie.hasCustomisation(customisationName)) {
            notifyObservers("You have already added this customisation (" + customisationName
                    + "). Each customisation can be added only once.");
            return false;
        }
        // print and initials go in the same place, so only one is allowed
        String other = null;
        if (customisationName.equals(PrintDecorator.NAME)) {
            other = EmbroideryDecorator.NAME;
        } else if (customisationName.equals(EmbroideryDecorator.NAME)) {
            other = PrintDecorator.NAME;
        }
        if (other != null && hoodie.hasCustomisation(other)) {
            notifyObservers("Sorry, a hoodie can have a front print or embroidered initials, but not both. "
                    + "Please undo the " + other.toLowerCase() + " first.");
            return false;
        }
        return true;
    }

    public boolean addPrint(String text) {
        if (!canAdd(PrintDecorator.NAME)) {
            return false;
        }
        apply(new PrintDecorator(hoodie, text));
        return true;
    }

    public boolean addEmbroidery(String initials) {
        if (!canAdd(EmbroideryDecorator.NAME)) {
            return false;
        }
        apply(new EmbroideryDecorator(hoodie, initials));
        return true;
    }

    public boolean addFleeceLining() {
        if (!canAdd(FleeceLiningDecorator.NAME)) {
            return false;
        }
        apply(new FleeceLiningDecorator(hoodie));
        return true;
    }

    public boolean addThumbHoles() {
        if (!canAdd(ThumbHolesDecorator.NAME)) {
            return false;
        }
        apply(new ThumbHolesDecorator(hoodie));
        return true;
    }

    public boolean undoLastCustomisation() {
        if (history.isEmpty()) {
            notifyObservers("There is nothing to undo. Your hoodie has no customisations yet.");
            return false;
        }
        String removedName = "";
        if (hoodie instanceof HoodieDecorator) {
            removedName = ((HoodieDecorator) hoodie).getName();
        }
        hoodie = history.pop();
        notifyObservers("Customisation removed: " + removedName + ".\n" + describeHoodie());
        return true;
    }

    private void apply(HoodieDecorator customisedHoodie) {
        history.push(hoodie);
        hoodie = customisedHoodie;
        notifyObservers("Customisation added: " + customisedHoodie.getName() + ".\n" + describeHoodie());
    }

    private String describeHoodie() {
        return "Your hoodie: " + hoodie.getDescription() + "\nPrice: " + PriceFormatter.format(hoodie.getPrice());
    }
}
