package pers.taoyao.a150;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P56 {

    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (o1, o2) -> o1[0] == o2[0] ? o1[1] - o2[1] : o1[0] - o2[0]);
        List<int[]> res = new ArrayList<>();
        int l = 0, r = 1;
        int max = intervals[l][1];
        while (r < intervals.length) {
            if (max < intervals[r][0]) {
                res.add(new int[]{intervals[l][0], max});
                max = intervals[r][1];
                l = r;
            } else {
                max = Math.max(max, intervals[r][1]);
            }
            r++;
        }
        res.add(new int[]{intervals[l][0], max});
        return res.toArray(new int[res.size()][]);
    }

    public static void main(String[] args) {
        P56 p56 = new P56();
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
        p56.merge(intervals);
    }
}
