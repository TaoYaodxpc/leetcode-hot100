package pers.taoyao.a150;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P128 {

    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        Arrays.stream(nums).forEach(set::add);
        int ans = 0;
        for (Integer x : set) {
            if (!set.contains(x + 1)) {
                int cnt = 1;
                while (set.contains(x - cnt)) {
                    cnt++;
                }
                ans = Math.max(cnt, ans);
            }
        }
        return ans;
    }
}
