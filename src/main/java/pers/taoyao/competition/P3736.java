package pers.taoyao.competition;

/**
 *
 * @author admin
 * @date 2025/12/6
 * @Version v1.0
 * @description
 */
public class P3736 {

    public int minMoves(int[] nums) {
        int sum = 0, max = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            max = Math.max(max, nums[i]);
        }
        return nums.length * max - sum;
    }
}
