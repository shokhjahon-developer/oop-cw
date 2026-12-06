package util;

import java.util.Locale;

public class PriceFormatter {

    // Locale.US makes sure the price always has a dot, for example $25.00,
    // even on a computer where the language settings use a comma
    public static String format(double amount) {
        return String.format(Locale.US, "$%.2f", amount);
    }
}
