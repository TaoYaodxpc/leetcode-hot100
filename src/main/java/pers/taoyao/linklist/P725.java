package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/9
 * @Version v1.0
 * @description
 */
public class P725 {

    public ListNode[] splitListToParts(ListNode head, int k) {
        int len = 0;
        ListNode p = head;
        ListNode[] ans = new ListNode[k];
        while (p != null) {
            p = p.next;
            len++;
        }
        int divide = len / k;
        int great = len % k;
        if (divide == 0) {
            divide = 1;
            great = 0;
        }
        int size = 0, tempCnt = 0;
        p = head;
        ListNode tempHead = head;
        while (p != null) {
            tempCnt++;
            if (great > 0 && tempCnt == divide + 1) {
                ListNode tempNode = p;
                p = p.next;
                tempNode.next = null;
                ans[size++] = tempHead;
                tempHead = p;
                great--;
                tempCnt = 0;
            } else if (great == 0 && tempCnt == divide){
                ListNode tempNode = p;
                p = p.next;
                tempNode.next = null;
                ans[size++] = tempHead;
                tempHead = p;
                tempCnt = 0;
            } else {
                p = p.next;
            }
        }
        if (tempHead != null) {
            ans[size++] = tempHead;
        }
        while (size < k) {
            ans[size++] = null;
        }
        return ans;
    }
}
