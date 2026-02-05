package pers.taoyao.window;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 *
 * @author admin
 * @date 2026/1/25
 * @Version v1.0
 * @description
 */
public class P632 {

    private record data(int val, int i, int j) {

    }

    public int[] smallestRange(List<List<Integer>> nums) {
        PriorityQueue<data> pq = new PriorityQueue<>(Comparator.comparingInt(o -> o.val));
        // 初始化
        int leftRange, rightRange = Integer.MIN_VALUE;
        for (int i = 0; i < nums.size(); i++) {
            pq.add(new data(nums.get(i).get(0), i, 0));
            rightRange = Math.max(rightRange, nums.get(i).get(0));
        }
        leftRange = pq.peek().val;
        int maxRange = rightRange, minRange;
        while (!pq.isEmpty()) {
            data minData = pq.poll();
            if (minData.j == nums.get(minData.i).size() - 1) {
                break;
            }
            int val = nums.get(minData.i).get(minData.j + 1);
            int i = minData.i;
            int j = minData.j + 1;
            pq.add(new data(val, i, j));
            minRange = pq.peek().val;
            maxRange = Math.max(maxRange, val);
            if (maxRange - minRange < rightRange - leftRange) {
                leftRange = minRange;
                rightRange = maxRange;
            }
        }
        return new int[]{leftRange, rightRange};
    }

    public static void main(String[] args) {
        P632 p632 = new P632();
        List<List<Integer>> nums = new ArrayList<>();
        nums.add(List.of(-1, 1));
        nums.add(List.of(-2, 2));
        nums.add(List.of(-3,3));
        nums.add(List.of(-4,4));
        p632.smallestRange(nums);
    }
}
