package pers.taoyao.hot100.heap;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 *
 * @author admin
 * @date 2025/11/19
 * @Version v1.0
 * @description
 */
public class P347 {

    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();
        int len = nums.length, cnt = 0;
        for (int i = 0; i < len; i++) {
            mp.put(nums[i], mp.getOrDefault(nums[i], 0) + 1);
        }
        int[][] numArray = new int[mp.size()][2];
        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>((o1, o2) -> o2.getValue() - o1.getValue());
        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            pq.offer(entry);
        }
        int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
            ans[cnt++] = pq.poll().getKey();
        }
        return ans;
    }


    public static void main(String[] args) {
        P347 p347 = new P347();
        int[] nums = {1,1,1,2,2,3};
        p347.topKFrequent(nums, 2);
    }
}
