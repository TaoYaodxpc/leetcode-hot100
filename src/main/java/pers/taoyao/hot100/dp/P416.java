package pers.taoyao.hot100.dp;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2025/11/22
 * @Version v1.0
 * @description
 */
public class P416 {

    Set<Integer> indexSet = new HashSet<>();

    boolean ans = false;

    public boolean canPartitionDp(int[] nums) {
        int sum = 0, len = nums.length;
        for (int i = 0; i < len; i++) {
            sum += nums[i];
        }
        if (sum % 2 == 1) {
            return false;
        }
        sum /= 2;
        boolean[][] dp = new boolean[len + 1][sum * 2];
        for (int i = 0; i < len; i++) {
            dp[i][0] = true;
        }
        dp[0][nums[0]] = true;
        for (int i = 1; i < len; i++) {
            for (int j = 1; j <= sum; j++) {
                if (j < nums[i]) {
                    dp[i][j] = dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i - 1][j] | dp[i - 1][j - nums[i]];
                }
            }
        }
        return dp[len - 1][sum];
    }

    public boolean canPartitionDfs(int[] nums) {
        int sum = 0, len = nums.length;
        for (int i = 0; i < len; i++) {
            sum += nums[i];
        }
        if (sum % 2 == 1) {
            return ans;
        }
        sum /= 2;
        dfs(nums, 0, sum);
        return ans;
    }

    public void dfs(int[] nums, int u, int target) {
        if (indexSet.size() >= nums.length) {
            return;
        } else if (target < 0) {
            return;
        } else if (target == 0) {
            ans = true;
            return;
        }
        if (ans) {
            return;
        }
        for (int i = u; i < nums.length; i++) {
            if (indexSet.contains(i)) {
                continue;
            }
            indexSet.add(i);
            dfs(nums, i, target - nums[i]);
            indexSet.remove(i);
        }
    }
}
