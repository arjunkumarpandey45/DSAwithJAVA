import java.util.Arrays;

public class e_PerfectNumSquares {

    public static int numSquares(int n) {

        int[] dp = new int[n + 1];

        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j * j <= i; j++) {

                dp[i] = Math.min(dp[i], 1 + dp[i - j * j]);

            }
        }

        return dp[n];
    }

    public static void main(String[] args) {

        int n = 12;

        int result = numSquares(n);

        System.out.println("Minimum perfect squares required: " + result);
    }
}