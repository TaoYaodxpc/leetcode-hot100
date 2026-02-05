package pers.taoyao.a150;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P57 {

    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList<>();
        boolean flag = false;
        if (intervals.length == 0 || intervals[0][0] > newInterval[1]) {
            res.add(newInterval);
        }
        for (int i = 0; i < intervals.length; i++) {
            if (intervals[i][1] >= newInterval[0] && !flag) {
                int j = i + 1;
                while (j < intervals.length && intervals[j][0] <= newInterval[1]) {
                    j++;
                }
                res.add(new int[]{Math.min(newInterval[0], intervals[i][0]), Math.max(newInterval[1], intervals[j - 1][1])});
                i = j - 1;
                flag = true;
            } else {
                res.add(intervals[i]);
            }
        }
        if (intervals.length > 0 && intervals[intervals.length - 1][1] < newInterval[0]) {
            res.add(newInterval);
        }
        return res.toArray(new int[res.size()][]);
    }

    public static void main(String[] args) {
        P57 p57 = new P57();
        int[][] intervals = {{1,3},{6,9}};
        int[] newInterval = {2,5};
        p57.insert(intervals, newInterval);
    }
}
