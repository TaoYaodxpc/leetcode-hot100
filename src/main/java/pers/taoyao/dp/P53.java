package pers.taoyao.dp;

/**
 *
 * @author admin
 * @date 2025/12/9
 * @Version v1.0
 * @description
 */
public class P53 {

    public int maxSubArray(int[] nums) {
        int len = nums.length;
        int pre = 0, ans = nums[0];
        for (int i = 0; i < len; i++) {
            pre = Math.max(pre, 0) + nums[i];
            ans = Math.max(pre, ans);
        }
        return ans;
    }
}
