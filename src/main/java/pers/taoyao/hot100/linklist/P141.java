package pers.taoyao.hot100.linklist;

/**
 *
 * @author admin
 * @date 2025/11/5
 * @Version v1.0
 * @description
 */
public class P141 {

    public boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
            if (fast != null) {
                fast = fast.next;
            } else {
                return false;
            }
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }
}
