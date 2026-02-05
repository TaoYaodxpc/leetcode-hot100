package pers.taoyao.a150;

/**
 *
 * @author admin
 * @date 2025/11/28
 * @Version v1.0
 * @description
 */
public class P169 {

    public int majorityElement(int[] nums) {
        int len = nums.length;
        int cnt = 1, num = nums[0];
        for (int i = 1; i < len; i++) {
            if (nums[i] == num) {
                cnt++;
            } else {
                if (cnt > 0) {
                    cnt--;
                } else {
                    num = nums[i];
                    cnt = 1;
                }
            }
        }
        return num;
    }

    public int majorityElementDivide(int[] nums) {
        int len = nums.length;
        return getMajority(nums, 0, len - 1);
    }

    private int getMajority(int[] nums, int l, int r) {
        if (l == r) {
            return nums[l];
        }
        int mid = (l + r) >> 1;
        int left = getMajority(nums, l, mid);
        int right = getMajority(nums, mid + 1, r);
        if (left == right) {
            return left;
        }
        int leftCount = countNum(nums, left, l, mid);
        int rightCount = countNum(nums, right, mid + 1, r);
        return leftCount > rightCount ? left : right;
    }

    private int countNum(int[] nums, int target, int l, int r) {
        int cnt = 0;
        while (l <= r) {
            if (nums[l++] == target) {
                cnt++;
            }
        }
        return cnt;
    }
}
