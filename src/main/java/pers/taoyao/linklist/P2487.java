package pers.taoyao.linklist;

import java.util.Stack;

/**
 *
 * @author admin
 * @date 2026/1/10
 * @Version v1.0
 * @description
 */
public class P2487 {

    public ListNode removeNodes(ListNode head) {
        Stack<ListNode> nodeStack = new Stack<>();
        while (head != null) {
            if (nodeStack.isEmpty() || head.val <= nodeStack.peek().val) {
                nodeStack.push(head);
                head = head.next;
            } else {
                nodeStack.pop();
            }
        }
        ListNode dummyHead = new ListNode();
        while (!nodeStack.isEmpty()) {
            nodeStack.peek().next = dummyHead.next;
            dummyHead.next = nodeStack.pop();
        }
        return dummyHead.next;
    }
}
