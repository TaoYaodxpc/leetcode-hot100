package pers.taoyao.hot100.array;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/11/10
 * @Version v1.0
 * @description
 */
public class P238 {

    public int[] productExceptSelf(int[] nums) {
        int len = nums.length;
        int[] ans = new int[len];
        Arrays.fill(ans, 1);
        int pre = 1;
        for (int i = 1; i < len; i++) {
            pre *= nums[i - 1];
            ans[i] *= pre;
        }
        pre = 1;
        for (int i = len - 2; i >= 0; i--) {
            pre *= nums[i + 1];
            ans[i] *= pre;
        }
        return ans;
    }
}
