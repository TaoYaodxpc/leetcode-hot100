package pers.taoyao.a150;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 *
 * @author admin
 * @date 2025/11/29
 * @Version v1.0
 * @description
 */
public class P135 {

    public int candy(int[] ratings) {
        int len = ratings.length;
        int[] cnt = new int[len];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        for (int i = 1; i < len; i++) {
            if (ratings[stack.peek()] >= ratings[i]) { // 开始出栈
                while (!stack.isEmpty()) {
                    cnt[stack.peek()] = stack.size();
                    stack.pop();
                }
            }
            stack.push(i);
        }
        while (!stack.isEmpty()) {
            cnt[stack.peek()] = stack.size();
            stack.pop();
        }
        stack.push(len - 1);
        for (int i = len - 2; i >= 0; i--) {
            if (ratings[stack.peek()] >= ratings[i]) { // 开始出栈
                while (!stack.isEmpty()) {
                    cnt[stack.peek()] = Math.max(cnt[stack.peek()], stack.size());
                    stack.pop();
                }
            }
            stack.push(i);
        }
        while (!stack.isEmpty()) {
            cnt[stack.peek()] = Math.max(cnt[stack.peek()], stack.size());
            stack.pop();
        }
        return Arrays.stream(cnt).sum();
    }

    public int candyBetter(int[] ratings) {
        int len = ratings.length;
        int[] cnt = new int[len];
        int temp = 1;
        for (int i = 1; i < len; i++) {
            cnt[i - 1] = temp;
            if (ratings[i - 1] >= ratings[i]) {
                temp = 1;
            } else {
                temp++;
            }
        }
        cnt[len - 1] = temp;
        for (int i = len - 2; i >= 0; i--) {
            cnt[i + 1] = Math.max(temp, cnt[i + 1]);
            if (ratings[i + 1] >= ratings[i]) {
                temp = 1;
            } else {
                temp++;
            }
        }
        cnt[0] = Math.max(temp, cnt[0]);
        return Arrays.stream(cnt).sum();
    }

    public int candyBest(int[] ratings) {
        int len = ratings.length;
        int res = 1, dec = 0, inc = 1, pre = 1;
        for (int i = 1; i < len; i++) {
            if (ratings[i - 1] <= ratings[i]) {
                dec = 0;
                pre = ratings[i - 1] == ratings[i] ? 1 : pre + 1;
                res += pre;
                inc = pre;
            } else {
                dec++;
                if (dec == inc) {
                    dec++;
                }
                res += dec;
                pre = 1;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        P135 p135 = new P135();
        int[] ratings = {1,0,2};
        p135.candy(ratings);
    }
}
