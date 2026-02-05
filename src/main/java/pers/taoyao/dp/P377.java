package pers.taoyao.dp;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/12/8
 * @Version v1.0
 * @description
 */
public class P377 {

    public int combinationSum4Dp(int[] nums, int target) {
        int[] f = new int[target + 1];
        f[0] = 1;
        for (int i = 0; i <= target; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (i - nums[j] >= 0) {
                    f[i] += f[i - nums[j]];
                }
            }
        }
        return f[target];
    }

    int[] cache;

    public int combinationSum4(int[] nums, int target) {
        cache = new int[target + 1];
        Arrays.fill(cache, -1);
        return dfs(nums, target);
    }

    private int dfs(int[] nums, int target) {
        if (target <= 0) {
            return target == 0 ? 1 : 0;
        }
        if (cache[target] != -1) {
            return cache[target];
        }
        int ans = 0;
        for (int j = 0; j < nums.length; j++) {
            ans += dfs(nums, target - nums[j]);
        }
        cache[target] = ans;
        return ans;
    }
}
