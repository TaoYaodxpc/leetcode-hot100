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
public class P22 {

    List<String> ans = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        dfs(n, 0, 0, new StringBuffer());
        return ans;
    }

    private void dfs(int n, int left, int right, StringBuffer bracket) {
        if (left + right == n * 2) {
            ans.add(bracket.toString());
            return;
        }
        if (left < n) {
            bracket.append('(');
            dfs(n, left + 1, right, bracket);
            bracket.deleteCharAt(left + right);
        }
        if (right < n && right < left) {
            bracket.append(')');
            dfs(n, left, right + 1, bracket);
            bracket.deleteCharAt(left + right);
        }
    }

    private void dfsOther(StringBuffer temp, int i, int l, int n) {
        if (i == n * 2) {
            ans.add(new String(temp));
            return;
        }
        if (l < n) {
            temp.append('(');
            dfsOther(temp, i + 1, l + 1, n);
            temp.deleteCharAt(i);
        }
        if (i - l < l) {
            temp.append(')');
            dfsOther(temp, i + 1, l, n);
            temp.deleteCharAt(i);
        }
    }
}
