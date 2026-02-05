package pers.taoyao.doublepointer;

/**
 *
 * @author admin
 * @date 2026/1/29
 * @Version v1.0
 * @description
 */
public class P977 {

    public int[] sortedSquares(int[] nums) {
        int len = nums.length;
        int[] ans = new int[len];
        int mid = 1;
        while (mid < len && Math.abs(nums[mid - 1]) >= Math.abs(nums[mid])) {
            mid++;
        }
        int l = mid - 1, r = mid;
        int index = 0;
        while (l >= 0 && r < len) {
            if (Math.abs(nums[l]) < Math.abs(nums[r])) {
                ans[index++] = nums[l] * nums[l--];
            } else {
                ans[index++] = nums[r] * nums[r++];
            }
        }
        while (l >= 0) {
            ans[index++] = nums[l] * nums[l--];
        }
        while (r < len) {
            ans[index++] = nums[r] * nums[r++];
        }
        return ans;
    }
}
