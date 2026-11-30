package semestr1.practice10;

import semestr1.practice9.TemperatureSensor;

public class TelegramBotSender extends NotificationSender {
    public TelegramBotSender (String recipient){
            super(recipient);
        }
        @Override
                public String send(String message){
            return "Telegram для " + getRecipient() + ": 🚨 *" + message + "*";
        }
    }

