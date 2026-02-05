package pers.taoyao.hot100.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/10
 * @Version v1.0
 * @description
 */
public class P56 {

    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(o -> o[0]));
        List<int[]> ans = new ArrayList<>();
        int l = 0, r = 0, len = intervals.length;
        while (r < len) {
            if (intervals[l][1] >= intervals[r][0]) {
                if (intervals[l][1] < intervals[r][1]) {
                    intervals[l][1] = intervals[r][1];
                }
            } else {
                ans.add(intervals[l]);
                l = r;
            }
            r++;
            if (r == len) {
                ans.add(intervals[l]);
            }
        }
        return ans.toArray(new int[ans.size()][2]);
    }

    public static void main(String[] args) {
        P56 p56 = new P56();
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
        p56.merge(intervals);
    }
}
