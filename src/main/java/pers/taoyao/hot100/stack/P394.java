package pers.taoyao.hot100.stack;

import java.util.Objects;
import java.util.Stack;

/**
 *
 * @author admin
 * @date 2025/11/18
 * @Version v1.0
 * @description
 */
public class P394 {

    public String decodeString(String s) {
        StringBuffer ans = new StringBuffer();
        Stack<String> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c != ']') {
                stack.push(String.valueOf(c));
            } else {
                String top = stack.pop();
                StringBuffer temp = new StringBuffer();
                while (!Objects.equals(top, "[")) {
                    temp.append(top);
                    top = stack.pop();
                }
                char num = stack.pop().charAt(0);
                StringBuffer numTemp = new StringBuffer();
                while (Character.isDigit(num)) {
                    numTemp.append(num);
                    if (stack.isEmpty()) break;
                    if (!Character.isDigit(stack.peek().charAt(0))) {
                        break;
                    }
                    num = stack.pop().charAt(0);
                }
                int len = Integer.parseInt(numTemp.reverse().toString());
                while (len-- > 0) {
                    stack.push(temp.toString());
                }
            }
        }
        while (!stack.isEmpty()) {
            ans.append(stack.pop());
        }
        return ans.reverse().toString();
    }

    public static void main(String[] args) {
        P394 p394 = new P394();
        String s = "3[a2[c]]";
        p394.decodeString(s);
    }
}
