
// Name: Amponsah Dennis
// Student ID: 22454570
// Question: Q4 - Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS
        service.add(new SmsNotification(
            "0241234567",
            "Your registration was successful."
        ));

        // Invalid SMS
        service.add(new SmsNotification(
            "12345",
            "This is an invalid phone number."
        ));

        // SMS longer than 160 characters
        String longMessage = "This is a long student notification message. "
                           + "It contains more than 160 characters so that "
                           + "we can test the SMS charging system properly. "
                           + "Every additional 160 characters or part of "
                           + "160 characters attracts another charge.";

        service.add(new SmsNotification(
            "0551234567",
            longMessage
        ));

        // Valid Email
        service.add(new EmailNotification(
            "student@example.com",
            "Your examination timetable is available."
        ));

        // Valid Push Notification
        service.add(new PushNotification(
            "tok_12345678",
            "You have a new announcement."
        ));

        // Send all notifications
        double totalCost = service.sendAll();

        System.out.printf("\nTotal Cost: GHS %.2f%n", totalCost);

        // Schedule eligible notifications
        System.out.println("\nScheduling Notifications:");

        service.scheduleAll("2027-01-05 09:00");
    }

}
