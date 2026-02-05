package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/17
 * @Version v1.0
 * @description
 */
public class P445 {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        l1 = reverseList(l1);
        l2 = reverseList(l2);
        ListNode dummyHead = new ListNode(0);
        ListNode tail = dummyHead;
        int add = 0;
        while (l1 != null && l2 != null) {
            ListNode tempNode = l1.next;
            int val = (add + l1.val + l2.val) % 10;
            add = (add + l1.val + l2.val) / 10;
            l1.val = val;
            l1.next = null;
            tail.next = l1;
            tail = tail.next;
            l1 = tempNode;
            l2 = l2.next;
        }
        while (l1 != null) {
            ListNode tempNode = l1.next;
            int val = (add + l1.val) % 10;
            add = (add + l1.val) / 10;
            l1.val = val;
            l1.next = null;
            tail.next = l1;
            tail = tail.next;
            if (add == 0) {
                tail.next = tempNode;
                break;
            }
            l1 = tempNode;
        }
        while (l2 != null) {
            ListNode tempNode = l2.next;
            int val = (add + l2.val) % 10;
            add = (add + l2.val) / 10;
            l2.val = val;
            l2.next = null;
            tail.next = l2;
            tail = tail.next;
            if (add == 0) {
                tail.next = tempNode;
                break;
            }
            l2 = tempNode;
        }
        if (add != 0) {
            tail.next = new ListNode(add);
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

    public static void main(String[] args) {
        P445 p445 = new P445();
        int[] arr1 = {8,9,9};
        int[] arr2 = {2};
        ListNode list1 = ListNode.createList(arr1);
        ListNode list2 = ListNode.createList(arr2);
        p445.addTwoNumbers(list1, list2);
    }
}
