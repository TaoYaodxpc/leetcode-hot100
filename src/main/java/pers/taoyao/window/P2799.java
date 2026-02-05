package pers.taoyao.window;

import java.util.*;

/**
 *
 * @author admin
 * @date 2026/1/27
 * @Version v1.0
 * @description
 */
public class P2799 {

    public int countCompleteSubarrays(int[] nums) {
        Map<Integer, Integer> numMap = new HashMap<>();
        for (int num : nums) {
            numMap.merge(num, 1, Integer::sum);
        }
        int unEqual = numMap.size();
        int len = nums.length, ans = 0;
        int l = 0, r;
        numMap.clear();
        for (r = 0; r < len; r++) {
            numMap.merge(nums[r], 1, Integer::sum);
            while (numMap.size() >= unEqual) {
                if (numMap.merge(nums[l], -1, Integer::sum) == 0) {
                    numMap.remove(nums[l]);
                }
                l++;
            }
            ans += l;
        }
        return ans;
    }
}
