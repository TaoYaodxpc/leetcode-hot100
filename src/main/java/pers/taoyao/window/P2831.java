package pers.taoyao.window;

import java.util.*;

/**
 *
 * @author admin
 * @date 2026/1/23
 * @Version v1.0
 * @description
 */
public class P2831 {

    public int longestEqualSubarray(List<Integer> nums, int k) {
        List<Integer>[] posList = new ArrayList[nums.size() + 1];
        Arrays.setAll(posList, list -> new ArrayList<>());
        for (int i = 0; i < nums.size(); i++) {
            posList[nums.get(i)].add(i);
        }
        int ans = 1;
        for (List<Integer> indexList : posList) {
            ans = Math.max(ans, getLongSubArray(indexList, k));
        }
        return ans;
    }

    private int getLongSubArray(List<Integer> indexList, int k) {
        int l = 1;
        int ans = 1, target = k;
        for (int r = 1; r < indexList.size() && l < indexList.size();) {
            while (r < indexList.size() && indexList.get(r) - indexList.get(r - 1) - 1 <= target) {
                target -= indexList.get(r) - indexList.get(r - 1) - 1;
                r++;
            }
            ans = Math.max(ans, r - l + 1);
            target += indexList.get(l) - indexList.get(l - 1) - 1;
            l++;
        }
        return ans;
    }
}
