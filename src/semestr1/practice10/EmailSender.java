package semestr1.practice10;

public class EmailSender extends NotificationSender{
public EmailSender(String recipient){
    super(recipient);
}
@Override
    public String send(String message){
    return "Email для " + getRecipient() + " | Тема: Тривога | " + message;
}
}
