package pers.taoyao.dp;

/**
 *
 * @author admin
 * @date 2025/12/10
 * @Version v1.0
 * @description
 */
public class P1749 {

    public int maxAbsoluteSum(int[] nums) {
        int len = nums.length;
        int min = 0, max = 0, ans = 0;
        for (int i = 0; i < len; i++) {
            min = Math.min(min, 0) + nums[i];
            max = Math.max(max, 0) + nums[i];
            ans = Math.max(Math.max(-min, max), ans);
        }
        return ans;
    }

    public static void main(String[] args) {
        P1749 p1749 = new P1749();
        int[] nums = {-7,-1,0,-2,1,3,8,-2,-6,-1,-10,-6,-6,8,-4,-9,-4,1,4,-9};
        p1749.maxAbsoluteSum(nums);
    }
}
