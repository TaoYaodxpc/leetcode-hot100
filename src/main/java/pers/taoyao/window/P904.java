package pers.taoyao.window;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2026/1/5
 * @Version v1.0
 * @description
 */
public class P904 {

    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> mp = new HashMap<>();
        int cnt = 0, ans = 0, len = fruits.length;
        for (int i = 0; i < len; i++) {
            mp.put(fruits[i], i);
            cnt++;
            if (mp.size() > 2) {
                int x = fruits[i - 1];
                List<Integer> keys = mp.keySet().stream().toList();
                for (int j = 0; j < keys.size(); j++) {
                    if (keys.get(j) != x && keys.get(j) != fruits[i]) {
                        cnt = i - mp.get(keys.get(j));
                        mp.remove(keys.get(j));
                        break;
                    }
                }
            } else {
                ans = Math.max(cnt, ans);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        P904 p904 = new P904();
        int[] fruits = {3,3,3,1,2,1,1,2,3,3,4};
        p904.totalFruit(fruits);
    }
}
