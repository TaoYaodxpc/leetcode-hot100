package pers.taoyao.a150;

import java.util.*;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P1 {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, List<Integer>> mp = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            List<Integer> indexList = mp.getOrDefault(nums[i], new ArrayList<>());
            indexList.add(i);
            mp.put(nums[i], indexList);
        }
        for (int i = 0; i < nums.length; i++) {
            int x = target - nums[i];
            List<Integer> indexList = mp.get(x);
            if (indexList == null) {
                continue;
            }
            if (x != nums[i]) {
                return new int[]{i, indexList.getFirst()};
            } else if (indexList.size() > 1) {
                return new int[]{indexList.get(0), indexList.get(1)};
            }
        }
        return null;
    }

    public int[] twoSumBetter(int[] nums, int target) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int x = target - nums[i];
            Integer index = mp.get(x);
            if (index != null) {
                return new int[]{index, i};
            }
            mp.put(nums[i], i);
        }
        return null;
    }
}
