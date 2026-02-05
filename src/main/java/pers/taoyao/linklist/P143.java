package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/16
 * @Version v1.0
 * @description
 */
public class P143 {

    public void reorderList(ListNode head) {
        if (head.next == null) {
            return;
        }
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode newHead = slow.next;
        slow.next = null;
        ListNode cur = newHead.next;
        newHead.next = null;
        while (cur != null) {
            ListNode tempNode = cur.next;
            cur.next = newHead;
            newHead = cur;
            cur = tempNode;
        }
        cur = newHead;
        ListNode p = head;
        while (cur != null && p != null) {
            ListNode tempNode = cur.next;
            cur.next = p.next;
            p.next = cur;
            p = p.next.next;
            cur = tempNode;
        }
    }

    public static void main(String[] args) {
        P143 p143 = new P143();
        int[] arr = {1,2,3,4,5};
        ListNode list = ListNode.createList(arr);
        p143.reorderList(list);
    }
}
