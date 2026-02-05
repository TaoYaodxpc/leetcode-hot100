package pers.taoyao.doublepointer;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 * @date 2026/1/29
 * @Version v1.0
 * @description
 */
public class P658 {

    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int len = arr.length;
        int l = 0, r = len - 1;
        while (r - l + 1 > k) {
            if (Math.abs(arr[l] - x) <= Math.abs(arr[r] - x)) {
                r--;
            } else {
                l++;
            }
        }
        List<Integer> ans = new ArrayList<>();
        while (l <= r) {
            ans.add(arr[l++]);
        }
        return ans;
    }
}
