package pers.taoyao.a150;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 *
 * @author admin
 * @date 2025/11/29
 * @Version v1.0
 * @description
 */
public class P42 {

    public int trap(int[] height) {
        int len = height.length, res = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < len; i++) {
            if (stack.isEmpty() || height[stack.peek()] > height[i]) {
                stack.push(i);
            } else {
                while (!stack.isEmpty() && height[stack.peek()] <= height[i]) {
                    int index = stack.pop();
                    if (stack.isEmpty()) {
                        break;
                    }
                    res += (Math.min(height[stack.peek()], height[i]) - height[index]) * (i - stack.peek() - 1);
                }
                stack.push(i);
            }
        }
        return res;
    }

    public int trapDp(int[] height) {
        int len = height.length, res = 0;
        int[] left = new int[len];
        int[] right = new int[len];
        left[0] = height[0];
        for (int i = 1; i < len; i++) {
            left[i] = Math.max(left[i - 1], height[i]);
        }
        right[len - 1] = height[len - 1];
        for (int i = len - 2; i >= 0; i--) {
            right[i] = Math.max(right[i + 1], height[i]);
        }
        for (int i = 1; i < len - 1; i++) {
            int minHeight = Math.min(left[i], right[i]);
            if (minHeight > height[i]) {
                res += minHeight - height[i];
            }
        }
        return res;
    }

    public int trapDpBetter(int[] height) {
        int len = height.length, res = 0;
        int mid = 0, maxHeight = height[0];
        for (int i = 1; i < len; i++) {
            if (maxHeight < height[i]) {
                mid = i;
                maxHeight = height[i];
            }
        }
        maxHeight = height[0];
        for (int i = 1; i < mid; i++) {
            if (maxHeight > height[i]) {
                res += maxHeight - height[i];
            } else {
                maxHeight = height[i];
            }
        }
        maxHeight = height[len - 1];
        for (int i = len - 2; i > mid; i--) {
            if (maxHeight > height[i]) {
                res += maxHeight - height[i];
            } else {
                maxHeight = height[i];
            }
        }
        return res;
    }

    public static void main(String[] args) {
        P42 p42 = new P42();
        int[] height = {4,2,0,3,2,5};
        p42.trap(height);
    }
}
