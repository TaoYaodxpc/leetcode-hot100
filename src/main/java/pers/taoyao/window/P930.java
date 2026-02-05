package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/27
 * @Version v1.0
 * @description
 */
public class P930 {

    public int numSubarraysWithSum(int[] nums, int goal) {
        int len = nums.length, ans = 0;
        int sum0 = 0, sum1 = 0;
        int l0 = 0, l1 = 0, r;
        for (r = 0; r < len; r++) {
            sum0 += nums[r];
            sum1 += nums[r];

            while (sum0 >= goal && l0 <= r) {
                sum0 -= nums[l0];
                l0++;
            }
            while (sum1 >= goal + 1 && l1 <= r) {
                sum1 -= nums[l1];
                l1++;
            }
            ans += l0 - l1;
        }
        return ans;
    }
}
