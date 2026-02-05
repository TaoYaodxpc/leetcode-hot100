package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/26
 * @Version v1.0
 * @description
 */
public class P2302 {

    public long countSubarrays(int[] nums, long k) {
        int len = nums.length;
        long ans = 0, sum = 0;
        int l = 0, r;
        for (r = 0; r < len; r++) {
            sum += nums[r];
            while (sum * (r - l + 1) >= k) {
                sum -= nums[l];
                l++;
            }
            ans += r - l + 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        P2302 p2302 = new P2302();
        int[] nums = {2,1,4,3,5};
        long k = 10;
        p2302.countSubarrays(nums, k);
    }
}
