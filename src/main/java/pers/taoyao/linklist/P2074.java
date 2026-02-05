package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/11
 * @Version v1.0
 * @description
 */
public class P2074 {

    public ListNode reverseEvenLengthGroups(ListNode head) {
        ListNode lNode = head, rNode = head.next;
        for (int size = 2; rNode != null; size++) {
            // 走 size 步
            ListNode tempLNode = lNode;
            int cnt = 0;
            for (int i = 0; i < size && rNode != null; i++) {
                cnt++;
                rNode = rNode.next;
                tempLNode = tempLNode.next;
            }
            if (cnt % 2 == 0) {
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
                lNode = tempLNode;
            }
        }
        return head;
    }
}
