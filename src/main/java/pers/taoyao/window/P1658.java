package pers.taoyao.window;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2026/1/6
 * @Version v1.0
 * @description
 */
public class P1658 {

    public int minOperations(int[] nums, int x) {
        Map<Integer, Integer> sum_pos = new HashMap<>();
        sum_pos.put(0, -1);
        int sum = 0, pre = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        int t = sum - x, ans = -1;
        for (int i = 0; i < nums.length; i++) {
            pre += nums[i];
            sum_pos.put(pre, i);
            if (sum_pos.containsKey(pre - t)) {
                ans = Math.max(ans, i - sum_pos.get(pre - t));
            }
        }
        return ans == -1 ? -1 : nums.length - ans;
    }

    public int minOperationsBetter(int[] nums, int x) {
        int sum = Arrays.stream(nums).sum();
        int target = sum - x;
        if (target < 0) {
            return -1;
        }
        int l = 0, ans = -1;
        sum = 0;
        for (int r = 0; r < nums.length; r++) {
            sum += nums[r];
            while (sum > target) {
                sum -= nums[l];
                l++;
            }
            if (sum == target) {
                ans = Math.max(ans, r - l + 1);
            }
        }
        return ans == -1 ? ans : nums.length - ans;
    }

    public static void main(String[] args) {
        P1658 p1658 = new P1658();
        int[] nums = {8828,9581,49,9818,9974,9869,9991,10000,10000,10000,9999,9993,9904,8819,1231,6309};
        p1658.minOperations(nums, 134365);
    }
}
