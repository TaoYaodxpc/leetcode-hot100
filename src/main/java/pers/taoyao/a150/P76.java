package pers.taoyao.a150;

import java.util.Arrays;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/12/1
 * @Version v1.0
 * @description
 */
public class P76 {

    public String minWindow(String s, String t) {
        int[] exist = new int[128];
        Arrays.fill(exist, Integer.MIN_VALUE);
        int len = s.length();
        int differ = 0;
        String ans = "";
        for (int i = 0; i < t.length(); i++) {
            if (exist[t.charAt(i)] == Integer.MIN_VALUE) {
                exist[t.charAt(i)] = 0;
                differ++;
            }
            exist[t.charAt(i)]++;
        }
        int l = 0, r = 0;
        for (; r < len; r++) {
            int index = s.charAt(r);
            if (exist[index] == Integer.MIN_VALUE) {
                continue;
            }
            exist[index]--;
            if (exist[index] == 0) {
                differ--;
                if (differ == 0) {
                    // 移动左窗口
                    for (; l <= r; l++) {
                        int i = s.charAt(l);
                        if (exist[i] == Integer.MIN_VALUE) {
                            continue;
                        }
                        exist[i]++;
                        if (exist[i] == 1) {
                            differ++;
                            if (ans.isEmpty()) {
                                ans = s.substring(l, r + 1);
                            } else {
                                ans = ans.length() > r - l + 1 ? s.substring(l, r + 1) : ans;
                            }
                            l++;
                            break;
                        }
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        P76 p76 = new P76();
        String s = "ADOBECODEBANC", t = "ABC";
        p76.minWindow(s, t);
    }
}
