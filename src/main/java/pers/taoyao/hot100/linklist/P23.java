package pers.taoyao.hot100.linklist;

/**
 *
 * @author admin
 * @date 2025/11/7
 * @Version v1.0
 * @description
 */
public class P23 {

    public ListNode mergeKLists(ListNode[] lists) {
        int len = lists.length;
        while (len > 1) {
            for (int i = 0; i < len / 2; i++) {
                mergeTow(lists, i, len - i - 1);
            }
            len = (len + 1) >> 1;
        }
        return lists.length != 0 ? lists[0] : null;
    }

    public void mergeTow(ListNode[] lists, int li, int ri) {
        ListNode newHead = new ListNode(0);
        ListNode l = lists[li], r = lists[ri], p = newHead;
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
        lists[li] = newHead.next;
    }
}
