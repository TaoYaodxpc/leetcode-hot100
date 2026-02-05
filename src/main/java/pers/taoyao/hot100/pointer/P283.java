package pers.taoyao.hot100.pointer;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/11/4
 * @Version v1.0
 * @description 移动零
 */
public class P283 {

    public void moveZeroes(int[] nums) {
        int l = 0, r = 0;
        while (r < nums.length) {
            while (r < nums.length && nums[r] == 0) {
                r++;
            }
            if (r == nums.length) break;
            if (nums[l] == 0) {
                nums[l] = nums[r];
                nums[r] = 0;
            }
            l++;
            r++;
        }
    }
}
