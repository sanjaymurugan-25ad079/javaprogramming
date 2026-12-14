 import java.util.Scanner;

/**
 * Darray
 */
public class Darray{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of sections:");
        int sections = sc.nextInt();

        System.out.println("Enter the number of rows:");
        int rows = sc.nextInt();

        System.out.println("Enter the number of columns:");
        int cols = sc.nextInt();

        int[][][] arr = new int[sections][rows][cols];

        System.out.println("Enter the elements of the array:");

        for (int k = 0; k < sections; k++) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print("Element at section " + k + ", row " + i + ", column " + j + ": ");
            }
                }
        }

        sc.close();
    }

}
         