package pers.taoyao.hot100.array;

import java.util.Arrays;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/10
 * @Version v1.0
 * @description
 */
public class P189 {

    public void rotate(int[] nums, int k) {
        int l = 0, r = nums.length - 1;
        k %= nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    public void reverse(int[] nums, int l, int r) {
        while (l < r) {
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;
            l++;
            r--;
        }
    }
}
