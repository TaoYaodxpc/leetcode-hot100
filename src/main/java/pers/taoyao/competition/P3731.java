package pers.taoyao.competition;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2025/12/5
 * @Version v1.0
 * @description
 */
public class P3731 {

    public List<Integer> findMissingElements(int[] nums) {
        Set<Integer> set = new HashSet<>();
        List<Integer> ans = new ArrayList<>();
        int l = 101, r = 0;
        for (int i = 0; i < nums.length; i++) {
            l = Math.min(l, nums[i]);
            r = Math.max(r, nums[i]);
            set.add(nums[i]);
        }
        for (int i = l + 1; i < r; i++) {
            if (!set.contains(nums[i])) {
                ans.add(nums[i]);
            }
        }
        return ans;
    }
}
