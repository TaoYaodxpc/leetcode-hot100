package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/11
 * @Version v1.0
 * @description
 */
public class P24 {

    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode dummyHead = new ListNode();
        dummyHead.next = head;
        ListNode lHead = dummyHead, rHead = head.next.next;
        ListNode first = head, second = head.next;
        while (second != null) {
            first.next = rHead;
            lHead.next = second;
            second.next = first;
            lHead = first;
            first = first.next;
            if (first != null) {
                second = first.next;
            } else {
                break;
            }
            if (second != null) {
                rHead = second.next;
            }
        }
        return dummyHead.next;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        ListNode head = ListNode.createList(arr);
        P24 p24 = new P24();
        p24.swapPairs(head);
    }
}
