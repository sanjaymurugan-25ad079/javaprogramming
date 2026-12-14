public class submatrix {
    public static void main(String[] args){
        int[][] matrix = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        int startRow = 1;
        int endRow = 2;
        int startCol = 2;
        int endCol = 3;

        System.out.println("Submatrix:");
        for (int i = startRow; i <= endRow; i++) {
            for (int j = startCol; j <= endCol; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

    }
}
