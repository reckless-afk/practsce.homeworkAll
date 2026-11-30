package semestr1.practice10;

public class SmsSender extends NotificationSender{
    public SmsSender(String recipient){
        super(recipient);
    }
    @Override
    public String send(String message){
        if(message.length()>70) {
            message = message.substring(0, 70);
        }
        return "SMS для " + getRecipient() + ": " + message;
        }
    }

