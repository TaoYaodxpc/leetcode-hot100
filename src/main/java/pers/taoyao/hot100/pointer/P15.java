package pers.taoyao.hot100.pointer;

import java.util.*;
import java.util.stream.Collectors;

/**
 *
 * @author admin
 * @date 2025/11/4
 * @Version v1.0
 * @description 三数之和
 */
public class P15 {

    String url = "https://leetcode.cn/problems/3sum/description/?envType=study-plan-v2&envId=top-100-liked";

    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> set = new HashSet<>();
        Arrays.sort(nums);
        int i = 0;
        while (i < nums.length - 2) {
            int j = i + 1, k = nums.length - 1;
            while (j < k) {
                int temp = nums[i] + nums[j] + nums[k];
                if (temp == 0) {
                    set.add(List.of(nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                } else if (temp < 0) {
                    j++;
                } else {
                    k--;
                }
            }
            i++;
        }
        return set.stream().collect(Collectors.toList());
    }
}
