package pers.taoyao.dp;

/**
 *
 * @author admin
 * @date 2025/12/8
 * @Version v1.0
 * @description
 */
public class P746 {

    public int minCostClimbingStairs(int[] cost) {
        int len = cost.length;
        if (len < 2) {
            return len == 1 ? cost[0] : 0;
        }
        int[] f = new int[len + 1];
        for (int i = 2; i <= len; i++) {
            f[i] = Math.min(f[i - 1] + cost[i - 1], f[i - 2] + cost[i - 2]);
        }
        return f[len];
    }
}
