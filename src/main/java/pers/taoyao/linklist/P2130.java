package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/16
 * @Version v1.0
 * @description
 */
public class P2130 {

    public int pairSum(ListNode head) {
        ListNode slow = head, fast = head.next;
        while (fast.next != null) {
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
        int ans = 0;
        while (head != null && newHead != null) {
            ans = Math.max(head.val + newHead.val, ans);
            head = head.next;
            newHead = newHead.next;
        }
        return ans;
    }
}
