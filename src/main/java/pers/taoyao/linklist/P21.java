package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/17
 * @Version v1.0
 * @description
 */
public class P21 {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null || list2 == null) {
            return list1 == null ? list2 : list1;
        }
        ListNode dummyHead = new ListNode();
        ListNode cur = dummyHead;
        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                ListNode tempNode = list1.next;
                list1.next = null;
                cur.next = list1;
                cur = cur.next;
                list1 = tempNode;
            } else {
                ListNode tempNode = list2.next;
                list2.next = null;
                cur.next = list2;
                cur = cur.next;
                list2 = tempNode;
            }
        }
        if (list1 != null) {
            cur.next = list1;
        } else {
            cur.next = list2;
        }
        return dummyHead.next;
    }
}
