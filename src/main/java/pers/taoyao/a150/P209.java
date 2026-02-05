package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/11/30
 * @Version v1.0
 * @description
 */
public class P209 {

    public int minSubArrayLen(int target, int[] nums) {
        int len = nums.length;
        int ans = len + 1, sum = 0;
        int l = 0, r = 0;
        while (r < len && l < len) {
            sum += nums[r];
            while (l <= r && sum >= target){
                ans = Math.min(ans, r - l + 1);
                sum -= nums[l];
                l++;
            }
            r++;
        }
        return ans == len + 1 ? 0 : ans;
    }

    public static void main(String[] args) {
        P209 p209 = new P209();
        int[] nums = {2,3,1,2,4,3};
        p209.minSubArrayLen(7, nums);
    }
}
