import java.util.*;
public class inheritance {
    public static class Person {
        private final String name;
        private final int age;
        private final String address;
        public Person(String name, int age, String address) {
            this.name = name;
            this.age = age;
            this.address = address;
        }
        public String getName() {
            return name;
        }
        public int getAge() {
            return age;
        }
        public String getAddress() {
            return address;
        }
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            for(int i=0;i<n;i++){
                String name = sc.next();
                int age = sc.nextInt();
                String address = sc.next();
                Person p = new Person(name, age, address);
                System.out.println(p.getName() + " " + p.getAge() + " " + p.getAddress());
            }
        }
    }
}