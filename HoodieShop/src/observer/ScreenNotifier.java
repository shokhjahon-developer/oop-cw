package observer;

// Shows every notification on the screen.
public class ScreenNotifier implements Observer {

    @Override
    public void update(String message) {
        System.out.println();
        System.out.println("[Notification] " + message);
    }
}