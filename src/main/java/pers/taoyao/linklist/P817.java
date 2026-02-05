package pers.taoyao.linklist;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2026/1/9
 * @Version v1.0
 * @description
 */
public class P817 {

    public int numComponents(ListNode head, int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }
        ListNode p = head;
        int ans = 0;
        while (p != null) {
            if (numSet.contains(p.val)) {
                while (p != null && numSet.contains(p.val)) {
                    p = p.next;
                }
                ans++;
            } else {
                p = p.next;
            }
        }
        return ans;
    }
}
