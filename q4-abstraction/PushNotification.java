// Name: Asiedu Samuel
// Student ID: 22468429 
//  Question 4
public class PushNotification extends Notification {
    private final String deviceToken;

    public PushNotification(String recipient, String deviceToken, String message) {
        super(recipient, message);
        this.deviceToken = deviceToken;
    }

    @Override
    public String getChannel() { return "PUSH"; }

    @Override
    public void send() {
        System.out.println("Sent PUSH to " + recipient + " (" + deviceToken + "): " + message);
    }
}