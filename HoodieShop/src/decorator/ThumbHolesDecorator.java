package decorator;

import model.Hoodie;

public class ThumbHolesDecorator extends HoodieDecorator {

    public static final String NAME = "Thumb holes";
    public static final double PRICE = 2.0;

    public ThumbHolesDecorator(Hoodie hoodie) {
        super(hoodie, NAME, PRICE);
    }

    @Override
    protected String getDetails() {
        return "Thumb holes in the sleeves";
    }
}
