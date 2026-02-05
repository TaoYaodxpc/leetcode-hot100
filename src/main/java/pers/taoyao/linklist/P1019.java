package pers.taoyao.linklist;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 *
 * @author admin
 * @date 2026/1/21
 * @Version v1.0
 * @description
 */
public class P1019 {

    public int[] nextLargerNodes(ListNode head) {
        List<Integer> ans = new ArrayList<>();
        ListNode cur = head;
        int index = 0;
        Stack<Integer> indexStack = new Stack<>();
        Stack<Integer> valStack = new Stack<>();
        while (cur != null) {
            if (indexStack.isEmpty() || valStack.peek() >= cur.val) {
                indexStack.push(index);
                valStack.push(cur.val);
                ans.add(0);
                cur = cur.next;
                index++;
            } else {
                while (!valStack.isEmpty() && valStack.peek() < cur.val) {
                    ans.set(indexStack.peek(), cur.val);
                    valStack.pop();
                    indexStack.pop();
                }
            }
        }
        int[] arr = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            arr[i] = ans.get(i);
        }
        return arr;
    }
}
