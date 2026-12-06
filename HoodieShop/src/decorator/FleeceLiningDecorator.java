package decorator;

import model.Hoodie;

public class FleeceLiningDecorator extends HoodieDecorator {

    public static final String NAME = "Fleece lining";
    public static final double PRICE = 6.0;

    public FleeceLiningDecorator(Hoodie hoodie) {
        super(hoodie, NAME, PRICE);
    }

    @Override
    protected String getDetails() {
        return "Warm fleece lining inside";
    }
}
