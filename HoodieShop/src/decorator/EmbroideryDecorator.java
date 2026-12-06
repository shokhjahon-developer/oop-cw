package decorator;

import model.Hoodie;

public class EmbroideryDecorator extends HoodieDecorator {

    public static final String NAME = "Embroidered initials";
    public static final double PRICE = 8.0;
    public static final int MAX_LETTERS = 3;

    private final String initials;

    public EmbroideryDecorator(Hoodie hoodie, String initials) {
        super(hoodie, NAME, PRICE);
        this.initials = initials;
    }

    public String getInitials() {
        return initials;
    }

    @Override
    protected String getDetails() {
        return "Embroidered initials \"" + initials + "\" on the chest";
    }
}
