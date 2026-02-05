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
public class P3279 {

    public long numGoodSubarrays(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();
        int pre = 0;
        long ans = 0;
        for (int i = 0; i < nums.length; i++) {
            mp.merge(pre, 1, Integer::sum);
            pre = ((pre + nums[i]) % k) % k;
            ans += mp.getOrDefault(pre, 0);
        }
        for (int i = 0; i < nums.length;) {
            int start = i, x = nums[i];
            while (i < nums.length && nums[i] == x) {
                i++;
            }
            int len = i - start;
            for (int j = 1; j <= len; j++) {
                if ((long) x * j % k == 0) {
                    ans -= (len - j);
                }
            }
        }
        return ans;
    }

    public long numGoodSubarraysBetter(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();
        mp.put(0, 1);
        int start = 0;
        long ans = 0, pre = 0;
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            if (i > 0 && x != nums[i - 1]) {
                long p = pre;
                for (int j = i - start; j > 0; j--) {
                    mp.merge((int) (p % k), 1, Integer::sum);
                    p -= nums[i - 1];
                }
                start = i;
            }
            pre += x;
            ans += mp.getOrDefault((int) (pre % k), 0);
        }
        return ans;
    }
}
