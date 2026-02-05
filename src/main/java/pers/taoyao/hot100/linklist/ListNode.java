package pers.taoyao.hot100.linklist;

/**
 *
 * @author admin
 * @date 2025/11/5
 * @Version v1.0
 * @description
 */
public class ListNode {
    int val;

    ListNode next;

    ListNode(int x) {
        val = x;
        next = null;
    }

    public static void add(ListNode head, int x) {
        ListNode newNode = new ListNode(x);
        newNode.next = head.next;
        head.next = newNode;
    }

    public static void print(ListNode head) {
        ListNode p = head;
        while (p != null) {
            System.out.print(p.val + " ");
            p = p.next;
        }
        System.out.println();
    }

}
