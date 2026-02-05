package pers.taoyao.linklist;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2026/1/10
 * @Version v1.0
 * @description
 */
public class P83 {

    public ListNode deleteDuplicates(ListNode head) {
        ListNode pre = null, p = head;
        while (p != null) {
            if (pre != null && pre.val == p.val) {
                pre.next = p.next;
                p = pre.next;
            } else {
                pre = p;
                p = p.next;
            }
        }
        return head;
    }
}
