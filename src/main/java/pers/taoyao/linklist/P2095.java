package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/14
 * @Version v1.0
 * @description
 */
public class P2095 {

    public ListNode deleteMiddle(ListNode head) {
        ListNode dummyHead = new ListNode(0, head);
        ListNode slow = dummyHead, fast = head;
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
            if (fast.next != null) {
                fast = fast.next;
            }
        }
        slow.next = slow.next.next;
        return dummyHead.next;
    }
}
