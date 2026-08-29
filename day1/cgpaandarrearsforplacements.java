import java.util.*;
public class cgpaandarrearsforplacements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your CGPA: ");
        double cgpa = sc.nextInt();
        if (cgpa >= 7.0  ) {

            System.out.println("enter numer of arrears.");
            int arrears = sc.nextInt();
            if (arrears == 0) {
                System.out.println("You are eligible for placements.");
            } else {
                System.out.println("You are not eligible for placements.");
            }
        } else {
            System.out.println("You are not eligible for placements.");
            sc.close();
        }
    }
}
