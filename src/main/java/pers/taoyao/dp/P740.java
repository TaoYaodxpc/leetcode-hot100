package pers.taoyao.dp;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/12/9
 * @Version v1.0
 * @description
 */
public class P740 {

    Map<Integer, Integer> mp = new HashMap<>();
    int ans = 0;

    public int deleteAndEarn(int[] nums) {
        for (int num : nums) {
            mp.merge(num, 1, Integer::sum);
        }
        dfs(nums, nums.length, 0);
        return ans;
    }

    private void dfs(int[] nums, int n, int sum) {
        if (n <= 0) {
            ans = Math.max(ans, sum);
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            Integer cnt = mp.get(x);
            if (cnt == 0) {
                continue;
            }
            mp.merge(x, -1, Integer::sum);
            sum += x;
            Integer x1 = mp.getOrDefault(x - 1, 0);
            Integer x2 = mp.getOrDefault(x + 1, 0);
            mp.put(x - 1, 0);
            mp.put(x + 1, 0);
            n -= 1 + x1 + x2;
            dfs(nums, n, sum);
            sum -= x;
            mp.merge(x, 1, Integer::sum);
            mp.put(x - 1, x1);
            mp.put(x + 1, x2);
            n += 1 + x1 + x2;
        }
    }
}
