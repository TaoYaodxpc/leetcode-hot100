package pers.taoyao.doublepointer;

/**
 *
 * @author admin
 * @date 2026/1/29
 * @Version v1.0
 * @description
 */
public class P1750 {

    public int minimumLength(String s) {
        int len = s.length();
        int l = 0, r = len - 1;
        while (l < r) {
            char c = s.charAt(l);
            if (s.charAt(r) != c) {
                break;
            }
            while (l < r && s.charAt(l + 1) == c) {
                l++;
            }
            while (l < r && s.charAt(r - 1) == c) {
                r--;
            }
            l++;
            r--;
        }
        return l > r ? 0 : r - l + 1;
    }
}
