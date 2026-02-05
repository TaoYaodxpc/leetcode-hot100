package pers.taoyao.hot100.linklist;

/**
 *
 * @author admin
 * @date 2025/11/7
 * @Version v1.0
 * @description
 */
public class P148 {

    public ListNode sortList(ListNode head) {
        head = mergeSort(head);
        System.out.println();
        return head;
    }

    public ListNode mergeSort(ListNode head) {
        if (head != null && head.next != null) {
            ListNode mid = findMid(head);
            ListNode lHead = head, rHead = mid.next;
            mid.next = null;
            lHead = mergeSort(lHead);
            rHead = mergeSort(rHead);
            ListNode newHead = new ListNode(0);
            ListNode l = lHead, r = rHead, p = newHead;
            while (l != null && r != null) {
                if (l.val <= r.val) {
                    ListNode temp = l.next;
                    l.next = p.next;
                    p.next = l;
                    p = p.next;
                    l = temp;
                } else {
                    ListNode temp = r.next;
                    r.next = p.next;
                    p.next = r;
                    p = p.next;
                    r = temp;
                }
            }
            if (l != null) {
                p.next = l;
            }
            if (r != null) {
                p.next = r;
            }
            return newHead.next;
        }
        return head;
    }

    public ListNode findMid(ListNode head) {
        if (head == null)
            return null;
        ListNode slow = head, fast = head;
        ListNode forth = null;
        while (fast != null) {
            if (fast.next == null || fast.next.next == null) {
                forth = slow;
                break;
            }
            slow = slow.next;
            fast = fast.next;
            if (fast.next != null) {
                fast = fast.next;
            }
        }
        return forth;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(0);
        ListNode.add(head, 3);
        ListNode.add(head, 1);
        ListNode.add(head, 2);
        ListNode.add(head, 4);
        P148 p148 = new P148();
        p148.sortList(head.next);
    }
}
