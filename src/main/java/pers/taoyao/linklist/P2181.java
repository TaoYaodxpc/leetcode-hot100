package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/9
 * @Version v1.0
 * @description
 */
public class P2181 {

    public ListNode mergeNodes(ListNode head) {
        ListNode newHead = new ListNode(0);
        ListNode p = newHead;
        int sum = 0;
        head = head.next;
        while (head != null) {
            if (head.val == 0) {
                p.next = new ListNode(sum);
                p = p.next;
                sum = 0;
            } else {
                sum += head.val;
            }
            head = head.next;
        }
        return newHead.next;
    }
}
