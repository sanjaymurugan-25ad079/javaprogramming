import java.util.Scanner;

public class dowhile {
    public static void main(String[] args) {
        int choice;
        choice = 1;
        do {
            System.out.println("Menu");
            System.out.println("1.  Sunday");
            System.out.println("2. Monday");
            System.out.println("3. Tuesday");
            System.out.println("4. Wednesday");
            System.out.print("Enter your choice: ");
           Scanner sc;
           choice = sc.nextInt();
        }while(choice != 0);
        System.out.println("Exiting the program.");   
    }
}