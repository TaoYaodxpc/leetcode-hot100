package pers.taoyao.dp;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/12/8
 * @Version v1.0
 * @description
 */
public class P3693 {

    public int climbStairs(int n, int[] costs) {
        int[] f = new int[n + 2];
        for (int i = 1; i <= n; i++) {
            f[i] = Integer.MAX_VALUE;
            for (int j = 1; j < 4 && i - j >= 0; j++) {
                f[i] = Math.min(f[i], f[i - j] + costs[i - 1] + j * j);
            }
        }
        return f[n];
    }
}
