package pers.taoyao.hot100.dp;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/11/26
 * @Version v1.0
 * @description
 */
public class P1143 {

    public int longestCommonSubsequenceDp(String text1, String text2) {
        int len1 = text1.length(), len2 = text2.length();
        int[][] dp = new int[len1 + 1][len2 + 1];
        for (int i = 0; i < len1; i++) {
            for (int j = 0; j < len2; j++) {
                if (text1.charAt(i) == text2.charAt(j)) {
                    dp[i + 1][j + 1] = dp[i][j] + 1;
                } else {
                    dp[i + 1][j + 1] = Math.max(dp[i][j + 1], dp[i + 1][j]);
                }
            }
        }
        return dp[len1][len2];
    }

    public int longestCommonSubsequenceDpBetter(String text1, String text2) {
        int len1 = text1.length(), len2 = text2.length();
        int[][] dp = new int[2][len2 + 1];
        for (int i = 0; i < len1; i++) {
            for (int j = 0; j < len2; j++) {
                if (text1.charAt(i) == text2.charAt(j)) {
                    dp[(i + 1) % 2][j + 1] = dp[i % 2][j] + 1;
                } else {
                    dp[(i + 1) % 2][j + 1] = Math.max(dp[i % 2][j + 1], dp[(i + 1) % 2][j]);
                }
            }
        }
        return dp[len1 % 2][len2];
    }

    public int longestCommonSubsequenceDpBest(String text1, String text2) {
        int len1 = text1.length(), len2 = text2.length();
        int[] dp = new int[len2 + 1];
        for (int i = 0; i < len1; i++) {
            int pre = dp[0];
            for (int j = 0; j < len2; j++) {
                int temp = dp[j + 1];
                if (text1.charAt(i) == text2.charAt(j)) {
                    dp[j + 1] = pre + 1;
                } else {
                    dp[j + 1] = Math.max(dp[j + 1], dp[j]);
                }
                pre = temp;
            }
        }
        return dp[len2];
    }

    public int longestCommonSubsequenceDfs(String text1, String text2) {
        int len1 = text1.length(), len2 = text2.length();
        int[][] cache = new int[len1][len2];
        Arrays.stream(cache).forEach(c -> Arrays.fill(c, -1));
        return dfs(text1, text2, len1 - 1, len2 - 1, cache);
    }

    private int dfs(String s1, String s2, int i, int j, int[][] cache) {
        if (i < 0 || j < 0) {
            return 0;
        }
        if (s1.charAt(i) == s2.charAt(j)) {
            return dfs(s1, s2, i - 1, j - 1, cache) + 1;
        } else {
            if (cache[i][j] != -1) {
                return cache[i][j];
            }
            int res = Math.max(dfs(s1, s2, i - 1, j, cache), dfs(s1, s2, i, j - 1, cache));
            cache[i][j] = res;
            return res;
        }
    }
}
