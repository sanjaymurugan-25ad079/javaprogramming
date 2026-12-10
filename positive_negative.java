import java.util.Scanner;
public class positive_negative {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     System.out.print("Enter a number:");
     int number=sc.nextInt();
     if(number>0){
        System.out.println("positive number");
     }
     else{
        System.out.println("Negative number");
     }
     sc.close();
    }
}


        
    
    

