package pers.taoyao.dp;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/12/9
 * @Version v1.0
 * @description
 */
public class P2320 {

    public int countHousePlacements(int n) {
        long[][] f = new long[n + 1][4];
        int mod = (int) Math.pow(10, 9) + 7;
        Arrays.fill(f[0], 1);
        for (int i = 1; i <= n; i++) {
            f[i][0] = (f[i - 1][0] + f[i - 1][1] + f[i - 1][2] + f[i - 1][3]) % mod;
            f[i][1] = (f[i - 1][0] + f[i - 1][2]) % mod ;
            f[i][2] = (f[i - 1][0] + f[i - 1][1]) % mod;
            f[i][3] = f[i - 1][0] % mod;
        }
        return (int) f[n][0] % mod;
    }
}
