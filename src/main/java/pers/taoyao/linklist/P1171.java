package pers.taoyao.linklist;

import java.util.*;

/**
 *
 * @author admin
 * @date 2026/1/22
 * @Version v1.0
 * @description
 */
public class P1171 {

    public ListNode removeZeroSumSublists(ListNode head) {
        Map<Integer, List<ListNode>> preSumMap = new HashMap<>();
        ListNode dummyHead = new ListNode(0, head);
        preSumMap.put(0, new ArrayList<>(Collections.singletonList(dummyHead)));
        int pre = 0;
        ListNode cur = head;
        while (cur != null) {
            if (preSumMap.containsKey(pre + cur.val)) {
                List<ListNode> listNodes = preSumMap.get(pre + cur.val);
                for (ListNode listNode : listNodes) {
                    listNode.next = cur.next;
                }
                listNodes.add(cur); // 现在可以正常添加
                preSumMap.put(pre + cur.val, listNodes);
            } else {
                preSumMap.put(pre + cur.val, new ArrayList<>(Collections.singletonList(cur)));
            }
            pre += cur.val;
            cur = cur.next;
        }
        return dummyHead.next;
    }

    public static void main(String[] args) {
        int[] arr = {0,0};
        ListNode head = ListNode.createList(arr);
        P1171 p1171 = new P1171();
        p1171.removeZeroSumSublists(head);
    }
}
