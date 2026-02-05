package pers.taoyao.hot100.window;

import java.util.*;

/**
 *
 * @author admin
 * @date 2025/11/9
 * @Version v1.0
 * @description
 */
public class P438 {

    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int sLen = s.length(), pLen = p.length();
        if (sLen < pLen) {
            return ans;
        }
        // 记录 s 和 p 的不同字符数量
        int[] sCount = new int[26];
        int[] pCount = new int[26];
        // 初始化第一个窗口
        for (int i = 0; i < pLen; i++) {
            sCount[s.charAt(i) - 'a']++;
            pCount[p.charAt(i) - 'a']++;
        }
        if (Arrays.equals(sCount, pCount)) {
            ans.add(0);
        }
        // 开始移动窗口
        for (int i = 0; i < sLen - pLen; i++) {
            sCount[s.charAt(i) - 'a']--;
            sCount[s.charAt(i + pLen) - 'a']++;
            if (Arrays.equals(sCount, pCount)) {
                ans.add(i + 1);
            }
        }
        return ans;
    }

    public List<Integer> findAnagramsBetter(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int sLen = s.length(), pLen = p.length();
        if (sLen < pLen) {
            return ans;
        }
        // 记录 s 和 p 的不同字符数量
        int[] count = new int[26];
        // 初始化第一个窗口
        for (int i = 0; i < pLen; i++) {
            count[s.charAt(i) - 'a']++; // s 有 x ，则多一个
            count[p.charAt(i) - 'a']--; // p 有 x ，则少一个
        }
        int differ = 0;
        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                differ++;
            }
        }
        if (differ == 0) {
            ans.add(0);
        }
        // 开始移动窗口
        for (int i = 0; i < sLen - pLen; i++) {
            int index = s.charAt(i) - 'a';
            // 把左端点滑出
            count[index]--;
            if (count[index] == 0) {
                differ--;
            } else if (count[index] == -1){
                differ++;
            }
            // 把右端点滑入
            index = s.charAt(i + pLen) - 'a';
            count[index]++;
            if (count[index] == 0) {
                differ--;
            } else if (count[index] == 1) {
                differ++;
            }
            if (differ == 0) {
                ans.add(i + 1);
            }
        }
        return ans;
    }
}
