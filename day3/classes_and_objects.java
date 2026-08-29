import java.util.*;
public class classes_and_objects {
    Scanner sc = new Scanner(System.in);
    
    public void add() {
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        int sum = a + b;
        System.out.println("The sum of " + a + " and " + b + " is: " + sum);
    }
    
    public static void main(String[] args) {
        classes_and_objects obj = new classes_and_objects();
        obj.add();
    }
}
