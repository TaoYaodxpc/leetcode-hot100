package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/10
 * @Version v1.0
 * @description
 */
public class P147 {

    public ListNode insertionSortList(ListNode head) {
        ListNode dummyHead = new ListNode(Integer.MIN_VALUE, head);
        ListNode pre = head, p = head.next;
        while (p != null) {
            if (p.val < pre.val) {
                ListNode t = p;
                p = p.next;
                pre.next = p;
                // 寻找插入位置
                ListNode temp = dummyHead;
                while (temp.next.val < t.val) {
                    temp = temp.next;
                }
                t.next = temp.next;
                temp.next = t;
            } else {
                pre = p;
                p = p.next;
            }
        }
        return dummyHead.next;
    }
}
