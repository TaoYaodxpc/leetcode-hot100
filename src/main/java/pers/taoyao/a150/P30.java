package pers.taoyao.a150;

import java.util.*;

/**
 *
 * @author admin
 * @date 2025/12/1
 * @Version v1.0
 * @description
 */
public class P30 {

    public List<Integer> findSubstring(String s, String[] words) {
        int lenS = s.length(), cnt = words.length, lenW = words[0].length();
        List<Integer> ans = new ArrayList<>();
        if (lenS < cnt * lenW) {
            return ans;
        }
        Set<String> wordSet = new HashSet<>(List.of(words));
        int l = 0, r = lenW;
        Set<String> set = new HashSet<>();
        Deque<String> queue = new LinkedList<>();
        while (r < lenS) {
            String temp = s.substring(r - lenW, r);
            if (wordSet.contains(temp)) {
                if (!set.contains(temp)) {
                    set.add(temp);
                    queue.push(temp);
                    if (set.size() == wordSet.size()) {
                        ans.add(l);
                        set.remove(queue.pollLast());
                    }
                } else {
                    while (!queue.isEmpty()) {
                        String pop = queue.pollLast();
                        set.remove(pop);
                        l += lenW;
                    }
                    set.add(temp);
                    queue.push(temp);
                    l -= lenW;
                }
                r += lenW;
            } else {
                l = r - lenW + 1;
                r++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        P30 p30 = new P30();
        String s = "barfoofoobarthefoobarman";
        String[] words = {"bar","foo","the"};
        p30.findSubstring(s, words);
    }
}
