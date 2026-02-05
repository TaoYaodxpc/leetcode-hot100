package pers.taoyao.hot100.dp;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 *
 * @author admin
 * @date 2025/11/25
 * @Version v1.0
 * @description
 */
public class P32 {

    public int longestValidParentheses(String s) {
        int len = s.length();
        int ans = 0;
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < len; i++) {
            while (i < len && s.charAt(i) == '(') {
                stack.push(s.charAt(i++));
            }
            if (i == len) {
                if (s.charAt(--i) == '(') {
                    break;
                }
            }
            stack.push(s.charAt(i));
            int l = 0, r = 0;
            Deque<Character> temp = new ArrayDeque<>(stack);
            while (!temp.isEmpty()) {
                if (l == r) {
                    ans = Math.max(ans, l + r);
                } else if (l > r) {
                    break;
                }
                Character bracket = temp.pop();
                if (bracket == '(') {
                    l++;
                } else {
                    r++;
                }
            }
            if (l == r) {
                ans = Math.max(ans, l + r);
            }
        }
        return ans;
    }

    public int longestValidParenthesesBetter(String s) {
        int len = s.length();
        int ans = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);
        for (int i = 0; i < len; i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    ans = Math.max(ans, i - stack.peek());
                }
            }
        }
        return ans;
    }

    public int longestValidParenthesesDp(String s) {
        int len = s.length();
        int ans = 0;
        int[] dp = new int[len + 2];
        for (int i = 1; i < len; i++) {
            if (s.charAt(i) == ')') {
                if (s.charAt(i - 1) == '(') {
                    dp[i + 2] = dp[i] + 2;
                } else if (i - dp[i + 1] > 0 && s.charAt(i - dp[i + 1] - 1) == '(') {
                    dp[i + 2] = dp[i + 1] + (i - dp[i + 1] >= 2 ? dp[i - dp[i + 1] - 2] : 0) + 2;
                }
            }
            ans = Math.max(dp[i + 2], ans);
        }
        return ans;
    }

    public static void main(String[] args) {
        P32 p32 = new P32();
        String s = "()";
        p32.longestValidParentheses(s);
    }
}
