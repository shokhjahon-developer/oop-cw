package observer;

import java.util.ArrayList;
import java.util.List;

// Observer pattern (behavioural).
// A subject keeps a list of observers and sends each of them a message
// when something happens. HoodieCustomiser and Order extend this class.
public abstract class Subject {

    private final List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        // do not add the same observer twice, or the user would see every message twice
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    // only the subject itself (and its child classes) can send notifications
    protected void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}