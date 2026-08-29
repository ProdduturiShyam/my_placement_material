import java.util.Scanner;
public class AreaClucatation {
    public int area(int side) {
        return side * side;
    }

    public int area(int length, int breadth) {
        return length * breadth;
    }

    public double area(double radius) {
        return 3.14 * radius * radius;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter side of square: ");
        int side = sc.nextInt();
        System.out.println("Enter length of rectangle: ");
        int length = sc.nextInt();
        System.out.println("Enter breadth of rectangle: ");
        int breadth = sc.nextInt();
        System.out.println("Enter radius of circle: ");
        double radius = sc.nextDouble();

        AreaClucatation calculator = new AreaClucatation();

        System.out.println("Area of square: " + calculator.area(side));
        System.out.println("Area of rectangle: " + calculator.area(length, breadth));
        System.out.println("Area of circle: " + calculator.area(radius));
        sc.close();
    }
}
