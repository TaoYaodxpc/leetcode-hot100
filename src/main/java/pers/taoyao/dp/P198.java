package pers.taoyao.dp;

/**
 *
 * @author admin
 * @date 2025/12/8
 * @Version v1.0
 * @description
 */
public class P198 {

    public int rob(int[] nums) {
        int len = nums.length;
        if (len < 2) {
            return nums[len - 1];
        }
        int[] f = new int[len];
        f[0] = nums[0];
        f[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < len; i++) {
            f[i] = Math.max(f[i - 1], f[i - 2] + nums[i]);
        }
        return Math.max(f[len - 1], f[len - 2]);
    }
}
