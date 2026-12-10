import java.util.Scanner;
public class get {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter your name:");
    String name=sc.nextLine();

    System.out.print("Enter your age:");
    int age=sc.nextInt();


    System.out.println("Enter your mark:");
    double mark=sc.nextDouble();

    
    System.out.println(name);
    System.err.println(age);
    System.out.println(mark);
    sc.close();
    }


    
}
