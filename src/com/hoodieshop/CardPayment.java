package com.hoodieshop;

public class CardPayment implements PaymentMethod {

    private final String cardNumber;

    public CardPayment(String cardNumber) {
        if (cardNumber == null) {
            this.cardNumber = "";
        } else {
            this.cardNumber = cardNumber.replace(" ", "");
        }
    }

    @Override
    public String getName() {
        return "Card";
    }

    @Override
    public boolean pay(double amount) {
        if (!cardNumber.matches("\\d{16}")) {
            System.out.println("The card number must have exactly 16 digits. The payment was not made.");
            return false;
        }
        String lastDigits = cardNumber.substring(12);
        System.out.println("Paid " + PriceFormatter.format(amount) + " with the card ending in " + lastDigits + ".");
        return true;
    }
}
