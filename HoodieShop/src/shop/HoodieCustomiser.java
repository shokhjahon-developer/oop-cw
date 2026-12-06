package shop;

import decorator.EmbroideryDecorator;
import decorator.FleeceLiningDecorator;
import decorator.HoodieDecorator;
import decorator.PrintDecorator;
import decorator.ThumbHolesDecorator;
import model.Hoodie;
import observer.Subject;
import util.PriceFormatter;

import java.util.Stack;

// Adds and removes customisations for one hoodie.
// Every time the hoodie changes, the observers get a notification.
public class HoodieCustomiser extends Subject {

    private Hoodie hoodie;
    // older versions of the hoodie, used for undo
    private final Stack<Hoodie> history = new Stack<>();

    public HoodieCustomiser(Hoodie hoodie) {
        this.hoodie = hoodie;
    }

    public Hoodie getHoodie() {
        return hoodie;
    }

    // sends a notification with the current hoodie and its price
    public void announceHoodie(String title) {
        notifyObservers(title + "\n" + describeHoodie());
    }

    // checks the rules before a customisation is added
    public boolean canAdd(String customisationName) {
        if (hoodie.hasCustomisation(customisationName)) {
            notifyObservers("You have already added this customisation (" + customisationName
                    + "). Each customisation can be added only once.");
            return false;
        }
        // a front print and embroidered initials go in the same place, so only one is allowed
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
        // go back to the hoodie as it was before the last customisation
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
