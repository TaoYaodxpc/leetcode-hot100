package pers.taoyao.competition;

/**
 *
 * @author admin
 * @date 2025/12/4
 * @Version v1.0
 * @description
 */
public class P3727 {

    public long maxAlternatingSum(int[] nums) {
        int[] cnt = new int[4 * 10000 + 1];
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            cnt[Math.abs(nums[i])]++;
        }
        int x = 0;
        long sum = 0;
        for (int i = 0; i < cnt.length; i++) {
            while (cnt[i] > 0) {
                if (x < len / 2) {
                    sum -= i * i;
                } else {
                    sum += i * i;
                }
                x++;
                cnt[i]--;
            }
        }
        return sum;
    }
}
