package pers.taoyao.hot100.linklist;

/**
 *
 * @author admin
 * @date 2025/11/7
 * @Version v1.0
 * @description
 */
public class P2 {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int len1 = 0, len2 = 0;
        ListNode p1 = l1, p2 = l2;
        while (p1 != null) {
            len1++;
            p1 = p1.next;
        }
        while (p2 != null) {
            len2++;
            p2 = p2.next;
        }
        if (len1 < len2) {
            return addTwoNumbers1(l2, l1);
        } else {
            return addTwoNumbers1(l1, l2);
        }
    }

    public ListNode addTwoNumbers1(ListNode l1, ListNode l2) {
        int carry = 0;
        ListNode p1 = l1, p2 = l2, tail = l1;
        while (p2 != null) {
            int sum = p1.val + p2.val + carry;
            carry = sum / 10;
            p1.val = sum % 10;
            if (p1.next == null) {
                tail = p1;
            }
            p1 = p1.next;
            p2 = p2.next;
        }
        while (p1 != null) {
            int sum = p1.val + carry;
            p1.val = sum % 10;
            carry = sum / 10;
            if (p1.next == null) {
                tail = p1;
            }
            p1 = p1.next;
        }
        if (carry == 1) {
            ListNode node = new ListNode(carry);
            tail.next = node;
        }
        return l1;
    }
}
