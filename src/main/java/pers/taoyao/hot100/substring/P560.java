package pers.taoyao.hot100.substring;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/11/9
 * @Version v1.0
 * @description
 */
public class P560 {

    public int subarraySum(int[] nums, int k) {
        int ans = 0, len = nums.length;
        for (int i = 0; i < len; i++) {
            int sum = 0;
            for (int j = i; j >= 0; j--) {
                sum += nums[j];
                if (sum == k) ans++;
            }
        }
        return ans;
    }

    public int subarraySumBetter(int[] nums, int k) {
        int ans = 0, len = nums.length;
        Map<Integer, Integer> mp = new HashMap<>();
        int pre = 0;
        mp.put(0, 1);
        for (int i = 0; i < len; i++) {
            pre += nums[i];
            if (mp.containsKey(pre - k)) {
                ans += mp.get(pre - k);
            }
            mp.put(pre, mp.getOrDefault(pre, 0) + 1);
        }
        return ans;
    }
}
