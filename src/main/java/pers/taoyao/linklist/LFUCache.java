package pers.taoyao.linklist;

import java.util.HashMap;
import java.util.Map;

class LFUCache {

    Map<Integer, LFUNode> keyMap = new HashMap<>();

    Map<Integer, LFUNode> cntHeadMap = new HashMap<>();

    int size;

    int minCnt;

    class LFUNode {
        int key;
        int val;
        int cnt;
        LFUNode pre, next;

        public LFUNode(int key, int val) {
            this.key = key;
            this.val = val;
            cnt = 1;
        }
        public LFUNode() {
        }
    }

    public LFUCache(int capacity) {
        size = capacity;
        minCnt = 0;
    }
    
    public int get(int key) {
        if (keyMap.containsKey(key)) {
            LFUNode lfuNode = keyMap.get(key);
            lfuNode.next.pre = lfuNode.pre;
            lfuNode.pre.next = lfuNode.next;

            if (lfuNode.cnt == minCnt) {
                LFUNode oldHead = cntHeadMap.get(minCnt);
                if (oldHead.next == oldHead) {
                    minCnt++;
                }
            }
            lfuNode.cnt++;

            if (cntHeadMap.containsKey(lfuNode.cnt)) {
                LFUNode cntHead = cntHeadMap.get(lfuNode.cnt);
                lfuNode.next = cntHead.next;
                cntHead.next.pre = lfuNode;
                lfuNode.pre = cntHead;
                cntHead.next = lfuNode;
            } else {
                LFUNode dummyHead = new LFUNode();
                dummyHead.next = dummyHead;
                dummyHead.pre = dummyHead;

                // 插入 lfuNode
                dummyHead.next.pre = lfuNode;
                lfuNode.next = dummyHead.next;
                lfuNode.pre = dummyHead;
                dummyHead.next = lfuNode;

                cntHeadMap.put(lfuNode.cnt, dummyHead);
            }
            return lfuNode.val;
        } else {
            return -1;
        }
    }
    
    public void put(int key, int value) {
        if (keyMap.containsKey(key)) {
            LFUNode lfuNode = keyMap.get(key);
            lfuNode.val = value;
            // 删掉次数
            lfuNode.next.pre = lfuNode.pre;
            lfuNode.pre.next = lfuNode.next;

            if (minCnt == lfuNode.cnt) {
                LFUNode oldHead = cntHeadMap.get(lfuNode.cnt);
                if (oldHead.next == oldHead) {
                    minCnt++;
                }
            }

            lfuNode.cnt++;
            if (cntHeadMap.containsKey(lfuNode.cnt)) {
                LFUNode newHead = cntHeadMap.get(lfuNode.cnt);
                lfuNode.next = newHead.next;
                newHead.next.pre = lfuNode;
                lfuNode.pre = newHead;
                newHead.next = lfuNode;
            } else {
                LFUNode dummyHead = new LFUNode();
                dummyHead.next = dummyHead;
                dummyHead.pre = dummyHead;

                lfuNode.next = dummyHead.next;
                dummyHead.next.pre = lfuNode;
                lfuNode.pre = dummyHead;
                dummyHead.next = lfuNode;

                cntHeadMap.put(lfuNode.cnt, dummyHead);
            }
        } else {
            if (keyMap.size() < size) {
                minCnt = 1;
                LFUNode lfuNode = new LFUNode(key, value);
                keyMap.put(key, lfuNode);
                if (cntHeadMap.containsKey(lfuNode.cnt)) {
                    LFUNode head = cntHeadMap.get(lfuNode.cnt);
                    head.next.pre = lfuNode;
                    lfuNode.next = head.next;
                    lfuNode.pre = head;
                    head.next = lfuNode;
                } else {
                    LFUNode dummyHead = new LFUNode();
                    dummyHead.next = dummyHead;
                    dummyHead.pre = dummyHead;

                    lfuNode.next = dummyHead.next;
                    dummyHead.next.pre = lfuNode;
                    lfuNode.pre = dummyHead;
                    dummyHead.next = lfuNode;

                    cntHeadMap.put(lfuNode.cnt, dummyHead);
                }
            } else {
                // 发生替换
                LFUNode oldHead = cntHeadMap.get(minCnt);
                minCnt = 1;
                LFUNode lfuNode = oldHead.pre;
                lfuNode.next.pre = lfuNode.pre;
                lfuNode.pre.next = oldHead;
                keyMap.remove(lfuNode.key);
                lfuNode.key = key;
                lfuNode.val = value;
                lfuNode.cnt = 1;
                keyMap.put(lfuNode.key, lfuNode);

                if (cntHeadMap.containsKey(lfuNode.cnt)) {
                    LFUNode head = cntHeadMap.get(lfuNode.cnt);
                    head.next.pre = lfuNode;
                    lfuNode.next = head.next;
                    lfuNode.pre = head;
                    head.next = lfuNode;
                } else {
                    LFUNode dummyHead = new LFUNode();
                    dummyHead.next = dummyHead;
                    dummyHead.pre = dummyHead;

                    lfuNode.next = dummyHead.next;
                    dummyHead.next.pre = lfuNode;
                    lfuNode.pre = dummyHead;
                    dummyHead.next = lfuNode;

                    cntHeadMap.put(lfuNode.cnt, dummyHead);
                }
            }
        }
    }

    public static void main(String[] args) {
        LFUCache lfu = new LFUCache(2);
        lfu.put(1, 1);   // cache=[1,_], cnt(1)=1
        lfu.put(2, 2);   // cache=[2,1], cnt(2)=1, cnt(1)=1
        lfu.get(1);      // 返回 1
        // cache=[1,2], cnt(2)=1, cnt(1)=2
        lfu.put(3, 3);   // 去除键 2 ，因为 cnt(2)=1 ，使用计数最小
        // cache=[3,1], cnt(3)=1, cnt(1)=2
        lfu.get(2);      // 返回 -1（未找到）
        lfu.get(3);      // 返回 3
        // cache=[3,1], cnt(3)=2, cnt(1)=2
        lfu.put(4, 4);   // 去除键 1 ，1 和 3 的 cnt 相同，但 1 最久未使用
        // cache=[4,3], cnt(4)=1, cnt(3)=2
        lfu.get(1);      // 返回 -1（未找到）
        lfu.get(3);      // 返回 3
        // cache=[3,4], cnt(4)=1, cnt(3)=3
        lfu.get(4);      // 返回 4
        // cache=[3,4], cnt(4)=2, cnt(3)=3
    }
}