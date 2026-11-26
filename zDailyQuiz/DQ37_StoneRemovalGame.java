package zDailyQuiz;


public class DQ37_StoneRemovalGame {
    public static boolean canAliceWin(int n) {
       int i = 10;
        int turn = 1;
        while (n >= i) {
            turn++;
            n =n- i;
            i--;

        }
        if (turn % 2 == 0) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int n = 12;

        System.out.println(canAliceWin(n));
    }
}

