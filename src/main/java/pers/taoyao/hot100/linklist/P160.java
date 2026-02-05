package pers.taoyao.hot100.linklist;

/**
 *
 * @author admin
 * @date 2025/11/11
 * @Version v1.0
 * @description
 */
public class P160 {

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != b) {
            a = a != null ? a.next : headB;
            b = b != null ? b.next : headA;
        }
        return a;
    }
}
