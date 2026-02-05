package pers.taoyao.hot100.binarysearch;

/**
 *
 * @author admin
 * @date 2025/11/18
 * @Version v1.0
 * @description
 */
public class P153 {

    public int findMin(int[] nums) {
        int l = 0, r = nums.length - 1;
        if (nums[l] <= nums[r]) {
            return nums[l];
        }
        while (l <= r) {
            int mid = (l + r) >> 1;
            if (nums[0] <= nums[mid]) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return nums[l];
    }
}
