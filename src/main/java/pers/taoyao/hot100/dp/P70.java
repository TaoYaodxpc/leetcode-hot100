package pers.taoyao.hot100.dp;

/**
 *
 * @author admin
 * @date 2025/11/20
 * @Version v1.0
 * @description
 */
public class P70 {

    public int climbStairs(int n) {
        int[] dp = new int[n];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i < n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n - 1];
    }

    public int climbStairsBetter(int n) {
        int ans = 1, p = 0, q = 0;
        for (int i = 1; i < n; i++) {
            p = q;
            q = ans;
            ans = p + q;
        }
        return ans;
    }
}
