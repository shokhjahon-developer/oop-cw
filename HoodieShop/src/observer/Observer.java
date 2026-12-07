package observer;

// Observer pattern (behavioural).
// Anything that wants to receive notifications must have an update() method.
public interface Observer {

    void update(String message);
}