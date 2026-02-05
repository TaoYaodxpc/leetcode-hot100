package pers.taoyao.doublepointer;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2026/1/29
 * @Version v1.0
 * @description
 */
public class P2563 {

    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        int len = nums.length;
        long cnt1 = 0, cnt2 = 0;
        int l = 0, r = len - 1;
        while (l < r) {
            if (nums[l] <= upper - nums[r]) {
                cnt1 += r - l;
                l++;
            } else {
                r--;
            }
        }
        l = 0;
        r = len - 1;
        while (l < r) {
            if (nums[l] < lower - nums[r]) {
                cnt2 += r - l;
                l++;
            } else {
                r--;
            }
        }
        return cnt1 - cnt2;
    }

    public long countFairPairsOther(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        long ans = 0;
        int len = nums.length;
        int l = len;
        int r = len;
        for (int j = len - 1; j > 0; j--) {
            while (r > 0 && nums[r - 1] <= upper - nums[j]) {
                r--;
            }
            while (l > 0 && nums[l - 1] < lower - nums[j]) {
                l--;
            }
            // 在方法一中，二分的结果必须 <= j
            // 方法二同理，要保证 l 和 r 都 <= j
            ans += Math.min(r, j) - Math.min(l, j);
        }
        return ans;
    }

}
