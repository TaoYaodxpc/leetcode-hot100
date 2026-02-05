package pers.taoyao.acompetition.s451;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

/**
 *
 * @author admin
 * @date 2025/12/11
 * @Version v1.0
 * @description
 */
public class P3561 {

    public String resultingString(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (stack.isEmpty() || !check(c, stack.peek())) {
                stack.offerFirst(s.charAt(i));
            } else {
                stack.pollFirst();
            }
        }
        StringBuffer sb = new StringBuffer();
        while (!stack.isEmpty()) {
            sb.append(stack.pollLast());
        }
        return sb.toString();
    }

    private boolean check(Character a, Character b) {
        boolean ans = false;
        ans |= (a == 'a' && b == 'z') || (a == 'z' && b == 'a');
        ans |= (a - 'a' + 1 == b - 'a') || (b - 'a' + 1 == a - 'a');
        return ans;
    }

    private boolean check2(Character a, Character b) {
        int d = Math.abs(a - b);
        return d == 1 || d == 25;
    }

    public static void main(String[] args) {
        P3561 p3561 = new P3561();
        String s = "adcb";
        p3561.resultingString(s);
    }
}
