package pers.taoyao.hot100.linklist;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/11/7
 * @Version v1.0
 * @description
 */
public class P138 {

    public Node copyRandomList(Node head) {
        Map<Node, Node> oldToNew = new HashMap<>();
        Node newHead = new Node(0);
        Node p = newHead, q = head;
        while (q != null) {
            Node newNode = new Node(q.val);
            oldToNew.put(head, newNode);
            p.next = newNode;
            p = newNode;
            q = q.next;
        }
        q = head;
        p = newHead.next;
        while (q != null) {
            Node newNode = null;
            if (q.random != null)
                newNode = oldToNew.get(q.random);
            p.random = newNode;
            q = q.next;
            p = p.next;
        }
        return newHead.next;
    }
}
