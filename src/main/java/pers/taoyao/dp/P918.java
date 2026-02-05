package pers.taoyao.dp;

/**
 *
 * @author admin
 * @date 2025/12/10
 * @Version v1.0
 * @description
 */
public class P918 {

    public int maxSubarraySumCircular(int[] nums) {
        int maxF = 0, maxS = Integer.MIN_VALUE, minF = 0, minS = Integer.MAX_VALUE, sum = 0;
        for (int x : nums) {
            maxF = Math.max(maxF, 0) + x;
            maxS = Math.max(maxS, maxF);
            minF = Math.min(minF, 0) + x;
            minS = Math.min(minS, minF);
            sum += x;
        }
        return maxS < 0 ? maxS : Math.max(maxS, sum - minS);
    }

    public static void main(String[] args) {
        P918 p918 = new P918();
        int[] nums = {5,-3,5};
        p918.maxSubarraySumCircular(nums);
    }
}
