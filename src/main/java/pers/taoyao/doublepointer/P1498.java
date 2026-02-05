package pers.taoyao.doublepointer;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2026/1/31
 * @Version v1.0
 * @description
 */
public class P1498 {

    public int numSubseq(int[] nums, int target) {
        int mod = 1_000_000_007;
        Arrays.sort(nums);
        int l = 0, r = nums.length - 1;
        int ans = 0;
        int[] times = new int[100_000];
        times[0] = 1;
        for (int i = 1; i < times.length; i++) {
            times[i] = times[i - 1] * 2 % mod;
        }
        while (l <= r) {
            int sum = nums[l] + nums[r];
            if (sum <= target) {
                ans = (times[r - l] + ans) % mod;
                l++;
            } else {
                r--;
            }
        }
        return ans;
    }

}
