package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/11/28
 * @Version v1.0
 * @description
 */
public class P55 {

    public boolean canJump(int[] nums) {
        int len = nums.length;
        int rightMost = nums[0];
        for (int i = 0; i < len && rightMost < len - 1 && i <= rightMost; i++) {
            rightMost = Math.max(rightMost, i + nums[i]);
        }
        if (rightMost >= len - 1) {
            return true;
        } else {
            return false;
        }
    }
}
