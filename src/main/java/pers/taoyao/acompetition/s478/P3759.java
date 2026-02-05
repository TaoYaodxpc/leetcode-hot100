package pers.taoyao.acompetition.s478;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/12/7
 * @Version v1.0
 * @description
 */
public class P3759 {

    public int countElements(int[] nums, int k) {
        int len = nums.length;
        if (k == 0) {
            return len;
        }
        Arrays.sort(nums);
        for (int i = len - k - 1; i >= 0; i--) {
            if ((i + 1 < len) && nums[i] < nums[i + 1]) {
                return i + 1;
            }
        }
        return 0;
    }
}
