package pers.taoyao.hot100.dp;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/11/20
 * @Version v1.0
 * @description
 */
public class P198 {

    public int rob(int[] nums) {
        // dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i])
        int len = nums.length;
        if (len < 2) {
            return nums[len - 1];
        }
        int[] dp = new int[len];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < len; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }
        return Math.max(dp[len - 1], dp[len - 2]);
    }

    public int robBetter(int[] nums) {
        int len = nums.length;
        if (len < 2) {
            return nums[len - 1];
        }
        int ans = nums[0], p = 0, q = 0;
        for (int i = 1; i <= len; i++) {
            p = q;
            q = ans;
            ans = Math.max(q, p + nums[i]);
        }
        return ans;
    }

    public int robDfs(int[] nums) {
        int len = nums.length;
        int[] cache = new int[len];
        Arrays.fill(cache, -1);
        return dfs(nums, len - 1, cache);
    }

    private int dfs(int[] nums, int i, int[] cache) {
        if (i < 0) {
            return 0;
        }
        if (cache[i] != -1) {
            return cache[i];
        }
        int res = Math.max(dfs(nums, i - 1, cache), dfs(nums, i - 2, cache) + nums[i]);
        cache[i] = res;
        return res;
    }

    public int robDfsBetter(int[] nums) {
        int len = nums.length;
        if (len < 2) {
            return nums[0];
        }
        int[] f = new int[len];
        f[0] = nums[0];
        f[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < len; i++) {
            f[i] = Math.max(f[i - 1], f[i - 2] + nums[i]);
        }
        return f[len - 1];
    }

    public int robDfsBest(int[] nums) {
        int len = nums.length;
        int f1 = 0, f2 = 0, f = 0;
        for (int i = 0; i < len; i++) {
            f = Math.max(f1, f2 + nums[i]);
            f2 =f1;
            f1 = f;
        }
        return f1;
    }
}
