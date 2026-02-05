package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/11
 * @Version v1.0
 * @description
 */
public class P92 {

    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummyHead = new ListNode();
        dummyHead.next = head;
        ListNode cur = dummyHead;
        int index = 1;
        while (index < left) {
            cur = cur.next;
            index++;
        }
        ListNode tempHead = cur;
        cur = cur.next;
        tempHead.next = null;
        ListNode tail = cur;
        while (index <= right) {
            ListNode tempNode = cur;
            cur = cur.next;
            tempNode.next = tempHead.next;
            tempHead.next = tempNode;
            index++;
        }
        tail.next = cur;
        return dummyHead.next;
    }
}
