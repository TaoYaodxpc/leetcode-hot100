package pers.taoyao.dp;

/**
 *
 * @author admin
 * @date 2025/12/10
 * @Version v1.0
 * @description
 */
public class P1191 {

    public int kConcatenationMaxSum(int[] arr, int k) {
        int len = arr.length, mod = (int) Math.pow(10, 9) + 7;
        long pre = 0, ans = 0, sum = 0;
        int n = k == 1 ? len : len * 2;
        for (int i = 0; i < n; i++) {
            if (i < len) {
                sum += arr[i];
            }
            pre = Math.max(pre, 0) + arr[i % len];
            ans = Math.max(pre, ans);
        }
        if (k == 1) return (int) (ans % mod);
        ans += Math.max(sum, 0) * (k - 2);
        return (int) (ans % mod);
    }

    public static void main(String[] args) {
        P1191 p1191 = new P1191();
        int[] arr = {-5, -2, 0, 0, 3, 9, -2, -5, 4};
        p1191.kConcatenationMaxSum(arr, 5);
    }
}
