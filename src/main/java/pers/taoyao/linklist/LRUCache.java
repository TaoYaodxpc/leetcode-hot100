package pers.taoyao.linklist;

import java.util.HashMap;
import java.util.Map;

class LRUCache {

    Map<Integer, LRUNode> lruNodeMap = new HashMap<>();

    LRUNode head;

    int size;

    class LRUNode {
        int val;
        int key;

        LRUNode pre, next;

        public LRUNode(int key, int val) {
            this.val = val;
            this.key = key;
        }

        public LRUNode() {
        }
    }

    public LRUCache(int capacity) {
        head = new LRUNode();
        head.next = head;
        head.pre = head;
        size = capacity;
    }
    
    public int get(int key) {
        if (lruNodeMap.containsKey(key)) {
            LRUNode tempNode = lruNodeMap.get(key);
            // 从链表中断开目标结点
            tempNode.pre.next = tempNode.next;
            tempNode.next.pre = tempNode.pre;

            // 重新插入链头
            tempNode.next = head.next;
            head.next.pre = tempNode;
            head.next = tempNode;
            tempNode.pre = head;
            // lruNodeMap.remove(key);
            // put(key, tempNode.val);
            return tempNode.val;
        } else {
            return -1;
        }
    }
    
    public void put(int key, int value) {
        if (lruNodeMap.containsKey(key)) {
            LRUNode lruNode = lruNodeMap.get(key);
            lruNode.val = value;
            get(key);
        } else {
            if (lruNodeMap.size() < size) {
                // 未满直接插入链头
                LRUNode tempNode = new LRUNode(key, value);
                lruNodeMap.put(key, tempNode);
                tempNode.next = head.next;
                head.next.pre = tempNode;
                head.next = tempNode;
                tempNode.pre = head;
            } else {
                LRUNode tail = lruNodeMap.get(head.pre.key);
                lruNodeMap.remove(tail.key);
                tail.key = key;
                tail.val = value;

                // 取出要淘汰的结点（从链表中断开）
                head.pre = tail.pre;
                tail.pre.next = head;

                // 重新插入链头
                tail.next = head.next;
                head.next.pre = tail;
                head.next = tail;
                tail.pre = head;
                lruNodeMap.put(key, tail);
            }
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */