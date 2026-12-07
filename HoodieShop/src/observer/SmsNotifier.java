package observer;

// Imitates sending an SMS. Nothing is really sent, the message is printed.
public class SmsNotifier implements Observer {

    private final String phoneNumber;

    public SmsNotifier(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(String message) {
        System.out.println("[SMS to " + phoneNumber + "] " + message);
    }
}