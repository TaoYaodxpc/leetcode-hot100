package pers.taoyao.doublepointer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author admin
 * @date 2026/1/29
 * @Version v1.0
 * @description
 */
public class P2824 {

    public int countPairs(List<Integer> nums, int target) {
        nums.sort((Comparator.comparingInt(o -> o)));
        int l = 0, r;
        int len = nums.size(), ans = 0;
        for (r = len - 1; l < r; r--) {
            while (l < r && nums.get(l) + nums.get(r) < target) {
                l++;
            }
            ans += l;
        }
        while (r > 0) {
            ans += r--;
        }
        return ans;
    }

    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(List.of(-6,2,5,-2,-7,-1,3));
        int target = -2;
        P2824 p2824 = new P2824();
        p2824.countPairs(nums, target);
    }
}
