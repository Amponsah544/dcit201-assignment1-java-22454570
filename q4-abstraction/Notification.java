// Name: Amponsah Dennis
// Student ID: 22454570
// Question: Q4 - Abstraction

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient(){
        return recipient;
    }

    public String getMessage(){
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();
    
    public abstract double getCost();

    public final String send() {

        if (!isValidRecipient()) {
            return "Failure: Invalid recipient";
        }

        String preview;

        if (getMessage().length() > 30) {
            preview = getMessage().substring(0, 30) + "...";
        } else {
            preview = getMessage();
        }

        return "Channel: " + getChannel() +
           " | Recipient: " + getRecipient() +
           " | Message: " + preview +
           " | Cost: GHS " + getCost();
   }

}
