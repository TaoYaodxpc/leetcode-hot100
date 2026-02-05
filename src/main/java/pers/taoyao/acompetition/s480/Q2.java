package pers.taoyao.acompetition.s480;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 * @author admin
 * @date 2025/12/14
 * @Version v1.0
 * @description
 */
public class Q2 {

    public String reverseWords(String s) {
        String[] words = s.split(" ");
        Set<Character> set;
        set = new HashSet<>(List.of('a', 'e', 'i', 'o', 'u'));
        int cnt = 0;
        for (int i = 0; i < words[0].length(); i++) {
            if (set.contains(words[0].charAt(i))) {
                cnt++;
            }
        }
        List<String> res = new ArrayList<>();
        res.add(words[0]);
        for (int i = 1; i < words.length; i++) {
            int temp = 0;
            for (int j = 0; j < words[i].length(); j++) {
                if (set.contains(words[i].charAt(j))) {
                    temp++;
                }
            }
            if (temp == cnt) {
                res.add(new StringBuffer(words[i]).reverse().toString());
            } else {
                res.add(words[i]);
            }
        }
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < res.size(); i++) {
            if (i < res.size() - 1) {
                sb.append(res.get(i));
                sb.append(' ');
            } else {
                sb.append(res.get(i));
            }
        }
        return sb.toString();
    }
}
