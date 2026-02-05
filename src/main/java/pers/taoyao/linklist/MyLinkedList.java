package pers.taoyao.linklist;

class MyLinkedList {

    class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    private int val;

    private int size;

    private ListNode next;

    private ListNode dummyHead, tail;

    public MyLinkedList() {
        dummyHead = new ListNode();
        tail = dummyHead;
        size = 0;
    }
    
    public int get(int index) {
        ListNode cur = dummyHead;
        while (index > 0 && cur != null) {
            cur = cur.next;
            index--;
        }
        return index == 0 && cur != null ? cur.val : -1;
    }
    
    public void addAtHead(int val) {
        size++;
        dummyHead.next = new ListNode(val, dummyHead.next);
    }
    
    public void addAtTail(int val) {
        size++;
        tail.next = new ListNode(val);
        tail = tail.next;
    }
    
    public void addAtIndex(int index, int val) {
        if (index > size) {
            return;
        } else if (index == size) {
            tail.next = new ListNode(val);
            tail = tail.next;
        }
        ListNode cur = dummyHead;
        while (index > 1 && cur != null) {
            cur = cur.next;
            index--;
        }
        if (cur != null) {
            cur.next = new ListNode(val, cur.next);
        }
        size++;
    }
    
    public void deleteAtIndex(int index) {
        if (index > size) {
            return;
        }
        ListNode cur = dummyHead;
        while (index > 1 && cur != null) {
            cur = cur.next;
            index--;
        }
        if (cur != null) {
            cur.next = cur.next.next;
            if (cur.next == null) {
                tail = cur;
            }
        }
        size--;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */