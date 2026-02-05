package pers.taoyao.acompetition.s451;

/**
 *
 * @author admin
 * @date 2025/12/11
 * @Version v1.0
 * @description
 */
public class P3560 {

    public long minCuttingCost(int n, int m, int k) {
        long ans = 0;
        if (n > k) {
            ans += (long) (n - k) * k;
        }
        if (m > k) {
            ans += (long) (m - k) * k;
        }
        return ans;
    }
}
