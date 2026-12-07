package payment;

import util.PriceFormatter;

// Payment imitation by bank card. No real money is taken.
public class CardPayment implements PaymentMethod {

    private final String cardNumber;

    public CardPayment(String cardNumber) {
        // spaces are removed, so "8600 1234 5678 9012" also works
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
        // only the last 4 digits are shown, like on a real receipt
        String lastDigits = cardNumber.substring(12);
        System.out.println("Paid " + PriceFormatter.format(amount) + " with the card ending in " + lastDigits + ".");
        return true;
    }
}