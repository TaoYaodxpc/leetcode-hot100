package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/10
 * @Version v1.0
 * @description
 */
public class P82 {

    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummyHead = new ListNode(200);
        dummyHead.next = head;
        ListNode first = dummyHead, second = head, third = head == null ? null : head.next;
        while (third != null) {
            if (second.val == third.val) {
                int val = second.val;
                while (third != null && third.val == val) {
                    first.next = third.next;
                    third = third.next;
                }
                second = first.next;
                third = second == null ? null : second.next;
            } else {
                first = second;
                second = third;
                third = third.next;
            }
        }
        return dummyHead.next;
    }

    public ListNode deleteDuplicatesBetter(ListNode head) {
        ListNode dummyHead = new ListNode(200);
        dummyHead.next = head;
        ListNode first = dummyHead, second = head;
        while (second != null && second.next != null) {
            if (second.val == second.next.val) {
                int val = second.val;
                while (second != null && second.val == val) {
                    first.next = second.next;
                    second = second.next;
                }
            } else {
                first = second;
                second = second.next;
            }
        }
        return dummyHead.next;
    }
}
