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
public class P2461 {

    public long maximumSubarraySum(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        int l = 0;
        long sum = 0, ans = 0;
        for (int i = 0; i < nums.length;) {
            if (set.contains(nums[i])) {
                set.remove(nums[l]);
                sum -= nums[l];
                l++;
            } else {
                sum += nums[i];
                set.add(nums[i]);
                if (set.size() == k) {
                    ans = Math.max(ans, sum);
                    sum -= nums[l];
                    set.remove(nums[l]);
                    l++;
                }
                i++;
            }
        }
        return ans;
    }
}
