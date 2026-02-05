package pers.taoyao.acompetition.s478;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2025/12/7
 * @Version v1.0
 * @description
 */
public class P3760 {

    public int maxDistinct(String s) {
        Set<Character> set = new HashSet<>();
        int ans = 0;
        for (int i = 0; i < s.length();) {
            Character c = s.charAt(i);
            int j = i + 1;
            while (j < s.length() && (c == s.charAt(j) || set.contains(s.charAt(j)))) {
                j++;
            }
            ans++;
            set.add(c);
            i = j;
        }
        return ans;
    }
}
