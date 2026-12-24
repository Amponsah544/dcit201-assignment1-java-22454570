
// Name: Amponsah Dennis
// Student ID: 22454570
// Question: Q4 - Abstraction

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();

        int atIndex = recipient.indexOf('@');
        int dotIndex = recipient.indexOf('.', atIndex + 1);

        return atIndex > 0 &&
               dotIndex > atIndex + 1 &&
               dotIndex < recipient.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime;
    }
}
