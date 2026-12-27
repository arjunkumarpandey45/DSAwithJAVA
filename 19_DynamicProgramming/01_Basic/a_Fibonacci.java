
import java.util.Arrays;

public class a_Fibonacci {

    // 1. Memoization (Top-Down DP)
    static int[] dp;

    public static int fibMemo(int n) {

        dp = new int[n + 1];
        Arrays.fill(dp, -1);

        return solve(n);
    }

    public static int solve(int n) {

        if (n == 0) return 0;
        if (n == 1) return 1;

        if (dp[n] != -1) {
            return dp[n];
        }

        dp[n] = solve(n - 1) + solve(n - 2);

        return dp[n];
    }


    // 2. Tabulation (Bottom-Up DP)
    public static int fibTab(int n) {

        if (n <= 1) return n;

        int[] dp = new int[n + 1];

        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }


    // 3. Space Optimized DP (Two Variables)
    public static int fibOptimized(int n) {

        if (n <= 1) return n;

        int prev2 = 0;
        int prev1 = 1;

        for (int i = 2; i <= n; i++) {

            int curr = prev1 + prev2;

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }


    public static void main(String[] args) {

        int n = 5;

        System.out.println("Memoization: " + fibMemo(n));

        System.out.println("Tabulation: " + fibTab(n));

        System.out.println("Space Optimized: " + fibOptimized(n));
    }
}
