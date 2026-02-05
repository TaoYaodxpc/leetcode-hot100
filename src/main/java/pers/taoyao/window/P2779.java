package pers.taoyao.window;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2026/1/23
 * @Version v1.0
 * @description
 */
public class P2779 {

    public int maximumBeauty(int[] nums, int k) {
        Arrays.sort(nums);
        int len = nums.length;
        int l = 0, r = 0, ans = 1;
        int maxRange = nums[0] + k;
        while (r < len) {
            if (nums[r] - k <= maxRange) {
                r++;
            } else {
                ans = Math.max(ans, r - l);
                l++;
                maxRange = nums[l] + k;
            }
        }
        return Math.max(ans, r - l);
    }
}
