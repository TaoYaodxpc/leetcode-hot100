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
public class P141 {

    public ListNode modifiedList(int[] nums, ListNode head) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }
        ListNode dummyHead = new ListNode(0);
        dummyHead.next = head;
        ListNode pre = dummyHead, p = head;
        while (p != null) {
            if (numSet.contains(p.val)) {
                p = p.next;
                pre.next = p;
            } else {
                pre = p;
                p = p.next;
            }
        }
        return dummyHead.next;
    }
}
