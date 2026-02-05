package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/11
 * @Version v1.0
 * @description
 */
public class P25 {

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummyHead = new ListNode(0, head);
        int index = 1;
        ListNode lNode = dummyHead, rNode = head;
        while (rNode != null) {
            if (index % k == 0) {
                rNode = rNode.next;
                ListNode cur = lNode.next, tail = cur;
                while (cur != rNode) {
                    ListNode tempNode = cur.next;
                    cur.next = lNode.next;
                    lNode.next = cur;
                    cur = tempNode;
                }
                tail.next = rNode;
                lNode = tail;
            } else {
                rNode = rNode.next;
            }
            index++;
        }
        return dummyHead.next;
    }
}
