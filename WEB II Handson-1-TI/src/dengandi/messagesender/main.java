package dengandi.messagesender;

public class main {
    public static void main(String[] args){

        //WhatsApp
        Messager whatsapp = new WhatsAppMessenger();
        MessageSender sender1 = new MessageSender(whatsapp);
        sender1.sendMessage("Hello via WhatsApp");

        //Telegram
        Messager telegram = new TelegramMessenger();
        MessageSender sender2 = new MessageSender(telegram);
        sender2.sendMessage("Hello via Telegram");
    }
}
