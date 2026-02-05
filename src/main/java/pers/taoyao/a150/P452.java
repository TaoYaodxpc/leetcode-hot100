package pers.taoyao.a150;

import java.util.Arrays;
import java.util.Comparator;

/**
 *
 * @author admin
 * @date 2025/12/3
 * @Version v1.0
 * @description
 */
public class P452 {

    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (o1, o2) -> {
            if (o1[0] == o2[0]) {
                return Integer.compare(o1[1], o2[1]);
            }
            return Integer.compare(o1[0], o2[0]);
        });
        int r = points[0][1];
        int cnt = 1;
        for (int i = 1; i < points.length; i++) {
            if (r >= points[i][0]) {
                r = Math.min(r, points[i][1]);
            } else {
                cnt++;
                r = points[i][1];
            }
        }
        return cnt;
    }

    public static void main(String[] args) {
        P452 p452 = new P452();
        int[][] points = {{-2147483646,-2147483645},{2147483646,2147483647}};
        p452.findMinArrowShots(points);
    }
}
