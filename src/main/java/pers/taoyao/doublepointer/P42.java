package pers.taoyao.doublepointer;

/**
 *
 * @author admin
 * @date 2026/1/30
 * @Version v1.0
 * @description
 */
public class P42 {

    public int trap(int[] height) {
        int len = height.length, ans = 0;
        int l = 0, r = len - 1;
        int leftHeight = height[l], rightHeight = height[r];
        while (l < r) {
            if (leftHeight > rightHeight) {
                rightHeight = Math.max(rightHeight, height[r]);
                ans += rightHeight - height[r];
                r--;
            } else {
                leftHeight = Math.max(leftHeight, height[l]);
                ans += leftHeight - height[l];
                l++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        P42 p42 = new P42();
        p42.trap(height);
    }
}
