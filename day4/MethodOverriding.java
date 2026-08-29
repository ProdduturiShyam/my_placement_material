class Employee {
    void calculateSalary() {
        System.out.println("Calculating salary for employee");
    }
}

class FullTimeEmployee extends Employee {
    @Override
    void calculateSalary() {
        super.calculateSalary();
        double salary = 40000.0 + bonus;
        System.out.println("Calculating salary for full-time employee");
    }
}

class PartTimeEmployee extends Employee {
    @Override
    void calculateSalary() {
        System.out.println("Calculating salary for part-time employee");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Employee employee1 = new FullTimeEmployee();
        Employee employee2 = new PartTimeEmployee();

        employee1.calculateSalary();
        employee2.calculateSalary();
    }
}