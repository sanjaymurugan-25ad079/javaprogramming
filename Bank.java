 
import java.util.Scanner;

class Bank {

    static String bankName = "Indian Bank";

    
    int accountNumber;
    String name;
    double balance;

    Bank(int accNo, String n, double bal) {
        accountNumber = accNo;
        name = n;
        balance = bal;
    }
    static void displayBankName() {
        System.out.println("Bank Name: " + bankName);
    }

    
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }
    
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }


    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }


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

        
        Bank.displayBankName();

        
        Bank b = new Bank(101, "Shanmugam", 5000);

        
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
