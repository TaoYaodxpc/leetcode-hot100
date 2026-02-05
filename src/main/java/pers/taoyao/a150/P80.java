package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/11/28
 * @Version v1.0
 * @description
 */
public class P80 {

    public int removeDuplicates(int[] nums) {
        int len = nums.length;
        int l = 1, r = 1, cnt = 1;
        while (r < len) {
            if (nums[r - 1] == nums[r]) {
                cnt++;
                if (cnt < 3) {
                    nums[l++] = nums[r];
                }
            } else {
                nums[l++] = nums[r];
                cnt = 1;
            }
            r++;
        }
        return l;
    }
}
