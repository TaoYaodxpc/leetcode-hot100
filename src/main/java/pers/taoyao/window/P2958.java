package pers.taoyao.window;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2026/1/5
 * @Version v1.0
 * @description
 */
public class P2958 {

    public int maxSubarrayLength(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();
        int l = 0, ans = 0, cnt = 0;
        for (int i = 0; i < nums.length; i++) {
            mp.merge(nums[i], 1, Integer::sum);
            cnt++;
            while (mp.get(nums[i]) > k) {
                mp.merge(nums[l], -1, Integer::sum);
                l++;
                cnt--;
            }
            ans = Math.max(ans, cnt);
        }
        return ans;
    }
}
