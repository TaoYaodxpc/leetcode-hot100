package pers.taoyao.hot100.binarysearch;

/**
 *
 * @author admin
 * @date 2025/11/15
 * @Version v1.0
 * @description
 */
public class P35 {

    public int searchInsert(int[] nums, int target) {
        int l = 0, r = nums.length - 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] < target) {
                l = mid + 1;
            } else if (nums[mid] > target){
                r = mid - 1;
            } else {
                return mid;
            }
        }
        return nums[l] > target ? l : l + 1;
    }
}
