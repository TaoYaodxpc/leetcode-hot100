package pers.taoyao.window;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2026/1/23
 * @Version v1.0
 * @description
 */
public class P1838 {

    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int len = nums.length, ans = 1;
        int l = 0, r = 0;
        long sumL = 0, sumR = 0;
        while (r < len) {
            while (r < len && (long) (r - l) * nums[r] - (sumR - sumL) <= k) {
                sumR += nums[r];
                r++;
            }
            ans = Math.max(ans, r - l);
            sumL += nums[l];
            l++;
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 10};
        int k = 1;
        P1838 p1838 = new P1838();
        p1838.maxFrequency(nums, k);
    }
}
