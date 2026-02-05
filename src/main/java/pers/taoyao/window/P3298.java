package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/27
 * @Version v1.0
 * @description
 */
public class P3298 {

    public long validSubstringCount(String word1, String word2) {
        int[] cnt = new int[26];
        int diff = 0;
        for (int i = 0; i < word2.length(); i++) {
            cnt[word2.charAt(i) - 'a']++;
            if (cnt[word2.charAt(i) - 'a'] == 1) {
                diff++;
            }
        }
        char[] arr = word1.toCharArray();
        int len = arr.length;
        long ans = 0;
        int l = 0, r;
        for (r = 0; r < len; r++) {
            cnt[arr[r] - 'a']--;
            if (cnt[arr[r] - 'a'] == 0) {
                diff--;
            }
            while (diff <= 0) {
                cnt[arr[l] - 'a']++;
                if (cnt[arr[l] - 'a'] == 1) {
                    diff++;
                }
                l++;
            }
            ans += l;
        }
        return ans;
    }
}
