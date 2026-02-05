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
public class P77 {

    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> combine(int n, int k) {
        dfs(new ArrayList<>(), n, k, 1);
        return ans;
    }

    private void dfs(List<Integer> temp, int n, int k, int i) {
        if (i > n + 1) {
            return;
        }
        if (k == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        temp.add(i);
        dfs(temp, n, k - 1, i + 1);
        temp.removeLast();
        dfs(temp, n, k, i + 1);
    }

    public static void main(String[] args) {
        P77 p77 = new P77();
        p77.combine(4, 2);
    }
}
