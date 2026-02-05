package pers.taoyao.hot100.dp;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/11/25
 * @Version v1.0
 * @description
 */
public class P494 {

    int[][] cache;

    public int findTargetSumWays(int[] nums, int target) {
        int len = nums.length;
        target += Arrays.stream(nums).sum();
        if (target < 0 || target % 2 == 1) {
            return 0;
        }
        target /= 2;
        cache = new int[len + 1][target + 1];
        Arrays.stream(cache).forEach(num -> Arrays.fill(num, -1));
        return dfs(nums, len - 1, target);
    }

    private int dfs(int[] nums, int i, int c) {
        if (i < 0) {
            return c == 0 ? 1 : 0;
        }
        if (cache[i][c] != -1) {
            return cache[i][c];
        }
        if (c < nums[i]) {
            return dfs(nums, i - 1, c);
        }
        int cnt = dfs(nums, i - 1, c) + dfs(nums, i - 1, c - nums[i]);
        cache[i][c] = cnt;
        return cnt;
    }

    public int findTargetSumWaysDp(int[] nums, int target) {
        int len = nums.length;
        target += Arrays.stream(nums).sum();
        if (target < 0 || target % 2 == 1) {
            return 0;
        }
        target /= 2;
        int[] f = new int[target + 1];
        f[0] = 1;
        for (int i = 0; i < len; i++) {
            for (int j = target; j >= 0; j--) {
                if (j >= nums[i]) {
                    f[j] = f[j] + f[j - nums[i]];
                }
            }
        }
        return f[target];
    }

    public static void main(String[] args) {
        P494 p494 = new P494();
        int[] nums = {1,1,1,1,1};
        int target = 3;
        p494.findTargetSumWays(nums, target);
    }
}
