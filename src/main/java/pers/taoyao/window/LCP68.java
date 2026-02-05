package pers.taoyao.window;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2026/1/26
 * @Version v1.0
 * @description
 */
public class LCP68 {

    public int beautifulBouquet(int[] flowers, int cnt) {
        Map<Integer, Integer> cntMap = new HashMap<>();
        int len = flowers.length, ans = 0;
        int l = 0, r;
        for (r = 0; r < len; r++) {
            cntMap.merge(flowers[r], 1, Integer::sum);
            while (cntMap.get(flowers[r]) > cnt) {
                cntMap.merge(flowers[l], -1, Integer::sum);
                l++;
            }
            ans += r - l + 1;
        }
        return ans;
    }
}
