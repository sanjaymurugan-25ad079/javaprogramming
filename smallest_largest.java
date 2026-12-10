
import java.util.Scanner;

public class smallest_largest {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter number1: ");
            int number1 = sc.nextInt();

            System.out.print("Enter number2: ");
            int number2 = sc.nextInt();

            if(number1 >= number2) {
                System.out.println("Largest number: " + number1);
                System.out.println("Smallest number: " + number2);
            }
            else {
                System.out.println("Largest number: " + number2);
                System.out.println("Smallest number: " + number1);
            }
        }
    }
}


        
        

        

        
        
    
    

