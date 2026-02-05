package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/6
 * @Version v1.0
 * @description
 */
public class P2904 {

    public String shortestBeautifulSubstringForth(String s, int k) {
        int[] ans = new int[2];
        ans[1] = -1;
        int l = 0, cnt = 0;
        for (int r = 0; r < s.length(); r++) {
            if (s.charAt(r) == '1') {
                cnt++;
            }
            while (cnt > k || (l < s.length() && s.charAt(l) == '0')) {
                if (s.charAt(l) == '1') {
                    cnt--;
                }
                l++;
            }
            if (cnt == k) {
                if (ans[1] == -1) {
                    ans[0] = l;
                    ans[1] = r;
                } else {
                    String s1 = s.substring(ans[0], ans[1] + 1);
                    String s2 = s.substring(l, r + 1);
                    if (compareStringForth(s1, s2)) {
                        ans[0] = l;
                        ans[1] = r;
                    }
                }
            }
        }
        return ans[1] == -1 ? "" : s.substring(ans[0], ans[1] + 1);
    }

    public String shortestBeautifulSubstring(String s, int k) {
        int len = s.length(), cnt = 0;
        int l = 0;
        String ans = "";
        for (int r = 0; r < len; r++) {
            if (s.charAt(r) == '1') {
                cnt++;
            }
            while (cnt == k) {
                String temp = s.substring(l, r + 1);
                if (ans.isEmpty()) {
                    ans = temp;
                }
                if (compareString(ans, temp) > 0) {
                    ans = temp;
                }
                if (s.charAt(l) == '1') {
                    cnt--;
                }
                l++;
            }
        }
        return ans;
    }

    private int compareString(String s1, String s2) {
        if (s1.length() == s2.length()) {
            for (int i = 0; i < s1.length(); i++) {
                if (s1.charAt(i) > s2.charAt(i)) {
                    return 1;
                } else if (s1.charAt(i) < s2.charAt(i)) {
                    return -1;
                }
            }
            return 0;
        } else {
            return s1.length() > s2.length() ? 1 : -1;
        }
    }

    private boolean compareStringForth(String s1, String s2) {
        if (s1.length() == s2.length()) {
            for (int i = 0; i < s1.length(); i++) {
                if (s1.charAt(i) > s2.charAt(i)) {
                    return true;
                } else if (s1.charAt(i) < s2.charAt(i)) {
                    return false;
                }
            }
        }
        return s1.length() > s2.length();
    }

    public static void main(String[] args) {
        P2904 p2904 = new P2904();
        p2904.shortestBeautifulSubstring("1", 1);
    }
}
