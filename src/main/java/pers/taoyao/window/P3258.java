package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/26
 * @Version v1.0
 * @description
 */
public class P3258 {

    public int countKConstraintSubstrings(String s, int k) {
        int[] cnt = new int[2];
        char[] sArr = s.toCharArray();
        int len = sArr.length, ans = 0;
        int l = 0, r;
        for (r = 0; r < len; r++) {
            cnt[sArr[r] - '0']++;
            while (cnt[0] > k && cnt[1] > k) {
                cnt[sArr[l] - '0']--;
                l++;
            }
            ans += r - l + 1;
        }
        return ans;
    }
}
