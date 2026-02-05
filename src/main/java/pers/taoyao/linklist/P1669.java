package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/10
 * @Version v1.0
 * @description
 */
public class P1669 {

    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode aNode = list1, bNode = list1;
        int index = 0;
        while (index < b + 1) {
            if (index < a - 1) {
                aNode = aNode.next;
                bNode = aNode;
            } else {
                bNode = bNode.next;
            }
            index++;
        }
        aNode.next = list2;
        while (list2.next != null) {
            list2 = list2.next;
        }
        list2.next = bNode;
        return list1;
    }
}
