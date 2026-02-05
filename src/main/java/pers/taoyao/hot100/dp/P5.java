package pers.taoyao.hot100.dp;

import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/25
 * @Version v1.0
 * @description
 */
public class P5 {

    public String longestPalindrome(String s) {
        String rs = new StringBuffer(s).reverse().toString();
        int l = 0, r = 0, sLen = 0;
        int len = s.length();
        List<Integer> ans = List.of(0, 1);
        while (r < len) {
            while (r < len && s.charAt(r) == rs.charAt(r)) {
                r++;
            }
            if (sLen < r - l) {
                ans = List.of(l, r);
                sLen = r - l;
            }
            l = ++r;
        }
        return s.substring(ans.get(0), ans.get(1));
    }

    public static void main(String[] args) {
        P5 p5 = new P5();
        String s = "babad";
        String rs = "dabab";
        p5.longestPalindrome(s);
    }
}
