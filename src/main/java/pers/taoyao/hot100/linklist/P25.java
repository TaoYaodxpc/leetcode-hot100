package pers.taoyao.hot100.linklist;

import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/5
 * @Version v1.0
 * @description
 */
public class P25 {

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode.print(head);
        ListNode p = head;
        int cnt = 0;
        ListNode newHead = new ListNode(0);
        ListNode tail = newHead;
        while (p != null) {
            // 1. 得到每次要翻转部分的头节点
            if (cnt % k == 0) {
                newHead = p;
            }
            cnt++;
            // 2. 对头节点之后的 k 个节点进行翻转（包括头节点）
            if (cnt % k == 0) {
                // 2.1 断掉后续节点
                ListNode temp = p.next;
                p.next = null;
                ListNode.print(newHead);

                // 2.2 翻转头节点之后的 k 个节点
                List<ListNode> reverseHeadAndTail = reverse(newHead);
                newHead = reverseHeadAndTail.get(0); // 翻转后的新头节点
                p = reverseHeadAndTail.get(1); // 新尾节点
                ListNode.print(newHead);

                // 2.3 与当前翻转的前一部分接续
                tail.next = newHead;
                if (cnt == k) {
                    head = newHead;
                }

                // 2.4 与当前翻转的后一部分接续
                p.next = temp;
                tail = p;
            }
            p = p.next;
        }
        ListNode.print(head);
        return head;
    }

    public List<ListNode> reverse(ListNode head) {
        ListNode newHead = new ListNode(0);
        ListNode p = head;
        ListNode tail = head;
        while (p != null) {
            ListNode temp = p.next;
            p.next = newHead.next;
            newHead.next = p;
            p = temp;
        }
        return List.of(newHead.next, tail);
    }

    public static void main(String[] args) {
        P25 p25 = new P25();
        ListNode head = new ListNode(0);
        for (int i = 1; i < 6; i++) {
            ListNode.add(head, i);
        }
        p25.reverseKGroup(head.next, 3);
    }

}
