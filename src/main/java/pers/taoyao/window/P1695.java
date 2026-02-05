package pers.taoyao.window;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2026/1/5
 * @Version v1.0
 * @description
 */
public class P1695 {

    public int maximumUniqueSubarray(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int ans = 0, sum = 0, l = 0;
        for (int i = 0; i < nums.length;) {
            if (set.contains(nums[i])) {
                set.remove(nums[l]);
                sum -= nums[l];
                l++;
            } else {
                set.add(nums[i]);
                sum += nums[i];
                ans = Math.max(sum, ans);
                i++;
            }
        }
        return ans;
    }
}
