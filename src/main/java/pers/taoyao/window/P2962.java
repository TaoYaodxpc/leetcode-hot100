package pers.taoyao.window;

import java.util.Arrays;
import java.util.OptionalInt;

/**
 *
 * @author admin
 * @date 2026/1/27
 * @Version v1.0
 * @description
 */
public class P2962 {

    public long countSubarrays(int[] nums, int k) {
        int maxNum = Arrays.stream(nums).max().getAsInt();
        int len = nums.length, cnt = 0;
        long ans = 0;
        int l = 0, r;
        for (r = 0; r < len; r++) {
            if (nums[r] == maxNum) {
                cnt++;
            }
            while (cnt >= k) {
                if (nums[l] == maxNum) {
                    cnt--;
                }
                l++;
            }
            ans += l;
        }
        return ans;
    }
}
