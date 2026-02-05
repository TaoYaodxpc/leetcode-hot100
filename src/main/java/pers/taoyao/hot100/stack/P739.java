package pers.taoyao.hot100.stack;

import java.util.Stack;

/**
 *
 * @author admin
 * @date 2025/11/18
 * @Version v1.0
 * @description
 */
public class P739 {

    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>();
        int len = temperatures.length;
        int[] ans = new int[len];
        int index = 0;
        for (int i = 0; i < len; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                ans[stack.peek()] = i - stack.pop();
            }
            stack.push(i);
        }
        return ans;
    }
}
