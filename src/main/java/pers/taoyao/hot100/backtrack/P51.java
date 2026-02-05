package pers.taoyao.hot100.backtrack;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2025/11/15
 * @Version v1.0
 * @description
 */
public class P51 {

    Set<Integer> col = new HashSet<>();
    Set<Integer> bias1 = new HashSet<>();
    Set<Integer> bias2 = new HashSet<>();

    List<List<Integer>> location = new ArrayList<>();
    List<List<String>> ans = new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
        dfs(new ArrayList<>(), 0, n);
        for (int i = 0; i < location.size(); i++) {
            List<Integer> colList = location.get(i);
            List<String> qList = new ArrayList<>();
            for (int j = 0; j < colList.size(); j++) {
                StringBuilder s = new StringBuilder();
                for (int k = 0; k < n; k++) {
                    if (k == colList.get(j)) {
                        s.append('Q');
                    } else {
                        s.append('.');
                    }
                }
                qList.add(s.toString());
            }
            ans.add(qList);
        }
        return ans;
    }

    private void dfs(List<Integer> qList, int row_index, int n) {
        if (qList.size() == n) {
            location.add(new ArrayList<>(qList));
            return;
        } else if (qList.size() > n) {
            return;
        }
        for (int i = 0; i < n; i++) {
            if (col.contains(i) || bias1.contains(row_index - i) || bias2.contains(row_index + i)) {
                continue;
            }
            qList.add(i);
            col.add(i);
            bias1.add(row_index - i);
            bias2.add(row_index + i);
            dfs(qList, row_index + 1, n);
            col.remove(i);
            bias1.remove(row_index - i);
            bias2.remove(row_index + i);
            qList.removeLast();
        }
    }

    public static void main(String[] args) {
        P51 p51 = new P51();
        p51.solveNQueens(4);
    }
}
