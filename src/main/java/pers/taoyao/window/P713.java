package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/26
 * @Version v1.0
 * @description
 */
public class P713 {

    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int mulSum = 1;
        int len = nums.length, ans = 0;
        int l = 0, r;
        for (r = 0; r < len && l <= r; ) {
            while (r < len && mulSum * nums[r] < k) {
                mulSum *= nums[r];
                r++;
            }
            ans += r - l;
            if (r < len && nums[r] >= k) {
                l++;
                while (l < len && l < r) {
                    ans += r - l;
                    l++;
                }
                r++;
                l = r;
                mulSum = 1;
                continue;
            }
            mulSum /= nums[l];
            l++;
        }
        while (l < len && l < r) {
            ans += r - l;
            l++;
        }
        return ans;
    }

    public static void main(String[] args) {
        P713 p713 = new P713();
        int[] nums = {76,8,75,22};
        int k = 18;
        p713.numSubarrayProductLessThanK(nums, k);
    }
}
