package pers.taoyao.doublepointer;

/**
 *
 * @author admin
 * @date 2026/1/31
 * @Version v1.0
 * @description
 */
public class P1616 {

    public boolean checkPalindromeFormation(String a, String b) {
        return getCheckPalindromeFormation(a, b) || getCheckPalindromeFormation(b, a);
    }

    private boolean getCheckPalindromeFormation(String a, String b) {
        int l = 0, r = a.length() - 1;
        while (l < r && a.charAt(l) == b.charAt(r)) {
            l++;
            r--;
        }
        if (l >= r) {
            return true;
        }
        return isReverseEqual(a, l, r) || isReverseEqual(b, l, r);
    }

    private boolean isReverseEqual(String s, int l, int r) {
        while (l < r && s.charAt(l) == s.charAt(r)) {
            l++;
            r--;
        }
        return l >= r;
    }
}
