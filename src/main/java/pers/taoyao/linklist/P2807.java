package pers.taoyao.linklist;

/**
 *
 * @author admin
 * @date 2026/1/10
 * @Version v1.0
 * @description
 */
public class P2807 {

    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode pre = null, p = head;
        while (p != null) {
            if (pre != null) {
                ListNode gcdNode = new ListNode(gcd(pre.val, p.val));
                pre.next = gcdNode;
                gcdNode.next = p;
            }
            pre = p;
            p = p.next;
        }
        return head;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        P2807 p2807 = new P2807();
        int gcd = p2807.gcd(7, 3);
        System.out.println(gcd);
    }
}
