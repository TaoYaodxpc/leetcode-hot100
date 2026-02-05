package pers.taoyao.dp;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2025/12/8
 * @Version v1.0
 * @description
 */
public class P2466 {

    public int countGoodStringsDp(int low, int high, int zero, int one) {
        int[] f = new int[high + 1];
        int ans = 0;
        f[0] = 1;
        for (int i = 0; i <= high; i++) {
            if (i - zero >= 0) {
                f[i] = (f[i] + f[i - zero]) % mod;
            }
            if (i - one >= 0) {
                f[i] = (f[i] + f[i - one]) % mod;
            }
            if (i >= low && i <= high) {
                ans = (ans + f[i]) % mod;
            }
        }
        return ans;
    }

    int l, h, z, o;
    int[] cache;
    int mod = (int) Math.pow(10, 9) + 7;

    public int countGoodStrings(int low, int high, int zero, int one) {
        l = low;
        h = high;
        z = zero;
        o = one;
        cache = new int[high + 1];
        Arrays.fill(cache, -1);
        int ans = 0;
        for (int i = low; i <= high; i++) {
            ans += dfs(i);
            ans %= mod;
        }
        return ans % mod;
    }

    private int dfs(int target) {
        if (target <= 0) {
            return target == 0 ? 1 : 0;
        }
        if (cache[target] != -1) {
            return cache[target];
        }
        int l = dfs(target - z) % mod;
        int r = dfs(target - o) % mod;
        cache[target] = (l + r) % mod;
        return (l + r) % mod;
    }
}
