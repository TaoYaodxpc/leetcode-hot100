package pers.taoyao.hot100.linklist;

/**
 *
 * @author admin
 * @date 2025/11/7
 * @Version v1.0
 * @description
 */
public class P19 {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        // 1. 利用快慢指针找到 倒数第 n 个节点
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode slow = dummy, fast = dummy;
        while (n-- > 0) {
            fast = fast.next;
        }
        while (fast != null && fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        // 2. 删除 倒数第 n 个节点
        if (slow != null && slow.next != null)
            slow.next = slow.next.next;
        // 3. 特殊情况，删除头节点
        if (slow == dummy) {
            return slow.next;
        }
        return head;
    }

    public static void main(String[] args) {
        P19 p19 = new P19();
        ListNode head = new ListNode(0);
        // for (int i = 5; i >= 1; i--) {
        //     ListNode.add(head, i);
        // }
        ListNode.add(head, 1);
        p19.removeNthFromEnd(head.next, 1);
    }
}
