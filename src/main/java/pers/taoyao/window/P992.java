package pers.taoyao.window;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2026/1/27
 * @Version v1.0
 * @description
 */
public class P992 {

    public int subarraysWithKDistinct(int[] nums, int k) {
        Map<Integer, Integer> numMap0 = new HashMap<>();
        Map<Integer, Integer> numMap1 = new HashMap<>();
        int len = nums.length, ans = 0;
        int l0 = 0, l1 = 0, r;
        for (r = 0; r < len; r++) {
            numMap0.merge(nums[r], 1, Integer::sum);
            numMap1.merge(nums[r], 1, Integer::sum);
            while (numMap0.size() >= k) {
                Integer numCnt = numMap0.merge(nums[l0], -1, Integer::sum);
                if (numCnt == 0) {
                    numMap0.remove(nums[l0]);
                }
                l0++;
            }
            while (numMap1.size() > k) {
                Integer numCnt = numMap1.merge(nums[l1], -1, Integer::sum);
                if (numCnt == 0) {
                    numMap1.remove(nums[l1]);
                }
                l1++;
            }
            ans += l0 - l1;
        }
        return ans;
    }
}
