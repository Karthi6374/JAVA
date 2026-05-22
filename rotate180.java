package task;

import static task.RotateMatrix.printmatrix;

public class rotate180 {
    public static void Rotate(int[][]matrix) {
        int n = matrix.length;
        for (int i = 0; i < n / 2; i++) {
            for (int j = i; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - 1 - i][n - 1 - j];
                matrix[n - 1 - i][n - 1 - j] = temp;
            }
        }
        if (n % 2 != 0) {
            int mid = n / 2;
            int left = 0, right = n - 1;
            while (left < right) {
                int temp = matrix[mid][left];
                matrix[mid][left] = matrix[mid][right];
                matrix[mid][right] = temp;
                left++;
                right--;

            }
        }
    }


            public static void printMatrix(int[][] matrix) {
                for (int[] row : matrix) {
                    for (int val : row) {
                        System.out.print(val + " ");
                    }
                    System.out.println();
                }
            }


 public static void main(String[] args) {
     int[][] matrix = {
             {1, 2, 3},
             {4, 5, 6},
             {7, 8, 9}
     };
//     RotateMatrix;
    printmatrix(matrix);

 }

}




