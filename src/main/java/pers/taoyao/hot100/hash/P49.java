package pers.taoyao.hot100.hash;

import java.util.*;
import java.util.stream.Collectors;

/**
 *
 * @author admin
 * @date 2025/11/3
 * @Version v1.0
 * @description 字母异位词分组
 */
public class P49 {

    String url = "https://leetcode.cn/problems/group-anagrams/description/?envType=study-plan-v2&envId=top-100-liked";

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mp = new HashMap<>();
        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String s = new String(charArray);
            if (!mp.containsKey(s)) {
                List<String> list = new ArrayList<>();
                list.add(str);
                mp.put(s, list);
            } else {
                List<String> strings = mp.get(s);
                strings.add(str);
                mp.put(s, strings);
            }
        }
        return mp.values().stream().toList();
    }
}
