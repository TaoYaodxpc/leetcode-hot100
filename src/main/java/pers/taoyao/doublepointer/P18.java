package pers.taoyao.doublepointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author admin
 * @date 2026/1/30
 * @Version v1.0
 * @description
 */
public class P18 {

    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        int len = nums.length;
        for (int i = 0; i < len - 3; i++) {
            long x = nums[i];
            if (i > 0 && x == nums[i - 1]) continue;
            if (x + nums[len - 3] + nums[len - 2] + nums[len - 1] < target) continue;
            if (x + nums[i + 3] + nums[i + 2] + nums[i + 1] > target) break;
            for (int j = i + 1; j < len - 2; j++) {
                long y = nums[j];
                if (j > i + 1 && y == nums[j - 1]) continue;
                if (x + y + nums[len - 2] + nums[len - 1] < target) continue;
                if (x + y + nums[j + 1] + nums[j + 2] > target) continue;
                int l = j + 1, r = len - 1;
                while (l < r) {
                    long sum = x + y + nums[l] + nums[r];
                    if (sum < target) {
                        l++;
                    } else if (sum > target) {
                        r--;
                    } else {
                        ans.add(List.of((int) x, (int) y, nums[l], nums[r]));
                        for (l++; l < r && nums[l] == nums[l - 1]; l++);
                        for (r--; r > l && nums[r] == nums[r + 1]; r--);
                    }
                }
            }
        }
        return ans;
    }
}
