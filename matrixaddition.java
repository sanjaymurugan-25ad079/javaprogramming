import java.util.Scanner;
    public class matrixaddition {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
             intln("Enter  rows:");
            int rows = sc.nextInt();
            System.out.println("Enter columns:");
            int cols = sc.nextInt();
            int[][] matrix1 = new int[rows][cols];
            int[][] matrix2 = new int[rows][cols];
            int[][] sumMatrix = new int[rows][cols];

            System.out.println("Enter the elements of the first matrix:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    matrix1[i][j] = sc.nextInt();
                }
            }

            System.out.println("Enter the elements of the second matrix:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    matrix2[i][j] = sc.nextInt();
                }
            }

            // Adding the two matrices
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    sumMatrix[i][j] = matrix1[i][j] + matrix2[i][j];
                }
            }

            // Displaying the sum matrix
            System.out.println("Sum of the two matrices:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print(sumMatrix[i][j] + " ");
                }
                System.out.println();
            }

            sc.close();
        }
}
