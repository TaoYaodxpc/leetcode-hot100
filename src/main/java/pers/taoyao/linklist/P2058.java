package pers.taoyao.linklist;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 * @date 2026/1/9
 * @Version v1.0
 * @description
 */
public class P2058 {

    public int[] nodesBetweenCriticalPoints(ListNode head) {
        List<Integer> nodes = new ArrayList<>();
        ListNode pre = head, p = head.next;
        int cnt = 1;
        while (p.next != null) {
            int max = Math.max(pre.val, p.next.val);
            int min = Math.min(pre.val, p.next.val);
            if (max < p.val || min > p.val) {
                nodes.add(cnt);
            }
            pre = pre.next;
            p = p.next;
            cnt++;
        }
        if (nodes.size() < 2) {
            return new int[]{-1, -1};
        }
        int[] ans = new int[2];
        ans[1] = nodes.getLast() - nodes.getFirst();
        ans[0] = cnt;
        for (int i = 1; i < nodes.size(); i++) {
            ans[0] = Math.min(ans[0], nodes.get(i) - nodes.get(i - 1));
        }
        return ans;
    }
}
