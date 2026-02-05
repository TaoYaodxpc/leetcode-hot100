package pers.taoyao.doublepointer;

/**
 *
 * @author admin
 * @date 2026/1/29
 * @Version v1.0
 * @description
 */
public class P2105 {

    public int minimumRefill(int[] plants, int capacityA, int capacityB) {
        int len = plants.length;
        int l = 0, r = len - 1;
        int curA = capacityA, curB = capacityB;
        int ans = 0;
        while (l < r) {
            if (plants[l] <= curA) {
                curA -= plants[l];
            } else {
                ans++;
                curA = capacityA;
                curA -= plants[l];
            }
            if (plants[r] <= curB) {
                curB -= plants[r];
            } else {
                ans++;
                curB = capacityB;
                curB -= plants[r];
            }
            l++;
            r--;
        }
        if (l == r) {
            if (curA >= plants[l] || curB >= plants[r]) {
                return ans;
            } else {
                return ans + 1;
            }
        } else {
            return ans;
        }
    }
}
