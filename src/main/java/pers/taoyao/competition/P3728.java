package pers.taoyao.competition;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/12/3
 * @Version v1.0
 * @description
 */
public class P3728 {

    public long countStableSubarrays(int[] capacity) {
        Map<Integer, List<Integer>> mp = new HashMap<>();
        int len = capacity.length;
        final int[] cnt = { 0 };
        long[] sum = new long[len];
        for (int i = 0; i < len; i++) {
            if (i != 0) {
                sum[i] += sum[i - 1];
            }
            sum[i] += capacity[i];
            List<Integer> temp;
            if (mp.containsKey(capacity[i])) {
                temp = mp.get(capacity[i]);
            } else {
                temp = new ArrayList<>();
            }
            temp.add(i);
            mp.put(capacity[i], temp);
        }
        mp.values().forEach(list -> {
            for (int i = 0; i < list.size() - 1; i++) {
                int index1 = list.get(i);
                for (int j = i + 1; j < list.size(); j++) {
                    int index2 = list.get(j);
                    if (index2 - index1 >= 2) {
                        long total = sum[index2] - sum[index1] - capacity[index2];
                        if (total == capacity[index2]) {
                            cnt[0]++;
                        }
                    }
                }
            }
        });
        return cnt[0];
    }

    private record pair(int l, long suml) {}

    public long countStableSubarraysBetter(int[] capacity) {
        Map<pair, Integer> mp = new HashMap<>();
        int len = capacity.length;
        long sum = 0, ans = 0;
        for (int i = 1; i < len; i++) {
            Integer cnt = mp.getOrDefault(new pair(capacity[i], sum), 0);
            ans += cnt;
            mp.put(new pair(capacity[i - 1], capacity[i - 1] + sum), mp.getOrDefault(new pair(capacity[i - 1], capacity[i - 1] + sum), 0) + 1);
            sum += capacity[i - 1];
        }
        return ans;
    }
}
