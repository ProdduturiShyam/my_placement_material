
    class Calculator {
        void add(int a, int b) {
            System.out.println("Sum: " + (a + b));
        }
        void add(double a, double b) {
            System.out.println("Sum: " + (a + b));
        }
    }

    public class Main {

        public static void main(String[] args) {
            Calculator calc = new Calculator();
            calc.add(5, 10);
            calc.add(5.5, 10.5);
            
        }
    }

