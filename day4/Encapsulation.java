import java.util.*;
class BankAccount {
    private String accountNumber;
    private double balance;


    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }


    public String getAccountNumber() {
        return accountNumber;
    }


    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }


    public double getBalance() {
        return balance;
    }


    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            this.balance -= amount;
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }
}
public class Encapsulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount();
        account.setAccountNumber("123456789");


        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.print("Enter amount to deposit: ");


        double depositAmount = sc.nextDouble();
        account.deposit(depositAmount);


        System.out.println("Current Balance: " + account.getBalance());
        System.out.print("Enter amount to withdraw: ");


        double withdrawAmount = sc.nextDouble();
        account.withdraw(withdrawAmount);


        System.out.println("Current Balance: " + account.getBalance());


        sc.close();
    }
}

