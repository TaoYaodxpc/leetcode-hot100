package pers.taoyao.hot100.window;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2025/11/9
 * @Version v1.0
 * @description
 */
public class P3 {

    public int lengthOfLongestSubstring(String s) {
        int ans = 0, rk = 0, len = s.length();
        Set<Character> set = new HashSet<>();
        // 1. 利用滑动窗口，i 代表左边界，rk 代表右边界
        for (int i = 0; i < s.length(); i++) {
            // 3. 左边界移动，直到左边界的节点值 = 右边界的节点值
            if (i != 0) {
                set.remove(s.charAt(i - 1));
            }
            // 2. 从左边界开始，右边界向右滑动，直到出现重复值
            while (rk < len && !set.contains(s.charAt(rk))) {
                set.add(s.charAt(rk));
                rk++;
            }
            ans = Math.max(ans, rk - i);
        }
        return ans;
    }

    public static void main(String[] args) {
        String s = "pwwkew";
        P3 p3 = new P3();
        p3.lengthOfLongestSubstring(s);
    }
}
