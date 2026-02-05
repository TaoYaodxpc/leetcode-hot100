package pers.taoyao.hot100.dp;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/20
 * @Version v1.0
 * @description
 */
public class P118 {

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(List.of(1));
        for (int i = 1; i < numRows; i++) {
            List<Integer> temp = new ArrayList<>();
            temp.add(1);
            for (int j = 1; j < i; j++) {
                temp.add(ans.get(i - 1).get(j) + ans.get(i - 1).get(j + 1));
            }
            temp.add(1);
            ans.add(temp);
        }
        return ans;
    }
}
