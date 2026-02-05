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
public class P39 {

    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        dfs(candidates, target, 0, new ArrayList<>(), 0);
        return ans;
    }

    private void dfs(int[] candidates, int target, int curSum, List<Integer> curList, int index) {
        if (curSum > target) {
            return;
        } else if (curSum == target) {
            ans.add(new ArrayList<>(curList));
            return;
        }
        for (int i = index; i < candidates.length; i++) {
            curSum += candidates[i];
            curList.addLast(candidates[i]);
            dfs(candidates, target, curSum, curList, i);
            curSum -= candidates[i];
            curList.removeLast();
        }
    }
}
