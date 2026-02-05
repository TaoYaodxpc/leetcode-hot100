package pers.taoyao.hot100.hash;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2025/11/3
 * @Version v1.0
 * @description 最长连续序列
 */
public class P128 {

    String url = "https://leetcode.cn/problems/longest-consecutive-sequence/description/?envType=study-plan-v2&envId=top-100-liked";

    int[] nums = {100,4,200,1,3,2};

    public int longestConsecutive() {
        Set<Integer> mp = new HashSet<>();
        for (int num : nums) {
            mp.add(num);
        }
        int ans = 0;
        for (Integer i : mp) {
            int currentNum = i;
            int cnt = 1;
            if (mp.contains(i - 1)) {
                continue;
            } else {
                while (mp.contains(currentNum + 1)) {
                    currentNum++;
                    cnt++;
                }
                ans = Math.max(cnt, ans);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        P128 p128 = new P128();
        p128.longestConsecutive();
    }
}
