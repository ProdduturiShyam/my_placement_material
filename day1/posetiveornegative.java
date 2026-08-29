import java.util.*;
public class posetiveornegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int temp = sc.nextInt();
        if (temp > 0) {
            System.out.println("The number  " + temp + " is positive.");
        } else if (temp < 0) {
            System.out.println("The number  " + temp + " is negative.");
        } else {
            System.out.println("The number which you have entered is zero.");
        }
        sc.close();
    }   
}
