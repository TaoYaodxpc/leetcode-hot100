package pers.taoyao.window;

import java.util.*;

/**
 *
 * @author admin
 * @date 2026/1/5
 * @Version v1.0
 * @description
 */
public class P2841 {

    public long maxSum(List<Integer> nums, int m, int k) {
        Map<Integer, Integer> mp = new HashMap<>();
        long ans = 0, sum = 0;
        for (int i = 0; i < k - 1; i++) {
            mp.merge(nums.get(i), 1, Integer::sum);
            sum += nums.get(i);
        }
        for (int i = k - 1; i < nums.size(); i++) {
            mp.merge(nums.get(i), 1, Integer::sum);
            sum += nums.get(i);
            if (mp.size() >= m) {
                ans = Math.max(ans, sum);
            }
            Integer head = nums.get(i - k + 1);
            sum -= head;
            mp.put(head, mp.get(head) - 1);
            if (mp.get(head) == 0) {
                mp.remove(head);
            }
        }
        return ans;
    }
}
