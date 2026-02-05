package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/23
 * @Version v1.0
 * @description
 */
public class P2516 {

    public int takeCharacters(String s, int k) {
        if (k == 0) {
            return 0;
        }
        int[] cnt = new int[3];
        int r = 0, len = s.length();
        int diff = 3;
        while (r < len) {
            int index = s.charAt(r) - 'a';
            cnt[index]++;
            if (cnt[index] == k) {
                diff--;
            }
            if (diff == 0) {
                break;
            }
            r++;
        }
        if (r >= len) {
            return -1;
        }
        int l = len - 1;
        int ans = r + 1;
        while (r >= 0) {
            while (diff == 0 && r >= 0) {
                int index = s.charAt(r) - 'a';
                cnt[index]--;
                if (cnt[index] == k - 1) {
                    diff++;
                }
                r--;
            }
            ans = Math.min(ans, r + 1 + len - l);
            while (diff > 0 && l >= 0) {
                int index = s.charAt(l) - 'a';
                cnt[index]++;
                if (cnt[index] == k) {
                    diff--;
                }
                l--;
            }
            ans = Math.min(ans, r + len - l);
        }
        return ans;
    }

    public static void main(String[] args) {
        P2516 p2516 = new P2516();
        p2516.takeCharacters("aabaaaacaabc", 2);
    }
}
