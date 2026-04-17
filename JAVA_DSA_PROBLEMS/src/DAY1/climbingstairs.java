package DAY1;

public class climbingstairs {
    static int climbStairs(int n) {
        if (n <= 1) {
            return 1;
        }
        int prev2 = 1;
        int prev1 = 1;
        for (int i = 2; i <= n; i++) {
            int cur = prev1 + prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println(climbStairs(n));
    }
}

class Solution {
    public int climbStairs(int n) {
        return climbingstairs.climbStairs(n);
    }
}
