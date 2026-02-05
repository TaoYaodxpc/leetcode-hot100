package pers.taoyao.window;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2026/1/25
 * @Version v1.0
 * @description
 */
public class P3795 {

    public int minLength(int[] nums, int k) {
        int l = 0, len = nums.length;
        int ans = len + 1;
        Map<Integer, Integer> numMap = new HashMap<>();
        for (int r = 0; r < nums.length; r++) {
            if (numMap.containsKey(nums[r])) {
                numMap.merge(nums[r], 1, Integer::sum);
                continue;
            }
            k -= nums[r];
            numMap.merge(nums[r], 1, Integer::sum);
            while (l <= r && k <= 0) {
                ans = Math.min(ans, r - l + 1);
                numMap.merge(nums[l], -1, Integer::sum);
                if (numMap.getOrDefault(nums[l], -1) == 0) {
                    numMap.remove(nums[l]);
                    k += nums[l];
                }
                l++;
            }
        }
        return ans == nums.length + 1 ? -1 : ans;
    }

    public static void main(String[] args) {
        P3795 p3795 = new P3795();
        int[] nums = {6,6,11};
        int k = 12;
        p3795.minLength(nums, k);
    }
}
