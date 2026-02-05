package pers.taoyao.doublepointer;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2026/1/30
 * @Version v1.0
 * @description
 */
public class P923 {

    public int threeSumMulti(int[] arr, int target) {
        Arrays.sort(arr);
        int ans = 0;
        for (int i = 0; i < arr.length - 2; i++) {
            if (arr[i] + arr[arr.length - 1] + arr[arr.length - 2] < target) continue;
            if (arr[i] + arr[i + 1] + arr[i + 2] > target) break;
            int l = i + 1, r = arr.length - 1;
            while (l < r) {
                int sum = arr[i] + arr[l] + arr[r];
                if (sum < target) {
                    l++;
                } else if (sum > target) {
                    r--;
                } else {
                    int x = arr[l], y = arr[r];
                    int left = l, right = r;
                    while (l < r && x == arr[l]) {
                        l++;
                    }
                    while (l <= r && y == arr[r]) {
                        r--;
                    }
                    if (x == y) {
                        ans += (right - left + 1) * (right - left) / 2;
                        ans %= (int) (1e9 + 7);
                    } else {
                        ans += (right - r) * (l - left);
                    }
                }
            }
        }
        return ans;
    }
}
