package pers.taoyao.hot100.array;

/**
 *
 * @author admin
 * @date 2025/11/10
 * @Version v1.0
 * @description
 */
public class P41 {

    public int firstMissingPositive(int[] nums) {
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            if (nums[i] <= 0) {
                nums[i] = len + 1;
            }
        }
        for (int i = 0; i < len; i++) {
            int temp = Math.abs(nums[i]);
            if (temp < len + 1) {
                nums[temp - 1] = -Math.abs(nums[temp - 1]);
            }
        }
        for (int i = 0; i < len; i++) {
            if (nums[i] >= 0) {
                return i + 1;
            }
        }
        return len + 1;
    }

    public int firstMissingPositiveSwap(int[] nums) {
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            int x = nums[i];
            while (x > 0 && x <= len && x - 1 != i) {
                int temp = nums[x - 1];
                swap(nums, x - 1, i);
                if (nums[i] == nums[x - 1]) break;
                x = temp;
            }
        }
        for (int i = 0; i < len; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return len + 1;
    }

    public void swap(int[] nums, int l, int r) {
        int temp = nums[l];
        nums[l] = nums[r];
        nums[r] = temp;
    }

    public static void main(String[] args) {
        int[] nums = {3,4,-1,1};
        P41 p41 = new P41();
        p41.firstMissingPositive(nums);
    }
}
