package pers.taoyao.hot100.greedy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/11/20
 * @Version v1.0
 * @description
 */
public class P763 {

    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> position = new HashMap<>();
        int len = s.length();
        for (int i = 0; i < len; i++) {
            position.put(s.charAt(i), i);
        }
        List<Integer> ans = new ArrayList<>();
        int rightBorder = 0, begin = -1;
        for (int i = 0; i < len; i++) {
            rightBorder = Math.max(rightBorder, position.get(s.charAt(i)));
            if (i == rightBorder) {
                ans.add(i - begin);
                begin = i;
            }
        }
        return ans;
    }
}
