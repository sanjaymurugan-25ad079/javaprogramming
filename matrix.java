public class matrix {
    public static void main(String[] args) {
        int[][] matrix1 = {
            {1, 2, 3},
            {4, 5, 6}
        }; 

        int rows = matrix1.length;
        int cols = matrix1[0].length;
        
        int[][] transposedMatrix1 = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposedMatrix1[j][i] = matrix1[i][j];
            }
        }
        System.out.println("Transposed Matrix:");
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                System.out.print(transposedMatrix1[i][j] + " ");
            }
            System.out.println();
            }
            System.out.println();
        }
}
      