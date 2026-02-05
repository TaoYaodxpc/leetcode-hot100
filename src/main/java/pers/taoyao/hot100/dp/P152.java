package pers.taoyao.hot100.dp;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/11/22
 * @Version v1.0
 * @description
 */
public class P152 {

    public int maxProductDp(int[] nums) {
        int len = nums.length;
        long[] maxF = new long[len];
        long[] minF = new long[len];
        maxF[0] = nums[0];
        minF[0] = nums[0];
        for (int i = 1; i < len; i++) {
            maxF[i] = Math.max(maxF[i - 1] * nums[i], Math.max(nums[i], minF[i - 1] * nums[i]));
            minF[i] = Math.min(minF[i - 1] * nums[i], Math.min(nums[i], maxF[i - 1] * nums[i]));
        }
        int ans = (int) maxF[0];
        for (int i = 0; i < len; i++) {
            ans = Math.max(ans, (int) maxF[i]);
        }
        return ans;
    }

    public int maxProduct(int[] nums) {
        int ans = nums[0];
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            int mul = 1;
            for (int j = i; j >= 0; j--) {
                mul *= nums[j];
                ans = Math.max(mul, ans);
            }
        }
        return ans;
    }
}
