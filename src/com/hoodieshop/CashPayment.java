package com.hoodieshop;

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
            System.out.printf("Insufficient cash. Total due is $%.2f, but you gave $%.2f. Payment was not completed.%n", amount, cashGiven);
            return false;
        }

        double change = cashGiven - amount;
        System.out.printf("Cash payment accepted. Change due: $%.2f.%n", change);
        return true;
    }
}
