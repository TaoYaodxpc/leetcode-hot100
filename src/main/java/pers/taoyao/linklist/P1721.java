package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/11
 * @Version v1.0
 * @description
 */
public class P1721 {

    public ListNode swapNodes(ListNode head, int k) {
        ListNode fast = head;
        for (int i = 0; i < k - 1; i++) {
            fast = fast.next;
        }
        ListNode lNode = fast;
        ListNode slow = head;
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        int temp = lNode.val;
        lNode.val = slow.val;
        slow.val = temp;
        return head;
    }
}
