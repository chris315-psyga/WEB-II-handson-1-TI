package dengandi.notifier;

public class EmailNotifier implements Notifier {
    public void notify(String name){
        System.out.println("Sending email to " + name);
    }
}
