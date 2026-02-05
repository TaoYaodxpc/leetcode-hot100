package pers.taoyao.hot100.substring;

import java.util.*;

/**
 *
 * @author admin
 * @date 2025/11/9
 * @Version v1.0
 * @description
 */
public class P239 {

    public int[] maxSlidingWindow(int[] nums, int k) {
        int len = nums.length;
        int[] ans = new int[len - k + 1];
        int index = 0;
        for (int i = 0; i < len - k + 1; i++) {
            int maxNum = nums[i];
            for (int j = i; j < i + k; j++) {
                maxNum = Math.max(maxNum, nums[j]);
            }
            ans[index++] = maxNum;
        }
        return ans;
    }

    public int[] maxSlidingWindowTreeMap(int[] nums, int k) {
        int len = nums.length;
        int[] ans = new int[len - k + 1];
        int index = 0;
        TreeMap<Integer, Integer> mp = new TreeMap<>();
        for (int i = 0; i < k; i++) {
            mp.put(nums[i], mp.getOrDefault(nums[i], 0) + 1);
        }
        for (int i = 0; i < len - k + 1; i++) {
            ans[index++] = mp.lastKey();
            if (mp.containsKey(nums[i])) {
                Integer count = mp.get(nums[i]);
                count--;
                if (count == 0) {
                    mp.remove(nums[i]);
                } else {
                    mp.put(nums[i], count);
                }
            }
            if (i + k < len)
                mp.put(nums[i + k], mp.getOrDefault(nums[i + k], 0) + 1);
        }
        return ans;
    }

    public int[] maxSlidingWindowPriorityQueue(int[] nums, int k) {
        int len = nums.length;
        int[] ans = new int[len - k + 1];
        int index = 0;
        // 1. 定义优先队列（大根堆）
        PriorityQueue<int[]> queue = new PriorityQueue<>((o1, o2) -> o1[0] != o2[0] ? o2[0] - o1[0] : o2[1] - o1[1]);
        // 2. 初始化大根堆
        for (int i = 0; i < k; i++) {
            queue.offer(new int[]{nums[i], i});
        }
        ans[index++] = queue.peek()[0];
        for (int i = k; i < len; i++) {
            // 3. 移动窗口
            queue.offer(new int[]{nums[i], i});
            // 4. 移除大根堆堆顶不属于当前窗口的元素（只要堆顶是当前窗口元素即可）
            while (queue.peek()[1] <= i - k) {
                queue.poll();
            }
            // 5. 保存当前窗口内最大值
            ans[index++] = queue.peek()[0];
        }
        return ans;
    }

    public int[] maxSlidingWindowHumdrumQueue(int[] nums, int k) {
        int len = nums.length;
        int[] ans = new int[len - k + 1];
        int index = 0;
        Deque<int[]> queue = new ArrayDeque<>();
        queue.push(new int[]{nums[0], 0});
        for (int i = 1; i < k; i++) {
            while (queue.peekLast() != null && queue.peekLast()[0] <= nums[i]) {
                queue.pollLast();
            }
            queue.offerLast(new int[]{nums[i], i});
        }
        ans[index++] = queue.peekFirst()[0];
        for (int i = k; i < len; i++) {
            while (queue.peekLast() != null && queue.peekLast()[0] <= nums[i]) {
                queue.pollLast();
            }
            queue.offerLast(new int[]{nums[i], i});
            while (queue.peekFirst()[1] <= i - k) {
                queue.pollFirst();
            }
            ans[index++] = queue.peekFirst()[0];
        }
        return ans;
    }

    public static void main(String[] args) {
        P239 p239 = new P239();
        int[] nums = {1,3,-1,-3,5,3,6,7};
        p239.maxSlidingWindowHumdrumQueue(nums, 3);
    }

}
