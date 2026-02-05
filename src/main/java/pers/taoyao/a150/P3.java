package pers.taoyao.a150;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2025/11/30
 * @Version v1.0
 * @description
 */
public class P3 {

    public int lengthOfLongestSubstring(String s) {
        int len = s.length(), res = 0;
        int l = 0, r = 0;
        Set<Character> isExist = new HashSet<>();
        while (l < len && r < len) {
            if (!isExist.contains(s.charAt(r))) {
                isExist.add(s.charAt(r));
                r++;
                if (r == len) {
                    res = Math.max(res, r - l);
                }
            } else {
                res = Math.max(res, r - l);
                while (l <= r && s.charAt(l) != s.charAt(r)) {
                    isExist.remove(s.charAt(l));
                    l++;
                }
                isExist.remove(s.charAt(l));
                l++;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        P3 p3 = new P3();
        String s = "pwwkew";
        p3.lengthOfLongestSubstring(s);
    }
}
