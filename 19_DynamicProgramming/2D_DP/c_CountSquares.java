
public class c_CountSquares {

    public static int countSquares(int[][] matrix) {

        int n = matrix.length;
        int m = matrix[0].length;

        int ans = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (matrix[i][j] == 1 && i > 0 && j > 0) {

                    matrix[i][j] += Math.min(
                        matrix[i - 1][j],
                        Math.min(
                            matrix[i][j - 1],
                            matrix[i - 1][j - 1]
                        )
                    );
                }

                ans += matrix[i][j];
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[][] matrix = {
            {0, 1, 1, 1},
            {1, 1, 1, 1},
            {0, 1, 1, 1}
        };

        System.out.println("Total Square Submatrices: "
                + countSquares(matrix));
    }
}
