package semestr1.practice10;

public class NotificationSender {
    private final String recipient;

    public NotificationSender (String recipient){
        this.recipient = recipient;
    }

    public String getRecipient() {
        return recipient;
    }
    public String send(String message){
        return  "Для " + recipient + ": " + message;
    }
}
