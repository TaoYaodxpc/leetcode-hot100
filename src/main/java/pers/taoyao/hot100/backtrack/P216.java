package pers.taoyao.hot100.backtrack;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/24
 * @Version v1.0
 * @description
 */
public class P216 {

    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> combinationSum3(int k, int n) {
        dfs(new ArrayList<>(), k, n, 1);
        return ans;
    }

    private void dfs(List<Integer> temp, int cnt, int target, int i) {
        if (cnt == 0 || target <= 0 || i > 10 || 10 - i < cnt || (i + 9) * (10 - i) / 2 < target) {
            if (cnt == 0 && target == 0) {
                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        temp.add(i);
        dfs(temp, cnt - 1, target - i, i + 1);
        temp.removeLast();
        dfs(temp, cnt, target, i + 1);
    }
}
