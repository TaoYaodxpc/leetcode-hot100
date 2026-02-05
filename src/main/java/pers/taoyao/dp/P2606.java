package pers.taoyao.dp;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/12/9
 * @Version v1.0
 * @description
 */
public class P2606 {

    public int maximumCostSubstring(String s, String chars, int[] vals) {
        int len = chars.length();
        Map<Character, Integer> mp = new HashMap<>();
        for (int i = 0; i < len; i++) {
            mp.put(chars.charAt(i), i);
        }
        int pre = 0, ans = 0;
        for (int i = 0; i < s.length(); i++) {
            int value;
            if (mp.containsKey(s.charAt(i))) {
                value = vals[mp.get(s.charAt(i))];
            } else {
                value = s.charAt(i) - 'a';
            }
            pre = Math.max(pre, 0) + value;
            ans = Math.max(pre, ans);
        }
        return ans;
    }
}
