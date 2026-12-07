package payment;

public interface PaymentMethod {

    String getName();

    // returns true if the payment was successful
    boolean pay(double amount);
}