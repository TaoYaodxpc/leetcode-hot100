package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/11
 * @Version v1.0
 * @description
 */
public class P19 {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummyHead = new ListNode(0, head);
        ListNode fast = dummyHead;
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }
        ListNode slow = dummyHead;
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummyHead.next;
    }
}
