package pers.taoyao.a150;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P205 {

    public boolean isIsomorphic(String s, String t) {
        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char cs = s.charAt(i);
            char ct = t.charAt(i);
            if (!Objects.equals(sMap.get(cs), tMap.get(ct))) {
                return false;
            }
            sMap.put(cs, i);
            tMap.put(ct, i);
        }
        return true;
    }
}
