interface MessageSender {
    boolean send(String receiver, String message);
}

class EmailSender implements MessageSender {
    @Override public boolean send(String receiver, String message) { return sendMessage("Email", receiver, message); }
    static boolean sendMessage(String type, String receiver, String message) {
        if (receiver == null || receiver.isBlank() || message == null || message.isBlank()) {
            System.out.println(type + " 發送失敗：收件人與訊息不可空白。"); return false;
        }
        System.out.printf("%s 寄給 %s：%s%n", type, receiver, message); return true;
    }
}
class SmsSender implements MessageSender {
    @Override public boolean send(String receiver, String message) { return EmailSender.sendMessage("SMS", receiver, message); }
}
class ConsoleSender implements MessageSender {
    @Override public boolean send(String receiver, String message) { return EmailSender.sendMessage("Console", receiver, message); }
}

public class MessageSenderSystem {
    static void notify(MessageSender sender, String receiver, String message) { sender.send(receiver, message); }
    public static void main(String[] args) {
        notify(new EmailSender(), "student@example.com", "作業已繳交");
        notify(new SmsSender(), "0912345678", "明天上課");
        notify(new ConsoleSender(), "助教", "請確認成績");
        notify(new EmailSender(), " ", "測試");
    }
}
