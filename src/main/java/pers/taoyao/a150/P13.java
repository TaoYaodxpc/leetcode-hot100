package pers.taoyao.a150;

import java.util.Map;

/**
 *
 * @author admin
 * @date 2025/11/29
 * @Version v1.0
 * @description
 */
public class P13 {

    Map<Character, Integer> mp = Map.of(
            'I', 1,
            'V', 5,
            'X', 10,
            'L', 50,
            'C', 100,
            'D', 500,
            'M', 1000
    );

    public int romanToInt(String s) {
        int len = s.length(), res = 0;
        for (int i = 0; i < len; i++) {
            if (i < len - 1 && mp.get(s.charAt(i)) < mp.get(s.charAt(i + 1))) {
                res -= mp.get(s.charAt(i));
            } else {
                res += mp.get(s.charAt(i));
            }
        }
        return res;
    }
}
