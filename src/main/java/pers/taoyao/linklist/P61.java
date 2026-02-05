package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/11
 * @Version v1.0
 * @description
 */
public class P61 {

    public ListNode rotateRight(ListNode head, int k) {
        if (head == null) {
            return head;
        }
        int len = 0;
        ListNode cur = head;
        while (cur != null) {
            len++;
            cur = cur.next;
        }
        k = k % len;
        // flag == 0，rotate k
        cur = head;
        while (k++ < len - 1) {
            cur = cur.next;
        }
        ListNode temp = cur.next;
        cur.next = null;
        cur = temp;
        ListNode dummyHead = new ListNode(0);
        ListNode tail = dummyHead;
        while (cur != null) {
            temp = cur.next;
            cur.next = null;
            tail.next = cur;
            tail = cur;
            cur = temp;
        }
        tail.next = head;
        return dummyHead.next;
    }

    public static void main(String[] args) {
        P61 p61 = new P61();
        int[] arr = {0, 1, 2};
        ListNode head = ListNode.createList(arr);
        p61.rotateRight(head, 4);
    }
}
