package pers.taoyao.window;

/**
 *
 * @author admin
 * @date 2026/1/6
 * @Version v1.0
 * @description
 */
public class P2024 {

    public int maxConsecutiveAnswers(String answerKey, int k) {
        int cnt_t = 0, cnt_f = 0, ans = 0;
        int l = 0;
        for (int r = 0; r < answerKey.length(); r++) {
            if (answerKey.charAt(r) == 'T') {
                cnt_t++;
            } else {
                cnt_f++;
            }
            while (cnt_f > k && cnt_t > k) {
                if (answerKey.charAt(l) == 'T') {
                    cnt_t--;
                } else {
                    cnt_f--;
                }
                l++;
            }
            ans = Math.max(ans, cnt_f + cnt_t);
        }
        return ans;
    }
}
