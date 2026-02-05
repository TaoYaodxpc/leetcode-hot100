package pers.taoyao.hot100.dp;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/11/27
 * @Version v1.0
 * @description
 */
public class P122New {

    public int maxProfitDp(int[] prices) {
        int len = prices.length;
        int[][] dp = new int[2][2];
        dp[0][1] = Integer.MIN_VALUE;
        for (int i = 0; i < len; i++) {
            dp[(i + 1) % 2][0] = Math.max(dp[i % 2][0], dp[i % 2][1] + prices[i]);
            dp[(i + 1) % 2][1] = Math.max(dp[i % 2][1], dp[i % 2][0] - prices[i]);
        }
        return dp[len % 2][0];
    }

    public int maxProfit(int[] prices) {
        int len = prices.length;
        int[][] cache = new int[len][2];
        Arrays.stream(cache).forEach(c -> Arrays.fill(c, Integer.MIN_VALUE));
        return dfs(prices, len - 1, 0, cache);
    }

    private int dfs(int[] prices, int i, int hold, int[][] cache) {
        if (i < 0) {
            return hold == 1 ? Integer.MIN_VALUE : 0;
        }
        if (cache[i][hold] != Integer.MIN_VALUE) {
            return cache[i][hold];
        }
        if (hold == 1) {
            int res = Math.max(dfs(prices, i - 1, 1, cache), dfs(prices, i - 1, 0, cache) - prices[i]);
            cache[i][hold] = res;
            return res;
        } else {
            int res = Math.max(dfs(prices, i - 1, 0, cache), dfs(prices, i - 1, 1, cache) + prices[i]);
            cache[i][hold] = res;
            return res;
        }
    }

}
