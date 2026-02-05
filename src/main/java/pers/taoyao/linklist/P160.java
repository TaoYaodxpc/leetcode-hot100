package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/17
 * @Version v1.0
 * @description
 */
public class P160 {

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != null && b != null) {
            a = a.next;
            b = b.next;
        }
        a = b == null ? a : b;
        ListNode c = b == null ? headB : headA;
        b = b == null ? headA : headB;
        while (a != null) {
            a = a.next;
            b = b.next;
        }
        while (b != c) {
            b = b.next;
            c = c.next;
        }
        return b;
    }
}
