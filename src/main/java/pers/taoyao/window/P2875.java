package pers.taoyao.window;

import java.util.Arrays;
import java.util.Comparator;

/**
 *
 * @author admin
 * @date 2026/1/25
 * @Version v1.0
 * @description
 */
public class P2875 {

    public int minSizeSubarray(int[] nums, int target) {
        int sum = Arrays.stream(nums).sum();
        int cnt = target / sum;
        target %= sum;
        if (target == 0) {
            return cnt * nums.length;
        }
        int l = 0, ans = Integer.MAX_VALUE;
        int len = nums.length;
        for (int r = 0; r < len * 2; r++) {
            target -= nums[r % len];
            while (l <= r && target <= 0) {
                if (target == 0) {
                    ans = Math.min(ans, r - l + 1);
                }
                target += nums[l % len];
                l++;
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans + cnt * len;
    }

    public static void main(String[] args) {
        P2875 p2875 = new P2875();
        int[] nums = {1,6,5,5,1,1,2,5,3,1,5,3,2,4,6,6};
        int target = 56;
        p2875.minSizeSubarray(nums, target);
    }
}
