package pers.taoyao.hot100.dp;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/11/26
 * @Version v1.0
 * @description
 */
public class P72 {

    public int minDistanceDp(String word1, String word2) {
        int len1 = word1.length(), len2 = word2.length();
        if (len1 == 0) {
            return len2;
        }
        if (len2 == 0) {
            return len1;
        }
        int[][] dp = new int[len1 + 1][len2 + 1];
        for (int i = 0; i <= len1; i++) {
            dp[i][0] = i;
        }
        for (int i = 0; i <= len2; i++) {
            dp[0][i] = i;
        }
        for (int i = 0; i < len1; i++) {
            for (int j = 0; j < len2; j++) {
                if (word1.charAt(i) == word2.charAt(j)) {
                    dp[i + 1][j + 1] = dp[i][j];
                } else {
                    dp[i + 1][j + 1] = Math.min(dp[i][j + 1], dp[i + 1][j]);
                    dp[i + 1][j + 1] = Math.min(dp[i + 1][j + 1], dp[i][j]) + 1;
                }
            }
        }
        return dp[len1][len2];
    }

    public int minDistanceDpBetter(String word1, String word2) {
        int len1 = word1.length(), len2 = word2.length();
        if (len1 == 0) {
            return len2;
        }
        if (len2 == 0) {
            return len1;
        }
        int[][] dp = new int[2][len2 + 2];
        for (int i = 0; i <= len2; i++) {
            dp[0][i] = i;
        }
        for (int i = 0; i < len1; i++) {
            dp[(i + 1) % 2][0] = i + 1;
            for (int j = 0; j < len2; j++) {
                if (word1.charAt(i) == word2.charAt(j)) {
                    dp[(i + 1) % 2][j + 1] = dp[i % 2][j];
                } else {
                    dp[(i + 1) % 2][j + 1] = Math.min(dp[i % 2][j + 1], dp[(i + 1) % 2][j]);
                    dp[(i + 1) % 2][j + 1] = Math.min(dp[(i + 1) % 2][j + 1], dp[i % 2][j]) + 1;
                }
            }
        }
        return dp[len1 % 2][len2];
    }

    public int minDistanceDpBest(String word1, String word2) {
        int len1 = word1.length(), len2 = word2.length();
        if (len1 == 0) {
            return len2;
        }
        if (len2 == 0) {
            return len1;
        }
        int[] dp = new int[len2 + 2];
        for (int i = 0; i <= len2; i++) {
            dp[i] = i;
        }
        for (int i = 0; i < len1; i++) {
            dp[0] = i;
            int pre = dp[0];
            for (int j = 0; j < len2; j++) {
                int temp = dp[j + 1];
                if (word1.charAt(i) == word2.charAt(j)) {
                    dp[j + 1] = pre;
                } else {
                    dp[j + 1] = Math.min(dp[j + 1], dp[j]) + 1;
                }
                pre = temp;
            }
        }
        return dp[len2];
    }


    public int minDistanceDfs(String word1, String word2) {
        int len1 = word1.length(), len2 = word2.length();
        int[][] cache = new int[len1][len2];
        Arrays.stream(cache).forEach(c -> Arrays.fill(c, -1));
        return dfs(word1, word2, len1 - 1, len2 - 1, cache);
    }

    private int dfs(String s1, String s2, int i, int j, int[][] cache) {
        if (i < 0) {
            return j + 1;
        }
        if (j < 0) {
            return i + 1;
        }
        if (s1.charAt(i) == s2.charAt(j)) {
            return dfs(s1, s2, i - 1, j - 1, cache);
        } else {
            if (cache[i][j] != -1) {
                return cache[i][j];
            }
            int res = Math.min(Math.min(dfs(s1, s2, i - 1, j, cache), dfs(s1, s2, i, j - 1, cache)), dfs(s1, s2, i - 1, j - 1, cache)) + 1;
            cache[i][j] = res;
            return res;
        }
    }
}
