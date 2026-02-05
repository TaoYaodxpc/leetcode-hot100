package pers.taoyao.competition;

/**
 *
 * @author admin
 * @date 2025/12/6
 * @Version v1.0
 * @description
 */
public class P3737 {

    int ans = 0;

    public int countMajoritySubarraysBetter(int[] nums, int target) {
        int len = nums.length, cnt = 0;
        int[] sum = new int[len + 1];
        for (int i = 0; i <= len; i++) {
            sum[i] = cnt;
            if (i < len && nums[i] == target) {
                cnt++;
            }
        }
        for (int i = 0; i < len; i++) {
            int temp = nums[i] == target ? 1 : 0;
            for (int j = 0; j <= i; j++) {
                if (sum[i] + temp - sum[j] > (i - j + 1) / 2) {
                    ans++;
                }
            }
        }
        return ans;
    }

    public int countMajoritySubarrays(int[] nums, int target) {
        getTargetNum(nums, target, 0, nums.length - 1);
        return ans;
    }

    private int getTargetNum(int[] nums, int target, int l, int r) {
        if (l == r) {
            if (nums[l] == target) {
                ans++;
                return 1;
            }
            return 0;
        }
        int mid = (l + r) >> 1;
        int ln = getTargetNum(nums, target, l, mid);
        int rn = getTargetNum(nums, target, mid + 1, r);
        if (ln + rn > (r - l + 1) / 2) {
            ans++;
        }
        return ln + rn;
    }
}
