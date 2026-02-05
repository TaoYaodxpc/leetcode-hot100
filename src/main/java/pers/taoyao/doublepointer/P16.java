package pers.taoyao.doublepointer;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2026/1/30
 * @Version v1.0
 * @description
 */
public class P16 {

    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int len = nums.length, ans = 0x3f3f3f3f;
        for (int i = 0; i < len - 2; i++) {
            int x = nums[i];
            if (i > 0 && x == nums[i - 1]) continue;
            int l = i + 1, r = len - 1;
            while (l < r) {
                int sum = x + nums[l] + nums[r];
                if (sum < target) {
                    l++;
                } else if (sum > target) {
                    r--;
                } else {
                    return target;
                }
                if (Math.abs(target - sum) < Math.abs(target - ans)) {
                    ans = sum;
                }
            }
        }
        return ans;
    }
}
