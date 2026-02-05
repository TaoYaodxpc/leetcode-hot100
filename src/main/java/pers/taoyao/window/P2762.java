package pers.taoyao.window;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

/**
 *
 * @author admin
 * @date 2026/1/26
 * @Version v1.0
 * @description
 */
public class P2762 {

    public long continuousSubarrays(int[] nums) {
        Deque<Integer> minDeque = new ArrayDeque<>();
        Deque<Integer> maxDeque = new ArrayDeque<>();
        int len = nums.length;
        long ans = 0;
        int l = 0, r;
        for (r = 0; r < len; r++) {
            int x = nums[r];
            while (!minDeque.isEmpty() && x <= nums[minDeque.peekLast()]) {
                minDeque.pollLast();
            }
            minDeque.addLast(r);
            while (!maxDeque.isEmpty() && x >= nums[maxDeque.peekLast()]) {
                maxDeque.pollLast();
            }
            maxDeque.addLast(r);
            while (nums[maxDeque.peekFirst()] - nums[minDeque.peekFirst()] > 2) {
                if (maxDeque.peekFirst() <= l) {
                    maxDeque.pollFirst();
                }
                if (minDeque.peekFirst() <= l) {
                    minDeque.pollFirst();
                }
                l++;
            }
            ans += r - l + 1;
        }
        return ans;
    }
}
