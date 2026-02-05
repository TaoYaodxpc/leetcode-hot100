package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/27
 * @Version v1.0
 * @description
 */
public class P1248 {

    public int numberOfSubarrays(int[] nums, int k) {
        int len = nums.length, ans = 0;
        int cnt0 = 0, cnt1 = 0;
        int l0 = 0, l1 = 0, r;
        for (r = 0; r < len; r++) {
            if (nums[r] % 2 == 1) {
                cnt0++;
                cnt1++;
            }
            while (cnt0 >= k) {
                if (nums[l0] % 2 == 1) {
                    cnt0--;
                }
                l0++;
            }
            while (cnt1 >= k + 1) {
                if (nums[l1] % 2 == 1) {
                    cnt1--;
                }
                l1++;
            }
            ans += l0 - l1;
        }
        return ans;
    }
}
