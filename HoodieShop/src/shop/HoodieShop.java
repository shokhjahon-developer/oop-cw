package shop;

import decorator.EmbroideryDecorator;
import decorator.FleeceLiningDecorator;
import decorator.PrintDecorator;
import decorator.ThumbHolesDecorator;
import factory.HoodieFactory;
import model.Hoodie;
import model.Size;
import observer.ScreenNotifier;
import observer.SmsNotifier;
import order.Order;
import order.OrderStatus;
import payment.CardPayment;
import payment.CashPayment;
import payment.PaymentMethod;
import util.InputHelper;
import util.PriceFormatter;

public class HoodieShop {

    private static final String[] COLOURS = {"Black", "White", "Grey", "Navy", "Beige"};

    private final InputHelper input = new InputHelper();
    private final HoodieFactory factory = new HoodieFactory();
    private final ScreenNotifier screenNotifier = new ScreenNotifier();
    private Order order;
    private String customerName;

    public void start() {
        System.out.println("=====================================");
        System.out.println("      Welcome to the Hoodie Shop!");
        System.out.println("=====================================");
        customerName = input.readLine("What is your name? ");
        System.out.println("Nice to meet you, " + customerName + "!");
        startNewOrder();

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("--- Main menu ---");
            System.out.println("1. Design a new hoodie");
            System.out.println("2. View my order");
            System.out.println("3. Remove a hoodie from my order");
            System.out.println("4. Checkout and pay");
            System.out.println("5. Cancel my order");
            System.out.println("6. Exit");
            int choice = input.readChoice("Choose an option (1-6): ", 1, 6);
            switch (choice) {
                case 1:
                    designHoodie();
                    break;
                case 2:
                    System.out.println();
                    System.out.println(order.getSummary());
                    break;
                case 3:
                    removeHoodie();
                    break;
                case 4:
                    running = checkout();
                    break;
                case 5:
                    running = cancelOrder();
                    break;
                default:
                    running = !confirmExit();
                    break;
            }
        }
        System.out.println();
        System.out.println("Thank you for visiting the Hoodie Shop. Goodbye!");
    }

    private void startNewOrder() {
        order = new Order(customerName);
        order.addObserver(screenNotifier);
    }

    private void designHoodie() {
        System.out.println();
        System.out.println("--- Step 1: Hoodie type ---");
        System.out.println("1. Pullover hoodie (" + PriceFormatter.format(25) + ")");
        System.out.println("2. Zip-up hoodie (" + PriceFormatter.format(30) + ")");
        System.out.println("3. Oversized hoodie (" + PriceFormatter.format(32) + ")");
        int typeChoice = input.readChoice("Choose a type (1-3): ", 1, 3);
        String type;
        if (typeChoice == 1) {
            type = HoodieFactory.PULLOVER;
        } else if (typeChoice == 2) {
            type = HoodieFactory.ZIP_UP;
        } else {
            type = HoodieFactory.OVERSIZED;
        }

        System.out.println();
        System.out.println("--- Step 2: Colour ---");
        for (int i = 0; i < COLOURS.length; i++) {
            System.out.println((i + 1) + ". " + COLOURS[i]);
        }
        String colour = COLOURS[input.readChoice("Choose a colour (1-" + COLOURS.length + "): ", 1, COLOURS.length) - 1];

        System.out.println();
        System.out.println("--- Step 3: Size ---");
        Size[] sizes = Size.values();
        for (int i = 0; i < sizes.length; i++) {
            String extra = sizes[i].getExtraPrice() > 0 ? " (+" + PriceFormatter.format(sizes[i].getExtraPrice()) + ")" : "";
            System.out.println((i + 1) + ". " + sizes[i].getLabel() + extra);
        }
        Size size = sizes[input.readChoice("Choose a size (1-" + sizes.length + "): ", 1, sizes.length) - 1];

        // the factory creates the right hoodie class, the shop only works with the Hoodie interface
        Hoodie hoodie = factory.createHoodie(type, colour, size);
        HoodieCustomiser customiser = new HoodieCustomiser(hoodie);
        customiser.addObserver(screenNotifier);
        customiser.announceHoodie("Your hoodie has been created.");

        customiseHoodie(customiser);
    }

    private void customiseHoodie(HoodieCustomiser customiser) {
        while (true) {
            System.out.println();
            System.out.println("--- Step 4: Customisations ---");
            System.out.println("1. Front print (+" + PriceFormatter.format(PrintDecorator.PRICE) + ")");
            System.out.println("2. Embroidered initials (+" + PriceFormatter.format(EmbroideryDecorator.PRICE) + ")");
            System.out.println("3. Fleece lining (+" + PriceFormatter.format(FleeceLiningDecorator.PRICE) + ")");
            System.out.println("4. Thumb holes (+" + PriceFormatter.format(ThumbHolesDecorator.PRICE) + ")");
            System.out.println("5. Undo the last customisation");
            System.out.println("6. Add this hoodie to my order");
            System.out.println("7. Discard this hoodie");
            int choice = input.readChoice("Choose an option (1-7): ", 1, 7);
            switch (choice) {
                case 1:
                    if (customiser.canAdd(PrintDecorator.NAME)) {
                        customiser.addPrint(readPrintText());
                    }
                    break;
                case 2:
                    if (customiser.canAdd(EmbroideryDecorator.NAME)) {
                        customiser.addEmbroidery(readInitials());
                    }
                    break;
                case 3:
                    customiser.addFleeceLining();
                    break;
                case 4:
                    customiser.addThumbHoles();
                    break;
                case 5:
                    customiser.undoLastCustomisation();
                    break;
                case 6:
                    order.addItem(customiser.getHoodie());
                    return;
                default:
                    if (input.readYesNo("Are you sure you want to discard this hoodie?")) {
                        System.out.println("The hoodie was discarded.");
                        return;
                    }
                    break;
            }
        }
    }

    private String readPrintText() {
        while (true) {
            String text = input.readLine("Enter the print text (up to " + PrintDecorator.MAX_LENGTH + " characters): ");
            if (text.length() <= PrintDecorator.MAX_LENGTH) {
                return text;
            }
            System.out.println("The text is too long. Please use up to " + PrintDecorator.MAX_LENGTH + " characters.");
        }
    }

    private String readInitials() {
        while (true) {
            String initials = input.readLine("Enter your initials (1-" + EmbroideryDecorator.MAX_LETTERS + " letters): ")
                    .replace(" ", "").replace(".", "");
            if (initials.matches("\\p{L}{1," + EmbroideryDecorator.MAX_LETTERS + "}")) {
                return initials.toUpperCase();
            }
            System.out.println("Please use only letters, from 1 to " + EmbroideryDecorator.MAX_LETTERS + ".");
        }
    }

    private void removeHoodie() {
        if (order.getItemCount() == 0) {
            System.out.println("Your order is empty, so there is nothing to remove.");
            return;
        }
        System.out.println();
        System.out.println(order.getSummary());
        int number = input.readChoice("Which hoodie do you want to remove? (1-" + order.getItemCount() + "): ",
                1, order.getItemCount());
        order.removeItem(number);
    }

    private boolean checkout() {
        if (order.getItemCount() == 0) {
            System.out.println("Your order is empty. Please design a hoodie first.");
            return true;
        }
        System.out.println();
        System.out.println(order.getSummary());
        if (!input.readYesNo("Do you want to place this order?")) {
            System.out.println("No problem, you can keep changing your order.");
            return true;
        }

        if (input.readYesNo("Would you like to get SMS updates about your order?")) {
            order.addObserver(new SmsNotifier(readPhoneNumber()));
        }
        order.place();

        while (order.getStatus() == OrderStatus.PLACED) {
            System.out.println();
            System.out.println("--- Payment (" + PriceFormatter.format(order.getTotal()) + ") ---");
            System.out.println("1. Pay by card");
            System.out.println("2. Pay in cash");
            System.out.println("3. Cancel the order");
            int choice = input.readChoice("Choose an option (1-3): ", 1, 3);
            if (choice == 3) {
                if (input.readYesNo("Are you sure you want to cancel the order?")) {
                    order.cancel();
                }
                continue;
            }
            // one variable can be a card or a cash payment (polymorphism)
            PaymentMethod payment;
            if (choice == 1) {
                payment = new CardPayment(input.readLine("Enter your 16-digit card number: "));
            } else {
                payment = new CashPayment(input.readAmount("How much cash are you giving? $"));
            }
            if (payment.pay(order.getTotal())) {
                order.confirmPayment(payment.getName());
            } else {
                System.out.println("Please try again or choose another payment method.");
            }
        }
        return askForNewOrder();
    }

    private String readPhoneNumber() {
        while (true) {
            String phone = input.readLine("Enter your phone number (for example 90 123 45 67): ")
                    .replaceAll("[\\s()-]", "");
            if (phone.startsWith("+998")) {
                phone = phone.substring(4);
            } else if (phone.startsWith("998") && phone.length() == 12) {
                phone = phone.substring(3);
            }
            if (phone.matches("\\d{9}")) {
                return "+998 " + phone.substring(0, 2) + " " + phone.substring(2, 5) + " "
                        + phone.substring(5, 7) + " " + phone.substring(7);
            }
            System.out.println("Please enter an Uzbek mobile number with 9 digits, for example 90 123 45 67.");
        }
    }

    private boolean cancelOrder() {
        if (order.getItemCount() == 0) {
            System.out.println("Your order is empty, so there is nothing to cancel.");
            return true;
        }
        if (!input.readYesNo("Are you sure you want to cancel your order?")) {
            System.out.println("Your order was not cancelled.");
            return true;
        }
        order.cancel();
        return askForNewOrder();
    }

    private boolean askForNewOrder() {
        if (input.readYesNo("Would you like to start a new order?")) {
            startNewOrder();
            System.out.println("A new order has been started.");
            return true;
        }
        return false;
    }

    private boolean confirmExit() {
        if (order.getItemCount() > 0) {
            return input.readYesNo("Your order has not been paid yet. Do you still want to exit?");
        }
        return true;
    }
}