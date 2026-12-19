// Name: Asiedu Samuel
// Student ID: 22468429 
//  Question 4
public class SMSNotification extends Notification {
    public SMSNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "SMS"; }

    @Override
    public void send() {
        System.out.println("Sent SMS to " + recipient + ": " + message);
    }
}