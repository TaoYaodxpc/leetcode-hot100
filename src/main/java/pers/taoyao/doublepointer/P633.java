package pers.taoyao.doublepointer;

/**
 *
 * @author admin
 * @date 2026/1/29
 * @Version v1.0
 * @description
 */
public class P633 {

    public boolean judgeSquareSum(int c) {
        int l = 0, r = (int) Math.sqrt(c);
        while (l <= r) {
            long sum = (long) l * l + (long) r * r;
            if (sum < c) {
                l++;
            } else if (sum > c) {
                r--;
            } else {
                return true;
            }
        }
        return false;
    }
}
