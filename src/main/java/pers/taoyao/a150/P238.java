package pers.taoyao.a150;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/11/29
 * @Version v1.0
 * @description
 */
public class P238 {

    public int[] productExceptSelf(int[] nums) {
        int len = nums.length;
        int[] mul = new int[len];
        Arrays.fill(mul, 1);
        int temp = 1;
        for (int i = 0; i < len; i++) {
            mul[i] *= temp;
            temp *= nums[i];
        }
        temp = 1;
        for (int i = len - 1; i >= 0; i--) {
            mul[i] *= temp;
            temp *= nums[i];
        }
        return mul;
    }
}
