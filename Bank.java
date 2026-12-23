 
import java.util.Scanner;

class Bank {

    // Static variable
    static String bankName = "Indian Bank";

    // Instance variables
    int accountNumber;
    String name;
    double balance;

    // Constructor
    Bank(int accNo, String n, double bal) {
        accountNumber = accNo;
        name = n;
        balance = bal;
    }

    // Static method
    static void displayBankName() {
        System.out.println("Bank Name: " + bankName);
    }

    // Instance method - Deposit
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    // Instance method - Withdraw
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // Instance method - Check Balance
    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    // Instance method - Display Details
    void displayDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + name);
        System.out.println("Balance: " + balance);
    }
}

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Calling static method using class name
        Bank.displayBankName();

        // Creating object and calling constructor
        Bank b = new Bank(101, "Shanmugam", 5000);

        // Calling instance methods
        b.checkBalance();

        System.out.print("Enter deposit amount: ");
        double d = sc.nextDouble();
        b.deposit(d);

        System.out.print("Enter withdrawal amount: ");
        double w = sc.nextDouble();
        b.withdraw(w);

        b.checkBalance();
        b.displayDetails();

        sc.close();
    }
}
