package pers.taoyao.competition;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 *
 * @author admin
 * @date 2025/12/5
 * @Version v1.0
 * @description
 */
public class P3732 {

    public long maxProduct(int[] nums) {
        if (nums.length < 3) return -1;
        PriorityQueue<Integer> pq = new PriorityQueue<>((e1, e2) -> e2 - e1);
        Arrays.stream(nums).forEach(e -> pq.offer(Math.abs(e)));
        return Math.abs((long) pq.poll() * pq.poll() * 100000);
    }
}
