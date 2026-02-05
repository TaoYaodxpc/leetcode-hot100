package pers.taoyao.doublepointer;

/**
 *
 * @author admin
 * @date 2026/2/3
 * @Version v1.0
 * @description
 */
public class P1574 {

    public int findLengthOfShortestSubarray(int[] arr) {
        int len = arr.length, ans = 0;
        int l = 0, r = len - 1;
        while (l < len - 1 && arr[l] <= arr[l + 1]) {
            l++;
        }
        int rRange = r;
        while (rRange > l && arr[rRange - 1] <= arr[rRange]) {
            rRange--;
        }
        ans = Math.min(len - l - 1, rRange);
        while (l >= 0 && l < r && r >= rRange) {
            while (l < r && r >= rRange && arr[l] <= arr[r]) {
                r--;
            }
            ans = Math.min(ans, r - l);
            l--;
        }
        return ans;
    }

    public int findLengthOfShortestSubarrayOther(int[] arr) {
        int len = arr.length, r = len - 1;
        while (r > 0 && arr[r - 1] <= arr[r]) {
            r--;
        }
        if (r == 0) return 0;
        int ans = r;
        for (int l = 0; l == 0 || arr[l - 1] <= arr[l]; l++) {
            while (r < len && arr[r] < arr[l]) {
                r++;
            }
            ans = Math.min(ans, r - l - 1);
        }
        return ans;
    }
}
