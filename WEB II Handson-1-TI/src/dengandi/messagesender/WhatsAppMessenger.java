package dengandi.messagesender;

class WhatsAppMessenger implements Messager {
    public void send(String message){
        System.out.println("[WhatsApp] Sending: " + message);
    }
}
