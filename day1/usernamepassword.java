import java.util.*;
public class usernamepassword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String username = "admin";
        String password = "admin123";
        System.out.println("Enter username: ");
        username = sc.nextLine();
        System.out.println("Enter password: ");
        password = sc.nextLine();
        if (username.equals("admin") && password.equals("admin123")) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid username or password.");
            System.out.println("reset username and password (yes/no)");

            String choice = sc.nextLine();
            if (choice.equals("yes")) {
                System.out.println("set a new username: ");
                username = sc.nextLine();
                System.out.println("set a new password: ");
                password = sc.nextLine();
                System.out.println("password and username reset successful");
                System.out.println("--- --- --- --- --- --- --- --- --- ---");
                System.out.println("Enter new username : ");
                username = sc.nextLine();
                System.out.println("Enter new password : ");
                password = sc.nextLine();
                if (username.equals("admin") && password.equals("admin123")) {
                    System.out.println("Login successful!");
                } else {
                    System.out.println("Invalid username or password.");
                }
            }
            else {
                System.out.println("try again");
            }sc.close();
        }
    }

}
