package decorator;

import model.Hoodie;

public class PrintDecorator extends HoodieDecorator {

    public static final String NAME = "Front print";
    public static final double PRICE = 5.0;
    public static final int MAX_LENGTH = 15;

    private final String text;

    public PrintDecorator(Hoodie hoodie, String text) {
        super(hoodie, NAME, PRICE);
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    protected String getDetails() {
        return "Front print \"" + text + "\"";
    }
}
