package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/10
 * @Version v1.0
 * @description
 */
public class P237 {

    public void deleteNode(ListNode node) {
        while (node.next != null) {
            node.val = node.next.val;
            if (node.next.next == null) {
                node.next = null;
                break;
            }
            node = node.next;
        }
    }

    public void deleteNodeBetter(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
