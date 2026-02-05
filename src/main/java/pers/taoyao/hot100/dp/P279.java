package pers.taoyao.hot100.dp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/21
 * @Version v1.0
 * @description
 */
public class P279 {

    public int numSquares(int n) {
        List<Integer> numList = new ArrayList<>();
        for (int i = 1; i * i <= n; i++) {
            numList.add(i * i);
        }
        int[] dp = new int[n + 1];
        Arrays.fill(dp, n);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < numList.size(); j++) {
                if (numList.get(j) <= i) {
                    dp[i] = Math.min(dp[i], dp[i - numList.get(j)] + 1);
                }
            }
        }
        return dp[n];
    }
}
