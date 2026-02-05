package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/27
 * @Version v1.0
 * @description
 */
public class P3325 {

    public int numberOfSubstrings(String s, int k) {
        int[] cnt = new int[26];
        int len = s.length(), ans = 0;
        int l = 0, r;
        for (r = 0; r < len; r++) {
            cnt[s.charAt(r) - 'a']++;
            while (cnt[s.charAt(r) - 'a'] >= k) {
                cnt[s.charAt(l) - 'a']--;
                l++;
            }
            ans += l;
        }
        return ans;
    }
}
