package pers.taoyao.doublepointer;

/**
 *
 * @author admin
 * @date 2026/1/30
 * @Version v1.0
 * @description
 */
public class P11 {

    public int maxArea(int[] height) {
        int len = height.length;
        int ans = 0;
        int l = 0, r = len - 1;
        while (l < r) {
            ans = Math.max(ans, (r - l) * Math.min(height[l], height[r]));
            if (height[l] < height[r]) {
                l++;
            } else {
                r--;
            }
        }
        return ans;
    }
}
