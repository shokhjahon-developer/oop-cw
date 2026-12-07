package order;

import model.Hoodie;
import observer.Subject;
import util.PriceFormatter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// One customer order. It can hold several hoodies.
// It extends Subject, so every change is sent to the observers as a notification.
public class Order extends Subject {

    private final int orderNumber;
    private final String customerName;
    private final List<Hoodie> items = new ArrayList<>();
    private OrderStatus status;

    public Order(String customerName) {
        // a random 4-digit number is enough for an imitation
        this.orderNumber = 1000 + new Random().nextInt(9000);
        this.customerName = customerName;
        this.status = OrderStatus.NEW;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public int getItemCount() {
        return items.size();
    }

    public boolean addItem(Hoodie hoodie) {
        if (status != OrderStatus.NEW) {
            notifyObservers("Sorry, this order is already " + status.name().toLowerCase()
                    + ", so new hoodies can not be added.");
            return false;
        }
        items.add(hoodie);
        notifyObservers("The hoodie was added to your order.\n"
                + "Hoodies in the order: " + items.size() + ". Total: " + PriceFormatter.format(getTotal()));
        return true;
    }

    // number starts from 1, the same as in the order summary
    public boolean removeItem(int number) {
        if (status != OrderStatus.NEW) {
            notifyObservers("Sorry, this order is already " + status.name().toLowerCase()
                    + ", so it can not be changed.");
            return false;
        }
        if (number < 1 || number > items.size()) {
            notifyObservers("There is no hoodie with number " + number + " in your order.");
            return false;
        }
        items.remove(number - 1);
        notifyObservers("Hoodie number " + number + " was removed from your order.\n"
                + "Hoodies in the order: " + items.size() + ". Total: " + PriceFormatter.format(getTotal()));
        return true;
    }

    public double getTotal() {
        double total = 0;
        // each hoodie gives its own price, plain or customised (polymorphism)
        for (Hoodie hoodie : items) {
            total += hoodie.getPrice();
        }
        return total;
    }

    public boolean place() {
        if (status != OrderStatus.NEW) {
            notifyObservers("This order has already been " + status.name().toLowerCase() + ".");
            return false;
        }
        if (items.isEmpty()) {
            notifyObservers("Your order is empty. Please add at least one hoodie first.");
            return false;
        }
        status = OrderStatus.PLACED;
        notifyObservers("Order #" + orderNumber + " has been placed. Amount to pay: "
                + PriceFormatter.format(getTotal()));
        return true;
    }

    public boolean confirmPayment(String paymentName) {
        if (status != OrderStatus.PLACED) {
            notifyObservers("The order must be placed before it can be paid.");
            return false;
        }
        status = OrderStatus.PAID;
        notifyObservers("Thank you, " + customerName + "! Order #" + orderNumber + " has been paid by "
                + paymentName.toLowerCase() + ". Your hoodies will be ready soon.");
        return true;
    }

    public boolean cancel() {
        if (status == OrderStatus.PAID) {
            notifyObservers("Sorry, order #" + orderNumber + " has already been paid and can not be cancelled.");
            return false;
        }
        if (status == OrderStatus.CANCELLED) {
            notifyObservers("Order #" + orderNumber + " has already been cancelled.");
            return false;
        }
        status = OrderStatus.CANCELLED;
        notifyObservers("Order #" + orderNumber + " has been cancelled.");
        return true;
    }

    public String getSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Order #").append(orderNumber)
                .append(" for ").append(customerName)
                .append(" (").append(status.name().toLowerCase()).append(")\n");
        if (items.isEmpty()) {
            summary.append("Your order is empty.\n");
        }
        for (int i = 0; i < items.size(); i++) {
            Hoodie hoodie = items.get(i);
            summary.append(i + 1).append(". ").append(hoodie.getDescription())
                    .append("\n   Price: ").append(PriceFormatter.format(hoodie.getPrice())).append("\n");
        }
        summary.append("Total: ").append(PriceFormatter.format(getTotal()));
        return summary.toString();
    }
}