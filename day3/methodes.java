/*
   1. A method must be in the same class.
   2. A method cannot be defined inside another method.
   3. A method must have a return type (void if it does not return anything).
   4. Method names should follow camelCase.
   5. Parentheses contain parameters.
   6. Braces contain method statements.
   7. Execution starts from main().
   8. A method can be called from main() or other methods.
*/
// https://meet.google.com/uex-iezb-wnk
import java.util.*;

public class methodes {
        public static int add(int x, int y) {
                return x + y;
        }

       public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                System.out.print("Enter first number: ");
                int a = sc.nextInt();
                System.out.print("Enter second number: ");
                int b = sc.nextInt();
                int sum = add(a, b);
                System.out.println("The sum of " + a + " and " + b + " is: " + sum);
                sc.close();
        }
}