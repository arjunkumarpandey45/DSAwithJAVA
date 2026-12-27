
public class b_HouseRobber2 {

    public static int robLinear(int[] nums, int s, int e) {

        int[] dp = new int[nums.length];

        dp[s] = nums[s];

        if (s == e) {
            return nums[s];
        }

        dp[s + 1] = Math.max(nums[s], nums[s + 1]);

        for (int i = s + 2; i <= e; i++) {

            dp[i] = Math.max(
                nums[i] + dp[i - 2],
                dp[i - 1]
            );
        }

        return dp[e];
    }

    public static int rob(int[] nums) {

        int n = nums.length;

        if (n == 1) {
            return nums[0];
        }

        return Math.max(
            robLinear(nums, 0, n - 2),
            robLinear(nums, 1, n - 1)
        );
    }

    public static void main(String[] args) {

        int[] nums = {2, 3, 2};

        int ans = rob(nums);

        System.out.println("Maximum Money: " + ans);
    }
}

