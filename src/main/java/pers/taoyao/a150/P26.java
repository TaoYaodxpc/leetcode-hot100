package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/11/28
 * @Version v1.0
 * @description
 */
public class P26 {

    public int removeDuplicates(int[] nums) {
        int len = nums.length;
        int l = 0, r = 1;
        while (r < len) {
            if (nums[r] != nums[r - 1]) {
                nums[l] = nums[r];
                l++;
            }
            r++;
        }
        return l;
    }
}
