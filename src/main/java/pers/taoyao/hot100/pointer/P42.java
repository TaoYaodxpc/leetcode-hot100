package pers.taoyao.hot100.pointer;

import java.util.Deque;
import java.util.LinkedList;

/**
 *
 * @author admin
 * @date 2025/11/4
 * @Version v1.0
 * @description
 */
public class P42 {

    String url = "https://leetcode.cn/problems/trapping-rain-water/description/?envType=study-plan-v2&envId=top-100-liked";

    int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};

    public int trap() {
        int ans = 0, len = height.length;
        if (len < 3) return 0;
        int l = 1;
        int i = 0;
        while (i < len) {
            while (l < len && height[i] > height[l]) {
                l++;
            }
            if (l == len) break;
            int temp = height[i] * (l - i - 1);
            for (int j = i + 1; j < l; j++) {
                temp -= height[j];
            }
            ans += temp;
            i = l;
            l++;
        }
        int j = len - 1;
        int r = len - 2;
        while (l == len && j > i) {
            while (r >= i && height[r] < height[j]) {
                r--;
            }
            if (r == i - 1) break;
            int temp = height[j] * (j - r - 1);
            for (int k = j - 1; k > r; k--) {
                temp -= height[k];
            }
            ans += temp;
            j = r;
            r--;
        }
        return ans;
    }

    /**
     * 动态规划
     * @return
     */
    public int trapDp() {
        int ans = 0, len = height.length;
        int[] leftMax = new int[len]; // i 节点包括 i 的左边的最大值 height
        int[] rightMax = new int[len]; // i 节点包括 i 的右边的最大值 height
        // 1. 初始化
        leftMax[0] = height[0];
        rightMax[len - 1] = height[len - 1];
        // 2. 得到 leftMax
        for (int i = 1; i < len; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }
        // 3. 得到 rightMax
        for (int i = len - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }
        // 4. 计算每个节点的雨水数 Min(leftMax[i], rightMax[i]) - heigh[i]
        for (int i = 0; i < len; i++) {
            ans += Math.min(leftMax[i], rightMax[i]) - height[i];
        }
        return ans;
    }

    public int trapStack() {
        int ans = 0, len = height.length;
        // 1. 定义单调栈
        Deque<Integer> stack = new LinkedList<>();
        for (int i = 0; i < len; i++) {
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int top = stack.pop();
                if (stack.isEmpty()) {
                    break;
                }
                int left = stack.peek();
                int currWidth = i - left - 1;
                int currHeight = Math.min(height[left], height[i]) - height[top];
                ans += currWidth * currHeight;
            }
            // 2.
            stack.push(i);
        }
        return ans;
    }

    public int trapPointer() {
        int ans = 0, len = height.length;
        int left = 0, right = len - 1;
        int leftMax = height[left], rightMax = height[right];
        while (left < right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);
            if (leftMax < rightMax) { // 说明 leftMax < rightMax
                ans += leftMax - height[left];
                left++;
            } else {
                ans += rightMax - height[right];
                right--;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        P42 p42 = new P42();
        p42.trapStack();
    }
}
