package dengandi.notifier;

public class main {
    public static void main(String[] args){

        //email
        UserService service1 = new UserService(new EmailNotifier());
        service1.registerUser("John");
        System.out.println();

        //SMS
        UserService service2 = new UserService(new SmsNotifier());
        service2.registerUser("Jane");
        System.out.println();

        //Both
        UserService service3 = new UserService(new MultiNotifier());
        service3.registerUser("Bob");
    }
}
