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
public class P46 {

    List<List<Integer>> ans = new ArrayList<>();

    int len;

    public List<List<Integer>> permute(int[] nums) {
        len = nums.length;
        List<Integer> numList = new ArrayList<>();
        dfs(nums, numList);
        return ans;
    }

    private void dfs(int[] nums, List<Integer> numList) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < -10 || nums[i] > 10) {
                continue;
            }
            numList.addLast(nums[i]);
            if (numList.size() >= len) {
                ans.add(new ArrayList<>(numList));
            }
            int temp = nums[i];
            nums[i] = 20;
            dfs(nums, numList);
            nums[i] = temp;
            numList.removeLast();
        }
    }

    public static void main(String[] args) {
        P46 p46 = new P46();
        int[] nums = {1, 2, 3};
        p46.permute(nums);
        System.out.println(nums);
    }
}
