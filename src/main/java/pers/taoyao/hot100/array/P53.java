package pers.taoyao.hot100.array;

/**
 *
 * @author admin
 * @date 2025/11/10
 * @Version v1.0
 * @description
 */
public class P53 {

    public int maxSubArray(int[] nums) {
        int len = nums.length;
        int[] sum = new int[len + 1];
        for (int i = 0; i < len; i++) {
            sum[i + 1] = sum[i] + nums[i];
        }
        int ans = nums[0], minSum = sum[0];
        for (int i = 1; i < sum.length; i++) {
            ans = Math.max(ans, sum[i] - minSum);
            minSum = Math.min(minSum, sum[i]);
        }
        return ans;
    }

    public int maxSubArrayBetter(int[] nums) {
        int len = nums.length;
        int ans = nums[0], minSum = 0, pre = 0;
        for (int i = 0; i < nums.length; i++) {
            pre += nums[i];
            ans = Math.max(ans, pre - minSum);
            minSum = Math.min(minSum, pre);
        }
        return ans;
    }
}
