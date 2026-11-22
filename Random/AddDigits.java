package Random;
public class AddDigits {
    public static void main(String[] args) {
        Solution sol = new Solution();

        int num = 38;

        int result = sol.addDigits(num);

        System.out.println(result);
    }
}

class Solution {
    public int addDigits(int num) {
        return 1 + (num - 1) % 9;
    }
}
