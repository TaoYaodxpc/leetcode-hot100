package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/25
 * @Version v1.0
 * @description
 */
public class P209 {

    public int minSubArrayLen(int target, int[] nums) {
        int l = 0, r = 0;
        int ans = Integer.MAX_VALUE;
        for (r = 0; r < nums.length; r++) {
            target -= nums[r];
            while (l <= r && target <= 0) {
                ans = Math.min(ans, r - l + 1);
                target += nums[l];
                l++;
            }
        }
        return ans == Integer.MAX_VALUE ? 0 : ans;
    }

    public static void main(String[] args) {
        P209 p209 = new P209();
        int target = 7;
        int[] nums = {2,3,1,2,4,3};
        p209.minSubArrayLen(target, nums);
    }
}
