// Name: Asiedu Samuel 
//  Student ID: 22468429 
//  Question 4
public class EmailNotification extends Notification {
    private final String subject;

    public EmailNotification(String recipient, String subject, String message) {
        super(recipient, message);
        this.subject = subject;
    }

    @Override
    public String getChannel() { return "EMAIL"; }

    @Override
    public void send() {
        System.out.println("Sent EMAIL to " + recipient + " | Subject: " + subject + " | Body: " + message);
    }
}