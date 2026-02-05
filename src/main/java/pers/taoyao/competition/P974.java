package pers.taoyao.competition;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/12/4
 * @Version v1.0
 * @description
 */
public class P974 {

    public int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();
        int pre = 0, len = nums.length, ans = 0;
        for (int i = 0; i < len; i++) {
            mp.merge(pre, 1, Integer::sum);
            pre = ((pre + nums[i]) % k + k) % k;
            ans += mp.getOrDefault(pre, 0);
        }
        return ans;
    }
}
