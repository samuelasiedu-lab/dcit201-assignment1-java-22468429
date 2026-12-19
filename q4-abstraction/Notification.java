// Name: Asiedu Samuel
// Student ID: 22468429 
//  Question 4
public abstract class Notification {
    protected final String recipient;
    protected final String message;

    protected Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public abstract void send();
    public abstract String getChannel();

    public String preview() {
        return "[" + getChannel() + " -> " + recipient + "] " + message;
    }
}