package pers.taoyao.hot100.greedy;

/**
 *
 * @author admin
 * @date 2025/11/19
 * @Version v1.0
 * @description
 */
public class P45 {

    public int jump(int[] nums) {
        int len = nums.length;
        int[] cnt = new int[len];
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len && j <= i + nums[i]; j++) {
                if (cnt[j] == 0) {
                    cnt[j] = cnt[i] + 1;
                } else {
                    cnt[i] = Math.min(cnt[j], cnt[i] + 1);
                }
            }
        }
        return cnt[len - 1];
    }

    public int jumpBetter(int[] nums) {
        int len = nums.length;
        int maxPosition = 0, end = 0, step = 0;
        for (int i = 0; i < len - 1; i++) {
            maxPosition = Math.max(maxPosition, i + nums[i]);
            if (i == end) {
                end = maxPosition;
                step++;
            }
        }
        return step;
    }

    public static void main(String[] args) {
        P45 p45 = new P45();
        int[] nums = {2,3,1,1,4};
        p45.jump(nums);
    }
}
