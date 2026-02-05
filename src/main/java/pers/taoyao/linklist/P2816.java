package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/17
 * @Version v1.0
 * @description
 */
public class P2816 {

    public ListNode doubleIt(ListNode head) {
        head = reverseList(head);
        int carry = 0;
        ListNode dummyHead = new ListNode(0);
        ListNode cur = dummyHead;
        while (head != null || carry != 0) {
            if (head != null) {
                carry += head.val * 2;
            }
            cur.next = new ListNode(carry % 10);
            carry /= 10;
            if (head != null) {
                head = head.next;
            }
            cur = cur.next;
        }
        return reverseList(dummyHead.next);
    }

    private ListNode reverseList(ListNode head) {
        ListNode dummyHead = new ListNode(0);
        while (head != null) {
            ListNode tempNode = head.next;
            head.next = dummyHead.next;
            dummyHead.next = head;
            head = tempNode;
        }
        return dummyHead.next;
    }
}
