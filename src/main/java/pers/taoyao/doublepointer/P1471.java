package pers.taoyao.doublepointer;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2026/1/29
 * @Version v1.0
 * @description
 */
public class P1471 {

    public int[] getStrongest(int[] arr, int k) {
        Arrays.sort(arr);
        int len = arr.length;
        int m = arr[(len - 1) >> 1];
        int l = 0, r = len - 1;
        int[] ans = new int[k];
        int index = 0;
        while (index <= k) {
            if (Math.abs(arr[l] - m) > Math.abs(arr[r] - m)) {
                ans[index++] = arr[l++];
            } else {
                ans[index++] = arr[r--];
            }
        }
        return ans;
    }
}
