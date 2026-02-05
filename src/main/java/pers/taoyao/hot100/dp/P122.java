package pers.taoyao.hot100.dp;

import java.util.Arrays;
import java.util.Comparator;

/**
 *
 * @author admin
 * @date 2025/11/27
 * @Version v1.0
 * @description
 */
public class P122 {



    public int maxProfitDp(int[] prices) {
        int len = prices.length;
        int[][] dp = new int[len + 1][len + 1];
        for (int i = 0; i < len; i++) {
            for (int j = i; j < len; j++) {
                int temp = prices[j] - prices[i];
                if (temp <= 0) {
                    dp[i + 1][j + 1] = dp[i][i + 1];
                } else {
                    dp[i + 1][j + 1] = Math.max(dp[i][j + 1], dp[i][i + 1] + temp);
                }
            }
        }
        return dp[len][len];
    }

    public int maxProfitDpBetter(int[] prices) {
        int len = prices.length;
        int[][] dp = new int[2][len + 1];
        for (int i = 0; i < len; i++) {
            for (int j = i; j < len; j++) {
                int temp = prices[j] - prices[i];
                if (temp <= 0) {
                    dp[(i + 1) % 2][j + 1] = dp[i % 2][i + 1];
                } else {
                    dp[(i + 1) % 2][j + 1] = Math.max(dp[i % 2][j + 1], dp[i % 2][i + 1] + temp);
                }
            }
        }
        return dp[len % 2][len];
    }

    public int maxProfit(int[] prices) {
        int len = prices.length;
        int[][] cache = new int[len][len];
        Arrays.stream(cache).forEach(c -> Arrays.fill(c, Integer.MIN_VALUE));
        return dfs(prices, len - 1, len - 1, cache);
    }

    private int dfs(int[] prices, int i, int pre, int[][] cache) {
        if (i < 0) {
            return 0;
        }
        int temp = prices[pre] - prices[i];
        if (temp <= 0) {
            return dfs(prices, i - 1, i, cache);
        } else {
            if (cache[i][pre] != Integer.MIN_VALUE) {
                return cache[i][pre];
            }
            int res = Math.max(dfs(prices, i - 1, i, cache) + temp, dfs(prices, i - 1, pre, cache));
            cache[i][pre] = res;
            return res;
        }
    }

}
