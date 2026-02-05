package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/11/28
 * @Version v1.0
 * @description
 */
public class P45 {

    public int jump(int[] nums) {
        int len = nums.length;
        int rightMost = nums[0], cnt = 0;
        for (int i = 1; i < len;) {
            int temp = rightMost;
            while (i <= temp && i < len) {
                rightMost = Math.max(rightMost, i + nums[i]);
                i++;
            }
            cnt++;
        }
        return cnt;
    }
}
