package com.hoodieshop;

import java.util.Locale;

public class PriceFormatter {

    // Locale.US always uses a dot, not a comma
    public static String format(double amount) {
        return String.format(Locale.US, "$%.2f", amount);
    }
}
