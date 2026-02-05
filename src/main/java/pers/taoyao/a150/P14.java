package pers.taoyao.a150;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 * @date 2025/11/30
 * @Version v1.0
 * @description
 */
public class P14 {

    public String longestCommonPrefix(String[] strs) {
        int len = strs[0].length();
        for (int i = 1; i < strs.length; i++) {
            int j = 0;
            for (; j < strs[i].length() && j < len; j++) {
                if (strs[i - 1].charAt(j) != strs[i].charAt(j)) {
                    break;
                }
            }
            len = j;
        }
        return strs[strs.length - 1].substring(0, len);
    }
}
