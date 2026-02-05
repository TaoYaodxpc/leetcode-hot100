package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/11/28
 * @Version v1.0
 * @description
 */
public class P27 {

    public int removeElement(int[] nums, int val) {
        int len = nums.length;
        int l = 0, r = len - 1;
        while (l < r) {
            if (nums[l] == val) {
                swap(nums, l, r);
                r--;
            } else {
                l++;
            }
        }
        return l;
    }

    private static void swap(int[] nums, int l, int r) {
        int temp = nums[l];
        nums[l] = nums[r];
        nums[r] = temp;
    }

    public static void main(String[] args) {
        P27 p27 = new P27();
        int[] nums = {0,1,2,2,3,0,4,2};
        p27.removeElement(nums, 2);
    }
}
