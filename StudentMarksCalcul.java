 
import java.util.Scanner;

public class StudentMarksCalcul{
    static int calculate(int m1, int m2) {
        return m1 + m2;
    }
    static int calculate(int m1, int m2, int m3) {
        return m1 + m2 + m3;
    }
    static double calculate(double total) {
        return total / 3.0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Mark 1: ");
        int m1 = sc.nextInt();
        System.out.print("Enter Mark 2: ");
        int m2 = sc.nextInt();
        System.out.print("Enter Mark 3: ");
        int m3 = sc.nextInt();
        int total = calculate(m1, m2, m3);
        double average = calculate((double) total);
        System.out.println("Total Marks = " + total);
        System.out.println("Average Marks = " + average);
        sc.close();
    }
}
