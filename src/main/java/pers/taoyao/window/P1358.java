package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/27
 * @Version v1.0
 * @description
 */
public class P1358 {

    public int numberOfSubstrings(String s) {
        int[] cnt = new int[3];
        char[] sArr = s.toCharArray();
        int len = s.length(), ans = 0;
        int l = 0, r;
        for (r = 0; r < len; r++) {
            cnt[sArr[r] - 'a']++;
            while (cnt[0] >= 1 && cnt[1] >= 1 && cnt[2] >= 1) {
                cnt[sArr[l] - 'a']--;
                l++;
            }
            ans += l;
        }
        return ans;
    }
}
