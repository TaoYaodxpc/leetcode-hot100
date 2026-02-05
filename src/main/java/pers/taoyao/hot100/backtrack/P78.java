package pers.taoyao.hot100.backtrack;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/14
 * @Version v1.0
 * @description
 */
public class P78 {

    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> numList = new ArrayList<>();
        ans.add(new ArrayList<>());
        dfsBetter(nums, numList, 0);
        return ans;
    }

    private void dfsBetter(int[] nums, List<Integer> numList, int start) {
        for (int i = start; i < nums.length; i++) {
            if (nums[i] < -10 || nums[i] > 10) {
                continue;
            }
            numList.addLast(nums[i]);
            ans.add(new ArrayList<>(numList));
            int temp = nums[i];
            nums[i] = 20;
            dfsBetter(nums, numList, i);
            nums[i] = temp;
            numList.removeLast();
        }
    }

    public static void main(String[] args) {
        P78 p78 = new P78();
        int[] nums = {1, 2, 3};
        p78.subsets(nums);
        System.out.println(nums);
    }
}
