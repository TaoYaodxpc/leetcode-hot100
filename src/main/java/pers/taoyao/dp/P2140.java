package pers.taoyao.dp;

/**
 *
 * @author admin
 * @date 2025/12/9
 * @Version v1.0
 * @description
 */
public class P2140 {

    public long mostPoints(int[][] questions) {
        int len = questions.length;
        long[] f = new long[len];
        f[len - 1] = questions[len - 1][0];
        long ans = f[len - 1];
        for (int i = len - 2; i >= 0; i--) {
            f[i] = Math.max(ans, questions[i][0]);
            if (i + questions[i][1] + 1 < len) {
                f[i] = Math.max(f[i], f[i + questions[i][1] + 1] + questions[i][0]);
            }
            ans = Math.max(f[i], ans);
        }
        return ans;
    }
}
