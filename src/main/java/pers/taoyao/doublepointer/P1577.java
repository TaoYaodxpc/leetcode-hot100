package pers.taoyao.doublepointer;

import java.util.Arrays;

/**
 *
 * @author admin
 * @date 2026/1/30
 * @Version v1.0
 * @description
 */
public class P1577 {

    public int numTriplets(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        return getNumTriplets(nums1, nums2) + getNumTriplets(nums2, nums1);
    }

    public int getNumTriplets(int[] nums1, int[] nums2) {
        int ans = 0;
        for (int i = 0; i < nums1.length; i++) {
            int l = 0, r = nums2.length - 1;
            long muli = (long) nums1[i] * (long) nums1[i];
            while (l < r) {
                long mullr = (long) nums2[l] * (long) nums2[r];
                if (mullr < muli) {
                    l++;
                } else if (mullr > muli) {
                    r--;
                } else {
                    int x = nums2[l];
                    int y = nums2[r];
                    int left = l, right = r;
                    while (l < r && x == nums2[l]) {
                        l++;
                    }
                    while (l - 1 < r && y == nums2[r]) {
                        r--;
                    }
                    if (x == y) {
                        ans += (right - left + 1) * (right - left) / 2;
                    } else {
                        ans += (right - r) * (l - left);
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums1 = {7,4};
        int[] nums2 = {5,2,8,9};
        P1577 p1577 = new P1577();
        p1577.numTriplets(nums1, nums2);
    }
}
