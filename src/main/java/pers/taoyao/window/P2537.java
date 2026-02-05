package pers.taoyao.window;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author admin
 * @date 2026/1/27
 * @Version v1.0
 * @description
 */
public class P2537 {

    public long countGood(int[] nums, int k) {
        Map<Integer, Integer> numMap = new HashMap<>();
        int len = nums.length, cnt = 0;
        long ans = 0;
        int l = 0, r;
        for (r = 0; r < len; r++) {
            Integer numCnt = numMap.merge(nums[r], 1, Integer::sum);
            cnt -= (numCnt - 1) * (numCnt - 2) / 2;
            cnt += numCnt * (numCnt - 1) / 2;
            while (cnt >= k) {
                numCnt = numMap.merge(nums[l], -1, Integer::sum);
                cnt -= numCnt * (numCnt + 1) / 2;
                cnt += (numCnt - 1) * numCnt / 2;
                l++;
            }
            ans += l;
        }
        return ans;
    }
}
