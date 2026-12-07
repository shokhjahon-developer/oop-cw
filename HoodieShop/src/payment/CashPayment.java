package payment;

import util.PriceFormatter;

// Payment imitation by cash. It checks the amount and shows the change.
public class CashPayment implements PaymentMethod {

    private final double cashGiven;

    public CashPayment(double cashGiven) {
        this.cashGiven = cashGiven;
    }

    @Override
    public String getName() {
        return "Cash";
    }

    @Override
    public boolean pay(double amount) {
        if (cashGiven < amount) {
            System.out.println("Sorry, " + PriceFormatter.format(cashGiven) + " is not enough. You need "
                    + PriceFormatter.format(amount - cashGiven) + " more.");
            return false;
        }
        System.out.println("Paid " + PriceFormatter.format(amount) + " in cash. Your change is "
                + PriceFormatter.format(cashGiven - amount) + ".");
        return true;
    }
}