package pers.taoyao.hot100.greedy;

/**
 *
 * @author admin
 * @date 2025/11/19
 * @Version v1.0
 * @description
 */
public class P55 {

    public boolean canJumpBest(int[] nums) {
        int len = nums.length, rightMost = 0;
        for (int i = 0; i < len; i++) {
            if (i <= rightMost) {
                rightMost = Math.max(rightMost, i + nums[i]);
                if (rightMost >= len -  1) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean canJump(int[] nums) {
        int len = nums.length, cnt = 0;
        boolean[] flag = new boolean[len];
        flag[0] = true;
        for (int i = 0; i < len; i++) {
            if (!flag[i]) {
                continue;
            }
            for (int j = cnt; j <= i + nums[i] && j < len; j++) {
                flag[j] = true;
            }
            cnt = i + nums[i];
        }
        return flag[len - 1];
    }

    public boolean canJumpBetter(int[] nums) {
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            if (nums[i] == 0) {
                boolean flag = false;
                for (int j = i; j >= 0; j++) {
                    if (nums[j] - (i - j) > 0) {
                        flag = true;
                        break;
                    }
                }
                if (flag == false) {
                    return false;
                }
            }
        }
        return true;
    }
}
