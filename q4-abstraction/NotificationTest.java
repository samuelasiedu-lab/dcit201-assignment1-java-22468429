// Name: Asiedu Samuel
// Student ID: 22468429 
//  Question 4
import java.util.List;

public class NotificationTest {
    public static void main(String[] args) {
        List<Notification> alerts = List.of(
            new EmailNotification("asiedu@ug.edu.gh", "DCIT 201 Grades", "Assignment 1 rubric posted."),
            new SMSNotification("0245511234", "MoMo alert: GHS 350.00 received."),
            new PushNotification("Samuel", "dev-accra-01", "New message on Sakai.")
        );

        for (Notification n : alerts) {
            System.out.println("Preview: " + n.preview());
            n.send();
        }
    }
}