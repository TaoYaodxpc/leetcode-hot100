package pers.taoyao.a150;

import java.util.*;

/**
 *
 * @author admin
 * @date 2025/12/2
 * @Version v1.0
 * @description
 */
public class P49 {

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mp = new HashMap<>();
        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String tempS = Arrays.toString(charArray);
            List<String> temp;
            if (!mp.containsKey(tempS)) {
                temp = new ArrayList<>();
            } else {
                temp = mp.get(tempS);
            }
            temp.add(str);
            mp.put(tempS, temp);
        }
        return mp.values().stream().toList();
    }
}
