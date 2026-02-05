package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/9
 * @Version v1.0
 * @description
 */
public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }

    public static ListNode createList(int[] arr) {
        if (arr == null) {
            return null;
        }
        ListNode dummyHead = new ListNode();
        ListNode tail = dummyHead;
        for (int i : arr) {
            tail.next = new ListNode(i);
            tail = tail.next;
        }
        return dummyHead.next;
    }
}
