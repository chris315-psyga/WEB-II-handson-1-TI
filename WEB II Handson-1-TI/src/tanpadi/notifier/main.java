package tanpadi.notifier;

public class main {
    public static void main(String[] args){
        UserService userservice = new UserService();

        userservice.registerUser("John");
        System.out.println();

        userservice.registerUser("Alice");
        System.out.println();

        userservice.registerUser("Bob");
        System.out.println();
    }
}
