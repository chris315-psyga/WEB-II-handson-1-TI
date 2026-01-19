package dengandi.messagesender;

public class MessageSender {

    private Messager messager;

    public MessageSender(Messager messager){
        this.messager = messager;
    }
    public void sendMessage(String message){
        messager.send(message);
    }
}
