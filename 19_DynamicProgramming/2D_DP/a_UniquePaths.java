



public class a_UniquePaths {

    // 1. Tabulation (Bottom-Up DP)
    public static int uniquePathsTabulation(int m, int n) {

        int[][] dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (i == 0 || j == 0) {
                    dp[i][j] = 1;
                } else {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }

        return dp[m - 1][n - 1];
    }


    // 2. Memoization (Top-Down DP)
    static int[][] dp;

    public static int uniquePathsMemoization(int m, int n) {

        dp = new int[m + 1][n + 1];

        return solve(m, n);
    }

    public static int solve(int m, int n) {

        if (m == 1 || n == 1) {
            return 1;
        }

        if (dp[m][n] != 0) {
            return dp[m][n];
        }

        dp[m][n] = solve(m - 1, n) + solve(m, n - 1);

        return dp[m][n];
    }


    // Main Function
    public static void main(String[] args) {

        int m = 3;
        int n = 7;

        System.out.println("Tabulation: " + uniquePathsTabulation(m, n));

        System.out.println("Memoization: " + uniquePathsMemoization(m, n));
    }
}

