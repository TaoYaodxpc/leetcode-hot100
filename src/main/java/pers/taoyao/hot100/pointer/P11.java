package pers.taoyao.hot100.pointer;

/**
 *
 * @author admin
 * @date 2025/11/4
 * @Version v1.0
 * @description 盛最多水的容器
 */
public class P11 {

    String url = "https://leetcode.cn/problems/container-with-most-water/description/?envType=study-plan-v2&envId=top-100-liked";

    public int maxArea(int[] height) {
        int l = 0, r = height.length - 1;
        int ans = 0;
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
