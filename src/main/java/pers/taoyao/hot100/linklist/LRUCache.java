package pers.taoyao.hot100.linklist;

import java.util.LinkedHashMap;

class LRUCache {
    record ListNode(Integer value, Integer time) {
    }

    private static LinkedHashMap<Integer, Integer> lruCache;

    private static int size;

    public LRUCache(int capacity) {
        lruCache = new LinkedHashMap<>(capacity);
        size = capacity;
    }
    
    public int get(int key) {
        Integer value = lruCache.get(key);
        if (value == null) {
            return -1;
        }
        lruCache.putLast(key, value);
        return value;
    }
    
    public void put(int key, int value) {
        if (lruCache.containsKey(key)) {
            lruCache.putLast(key, value);
            return;
        }
        if (lruCache.size() < size) {
            lruCache.putLast(key, value);
        } else {
            lruCache.pollFirstEntry();
            lruCache.putLast(key, value);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */