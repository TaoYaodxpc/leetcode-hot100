package pers.taoyao.acompetition.s450;

/**
 *
 * @author admin
 * @date 2025/12/9
 * @Version v1.0
 * @description
 */
public class P3550 {

    public int smallestIndex(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            while (nums[i] != 0) {
                sum += nums[i] % 10;
                nums[i] /= 10;
            }
            if (sum == i) {
                return i;
            }
        }
        return -1;
    }
}
