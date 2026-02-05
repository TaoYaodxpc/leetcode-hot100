package pers.taoyao.hot100.stack;

import java.util.Stack;

/**
 *
 * @author admin
 * @date 2025/11/19
 * @Version v1.0
 * @description
 */
public class P84 {

    public int largestRectangleAreaBest(int[] heights) {
        int len = heights.length, ans = 0;
        int[] left = new int[len];
        int[] right = new int[len];
        Stack<Integer> stack = new Stack<>(); // 存储下标
        for (int i = 0; i < len; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        stack.clear();
        for (int i = len - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? len : stack.peek();
            stack.push(i);
        }
        for (int i = 0; i < len; i++) {
            ans = Math.max(ans, (right[i] - left[i] - 1) * heights[i]);
        }
        return ans;
    }

    public static void main(String[] args) {
        P84 p84 = new P84();
        int[] heights = {1,1};
        p84.largestRectangleAreaBest(heights);
    }

    public int largestRectangleArea(int[] heights) {
        int len = heights.length, ans = 0;
        for (int i = 0; i < len; i++) {
            int min = heights[i];
            ans = Math.max(ans, min);
            for (int j = i - 1; j >= 0; j--) {
                min = Math.min(min, heights[j]);
                ans = Math.max(ans, min * (i - j + 1));
            }
        }
        return ans;
    }

    public int largestRectangleBetter(int[] heights) {
        int len = heights.length, ans = 0;
        for (int i = 0; i < len; i++) {
            int height = heights[i];
            int l = i, r = i;
            while (l >= 0 && height <= heights[l]) {
                l--;
            }
            l++;
            while (r < len && height <= heights[r]) {
                r++;
            }
            r--;
            ans = Math.max(ans, height * (r - l + 1));
        }
        return ans;
    }
}
