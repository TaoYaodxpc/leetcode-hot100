package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/11
 * @Version v1.0
 * @description
 */
public class LCR029 {

    public Node insert(Node head, int insertVal) {
        Node insertNode = new Node(insertVal);
        if (head == null) {
            insertNode.next = insertNode;
            return insertNode;
        }
        Node cur = head;
        while (cur.val <= cur.next.val && cur.next != head) {
            cur = cur.next;
        }
        if (insertVal <= cur.next.val || insertVal >= cur.val) {
            insertNode.next = cur.next;
            cur.next = insertNode;
            return head;
        }
        cur = cur.next;
        while (cur.next.val < insertVal) {
            cur = cur.next;
        }
        insertNode.next = cur.next;
        cur.next = insertNode;
        return head;
    }
}
