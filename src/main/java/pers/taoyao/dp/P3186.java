package pers.taoyao.dp;

import java.util.*;

/**
 *
 * @author admin
 * @date 2025/12/9
 * @Version v1.0
 * @description
 */
public class P3186 {

    public long maximumTotalDamage(int[] power) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int p : power) {
            mp.merge(p, 1, Integer::sum);
        }
        List<Integer> list = new ArrayList<>(mp.keySet());
        list.sort(Comparator.comparing(Integer::intValue));
        int len = list.size();
        long[] f = new long[len + 1];
        f[0] = (long) mp.get(list.get(0)) * list.get(0);
        if (len < 2) {
            return f[0];
        }
        f[1] = (list.get(1) - list.get(0) <= 2) ? Math.max(f[0], (long) mp.get(list.get(1)) * list.get(1)) : f[0] + (long) mp.get(list.get(1)) * list.get(1);
        for (int i = 2; i < len; i++) {
            int i2 = list.get(i - 2);
            int i1 = list.get(i - 1);
            int i0 = list.get(i);
            if (i0 - i2 <= 2) {
                f[i] = Math.max(f[i - 1], f[i - 2]);
                if (i > 2) {
                    f[i] = Math.max(f[i], f[i - 3] + (long) mp.get(list.get(i)) * list.get(i));
                } else {
                    f[i] = Math.max(f[i], (long) mp.get(list.get(i)) * list.get(i));
                }
            } else if (i0 - i1 <= 2) {
                f[i] = Math.max(f[i - 1], f[i - 2] + (long) mp.get(list.get(i)) * list.get(i));
            } else {
                f[i] = f[i - 1] + (long) mp.get(list.get(i)) * list.get(i);
            }
        }
        return Math.max(f[len - 1], f[len - 2]);
    }

    public static void main(String[] args) {
        P3186 p3186 = new P3186();
        int[] power = {3,3,1,2,3,3,1,2,1};
        p3186.maximumTotalDamage(power);
    }
}
