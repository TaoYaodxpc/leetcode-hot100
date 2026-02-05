package pers.taoyao.window;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2026/1/5
 * @Version v1.0
 * @description
 */
public class P1423 {

    public int maxScore(int[] cardPoints, int k) {
        Set<Integer> index = new HashSet<>();
        int len = cardPoints.length, cnt = 0, sum = 0, ans = 0, l = 0;
        if (k > len) {
            return 0;
        }
        for (int i = 0; i < len * 2; i++) {
            index.add(i % len);
            sum += cardPoints[i % len];
            if (index.size() == k) {
                if (index.contains(0) || index.contains(len - 1)) {
                    ans = Math.max(ans, sum);
                }
                index.remove(l % len);
                sum -= cardPoints[l % len];
                l++;
            }
        }
        return ans;
    }
}
