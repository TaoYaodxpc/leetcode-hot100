package pers.taoyao.doublepointer;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2026/1/30
 * @Version v1.0
 * @description
 */
public class P611 {

    /**
     * 同向双指针，枚举最小值
     * @param nums
     * @return
     */
    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int len = nums.length, ans = 0;
        for (int i = 0; i < len - 2; i++) {
            int x = nums[i];
            int l = i + 1, r = i + 2;
            while (r < len) {
                if (l < r && x + nums[l] <= nums[r]) {
                    l++;
                } else {
                    ans += r - l;
                    r++;
                }
            }
        }
        return ans;
    }

    /**
     * 相向双指针，枚举最大值
     * @param nums
     * @return
     */
    public int triangleNumberOther(int[] nums) {
        Arrays.sort(nums);
        int len = nums.length, ans = 0;
        for (int i = len - 1; i > 1; i--) {
            int c = nums[i];
            int l = 0, r = i - 1;
            while (l < r) {
                if (nums[l] + nums[r] > c) {
                    ans += r - l;
                    r--;
                } else {
                    l++;
                }
            }
        }
        return ans;
    }
}
