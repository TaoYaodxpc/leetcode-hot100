package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/6
 * @Version v1.0
 * @description
 */
public class P1004 {

    public int longestOnes(int[] nums, int k) {
        int[] cnt = new int[2];
        int l = 0, ans = 0;
        for (int r = 0; r < nums.length; r++) {
            cnt[nums[r]]++;
            while (cnt[0] > k) {
                cnt[nums[l]]--;
                l++;
            }
            ans = Math.max(ans, r - l + 1);
        }
        return ans;
    }
}
