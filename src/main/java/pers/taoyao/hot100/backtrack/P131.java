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
public class P131 {

    List<List<String>> ans = new ArrayList<>();

    public List<List<String>> partition(String s) {
        dfs(s, new ArrayList<>(), 0, 0);
        return ans;
    }

    private void dfs(String s, List<String> temp, int l, int r) {
        if (r == s.length()) {
            if (l == r) {
                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        String tempString = s.substring(l, r + 1);
        if (check(tempString)) {
            temp.add(tempString);
            dfs(s, temp, r + 1, r + 1);
            temp.removeLast();
        }
        dfs(s, temp, l, r + 1);
    }

    private void dfsOther(String s, List<String> temp, int i) {
        if (i == s.length()) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        for (int j = i; j < s.length(); j++) {
            String tempString = s.substring(i, j + 1);
            if (check(tempString)) {
                temp.add(tempString);
                dfsOther(s, temp, j + 1);
                temp.removeLast();
            }
        }
    }

    private boolean check(String target) {
        if (target.isEmpty()) {
            return false;
        }
        int l = 0, r = target.length() - 1;
        while (l < r) {
            if (target.charAt(l++) != target.charAt(r--)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        P131 p131 = new P131();
        p131.partition("aab");
    }
}
