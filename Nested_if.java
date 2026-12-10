import java.util.Scanner;
public class Nested_if {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your mark:");
        int mark=sc.nextInt();
        if (mark>=35){
            System.out.println("pass");
            if (mark>=75){
                System.out.println("Distinction");
            }
        }
        else{
            System.out.println("Fail");
        }
        sc.close();
    }
}


                
            
        
    

    

