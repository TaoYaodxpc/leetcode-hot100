package pers.taoyao.hot100.dp;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2025/11/21
 * @Version v1.0
 * @description
 */
public class P322 {

    int ans = 0;
    Set<Integer> memo = new HashSet<>();

    public int coinChange(int[] coins, int amount) {
        long[] dp = new long[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++) {
            for (int j = 0; j < coins.length; j++) {
                if (coins[j] <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coins[j]] + 1);
                }
            }
        }
        return dp[amount] == Integer.MAX_VALUE ? -1 : (int) dp[amount];
    }

    public int coinChangeDfs(int[] coins, int amount) {
        ans = amount + 1;
        memo.add(amount);
        dfs(coins, amount, 0);
        return ans == amount + 1 ? -1 : ans;
    }

    public void dfs(int[] coins, int amount, int level) {
        if (amount < 0) {
            return;
        } else if (amount == 0) {
            ans = Math.min(ans, level);
        }
        if (memo.contains(amount)) {
            return;
        }
        memo.add(amount);
        for (int i = 0; i < coins.length; i++) {
            dfs(coins, amount - coins[i], level + 1);
        }
    }

    public static void main(String[] args) {
        P322 p322 = new P322();
        int[] coins = {1, 2, 5};
        p322.coinChange(coins, 50);
    }
}
