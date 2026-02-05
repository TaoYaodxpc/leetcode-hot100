package pers.taoyao.acompetition.s451;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/12/11
 * @Version v1.0
 * @description
 */
public class P3562 {

    Map<Integer, List<Integer>> mp = new HashMap<>();

    public int maxProfit(int n, int[] present, int[] future, int[][] hierarchy, int budget) {
        mp.put(0, List.of(1));
        for (int i = 0; i < hierarchy.length; i++) {
            List<Integer> edge = mp.getOrDefault(hierarchy[i][0], new ArrayList<>());
            edge.add(hierarchy[i][1]);
            mp.put(hierarchy[i][0], edge);
        }
        int l = dfs(1, budget - present[0], present, future, true) + future[0] - present[0];
        int r = dfs(1, budget, present, future, false);
        return Math.max(l, r);
    }

    private int dfs(int i, int budget, int[] present, int[] future, boolean flag) {
        if (budget <= 0) {
            return 0;
        }
        if (!mp.containsKey(i)) {
            int tempCost = present[i - 1];
            if (flag) {
                tempCost /= 2;
            }
            if (budget >= tempCost) {
                return future[i - 1] - tempCost;
            } else {
                return 0;
            }
        }
        int sum = 0;
        for (Integer index : mp.get(i)) {
            int tempCost = present[index - 1];
            if (flag) {
                tempCost /= 2;
            }
            sum += Math.max(
                    dfs(index, budget - tempCost, present, future, true) + future[index - 1] - tempCost
                    , dfs(index, budget, present, future, false));
        }
        return sum;
    }

    public static void main(String[] args) {
        P3562 p3562 = new P3562();
        int n = 3;
        int[] present = {4, 6, 8};
        int[] future = {7, 9, 11};
        int[][] hierarchy = {{1, 3}, {1, 2}};
        int budget = 10;
        p3562.maxProfit(n, present, future, hierarchy, budget);
    }
}
