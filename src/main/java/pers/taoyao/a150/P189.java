package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/11/28
 * @Version v1.0
 * @description
 */
public class P189 {

    public void rotate(int[] nums, int k) {
        int len = nums.length;
        int cnt = 0, index = 0, aft = nums[0];
        while (cnt < len) {
            int temp = nums[(index + k) % len];
            nums[(index + k) % len] = aft;
            aft = temp;
            index = (index + k) % len;
            cnt++;
        }
    }
}
