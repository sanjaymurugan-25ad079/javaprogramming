import java.util.Scanner;
public class eligibility {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the age:");
    int age=sc.nextInt();
    System.out.print("Enter the citizenship:");
    String citizenship=sc.next();
    if(age>=18){
       if(citizenship.equals("Indian")){
             System.out.println("you are eligibility to vote");
       }
       
    }
    else{
        System.out.println("You are not eligibility to vote");

    }
    
}
}
