// Name: Emmanuel Duah | Student ID: 22441053 | Question: Q4 (Abstraction)

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return String.format("[%s] Failed to send to '%s': invalid recipient.",
                    getChannel(), recipient);
        }

        String preview;
        if (message == null) {
            preview = "";
        } else if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        } else {
            preview = message;
        }

        return String.format("[%s] To: %s | Msg: \"%s\" | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}