package factory;

import model.Hoodie;
import model.OversizedHoodie;
import model.PulloverHoodie;
import model.Size;
import model.ZipUpHoodie;

// Factory pattern (creational).
// The shop only says which type of hoodie it wants, and the factory decides
// which class to create. The shop itself never calls "new PulloverHoodie(...)".
public class HoodieFactory {

    public static final String PULLOVER = "pullover";
    public static final String ZIP_UP = "zip-up";
    public static final String OVERSIZED = "oversized";

    public Hoodie createHoodie(String type, String colour, Size size) {
        if (PULLOVER.equals(type)) {
            return new PulloverHoodie(colour, size);
        } else if (ZIP_UP.equals(type)) {
            return new ZipUpHoodie(colour, size);
        } else if (OVERSIZED.equals(type)) {
            return new OversizedHoodie(colour, size);
        }
        // this should not happen, because the menu only offers the three types above
        throw new IllegalArgumentException("Unknown hoodie type: " + type);
    }
}
