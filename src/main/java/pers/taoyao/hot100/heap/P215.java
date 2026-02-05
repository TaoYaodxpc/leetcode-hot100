package pers.taoyao.hot100.heap;

/**
 *
 * @author admin
 * @date 2025/11/19
 * @Version v1.0
 * @description
 */
public class P215 {

    public int findKthLargest(int[] nums, int k) {
        int len = nums.length;
        buildHeap(nums);
        for (int i = 0; i < k - 1; i++) {
            nums[0] = nums[--len];
            int index = 0;
            getMaxNum(nums, len, index);
        }
        return nums[0];
    }

    private void getMaxNum(int[] nums, int len, int index) {
        while (true) {
            int kid = 2 * index + 1;
            if (kid >= len) {
                break;
            }
            if (kid + 1 < len && nums[kid] < nums[kid + 1]) {
                kid++;
            }
            if (nums[index] >= nums[kid]) {
                break;
            } else {
                int temp = nums[index];
                nums[index] = nums[kid];
                nums[kid] = temp;
                index = kid;
            }
        }
    }

    public void buildHeap(int[] nums) {
        int len = nums.length;
        for (int i = len / 2 - 1; i >= 0; i--) {
            int index = i;
            getMaxNum(nums, len, index);
        }
    }

    public static void main(String[] args) {
        P215 p215 = new P215();
        int[] nums = {3,2,3,1,2,4,5,5,6};
        p215.findKthLargest(nums, 4);
    }
}
