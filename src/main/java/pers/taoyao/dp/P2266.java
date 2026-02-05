package pers.taoyao.dp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/12/8
 * @Version v1.0
 * @description
 */
public class P2266 {

    int[] nums = {0, 0, 3, 3, 3, 3, 3, 4, 3, 4};
    int mod = (int) Math.pow(10, 9) + 7;

    public int countTexts(String pressedKeys) {
        int len = pressedKeys.length();
        List<int[]> list = new ArrayList<>();
        int cnt = 1;
        for (int i = 1; i < len; i++) {
            if (pressedKeys.charAt(i) == pressedKeys.charAt(i - 1)) {
                cnt++;
            } else {
                list.add(new int[]{pressedKeys.charAt(i - 1) - '0', cnt});
                cnt = 1;
            }
        }
        list.add(new int[]{pressedKeys.charAt(len - 1) - '0', cnt});
        long sum = 1;
        for (int i = 0; i < list.size(); i++) {
            int[] arr = list.get(i);
            int n = arr[1], x = arr[0], t = nums[x];
            int[] f = new int[n + 1];
            f[0] = 1;
            for (int j = 0; j <= n; j++) {
                for (int k = 1; k <= t && j - k >= 0; k++) {
                    f[j] = (f[j] % mod + f[j - k] % mod) % mod;
                }
            }
            sum = (sum * f[n]) % mod;
        }
        return (int) (sum % mod);
    }

    public int countTextsBetter(String pressedKeys) {
        int len = pressedKeys.length();
        int cnt = 1;
        int[] f = new int[len + 1];
        f[0] = 1;
        for (int i = 1; i <= len; i++) {
            if (i < len && pressedKeys.charAt(i) == pressedKeys.charAt(i - 1)) {
                cnt++;
            } else if ((i < len && pressedKeys.charAt(i) != pressedKeys.charAt(i - 1)) || i == len){
                int x = pressedKeys.charAt(i - 1) - '0';
                int t = nums[x];
                for (int j = i - cnt; j <= i; j++) {
                    for (int k = 1; k <= t && j - k >= i - cnt; k++) {
                        f[j] = (f[j] + f[j - k]) % mod;
                    }
                }
                cnt = 1;
            }
        }
        return f[len];
    }

    public static void main(String[] args) {
        P2266 p2266 = new P2266();
        p2266.countTextsBetter("22233");
    }

}
