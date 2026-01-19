package dengandi.messagesender;

class TelegramMessenger implements Messager {
    public void send(String message){
        System.out.println("[Telegram] Sending: " + message);
    }
}
