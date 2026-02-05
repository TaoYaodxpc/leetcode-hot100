package pers.taoyao.window;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2026/1/7
 * @Version v1.0
 * @description
 */
public class P1234 {

    public int balancedString(String s) {
        int len = s.length();
        int[] cnt = new int['X'];
        for (int i = 0; i < len; i++) {
            cnt[s.charAt(i)]++;
        }
        int m = len / 4;
        if (cnt['Q'] == m && cnt['W'] == m && cnt['E'] == m && cnt['R'] == m) {
            return 0;
        }
        int l = 0, ans = len;
        for (int r = 0; r < len; r++) {
            cnt[s.charAt(r)]--;
            while (cnt['Q'] <= m && cnt['W'] <= m && cnt['E'] <= m && cnt['R'] <= m) {
                ans = Math.min(ans, r - l + 1);
                cnt[s.charAt(l)]++;
                l++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        P1234 p1234 = new P1234();
        p1234.balancedString("QQWE");
    }
}
