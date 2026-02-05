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
public class P3306 {

    public long countOfSubstrings(String word, int k) {
        Map<Character, Integer> wordMap0 = new HashMap<>();
        Map<Character, Integer> wordMap1 = new HashMap<>();
        int len = word.length(), diff0 = 0, diff1 = 0;
        char[] arr = word.toCharArray();
        int cnt0 = 0, cnt1 = 0;
        long ans = 0;
        int l0 = 0, l1 = 0, r;
        for (r = 0; r < len; r++) {
            if (isAEIOU(arr[r])) {
                Integer wordCnt0 = wordMap0.merge(arr[r], 1, Integer::sum);
                Integer wordCnt1 = wordMap1.merge(arr[r], 1, Integer::sum);
                if (wordCnt0 == 1) {
                    diff0++;
                }
                if (wordCnt1 == 1) {
                    diff1++;
                }
            } else {
                cnt0++;
                cnt1++;
            }
            while (diff0 >= 5 && cnt0 >= k) {
                if (isAEIOU(arr[l0])) {
                    Integer wordCnt0 = wordMap0.merge(arr[l0], -1, Integer::sum);
                    if (wordCnt0 == 0) {
                        diff0--;
                    }
                } else {
                    cnt0--;
                }
                l0++;
            }
            while (diff1 >= 5 && cnt1 > k) {
                if (isAEIOU(arr[l1])) {
                    Integer wordCnt1 = wordMap1.merge(arr[l1], -1, Integer::sum);
                    if (wordCnt1 == 0) {
                        diff1--;
                    }
                } else {
                    cnt1--;
                }
                l1++;
            }
            ans += l0 - l1;
        }
        return ans;
    }

    public long countOfSubstringsOther(String word, int k) {
        Map<Character, Integer> wordMap = new HashMap<>();
        int len = word.length(), diff = 0;
        char[] arr = word.toCharArray();
        int cnt0 = 0, cnt1 = 0;
        long ans = 0;
        int l0 = 0, l1 = 0, l = 0, r;
        for (r = 0; r < len; r++) {
            char current = arr[r];
            if (isAEIOU(arr[r])) {
                Integer wordCnt = wordMap.merge(arr[r], 1, Integer::sum);
                if (wordCnt == 1) {
                    diff++;
                }
            } else {
                cnt0++;
                cnt1++;
            }
            while (diff >= 5) {
                if (isAEIOU(arr[l])) {
                    Integer wordCnt = wordMap.merge(arr[l], -1, Integer::sum);
                    diff -= wordCnt == 0 ? 1 : 0;
                }
                l++;
            }
            while (cnt0 >= k && l0 < l) {
                if (!isAEIOU(arr[l0])) {
                    cnt0--;
                }
                l0++;
            }
            while (cnt1 >= k + 1 && l1 < l) {
                if (!isAEIOU(arr[l1])) {
                    cnt1--;
                }
                l1++;
            }
            ans += l0 - l1;
        }
        return ans;
    }

    private boolean isAEIOU(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}
